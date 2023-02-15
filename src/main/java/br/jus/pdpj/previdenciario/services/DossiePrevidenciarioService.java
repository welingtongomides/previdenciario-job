package br.jus.pdpj.previdenciario.services;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.previdenciario.client.IDossiePrevidenciarioApi;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.InputDossiePrevidenciarioDataPrev;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RetornoDossiePrevidenciarioTO;
import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoRequisicaoEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.previdenciario.models.dtos.input.dossieprevidenciario.InputDossiePrevidenciario;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import br.jus.pdpj.previdenciario.models.entities.ProtocoloDossie;
import br.jus.pdpj.previdenciario.models.mappers.DossiePrevidenciarioMapper;
import br.jus.pdpj.previdenciario.models.mappers.ProtocoloInssMapper;
import br.jus.pdpj.starter.base.MapperFactory;
import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException;
import feign.FeignException.FeignServerException;

/**
 *
 *
 *
 * @author Murillo Pontes
 *
 */
@Service
public class DossiePrevidenciarioService extends PrevidenciarioBaseService {

	private DossiePrevidenciarioMapper dossiePrevidenciarioMapper = MapperFactory
			.build(DossiePrevidenciarioMapper.class);

	private static final Logger logger = LoggerFactory.getLogger(DossiePrevidenciarioService.class); 

	private ProtocoloInssMapper protocoloInssMapper = MapperFactory.build(ProtocoloInssMapper.class);
	
	@Value("${dataprev-config.dossieprevidenciario.producao}")
	private boolean ambienteProducao;

	@Autowired
	private PedidoDossieService pedidoDossieService;

	@Autowired
	private IDossiePrevidenciarioApi api;

//	//@Transactional
//	@SuppressWarnings("unchecked")
//	public EnvelopeResponse<List<ProtocoloTO>> solicitarDossie(List<InputDossiePrevidenciario> listInput)
//			throws BusinessException, JsonMappingException, JsonProcessingException {
//
//		List<ProtocoloTO> listRetorno = new ArrayList<ProtocoloTO>();
//
//		listInput.forEach(input -> {
//
//			ProtocoloDossie protocoloDossie = null;
//
//			/*
//			 * Verifica na base de dados se o CPF informado está com status
//			 * AGUARDANDO_PROCESSAMENTO ou PROCESSANDO
//			 */
//			PedidoDossie pedidoDossie = pedidoDossieService.pesquisarPedidosDossiesAtivosPor(input.getCpf().toString(),
//					TipoDossieEnum.PREVIDENCIARIO, getCpfUsuarioOperador(), StatusDossieEnum.AGUARDANDO_PROCESSAMENTO);
//
//			if (pedidoDossie != null) {
//
//				/* Verifica junto ao DATAPREV o STATUS do dossie e atualiza em Base de Dados PDPJ.* */
//
//				try {
//
//					obterStatusSolicitacao(pedidoDossie.getProtocoloDossieAtivo().getProtocolo());
//
//				} catch (JsonProcessingException | BusinessException e) {
//					e.printStackTrace();
//
//					ProtocoloTO output = new ProtocoloTO();
//					output.setDataSolicitacao(pedidoDossie.getDataCriacao());
//					output.setTipoParametro("CPF");
//					output.setProtocolo(pedidoDossie.getProtocoloDossieAtivo().getProtocolo());
//					output.setStatusDossie(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name());
//					output.setTipoDossie(pedidoDossie.getTipo().name());
//					output.setParametro(pedidoDossie.getCpf());
//					listRetorno.add(output);
//					return;
//				}
//
//				/* Retorna o novo STATUS do Dossie na Base de Dados PDPJ. */
//				protocoloDossie = pedidoDossieService.pesquisarPedidosDossiePorProtocolo(true,
//						pedidoDossie.getProtocoloDossieAtivo().getProtocolo(), TipoDossieEnum.PREVIDENCIARIO)
//						.getProtocoloDossieAtivo();
//
//			}
//
//			if (protocoloDossie != null
//					&& (StatusDossieEnum.isDossieProcessando(protocoloDossie.getStatusDossie().name()))) {
//
//				ProtocoloTO output = new ProtocoloTO();
//				output.setDataSolicitacao(protocoloDossie.getCreation());
//				output.setTipoParametro("CPF");
//				output.setProtocolo(protocoloDossie.getProtocolo());
//				output.setStatusDossie(protocoloDossie.getStatusDossie().name());
//				output.setTipoDossie(pedidoDossie.getTipo().name());
//				output.setParametro(pedidoDossie.getCpf());
//				listRetorno.add(output);
//				// return;
//
//			} else {
//
//				ignoreCertificates();
//
//				PedidoDossie novoPedidoDossie = this.criarPedidoDossie(input, getCpfUsuarioOperador());
//
//				try {
//
//					InputDossiePrevidenciarioDataPrev inputDataPrev = new InputDossiePrevidenciarioDataPrev();
//					inputDataPrev.setCpf(input.getCpf().toString());
//					inputDataPrev.setNomeCliente(input.getNomeCliente());
//
//					ResponseEntity<ProtocoloTO> responseEntity = api
//							.solicitarDossiePrevidenciarioPorCpf(this.getBearerAccessToken(ambienteProducao), inputDataPrev);
//
//					if (isRespostaSucesso(responseEntity)) {
//						ProtocoloTO output = responseEntity.getBody();
//						protocoloDossie = new ProtocoloDossie(output);
//						protocoloDossie.setActive(true);
//						protocoloDossie.setCreation(new Date());
//						protocoloDossie.setxPdpjCpfUsuarioOperado(getCpfUsuarioOperador());
//						protocoloDossie.setxPdpjCpfUsuarioAutenticado(getCpfUsuarioAutenticado());
//						novoPedidoDossie.addProtocoloDossie(protocoloDossie);
//						pedidoDossieService.salvar(novoPedidoDossie, true);
//						listRetorno.add(output);
//					}
//
//				} catch (HttpClientErrorException | HttpServerErrorException e) {
//					logger.error(e.getMessage(), e);
//					pedidoDossieService.salvarErrorAoRealizarUmPedidoDossie(novoPedidoDossie, e);
//					// adicionarErrorListaRetornoSolicitacao(listRetorno, input);
//				}
//
//			}
//
//		});
//
//		return new EnvelopeResponse<List<ProtocoloTO>>(listRetorno, HttpStatus.OK.value());
//
//	}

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


