package br.jus.pdpj.previdenciario.services;

import java.util.Date;

import javax.transaction.Transactional;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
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
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.previdenciario.client.IDossiePrevidenciarioApi;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RetornoDossiePrevidenciarioTO;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException;
import feign.FeignException.FeignServerException;

/**
 *
 * @author Murillo Pontes
 *
 */
@Service
public class DossiePrevidenciarioService extends PrevidenciarioBaseService {

	private static final Logger logger = LoggerFactory.getLogger(DossiePrevidenciarioService.class);

	@Autowired
	private PedidoDossieService pedidoDossieService;

	@Autowired
	private IDossiePrevidenciarioApi api;

	/**
	 * @deprecated
	 * @param protocolo
	 * @return
	 * @throws BusinessException
	 * @throws JsonMappingException
	 * @throws JsonProcessingException
	 */
	@SuppressWarnings("unchecked")
	public EnvelopeResponse<ProtocoloTO> obterStatusSolicitacao(String protocolo)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			/*
			 * Realiza busca do dossie no banco de dados pelo protocolo ativo
			 */
			PedidoDossie pedidoDossie = pedidoDossieService.pesquisarPedidosDossiePorProtocolo(true, protocolo,
					TipoDossieEnum.PREVIDENCIARIO);

			if (pedidoDossie == null) {
				String json = createJsonMessage(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase());
				return new EnvelopeResponse<>(HttpStatus.NOT_FOUND.value(), json);
			}

			// if (StringUtils.isNotBlank(pedidoDossie.getJsonResponse())) {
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

			ignoreCertificates();

			ResponseEntity<ProtocoloTO> responseEntity = api
					.obterStatusPorProtocolo(this.getBearerAccessToken(), protocolo);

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
			// } catch (FeignServerException e) {
			logger.error(e.getMessage(), e);
			return extrairMensagemFeignException(e);
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			logger.error(e.getMessage(), e);
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

 
	/**
	 * @deprecated
	 * @param protocolo
	 * @return
	 * @throws BusinessException
	 * @throws JsonMappingException
	 * @throws JsonProcessingException
	 */
	@SuppressWarnings("unchecked")
	public EnvelopeResponse<RetornoDossiePrevidenciarioTO> obterDossiePrevidenciario(@NotNull String protocolo)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			/*
			 * Realiza busca do dossie no banco de dados pelo protocolo ativo
			 */
			PedidoDossie pedidoDossie = pedidoDossieService.pesquisarPedidosDossiePorProtocolo(true, protocolo,
					TipoDossieEnum.PREVIDENCIARIO);

			if (pedidoDossie == null) {
				String json = createJsonMessage(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase());
				return new EnvelopeResponse<>(HttpStatus.NOT_FOUND.value(), json);
			}

			// Se dossie estiver com status de falha retorna.

			if (StatusDossieEnum.isDossieErroOrFalha(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name())) {

				String json = createJsonMessage(HttpStatus.BAD_REQUEST.value(), "O Dossiê encontra-se com status: "
						+ pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name());
				return new EnvelopeResponse<>(HttpStatus.BAD_REQUEST.value(), json);
			}

			// Se na base existir o JSON envia os dados para o usuario.
			if (StringUtils.isNotBlank(pedidoDossie.getJsonResponse())) {

				ObjectMapper mapper = new ObjectMapper();
				RetornoDossiePrevidenciarioTO retornoDossiePrevidenciarioTO = mapper
						.readValue(pedidoDossie.getJsonResponse(), RetornoDossiePrevidenciarioTO.class);

				return new EnvelopeResponse<RetornoDossiePrevidenciarioTO>(retornoDossiePrevidenciarioTO,
						HttpStatus.OK.value());

			}

			ignoreCertificates();

			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity = api
					.obterConsultaDiferidaPorProtocolo(this.getBearerAccessToken(), protocolo);

