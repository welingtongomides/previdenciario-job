package br.jus.pdpj.previdenciario.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.transaction.Transactional;
import javax.validation.constraints.NotNull;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import br.jus.pdpj.previdenciario.client.IDossiePrevidenciarioApi;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.InputDossiePrevidenciarioDataPrev;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RetornoDossiePrevidenciarioTO;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.previdenciario.utils.HashUtils;
import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException;

@Service
public class DossiePrevidenciarioService extends PedidoDossieService {

	private static final Logger logger = LoggerFactory.getLogger(DossiePrevidenciarioService.class);

	@Autowired
	private PedidoDossieService pedidoDossieService;

	@Autowired
	private IDossiePrevidenciarioApi api;

	@Transactional
	public void process() {

		List<StatusDossieEnum> statusDossies = Stream.of(StatusDossieEnum.values())
				.filter(c -> c.equals(
						StatusDossieEnum.PROCESSADO_COM_ERROR_PDPJ)
						|| c.equals(StatusDossieEnum.ERROR_AO_RECEBER_PEDIDO_PDPJ)						
						|| c.equals(StatusDossieEnum.FINALIZADO_COM_FALHA)
						|| c.equals(StatusDossieEnum.PROCESSANDO_COM_FALHA)
						|| c.equals(StatusDossieEnum.FINALIZADO_POR_FALHA))
				.collect(Collectors.toList());

		pedidoDossieService.find(Boolean.TRUE, statusDossies, TipoDossieEnum.PREVIDENCIARIO).forEach(pedidoDossie -> {
			try {				
				if(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie() ==  StatusDossieEnum.ERROR_AO_RECEBER_PEDIDO_PDPJ) {
					  this.solicitar(pedidoDossie);
				}				
				processDossierRequest(pedidoDossie);				
			} catch (Exception e) {
				logger.error(e.getMessage(), e);
				pedidoDossieService.criaProtocoloError(pedidoDossie, e);
				logger.info("Erro salvo com sucesso.");
			}
		});
	}
	
	public void solicitar(PedidoDossie pedidoDossie)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		ProtocoloDossie protocoloDossie = null;

		ignoreCertificates();

