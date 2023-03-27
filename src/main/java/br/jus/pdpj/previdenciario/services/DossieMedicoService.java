package br.jus.pdpj.previdenciario.services;

import java.util.Date;

import javax.validation.constraints.NotNull;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import br.jus.pdpj.previdenciario.client.IDossieMedicoApi;
import br.jus.pdpj.previdenciario.client.input.dossiemedico.RetornoDossieMedicoTO;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException;

/**
 * 
 * @author Murillo Pontes
 *
 */
@Service
public class DossieMedicoService extends PrevidenciarioBaseService {

	private static final Logger logger = LoggerFactory.getLogger(DossieMedicoService.class);

	@Autowired
	private PedidoDossieService pedidoDossieService;

	@Autowired
	private IDossieMedicoApi api;

	/**
	 * @deprecated
	 * @param protocolo
	 * @return
	 * @throws BusinessException
	 * @throws JsonMappingException
	 * @throws JsonProcessingException
	 */
	@SuppressWarnings("unchecked")
	public EnvelopeResponse<ProtocoloTO> obterStatusPorProtocolo(String protocolo)
			throws BusinessException, JsonMappingException, JsonProcessingException {
		try {
			/*
			 * Realiza busca do dossie no banco de dados pelo protocolo ativo
			 */
			PedidoDossie pedidoDossie = pedidoDossieService.pesquisarPedidosDossiePorProtocolo(true, protocolo,
					TipoDossieEnum.MEDICO);

			if (pedidoDossie == null) {
				String json = createJsonMessage(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase());
				return new EnvelopeResponse<>(HttpStatus.NOT_FOUND.value(), json);
			}

			// if (StringUtils.isNotBlank(pedidoDossie.getJsonResponse())
			// && hasContent(pedidoDossie.getProtocoloDossieAtivo())) {
			//
			// ProtocoloTO to =
			// protocoloInssMapper.toEntity(pedidoDossie.getProtocoloDossieAtivo());
			// to.setDataSolicitacao(pedidoDossie.getProtocoloDossieAtivo().getCreation());
			// return new EnvelopeResponse<ProtocoloTO>(to, HttpStatus.OK.value());
			// }

			if (StatusDossieEnum
					.isNotDossieProcessando(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name())) {

				ProtocoloTO output = new ProtocoloTO();
				output.setDataSolicitacao(pedidoDossie.getDataCriacao());
				output.setParametro(pedidoDossie.getCpf());
				output.setProtocolo(pedidoDossie.getProtocoloDossieAtivo().getProtocolo());
				output.setStatusDossie(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name());
				output.setTipoDossie(pedidoDossie.getTipo().name());
				output.setTipoParametro("CPF");

				return new EnvelopeResponse<ProtocoloTO>(output, HttpStatus.BAD_REQUEST.value());

			}

			// RETIRANDO ABORTAGEM ATUAL
			/*
			 * Existe na base o protocolo solicitado finalizado com algum tipo de falha,
			 * sendo assim não há necessidade de solicitar o status do mesmo no DATAPREV
			 */
			// if
			// (StatusDossieEnum.isDossieErroOrFalha(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name()))
			// {
			//
			// ProtocoloTO to =
			// protocoloInssMapper.toEntity(pedidoDossie.getProtocoloDossieAtivo());
			// to.setDataSolicitacao(pedidoDossie.getProtocoloDossieAtivo().getCreation());
			// return new EnvelopeResponse<ProtocoloTO>(to, HttpStatus.OK.value());
			//
			// }

			ignoreCertificates();

			/*
			 * Solicita o status do protocolo infomrado junto ao DATAPREV.
			 */
			ResponseEntity<ProtocoloTO> responseEntity = api.obterStatusPorProtocolo(this.getBearerAccessToken(),
					protocolo);

			if (isRespostaSucesso(responseEntity)) {

				if (!responseEntity.getBody().getStatusDossie()
						.equals(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name())
						&& !StatusDossieEnum
								.isDossieFinalizado(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name())) {

					pedidoDossie.getProtocolos().stream().filter(pd -> pd.getActive() == true)
							.forEach(protocoloDossie -> {
								protocoloDossie.setActive(false);
							});

					ProtocoloTO output = responseEntity.getBody();
					ProtocoloDossie protocoloDossie = new ProtocoloDossie(output);
					protocoloDossie.setActive(true);
					protocoloDossie.setCreation(new Date());
					protocoloDossie.setxPdpjCpfUsuarioOperado(getCpfUsuarioOperador());
					protocoloDossie.setxPdpjCpfUsuarioAutenticado(getCpfUsuarioAutenticado());

					pedidoDossie.addProtocoloDossie(protocoloDossie);

					pedidoDossieService.salvar(pedidoDossie, true);

				}

				return new EnvelopeResponse<ProtocoloTO>(responseEntity.getBody(), responseEntity.getStatusCodeValue());
			}

			String json = createJsonMessage(responseEntity.getStatusCodeValue(),
					responseEntity.getStatusCode().getReasonPhrase());
			return new EnvelopeResponse<>(responseEntity.getStatusCodeValue(), json);

		} catch (FeignException e) {
			logger.error(e.getMessage(), e);
			return extrairMensagemFeignException(e);

		} catch (HttpClientErrorException | HttpServerErrorException e) {
			logger.error(e.getMessage(), e);
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

	// TODO manter
	public void taferasAgendadasMedico(@NotNull PedidoDossie pedidoDossie)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			ignoreCertificates();

			ResponseEntity<RetornoDossieMedicoTO> responseEntity = api.obterConsultaDiferidaPorProtocolo(
					this.getBearerAccessToken(), pedidoDossie.getProtocoloDossieAtivo().getProtocolo());

			if (isRespostaSucesso(responseEntity)) {

				if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

					adicionarNovoProtocoloAoDossie(pedidoDossie, responseEntity);

					EnvelopeResponse<RetornoDossieMedicoTO> response = new EnvelopeResponse<RetornoDossieMedicoTO>(
							responseEntity.getBody(), responseEntity.getStatusCodeValue());

					pedidoDossieService.publicarMessagemRabbitMQAtualizaStatusPedido(pedidoDossie, response,
							"RealizouEntregaDossieMedico");
					return;

				} else if (StatusDossieEnum.isDossieErroOrFalha(responseEntity.getBody().getCabecalho().getStatus())) {
					adicionarNovoProtocoloAoDossie(pedidoDossie, responseEntity);
				}
			}

		} catch (Exception e) {

			if (e instanceof FeignException) {
				EnvelopeResponse<?> result = extrairMensagemFeignException((FeignException) e);
				if (result != null && result.getError() && result.getCode() == HttpStatus.NOT_FOUND.value()) {
					pedidoDossie.getProtocoloDossieAtivo().setActive(false);
					pedidoDossieService.salvar(pedidoDossie, true);

					ProtocoloDossie protocoloDossie = new ProtocoloDossie();
					protocoloDossie.setTipoParametro("CPF");
					protocoloDossie.setTipoDossie(TipoDossieEnum.MEDICO);
					// protocoloDossie.setProtocolo();
					protocoloDossie.setActive(true);
					protocoloDossie.setParametro(pedidoDossie.getCpf());
					protocoloDossie.setCreation(new Date());
					protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
					protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());
					protocoloDossie.setStatusDossie(StatusDossieEnum.FINALIZADO_CIDADAO_NAO_ENCONTRADO);
					pedidoDossie.addProtocoloDossie(protocoloDossie);
					pedidoDossieService.salvar(pedidoDossie, true);
				}
				
			}
			logger.error(e.getMessage(), e);
		}
			
//		} catch (HttpClientErrorException | HttpServerErrorException e) {
//			logger.error(e.getMessage(), e);
//			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
//					e.getRawStatusCode());
//		}
	}

	// TODO manter
	private void adicionarNovoProtocoloAoDossie(PedidoDossie pedidoDossie,
			ResponseEntity<RetornoDossieMedicoTO> responseEntity) {

		pedidoDossie.getProtocoloDossieAtivo().setActive(false);
		pedidoDossieService.salvar(pedidoDossie, false);

		ProtocoloDossie protocoloDossie = new ProtocoloDossie();
		protocoloDossie.setTipoParametro(responseEntity.getBody().getCabecalho().getTipoParametro());
		protocoloDossie.setTipoDossie(TipoDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getTipoDossie()));
		protocoloDossie.setProtocolo(responseEntity.getBody().getCabecalho().getProtocolo());
		protocoloDossie.setActive(true);
		protocoloDossie.setParametro(pedidoDossie.getCpf());
		protocoloDossie.setCreation(new Date());
		protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
		protocoloDossie.setStatusDossie(StatusDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getStatus()));
		pedidoDossie.addProtocoloDossie(protocoloDossie);

		pedidoDossieService.salvar(pedidoDossie, false);

	}
}
