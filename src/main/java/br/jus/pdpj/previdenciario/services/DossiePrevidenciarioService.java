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
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RetornoDossiePrevidenciarioTO;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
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
				.filter(c -> c.equals(StatusDossieEnum.PROCESSADO_COM_ERROR_PDPJ)
						|| c.equals(StatusDossieEnum.ERROR_AO_RECEBER_PEDIDO_PDPJ)						
						|| c.equals(StatusDossieEnum.FINALIZADO_COM_FALHA)
						|| c.equals(StatusDossieEnum.PROCESSANDO_COM_FALHA))
				.collect(Collectors.toList());

		pedidoDossieService.find(Boolean.TRUE, statusDossies, TipoDossieEnum.PREVIDENCIARIO).forEach(pedidoDossie -> {
			try {
				processDossierRequest(pedidoDossie);
			} catch (Exception e) {
				logger.error(e.getMessage(), e);
				pedidoDossieService.salvarErrorAoRealizarUmPedidoDossie(pedidoDossie, e);
				logger.info("Erro salvo com sucesso.");
			}
		});

	}
	
	// TODO manter
		@Transactional
		public void processDossierRequest(@NotNull PedidoDossie pedidoDossie)
				throws BusinessException, JsonMappingException, JsonProcessingException {

	 		try {
	 			
	 			if(isNumberOfAttemptsExceeded(pedidoDossie)) {
	 				
	 				pedidoDossie.getProtocoloDossieAtivo().setActive(false);
					pedidoDossieService.save(pedidoDossie, true);

					ProtocoloDossie protocoloDossie = createProtocol(pedidoDossie, StatusDossieEnum.FINALIZADO_POR_FALHA, TipoDossieEnum.PREVIDENCIARIO);
					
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
				
				if(e instanceof FeignException) {
					EnvelopeResponse<?> result = extrairMensagemFeignException((FeignException)e);
					if( result != null && result.getError() && result.getCode() == HttpStatus.NOT_FOUND.value()	) {
						pedidoDossie.getProtocoloDossieAtivo().setActive(false);
						pedidoDossieService.save(pedidoDossie, true);

						ProtocoloDossie protocoloDossie = createProtocol(pedidoDossie, StatusDossieEnum.FINALIZADO_CIDADAO_NAO_ENCONTRADO, TipoDossieEnum.PREVIDENCIARIO);
						
						pedidoDossie.addProtocoloDossie(protocoloDossie);
						
						pedidoDossieService.save(pedidoDossie, true);
						
						return;
					}
					//logger.error(e.getMessage(), e);				
				}
				logger.error(e.getMessage(), e);
			}
//			catch (HttpClientErrorException | HttpServerErrorException e) {
//				e.printStackTrace();
//				throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
//						e.getRawStatusCode());
//			}
		}

	
	private boolean isNumberOfAttemptsExceeded(PedidoDossie pedidoDossie) {
		
		return true;
	}
	
	public ProtocoloDossie createProtocol(PedidoDossie pedidoDossie, StatusDossieEnum status, TipoDossieEnum type) {
		ProtocoloDossie protocoloDossie = new ProtocoloDossie();
		protocoloDossie.setTipoParametro("CPF");
		protocoloDossie.setTipoDossie(type);
		// protocoloDossie.setProtocolo();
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