			//			if (StringUtils.isNotBlank(pedidoDossie.getJsonResponse())) {	
			//
			//				ProtocoloTO to = protocoloInssMapper.toEntity(pedidoDossie.getProtocoloDossieAtivo());
			//				to.setDataSolicitacao(pedidoDossie.getProtocoloDossieAtivo().getCreation());
			//				return new EnvelopeResponse<ProtocoloTO>(to, HttpStatus.OK.value());
			//			}

			if (StatusDossieEnum.isNotDossieProcessando(pedidoDossie
					.getProtocoloDossieAtivo().getStatusDossie().name())) {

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

			ResponseEntity<ProtocoloTO> responseEntity = api.obterStatusPorProtocolo(this.getBearerAccessToken(ambienteProducao),
					protocolo);

			if (isRespostaSucesso(responseEntity)) {

				if (!responseEntity.getBody()
						.getStatusDossie().equals(pedidoDossie.getProtocoloDossieAtivo()
								.getStatusDossie().name()) &&
						!StatusDossieEnum.isDossieFinalizado(pedidoDossie
								.getProtocoloDossieAtivo().getStatusDossie().name())												
						) { 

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

			String json = createJsonMessage(responseEntity.getStatusCodeValue(), responseEntity.getStatusCode().getReasonPhrase());				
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

//	@SuppressWarnings("unchecked")
//	public EnvelopeResponse<ProtocoloTO> cancelarSolicitacaoDossie(String protocolo)
//			throws BusinessException, JsonMappingException, JsonProcessingException {
//
//		try {
//
//			PedidoDossie pedidoDossie = pedidoDossieService.pesquisarPedidosDossiePorProtocolo(true, protocolo,
//					TipoDossieEnum.PREVIDENCIARIO);
//
//			if (pedidoDossie == null) {
//				String json = createJsonMessage(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase());
//				return new EnvelopeResponse<>(HttpStatus.NOT_FOUND.value(), json);
//
//			} else if (StatusDossieEnum
//					.isNotDossieProcessando(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name())) {
//				throw new BusinessException(
//						"Não é possível cancelar dossiê com status: "
//								+ pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name(),
//								HttpStatus.BAD_REQUEST.value());
//			}
//
//			ignoreCertificates();
//
//			ResponseEntity<ProtocoloTO> responseEntity = api.cancelarDossiePorProtocolo(this.getBearerAccessToken(ambienteProducao),
//					protocolo);
//
//			if (isRespostaSucesso(responseEntity)) {
//
//				pedidoDossie.getProtocolos().stream().filter(pd -> pd.getActive() == true).forEach(protocoloDossie -> {
//					protocoloDossie.setActive(false);
//				});
//
//				ProtocoloTO output = responseEntity.getBody();
//				ProtocoloDossie protocoloDossie = new ProtocoloDossie(output);
//				protocoloDossie.setActive(true);
//				protocoloDossie.setCreation(new Date());
//				protocoloDossie.setxPdpjCpfUsuarioOperado(getCpfUsuarioOperador());
//				protocoloDossie.setxPdpjCpfUsuarioAutenticado(getCpfUsuarioAutenticado());
//				protocoloDossie.setStatusDossie(StatusDossieEnum.valueOf(responseEntity.getBody().getStatusDossie()));
//				pedidoDossie.addProtocoloDossie(protocoloDossie);
//				pedidoDossie.setAtivo(true);
//				pedidoDossieService.salvar(pedidoDossie, false);
//
//				EnvelopeResponse<ProtocoloTO> response = new EnvelopeResponse<ProtocoloTO>(responseEntity.getBody(),
//						responseEntity.getStatusCodeValue());
//
//				/*
//				 * Removido - Não há necessidade de Notificar quem cancela já que ele executa a
//				 * ação
//				 */
//				// pedidoDossieService.publicarMessagemRabbitMQAtualizaStatusPedido(pedidoDossie,
//				// response,
//				// "RealizouEntregaDossiePrevidenciario");
//
//				return response;
//			}
//
//			return new EnvelopeResponse<ProtocoloTO>(responseEntity.getStatusCodeValue(), responseEntity.toString());
//
//		} catch (FeignServerException e) {
//			logger.error(e.getMessage(), e);
//			return extrairMensagemFeignException(e);
//		} catch (HttpClientErrorException | HttpServerErrorException e) {
//			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
//					e.getRawStatusCode());
//		}
//	}

	@SuppressWarnings("unchecked")
	public EnvelopeResponse<RetornoDossiePrevidenciarioTO> obterDossiePrevidenciario(@NotNull String protocolo)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			/*
			 * Realiza busca do dossie no banco de dados pelo protocolo ativo
			 */
			PedidoDossie pedidoDossie = pedidoDossieService.pesquisarPedidosDossiePorProtocolo(true, protocolo, TipoDossieEnum.PREVIDENCIARIO);

			if (pedidoDossie == null) {				
				String json = createJsonMessage(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase());				
				return new EnvelopeResponse<>(HttpStatus.NOT_FOUND.value(), json);
			}

			//Se dossie estiver com status de falha retorna.

			if (StatusDossieEnum.isDossieErroOrFalha(pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name())) {

				String json = createJsonMessage(HttpStatus.BAD_REQUEST.value(), "O Dossiê encontra-se com status: "
						+ pedidoDossie.getProtocoloDossieAtivo().getStatusDossie().name());				
				return new EnvelopeResponse<>(HttpStatus.BAD_REQUEST.value(), json);			
			}

			//Se na base existir o JSON envia os dados para o usuario.
			if (StringUtils.isNotBlank(pedidoDossie.getJsonResponse())) {

				ObjectMapper mapper = new ObjectMapper();
				RetornoDossiePrevidenciarioTO retornoDossiePrevidenciarioTO = mapper.readValue(pedidoDossie.getJsonResponse(),
						RetornoDossiePrevidenciarioTO.class);

				return new EnvelopeResponse<RetornoDossiePrevidenciarioTO>(retornoDossiePrevidenciarioTO,
						HttpStatus.OK.value());

			}

			ignoreCertificates();

			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity = api
					.obterConsultaDiferidaPorProtocolo(this.getBearerAccessToken(ambienteProducao), protocolo);

			if (isRespostaSucesso(responseEntity)) {

				if (!responseEntity.getBody().getCabecalho().getStatus()
						.equals(pedidoDossie.getProtocoloDossieAtivo()
								.getStatusDossie().name())
						) { 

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

					if (StatusDossieEnum.isDossieFinalizado(responseEntity
							.getBody().getCabecalho().getStatus())						
							) {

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

				if (StatusDossieEnum.isDossieFinalizado(responseEntity
						.getBody().getCabecalho().getStatus())) {

					ObjectMapper mapper = new ObjectMapper();
					try {

						String json = mapper.writeValueAsString(responseEntity.getBody());
						pedidoDossie.setJsonResponse(json);
						pedidoDossie.setDataEntregaResposta(new Date());

						pedidoDossieService.salvar(pedidoDossie, false);

					} catch (JsonProcessingException e) {
						e.printStackTrace();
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
			e.printStackTrace();
			return extrairMensagemFeignException(e);

		} catch (HttpClientErrorException | HttpServerErrorException e) {
			e.printStackTrace();
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

//	private String getJsonSHA1(PedidoDossie pedidoDossie) {
//
//		ObjectMapper mapper = new ObjectMapper();
//
//		try {
//
//			MessageDigest digest = MessageDigest.getInstance("SHA-1");
//
//			String jsonString = mapper.writeValueAsString(pedidoDossie);
//
//			byte[] bytes = digest.digest(
//					jsonString.getBytes(StandardCharsets.UTF_8));
//
//			String hash = bytesToHex(bytes);
//
//			System.out.println(hash);
//
//		} catch (JsonProcessingException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (NoSuchAlgorithmException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//		return null;		
//
//
//	}

//	private static String bytesToHex(byte[] hash) {
//		StringBuilder hexString = new StringBuilder(2 * hash.length);
//		for (int i = 0; i < hash.length; i++) {
//			String hex = Integer.toHexString(0xff & hash[i]);
//			if(hex.length() == 1) {
//				hexString.append('0');
//			}
//			hexString.append(hex);
//		}
//		return hexString.toString();
//	}

	// TODO manter
	public void taferasAgendadasPrevidenciario(@NotNull PedidoDossie pedidoDossie)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			ignoreCertificates();

			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity = api.obterConsultaDiferidaPorProtocolo(
					this.getBearerAccessToken(ambienteProducao), pedidoDossie.getProtocoloDossieAtivo().getProtocolo());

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

		} catch (FeignServerException e) {
			e.printStackTrace();

		} catch (HttpClientErrorException | HttpServerErrorException e) {
			e.printStackTrace();
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

//	@Transactional
//	private PedidoDossie criarPedidoDossie(@NotNull InputDossiePrevidenciario input,
//			@NotNull String xPdpjUsuarioOperador) {
//
//		PedidoDossie pedidoDossie = this.dossiePrevidenciarioMapper.toEntity(input);
//
//		pedidoDossie.setxPdpjCpfUsuarioOperado(xPdpjUsuarioOperador);
//		pedidoDossie.setxPdpjCpfUsuarioAutenticado(getCpfUsuarioAutenticado());
//		pedidoDossie.setDataCriacao(new Date());
//		pedidoDossie.setAtivo(true);
//		pedidoDossie.setTipoRequisicao(TipoRequisicaoEnum.ASSINCRONO);
//		pedidoDossie.setTipo(TipoDossieEnum.PREVIDENCIARIO);
//		// pedidoDossie.setNumeroProcesso(input.getNumeroProcesso());
//
//		pedidoDossieService.salvar(pedidoDossie, true);
//
//		return pedidoDossie;
//	}

//	private void adicionarErrorListaRetornoSolicitacao(List<ProtocoloTO> listRetorno, InputDossiePrevidenciario input) {
//		ProtocoloTO outputError = new ProtocoloTO();
//		outputError.setParametro(input.getCpf().toString());
//		outputError.setStatusDossie(StatusDossieEnum.ERROR.getDesricao());
//		listRetorno.add(outputError);
//	}

//	private void adicionarNovoProtocoloAoDossie(PedidoDossie pedidoDossie,
//			ResponseEntity<RetornoDossiePrevidenciarioTO> responseEntity) {
//
//		pedidoDossie.getProtocoloDossieAtivo().setActive(false);
//		pedidoDossieService.salvar(pedidoDossie, true);
//
//		ProtocoloDossie protocoloDossie = new ProtocoloDossie();
//		protocoloDossie.setTipoParametro(responseEntity.getBody().getCabecalho().getTipoParametro());
//		protocoloDossie.setTipoDossie(TipoDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getTipoDossie()));
//		protocoloDossie.setProtocolo(responseEntity.getBody().getCabecalho().getProtocolo());
//		protocoloDossie.setActive(true);
//		protocoloDossie.setParametro(pedidoDossie.getCpf());
//		protocoloDossie.setCreation(new Date());
//		protocoloDossie.setxPdpjCpfUsuarioOperado(getCpfUsuarioOperador());
//		protocoloDossie.setxPdpjCpfUsuarioAutenticado(getCpfUsuarioAutenticado());
//		protocoloDossie.setStatusDossie(StatusDossieEnum.valueOf(responseEntity.getBody().getCabecalho().getStatus()));
//		pedidoDossie.addProtocoloDossie(protocoloDossie);
//
//		pedidoDossieService.salvar(pedidoDossie, true);
//
//	}

	// TODO manter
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