			if (isRespostaSucesso(responseEntity)) {

				if (!responseEntity.getBody().getCabecalho().getStatus()
						.equals(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name())) {

					pedidoDossie.getProtocolos().stream().filter(pd -> pd.getActive() == true)
							.forEach(protocoloDossie -> {
								protocoloDossie.setActive(false);
							});

					ProtocoloDossie protocoloDossie = new ProtocoloDossie();
					protocoloDossie.setProtocolo(protocolo);
					protocoloDossie.setParametro(pedidoDossie.getCpf());
					protocoloDossie.setTipoDossie(TipoDossieEnum.PREVIDENCIARIO);
					protocoloDossie.setTipoParametro("CPF");
					protocoloDossie.setActive(true);
					protocoloDossie.setCreation(new Date());
					protocoloDossie.setxPdpjCpfUsuarioOperado(getCpfUsuarioOperador());
					protocoloDossie.setxPdpjCpfUsuarioAutenticado(getCpfUsuarioAutenticado());
					protocoloDossie.setStatusDossie(
							StatusDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getStatus()));

					pedidoDossie.addProtocoloDossie(protocoloDossie);
					pedidoDossie.setAtivo(true);

					if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

						pedidoDossie.setDataEntregaResposta(new Date());

						ObjectMapper mapper = new ObjectMapper();
						try {
							String json = mapper.writeValueAsString(responseEntity.getBody());
							pedidoDossie.setJsonResponse(json);
						} catch (JsonProcessingException e) {
							e.printStackTrace();
						}
					}
					pedidoDossieService.salvar(pedidoDossie, false);
				}

				if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

					ObjectMapper mapper = new ObjectMapper();
					try {

						String json = mapper.writeValueAsString(responseEntity.getBody());
						pedidoDossie.setJsonResponse(json);
						pedidoDossie.setDataEntregaResposta(new Date());

						pedidoDossieService.salvar(pedidoDossie, false);

					} catch (JsonProcessingException e) {
						logger.error(e.getMessage(), e);
					}

					EnvelopeResponse<RetornoDossiePrevidenciarioTO> response = new EnvelopeResponse<RetornoDossiePrevidenciarioTO>(
							responseEntity.getBody(), responseEntity.getStatusCodeValue());

					return response;
				}
			}

			String json = createJsonMessage(HttpStatus.BAD_REQUEST.value(), "O Dossiê encontra-se com status: "
					+ pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name());

			return new EnvelopeResponse<>(HttpStatus.BAD_REQUEST.value(), json);

		} catch (FeignServerException e) {
			logger.error(e.getMessage(), e);
			return extrairMensagemFeignException(e);

		} catch (HttpClientErrorException | HttpServerErrorException e) {
			logger.error(e.getMessage(), e);
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

 	// TODO manter
	@Transactional
	public void taferasAgendadasPrevidenciario(@NotNull PedidoDossie pedidoDossie)
			throws BusinessException, JsonMappingException, JsonProcessingException {

 		try {

			ignoreCertificates();

			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity = api.obterConsultaDiferidaPorProtocolo(
					this.getBearerAccessToken(), pedidoDossie.getProtocoloDossieAtivo().getProtocolo());

			if (isRespostaSucesso(responseEntity)) {

				// realiza a publicação da msg
				if (StatusDossieEnum.isDossieFinalizado(responseEntity.getBody().getCabecalho().getStatus())) {

					adicionarNovoProtocoloAoDossieTarefas(pedidoDossie, responseEntity);

					EnvelopeResponse<RetornoDossiePrevidenciarioTO> response = new EnvelopeResponse<RetornoDossiePrevidenciarioTO>(
							responseEntity.getBody(), responseEntity.getStatusCodeValue());

					pedidoDossieService.publicarMessagemRabbitMQAtualizaStatusPedido(pedidoDossie, response,
							"RealizouEntregaDossiePrevidenciario");

				} else if (StatusDossieEnum.isDossieErroOrFalha(responseEntity.getBody().getCabecalho().getStatus())) {
					adicionarNovoProtocoloAoDossieTarefas(pedidoDossie, responseEntity);
				}
			}

		} catch (Exception e) {
			
			if(e instanceof FeignException) {
				EnvelopeResponse<?> result = extrairMensagemFeignException((FeignException)e);
				if( result != null && result.getError() && result.getCode() == HttpStatus.NOT_FOUND.value()	) {
					pedidoDossie.getProtocoloDossieAtivo().setActive(false);
					pedidoDossieService.salvar(pedidoDossie, true);

					ProtocoloDossie protocoloDossie = new ProtocoloDossie();
					protocoloDossie.setTipoParametro("CPF");
					protocoloDossie.setTipoDossie(TipoDossieEnum.PREVIDENCIARIO);
					// protocoloDossie.setProtocolo();
					protocoloDossie.setActive(true);
					protocoloDossie.setParametro(pedidoDossie.getCpf());
					protocoloDossie.setCreation(new Date());
					protocoloDossie.setxPdpjCpfUsuarioOperado(pedidoDossie.getxPdpjCpfUsuarioOperado());
					protocoloDossie.setxPdpjCpfUsuarioAutenticado(pedidoDossie.getxPdpjCpfUsuarioAutenticado());
					protocoloDossie.setStatusDossie(StatusDossieEnum.FINALIZADO_CIDADAO_NAO_ENCONTRADO);
					pedidoDossie.addProtocoloDossie(protocoloDossie);
					pedidoDossieService.salvar(pedidoDossie, true);
					return;
				}
				//logger.error(e.getMessage(), e);				
			}
			logger.error(e.getMessage(), e);
		}
//		catch (HttpClientErrorException | HttpServerErrorException e) {
//			e.printStackTrace();
//			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
//					e.getRawStatusCode());
//		}
	}

	// TODO manter
	@Transactional
	private void adicionarNovoProtocoloAoDossieTarefas(PedidoDossie pedidoDossie,
			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity) {

		pedidoDossie.getProtocoloDossieAtivo().setActive(false);
		pedidoDossieService.salvar(pedidoDossie, true);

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

		pedidoDossieService.salvar(pedidoDossie, true);

	}

}