		try {

			InputDossiePrevidenciarioDataPrev inputDataPrev = new InputDossiePrevidenciarioDataPrev();
			inputDataPrev.setCpf(pedidoDossie.getProtocoloDossieAtivo().getParametro().toString());
			inputDataPrev.setNomeCliente(pedidoDossie.getNomeCliente());

			ResponseEntity<ProtocoloTO> responseEntity = api
					.solicitarDossiePrevidenciarioPorCpf(this.getBearerAccessToken(), inputDataPrev);

			if (isRespostaSucesso(responseEntity)) {
				
				inativaProtocolosAnteriores(pedidoDossie);
				
				ProtocoloTO output = responseEntity.getBody();
				protocoloDossie = new ProtocoloDossie(output);
				protocoloDossie.setActive(true);
				protocoloDossie.setCreation(new Date());
				protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
				protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());

				pedidoDossie.addProtocoloDossie(protocoloDossie);
				this.salvar(pedidoDossie, true);
			}

		} catch (Exception e) {
			logger.error(e.getMessage(), e);

			if (pedidoDossie != null) {

				pedidoDossie.setErrorChamada(true);
				pedidoDossie.setJsonResponse(e.getMessage());

				ProtocoloDossie protocolo = new ProtocoloDossie();
				protocolo.setActive(true);
				protocolo.setCreation(new Date());
				protocolo.setxPdpjCpfUsuarioOperado( pedidoDossie.getxPdpjCpfUsuarioOperado());
				protocolo.setStatusDossie(StatusDossieEnum.ERROR_AO_RECEBER_PEDIDO_PDPJ);
				protocolo.setTipoDossie(TipoDossieEnum.PREVIDENCIARIO);
				protocolo.setParametro(pedidoDossie.getProtocoloDossieAtivo().getParametro());
				protocolo.setTipoParametro("CPF");

				protocolo.setProtocolo(pedidoDossie.getProtocoloDossieAtivo().getProtocolo());

				pedidoDossie.addProtocoloDossie(protocolo);

				salvar(pedidoDossie, false);
			}

		}
	}
	
	@Transactional
	public void processDossierRequest(@NotNull PedidoDossie pedidoDossie)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			if (isNumberOfAttemptsExceeded(pedidoDossie) && pedidoDossie.getProtocoloDossieAtivo().getStatusDossie()
					.equals(StatusDossieEnum.FINALIZADO_POR_FALHA)) {
				return;
			}
			
			if (isNumberOfAttemptsExceeded(pedidoDossie)) {

				String protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo(); 
				pedidoDossie.getProtocoloDossieAtivo().setActive(false);
				pedidoDossieService.save(pedidoDossie, true);

				ProtocoloDossie protocoloDossie = createProtocol(pedidoDossie, StatusDossieEnum.FINALIZADO_POR_FALHA,
						TipoDossieEnum.PREVIDENCIARIO, protocolo);

				pedidoDossie.addProtocoloDossie(protocoloDossie);

				pedidoDossieService.save(pedidoDossie, true);

				return;
			}

			ignoreCertificates();

			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity = api.obterConsultaDiferidaPorProtocolo(
					this.getBearerAccessToken(), pedidoDossie.getProtocoloDossieAtivo().getProtocolo());

			if (isRespostaSucesso(responseEntity)) {

				if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

					addProtocol(pedidoDossie, responseEntity);

					EnvelopeResponse<RetornoDossiePrevidenciarioTO> response = new EnvelopeResponse<RetornoDossiePrevidenciarioTO>(
							responseEntity.getBody(), responseEntity.getStatusCodeValue());

					pedidoDossieService.publicarMessagemRabbitMQAtualizaStatusPedido(pedidoDossie, response,
							"RealizouEntregaDossiePrevidenciario");

				} else if (StatusDossieEnum.isDossieErroOrFalha(responseEntity.getBody().getCabecalho().getStatus())) {
					addProtocol(pedidoDossie, responseEntity);
				}
			}

		} catch (Exception e) {

			if (e instanceof FeignException) {
				
				EnvelopeResponse<?> result = extrairMensagemFeignException((FeignException) e);
				
				if (result != null && result.getError() && result.getCode() == HttpStatus.NOT_FOUND.value()) {
					
					
					String protocolo = pedidoDossie.getProtocoloDossieAtivo().getProtocolo();
					pedidoDossie.getProtocoloDossieAtivo().setActive(false);
					
					pedidoDossieService.save(pedidoDossie, true);

					ProtocoloDossie protocoloDossie = new ProtocoloDossie();
					protocoloDossie.setTipoParametro("CPF");
					protocoloDossie.setTipoDossie(TipoDossieEnum.PREVIDENCIARIO);
					protocoloDossie.setProtocolo(protocolo);
					protocoloDossie.setActive(true);
					protocoloDossie.setParametro(pedidoDossie.getCpf());
					protocoloDossie.setCreation(new Date());
					protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
					protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());
					protocoloDossie.setStatusDossie(StatusDossieEnum.FINALIZADO_CIDADAO_NAO_ENCONTRADO);
					
					pedidoDossie.addProtocoloDossie(protocoloDossie);
					pedidoDossieService.save(pedidoDossie, true);
					
				}				
			}
			throw e;
		}
	}	
	
	public ProtocoloDossie createProtocol(PedidoDossie pedidoDossie, StatusDossieEnum status, TipoDossieEnum type) {
		ProtocoloDossie protocoloDossie = new ProtocoloDossie();
		protocoloDossie.setTipoParametro("CPF");
		protocoloDossie.setTipoDossie(type);
		protocoloDossie.setProtocolo(pedidoDossie.getProtocoloDossieAtivo().getProtocolo());
		protocoloDossie.setActive(true);
		protocoloDossie.setParametro(pedidoDossie.getCpf());
		protocoloDossie.setCreation(new Date());
		protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
		protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());
		protocoloDossie.setStatusDossie(status);
		return protocoloDossie;
	}
	
	// TODO manter
	@Transactional
	private void addProtocol(PedidoDossie pedidoDossie,
			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity) {

		pedidoDossie.getProtocoloDossieAtivo().setActive(false);
		pedidoDossieService.save(pedidoDossie, true);

		ProtocoloDossie protocoloDossie = new ProtocoloDossie();
		protocoloDossie.setTipoParametro(responseEntity.getBody().getCabecalho().getTipoParametro());
		protocoloDossie.setTipoDossie(TipoDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getTipoDossie()));
		protocoloDossie.setProtocolo(responseEntity.getBody().getCabecalho().getProtocolo());
		protocoloDossie.setActive(true);
		protocoloDossie.setParametro(pedidoDossie.getCpf());
		protocoloDossie.setCreation(new Date());
		protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
		protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());
		protocoloDossie.setStatusDossie(StatusDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getStatus()));
		
		pedidoDossie.addProtocoloDossie(protocoloDossie);

		pedidoDossieService.save(pedidoDossie, true);

	}

}
