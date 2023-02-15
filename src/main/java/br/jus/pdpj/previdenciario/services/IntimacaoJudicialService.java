package br.jus.pdpj.previdenciario.services;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;
import javax.validation.Valid;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.sax.BodyContentHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.convert.QueryByExamplePredicateBuilder;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import br.jus.pdpj.commons.utils.NumeroProcessoUtil;
import br.jus.pdpj.previdenciario.client.IAccessTokenApi;
import br.jus.pdpj.previdenciario.client.ICabecalhoProcessualApi;
import br.jus.pdpj.previdenciario.client.ICadastroPessoasApi;
import br.jus.pdpj.previdenciario.client.IEnderecosApi;
import br.jus.pdpj.previdenciario.client.IIntegracaoDataPrevApi;
import br.jus.pdpj.previdenciario.client.IIntegracaoDataPrevApiHML;
import br.jus.pdpj.previdenciario.client.IIntimacaoJudicialApi;
import br.jus.pdpj.previdenciario.clients.inss.model.OutputDataPrevToken;
import br.jus.pdpj.previdenciario.enums.StatusProtocoloIntimacao;
import br.jus.pdpj.previdenciario.enums.TipoProtocoloIntimacaoEnum;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.IntimacaoFiltro;
import br.jus.pdpj.previdenciario.models.IntimacaoOutput;
import br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual.ParteDTO;
import br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual.ProcessoDTO;
import br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas.PessoaFisicaDTO;
import br.jus.pdpj.previdenciario.models.dtos.input.enderecos.EnderecoDTO;
import br.jus.pdpj.previdenciario.models.dtos.input.enderecos.MunicipioDTO;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.InformacoesIntimacao;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.InputCumprimentoIntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.InputIntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.InputIntimacaoJudicialDataPrev;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.MensagemTO;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.ProtocoloRecebimentoIntimacao;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.ProtocoloRecebimentoIntimacaoPDPJ;
import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Servico;
import br.jus.pdpj.previdenciario.models.dtos.output.DadosIntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.dtos.output.DownloadSentencaJudicial;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.AbrangenciaProcesso;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Beneficio;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.DadosIntimacao;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.IntimacaoJudicial;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ProcessoJudicial;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ProtocoloIntimacao;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.RepresentanteLegal;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ServicoDataPrev;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Tarefa;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.Titular;
import br.jus.pdpj.previdenciario.models.mappers.DadosIntimacaoMapper;
import br.jus.pdpj.previdenciario.repositories.IntimacaoJudicialRepository;
import br.jus.pdpj.previdenciario.repositories.ProtocoloIntimacaoRepository;
import br.jus.pdpj.previdenciario.repositories.ServicoDataprevRepository;
import br.jus.pdpj.previdenciario.utils.HashUtils;
import br.jus.pdpj.starter.base.MapperFactory;
import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException;
import feign.FeignException.FeignServerException;
import io.swagger.annotations.ApiParam;
import springfox.documentation.swagger2.mappers.ModelMapper;
import technology.tabula.ObjectExtractor;
import technology.tabula.RectangularTextContainer;
import technology.tabula.Table;
import technology.tabula.extractors.SpreadsheetExtractionAlgorithm;

@Service
public class IntimacaoJudicialService extends PrevidenciarioBaseService {

	private static final Logger logger = LoggerFactory.getLogger(IntimacaoJudicialService.class);

	private DadosIntimacaoMapper dadosIntimacaoMapper = MapperFactory.build(DadosIntimacaoMapper.class);

	@Value("${dataprev-config.intimacaojudicial.producao}")
	private boolean ambienteProducao;

	@Value("${keycloak.auth-server-url}")
	private String keycloakAuthServerUrl;

	@Value("${keycloak.resource}")
	private String keycloakResource;

	@Value("${keycloak.credentials.secret}")
	private String keycloakCredentialsSecret;

	@Value("${keycloak.realm}")
	private String keycloakRealm;

	@Autowired
	private IIntimacaoJudicialApi api;

	@Autowired
	private IntimacaoJudicialRepository repository;

	@Autowired
	private ProtocoloIntimacaoRepository repositoryProtocolo;

	@Autowired
	private IIntegracaoDataPrevApiHML iIntegracaoDataPrevApiHML;

	@Autowired
	private IIntegracaoDataPrevApi iIntegracaoDataPrevApi;

	@Autowired
	private ModelMapper modelMapper;

	/* Cabecalho Processual */
	@Autowired
	private IAccessTokenApi apiAccessToken;

	@Autowired
	private ICabecalhoProcessualApi apiCabecalhoProcessual;

	@Autowired
	private ICadastroPessoasApi apiCadastroPessoas;

	@Autowired
	private IEnderecosApi apiEnderecos;
	
	@Autowired
	private ServicoDataprevRepository servicoDataprevRepository;

//	@Transactional
//	public EnvelopeResponse<ProtocoloRecebimentoIntimacao> incluirIntimacao(
//			@ApiParam(value = "Dados para inclusão da intimação judicial", required = true) @Valid @RequestBody InputIntimacaoJudicial input)
//			throws BusinessException, JsonMappingException, JsonProcessingException, IllegalAccessException,
//			InvocationTargetException {
//
//		try {
//
////			if (StringUtils.isNotBlank(input.getSentencaBase64())
////					&& StringUtils.isNotBlank(input.getUrlDownloadSentenca())) {
////				HashMap<String, String> mensagem = new HashMap<String, String>();
////				mensagem.put("error", "A Sentença é obrigatória. informe a Sentença.");
////				MensagemTO message = new MensagemTO();
////				message.setHttpCode(HttpStatus.BAD_REQUEST.value());
////				message.setMensagens(mensagem);
////				return new EnvelopeResponse<>(HttpStatus.BAD_REQUEST.value(), message.toMessagem());
////
////			}
//
//			// if (StringUtils.isBlank(input.getSentencaBase64()) &&
//			// StringUtils.isBlank(input.getUrlDownloadSentenca())) {
//			if (StringUtils.isBlank(input.getSentencaBase64())) {
//
//				HashMap<String, String> mensagem = new HashMap<String, String>();
//				mensagem.put("error", "A Sentença é obrigatória. Informe a Sentença em base64.");
//				MensagemTO message = new MensagemTO();
//				message.setHttpCode(HttpStatus.BAD_REQUEST.value());
//				message.setMensagens(mensagem);
//				return new EnvelopeResponse<>(HttpStatus.BAD_REQUEST.value(), message.toMessagem());
//
//			}
//
//			/* Código para validar base64 */
//			// if (StringUtils.isNotBlank(input.getSentencaBase64())) {
//			//
//			// if (isNotBase64(input.getSentencaBase64())) {
//			//
//			// HashMap<String, String> mensagem = new HashMap<String, String>();
//			// mensagem.put("error", "O Base64 da Sentença não é válido.");
//			// MensagemTO message = new MensagemTO();
//			// message.setHttpCode(HttpStatus.BAD_REQUEST.value());
//			// message.setMensagens(mensagem);
//			// return new EnvelopeResponse<>(HttpStatus.BAD_REQUEST.value(),
//			// message.toMessagem());
//			//
//			// }
//			//
//			// return new EnvelopeResponse<>(HttpStatus.BAD_REQUEST.value(), "{ERRO}");
//			// }
//
//			IntimacaoJudicial intimacaoJudicial = this.criarIntimacaoJudicial(input);
//
//			ignoreCertificates();
//
//			InputIntimacaoJudicialDataPrev inputDataPrev = new InputIntimacaoJudicialDataPrev();
//			// FIXME TROCAR O COPYPROPERTIES PELO MAPPER
//			BeanUtils.copyProperties(inputDataPrev, input);
//
//			// super.getBearerAccessToken()
//			ResponseEntity<ProtocoloRecebimentoIntimacao> responseEntity = api
//					.incluirIntimacao(getBearerAccessToken(ambienteProducao), inputDataPrev);
//
//			if (isRespostaSucessoCreated(responseEntity)) {
//
//				ProtocoloIntimacao protocoloIntimacao = new ProtocoloIntimacao();
//				// FIXME TROCAR O COPYPROPERTIES PELO MAPPER
//				// ProtocoloIntimacao model = protocoloIntimacaoJudicialMapper
//				// .toEntity(responseEntity.getBody());
//				BeanUtils.copyProperties(protocoloIntimacao, responseEntity.getBody());
//				protocoloIntimacao.setNumeroProtocoloDataPrev(responseEntity.getBody().getNumeroProtocolo());
//				protocoloIntimacao.setCreation(new Date());
//				protocoloIntimacao.setActive(true);
//				protocoloIntimacao.setTipo(TipoProtocoloIntimacaoEnum.DATA_PREV);
//				protocoloIntimacao.setStatus(responseEntity.getBody().getStatus());
//				protocoloIntimacao.setIntimacaoJudicial(intimacaoJudicial);
//
//				intimacaoJudicial.addProtocoloIntimacao(protocoloIntimacao);
//
//				repository.save(intimacaoJudicial);
//
//				EnvelopeResponse<ProtocoloRecebimentoIntimacao> protocolo = new EnvelopeResponse<ProtocoloRecebimentoIntimacao>(
//						responseEntity.getBody(), responseEntity.getStatusCodeValue());
//				protocolo.getBody().setNumeroProtocolo(responseEntity.getBody().getNumeroProtocolo());
//				protocolo.getBody().setStatus(responseEntity.getBody().getStatus());
//				protocolo.getBody().setTarefa(responseEntity.getBody().getTarefa());
//				return protocolo;
//			}
//
//			return new EnvelopeResponse<ProtocoloRecebimentoIntimacao>(responseEntity.getStatusCodeValue(),
//					responseEntity.toString());
//
//		} catch (FeignException e) {
//			logger.error(e.getMessage(), e);
//			throw e;
//			// return extrairMensagemFeignException(e);
//
//		} catch (HttpClientErrorException | HttpServerErrorException e) {
//			logger.error(e.getMessage(), e);
//			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
//					e.getRawStatusCode());
//		} catch (IllegalAccessException | InvocationTargetException e) {
//			e.printStackTrace();
//			throw new BusinessException(" Detail MSG [ " + e.getMessage() + " ]", HttpStatus.BAD_REQUEST.value());
//		}
//
//	}

	// TODO manter
	public void atulizaServicosAtivos() throws JsonMappingException, JsonProcessingException, BusinessException {
		
		List<Servico> listService = this.getServicosAtivos(null, null).getBody();

		if(!listService.isEmpty()) {
			servicoDataprevRepository.deleteAll();
			listService.forEach(servico -> {
				ServicoDataPrev obj = new ServicoDataPrev(servico);
				servicoDataprevRepository.save(obj);	
			});
		}
		
	}
	
	private EnvelopeResponse<List<Servico>> getServicosAtivos(Integer limit, Integer offset)
			throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			ignoreCertificates();

			ResponseEntity<List<Servico>> responseEntity = api.getServicosAtivos(getBearerAccessToken(ambienteProducao),
					limit, offset);

			if (isRespostaSucesso(responseEntity)) {

				// FIXME solução deverá ser removida apos ->
				// https://www.cnj.jus.br/jira/browse/J4PREV-502
				responseEntity.getBody().forEach(service -> {

					if (service.getSigla().equals("JUDAPINV"))
						service.setEspecie(32);

					if (service.getSigla().equals("JUDAPINVAC"))
						service.setEspecie(92);

					if (service.getSigla().equals("JUDAD"))
						service.setEspecie(31);

					if (service.getSigla().equals("JUDADAC"))
						service.setEspecie(36);

					if (service.getSigla().equals("JUDBAI"))
						service.setEspecie(88);

					if (service.getSigla().equals("JUDBAPD"))
						service.setEspecie(87);

				});

				List<Servico> sortedList = responseEntity.getBody().stream()
						.sorted(Comparator.comparing(Servico::getNome)).collect(Collectors.toList());

				return new EnvelopeResponse<List<Servico>>(sortedList, responseEntity.getStatusCodeValue());

			}

			return new EnvelopeResponse<List<Servico>>(responseEntity.getStatusCodeValue(), responseEntity.toString());

		} catch (FeignException e) {
			logger.error(e.getMessage(), e);
			return extrairMensagemFeignException(e);

		} catch (HttpClientErrorException | HttpServerErrorException e) {
			logger.error(e.getMessage(), e);
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

	public EnvelopeResponse<ProtocoloRecebimentoIntimacaoPDPJ> realizaNotificacaoCumprimentoIntimacao(
			InputCumprimentoIntimacaoJudicial protocoloRecebimentoIntimacao) throws BusinessException {

		IntimacaoJudicial intimacaoJudicial = this.buscarPor(protocoloRecebimentoIntimacao);

		if (intimacaoJudicial == null) {

			HashMap<String, String> mensagem = new HashMap<String, String>();
			mensagem.put("Intimação", HttpStatus.NOT_FOUND.getReasonPhrase());

			MensagemTO message = new MensagemTO(HttpStatus.NOT_FOUND.value(), mensagem);

			return new EnvelopeResponse<>(HttpStatus.NOT_FOUND.value(), message.toMessagem());
		}

		try {

			ProtocoloIntimacao protocoloIntimacao = new ProtocoloIntimacao();

			// IMPLEMENTAR UM MAPPER O QNT ANTES
			// BeanUtils.copyProperties(protocoloIntimacao, protocoloRecebimentoIntimacao);
			// protocoloIntimacao.setErro(protocoloRecebimentoIntimacao.getErro());
			protocoloIntimacao.setNumeroProtocoloDataPrev(protocoloRecebimentoIntimacao.getNumero());
			protocoloIntimacao.setNumeroProcesso(protocoloRecebimentoIntimacao.getNumeroProcesso());
			protocoloIntimacao.setOrdem(protocoloRecebimentoIntimacao.getOrdem());
			protocoloIntimacao.setStatus(
					StatusProtocoloIntimacao.fromValue(protocoloRecebimentoIntimacao.getStatus().toString()));

			protocoloIntimacao.setCreation(new Date());
			protocoloIntimacao.setActive(true);
			protocoloIntimacao.setTipo(TipoProtocoloIntimacaoEnum.PDPJ);
			// FIXME murillo.marinho
			// protocoloIntimacao.setIntimacaoJudicial(intimacaoJudicial);
			protocoloIntimacao.setNumeroProtocoloPdpj(HashUtils.gerarProtocoloPDPJ());
			protocoloIntimacao.setXpdpjcpfusuariooperador(getCpfUsuarioOperador());
			protocoloIntimacao.setxPdpjCpfUsuarioAutenticado(getCpfUsuarioAutenticado());

			intimacaoJudicial.addProtocoloIntimacao(protocoloIntimacao);

			Tarefa tarefa = new Tarefa();

			tarefa.setDataCessacao(protocoloRecebimentoIntimacao.getTarefa().getDataCessacao());
			tarefa.setDataConclusao(protocoloRecebimentoIntimacao.getTarefa().getDataConclusao());
			tarefa.setDataInicio(protocoloRecebimentoIntimacao.getTarefa().getDataInicio());
			tarefa.setDataInicioPagamento(protocoloRecebimentoIntimacao.getTarefa().getDataInicioPagamento());
			tarefa.setDataInicioPagamentoReativacao(
					protocoloRecebimentoIntimacao.getTarefa().getDataInicioPagamentoReativacao());
			tarefa.setDataInicioPagamentoRevisao(
					protocoloRecebimentoIntimacao.getTarefa().getDataInicioPagamentoRevisao());
			tarefa.setEspecie(protocoloRecebimentoIntimacao.getTarefa().getEspecie());
			tarefa.setNb(protocoloRecebimentoIntimacao.getTarefa().getNb());
			tarefa.setObservacao(protocoloRecebimentoIntimacao.getTarefa().getObservacao());
			tarefa.setProtocolo(protocoloRecebimentoIntimacao.getTarefa().getProtocolo());
			tarefa.setProtocoloAtc(protocoloRecebimentoIntimacao.getTarefa().getProtocoloAtc());
			tarefa.setProtocoloCtc(protocoloRecebimentoIntimacao.getTarefa().getProtocoloCtc());
			tarefa.setRendaMensalInicial(protocoloRecebimentoIntimacao.getTarefa().getRendaMensalInicial());
			tarefa.setValorAtualBeneficio(protocoloRecebimentoIntimacao.getTarefa().getValorAtualBeneficio());
			tarefa.setProtocoloIntimacao(protocoloIntimacao);

			protocoloIntimacao.setTarefa(tarefa);

			repository.save(intimacaoJudicial);

			ProtocoloRecebimentoIntimacaoPDPJ protocoloRecebimentoIntimacaoPDPJ = new ProtocoloRecebimentoIntimacaoPDPJ();

			protocoloRecebimentoIntimacaoPDPJ.setDataRecebimento(protocoloIntimacao.getCreation());
			protocoloRecebimentoIntimacaoPDPJ
					.setNumeroProtocoloRecebimento(protocoloIntimacao.getNumeroProtocoloPdpj());
			protocoloRecebimentoIntimacaoPDPJ.setStatus(ProtocoloRecebimentoIntimacaoPDPJ.StatusEnum.RECEBIDA);

			return new EnvelopeResponse<ProtocoloRecebimentoIntimacaoPDPJ>(protocoloRecebimentoIntimacaoPDPJ,
					HttpStatus.CREATED.value());

		} catch (Exception e) {
			e.printStackTrace();
			throw new BusinessException(" Detail MSG [ " + e.getMessage() + " ]", HttpStatus.BAD_REQUEST.value());
		}

	}

	/**
	 * 
	 * @param input
	 * @param responseEntity
	 * @throws BusinessException
	 */
	@Transactional
	private IntimacaoJudicial criarIntimacaoJudicial(InputIntimacaoJudicial input) throws IllegalAccessException {

		IntimacaoJudicial intimacaoJudicial = new IntimacaoJudicial();
		DadosIntimacao dadosIntimacao = this.dadosIntimacaoMapper.toEntity(input);
		dadosIntimacao.setIntimacaoJudicial(intimacaoJudicial);
		intimacaoJudicial.setDadosIntimacao(dadosIntimacao);
		intimacaoJudicial.setOrigem(input.getOrigem());
		intimacaoJudicial.setServico(input.getServico());
		intimacaoJudicial.setxPdpjCpfUsuarioOperado(super.getCpfUsuarioOperador());
		intimacaoJudicial.setxPdpjCpfUsuarioAutenticado(super.getCpfUsuarioAutenticado());		
		intimacaoJudicial.setCreation(new Date());
		intimacaoJudicial.setActive(true);

		if (hasContent(input.getSentencaBase64())) {

			// realiza o acesso ao S3, recupera armazena e retorna o hash para downalod do
			// documento
			String urlDownload = armazenarDocumentoRepositorio(input.getSentencaBase64(), input.getMimetype());
			intimacaoJudicial.setUrlDownloadSentencaS3Aws(urlDownload);

		}

		intimacaoJudicial.setDataTransitadoJulgado(input.getDataTransitadoJulgado());

		intimacaoJudicial.setMd5(input.getMd5());
		intimacaoJudicial.setMimetype(input.getMimetype());
		intimacaoJudicial.setAssinatura(input.getAssinatura());
		intimacaoJudicial.setNomeAssinatura(input.getNomeAssinatura());
		intimacaoJudicial.setCertChain(input.getCertChain());
		intimacaoJudicial.setDataAssinatura(input.getDataAssinatura());

		// PALEATIVO
		if (dadosIntimacao.getBeneficio() == null) {
			dadosIntimacao.setBeneficio(new Beneficio());
		}

		if (dadosIntimacao.getProcesso() == null) {
			dadosIntimacao.setProcesso(new ProcessoJudicial());
		}
		dadosIntimacao.getBeneficio().setDadosIntimacao(dadosIntimacao);
		dadosIntimacao.getProcesso().setDadosIntimacao(dadosIntimacao);

		if (dadosIntimacao.getProcesso().getAbrangencia() == null) {
			dadosIntimacao.getProcesso().setAbrangencia(new AbrangenciaProcesso());
		}

		dadosIntimacao.getProcesso().getAbrangencia().setProcessoJudicial(dadosIntimacao.getProcesso());

		if (dadosIntimacao.getProcesso().getRepresentanteLegal() == null) {
			dadosIntimacao.getProcesso().setRepresentanteLegal(new RepresentanteLegal());
		}

		dadosIntimacao.getProcesso().getRepresentanteLegal().setProcessoJudicial(dadosIntimacao.getProcesso());

		dadosIntimacao.getProcesso().getSentenca().setProcessoJudicial(dadosIntimacao.getProcesso());
		dadosIntimacao.getProcesso().getTitular().setProcessoJudicial(dadosIntimacao.getProcesso());

		return repository.saveAndFlush(intimacaoJudicial);
	}

	@Transactional
	public void salvarErrorAoRealizarInclusaoIntimacao(InputIntimacaoJudicial intimacaoInclusao, Exception e) {
		// intimacaoInclusao.getProtocoloDossieAtivo().setStatusDossie(StatusDossieEnum.PROCESSADO_COM_ERROR);
		// intimacaoInclusao.setJsonResponse(e.getMessage());
		// intimacaoInclusao.setErrorChamada(true);
		// repository.save(pedidoDossie);
	}

	public EnvelopeResponse<DownloadSentencaJudicial> obterSentencaJudicial(String numeroProcolo,
			TipoProtocoloIntimacaoEnum tipo) throws BusinessException, JsonMappingException, JsonProcessingException {

		try {

			IntimacaoJudicial intimacaoJudicial = buscarPor(numeroProcolo, tipo);

			if (intimacaoJudicial == null) {

				HashMap<String, String> mensagem = new HashMap<String, String>();
				mensagem.put("Sentença", HttpStatus.NOT_FOUND.getReasonPhrase());

				MensagemTO message = new MensagemTO(HttpStatus.NOT_FOUND.value(), mensagem);

				return new EnvelopeResponse<>(HttpStatus.NOT_FOUND.value(), message.toMessagem());
			}

			DownloadSentencaJudicial downloadSentencaJudicial = new DownloadSentencaJudicial();
			downloadSentencaJudicial.setDataRequisicao(new Date());
			downloadSentencaJudicial.setProtocoloRequisicao(numeroProcolo);

			try {

				String urlDownload = recuperaUrlDocumentoRepositorio(intimacaoJudicial.getUrlDownloadSentencaS3Aws());
				downloadSentencaJudicial.setUrlDownload(urlDownload);

			} catch (Exception e) {
			}

			downloadSentencaJudicial.setMd5(intimacaoJudicial.getMd5());
			downloadSentencaJudicial.setMimetype(intimacaoJudicial.getMimetype());
			downloadSentencaJudicial.setAssinatura(intimacaoJudicial.getAssinatura());
			downloadSentencaJudicial.setNomeAssinatura(intimacaoJudicial.getNomeAssinatura());
			downloadSentencaJudicial.setCertChain(intimacaoJudicial.getCertChain());
			downloadSentencaJudicial.setDataAssinatura(intimacaoJudicial.getDataAssinatura());

			return new EnvelopeResponse<DownloadSentencaJudicial>(downloadSentencaJudicial, HttpStatus.OK.value());

		} catch (FeignException e) {
			logger.error(e.getMessage(), e);
			return extrairMensagemFeignException(e);

		} catch (HttpClientErrorException | HttpServerErrorException e) {
			logger.error(e.getMessage(), e);
			throw new BusinessException(e.getResponseBodyAsString() + " Detail MSG [ " + e.getMessage() + " ]",
					e.getRawStatusCode());
		}
	}

	public IntimacaoJudicial buscarPor(InputCumprimentoIntimacaoJudicial protocoloRecebimentoIntimacao) {

		IntimacaoJudicial filtro = new IntimacaoJudicial();
		ProtocoloIntimacao protocoloIntimacao = new ProtocoloIntimacao();

		protocoloIntimacao.setNumeroProtocoloDataPrev(protocoloRecebimentoIntimacao.getNumero());

		protocoloIntimacao.setNumeroProcesso(protocoloRecebimentoIntimacao.getNumeroProcesso());

		filtro.addProtocoloIntimacao(protocoloIntimacao);

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.EXACT).withIgnoreCase().withIgnoreNullValues();

		Specification<IntimacaoJudicial> spec = getSpecFrom(protocoloRecebimentoIntimacao.getNumero(),
				protocoloRecebimentoIntimacao.getNumeroProcesso(), TipoProtocoloIntimacaoEnum.DATA_PREV,
				Example.of(filtro, matcher));

		return repository.findOne(spec).orElse(null);
	}

	public IntimacaoJudicial buscarPor(String numeroProtocolo, TipoProtocoloIntimacaoEnum tipoProtocolo) {

		IntimacaoJudicial filtro = new IntimacaoJudicial();
		ProtocoloIntimacao protocoloIntimacao = new ProtocoloIntimacao();

		if (TipoProtocoloIntimacaoEnum.DATA_PREV.equals(tipoProtocolo)) {
			protocoloIntimacao.setNumeroProtocoloDataPrev(numeroProtocolo);
		} else {
			protocoloIntimacao.setNumeroProtocoloPdpj(numeroProtocolo);
		}

		protocoloIntimacao.setNumeroProtocoloDataPrev(numeroProtocolo);
		protocoloIntimacao.setTipo(tipoProtocolo);

		filtro.addProtocoloIntimacao(protocoloIntimacao);

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.EXACT).withIgnoreCase().withIgnoreNullValues();

		Specification<IntimacaoJudicial> spec = getSpecFrom(numeroProtocolo, null, tipoProtocolo,
				Example.of(filtro, matcher));

		return repository.findOne(spec).orElse(null);
	}

	private Specification<IntimacaoJudicial> getSpecFrom(String numero, String numeroProcesso,
			TipoProtocoloIntimacaoEnum tipoProtocolo, Example<IntimacaoJudicial> example) {

		return (Specification<IntimacaoJudicial>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			Join<IntimacaoJudicial, ProtocoloIntimacao> pedidoProtocolo = root.join("protocolos", JoinType.INNER);

			if (TipoProtocoloIntimacaoEnum.PDPJ.equals(tipoProtocolo)) {

				Join<Tarefa, ProtocoloIntimacao> tarefa = pedidoProtocolo.join("tarefa", JoinType.INNER);

				predicates.add(builder.equal(tarefa.get("protocoloIntimacao"), pedidoProtocolo.get("tarefa")));

				predicates.add(builder.equal(pedidoProtocolo.get("numeroProtocoloPdpj"), numero));

			} else {
				predicates.add(builder.equal(pedidoProtocolo.get("numeroProtocoloDataPrev"), numero));
			}

			if (StringUtils.isNotBlank(numeroProcesso)) {
				predicates.add(builder.equal(pedidoProtocolo.get("numeroProcesso"), numeroProcesso));
			}

			if (!Objects.isNull(tipoProtocolo)) {
				predicates.add(builder.equal(pedidoProtocolo.get("tipo"), tipoProtocolo));
			}

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	public IntimacaoJudicial buscarPor(String numeroProcesso) {

		IntimacaoJudicial filtro = new IntimacaoJudicial();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.EXACT).withIgnoreCase().withIgnoreNullValues();

		Specification<IntimacaoJudicial> spec = getSpecFrom(numeroProcesso, Example.of(filtro, matcher));

		return repository.findOne(spec).orElse(null);
	}

	private Specification<IntimacaoJudicial> getSpecFrom(String numeroProcesso, Example<IntimacaoJudicial> example) {

		return (Specification<IntimacaoJudicial>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("active"), true));

			Join<IntimacaoJudicial, ProtocoloIntimacao> pedidoProtocolo = root.join("protocolos", JoinType.INNER);

			predicates.add(builder.equal(pedidoProtocolo.get("numeroProcesso"), numeroProcesso));

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	@Transactional
	public Page<IntimacaoOutput> pesquisaPaginada(int page, int size, IntimacaoFiltro intimacaoFiltro) {

		IntimacaoJudicial filtro = new IntimacaoJudicial();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING).withIgnoreCase().withIgnoreNullValues();

		Specification<IntimacaoJudicial> spec = getSpecFrom(intimacaoFiltro, Example.of(filtro, matcher));

		Pageable pageable = PageRequest.of(page, size);

		// if (intimacaoFiltro.getNumeroProtocolo()!=null) {
		// pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.DESC, "id"));
		// }

		Page<IntimacaoJudicial> result = repository.findAll(spec, pageable);

		List<IntimacaoOutput> list = new ArrayList<IntimacaoOutput>();

		result.forEach(intimacao -> {

			IntimacaoOutput output = new IntimacaoOutput(intimacao);
			output.setNumeroProcesso(intimacao.getDadosIntimacao().getProcesso().getNumero());

			if (hasContent(intimacao.getProtocolos())) {

				ProtocoloIntimacao protocoloIntimacao = intimacao.getProtocolos().stream()
						.sorted(Comparator.comparing(ProtocoloIntimacao::getId).reversed()).findFirst().get();

				output.setStatus(protocoloIntimacao.getStatus());
				output.setNumeroProtocoloDataPrev(protocoloIntimacao.getNumeroProtocoloDataPrev());
				output.setNumeroProtocoloPdpj(protocoloIntimacao.getNumeroProtocoloPdpj());

			}

			list.add(output);
		});

		org.springframework.data.domain.Page<IntimacaoOutput> pageResult = new PageImpl<>(list, result.getPageable(),
				result.getTotalElements());

		return pageResult;
	}

	private Specification<IntimacaoJudicial> getSpecFrom(IntimacaoFiltro intimacaoFiltro,
			Example<IntimacaoJudicial> example) {

		return (Specification<IntimacaoJudicial>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("active"), true));

			if (StringUtils.isNotBlank(intimacaoFiltro.getxPdpjCpfUsuarioOperador())) {
				predicates.add(builder.equal(root.get("xPdpjCpfUsuarioOperado"),
						intimacaoFiltro.getxPdpjCpfUsuarioOperador()));
			}

			if (intimacaoFiltro.getDataTransitadoJulgado() != null) {
				predicates.add(builder.equal(root.get("dataTransitadoJulgado"), builder.function("TO_DATE", Date.class,
						builder.literal(intimacaoFiltro.getDataTransitadoJulgado()), builder.literal("yyyy-MM-dd"))));
			}

			if (intimacaoFiltro.getDataCriacaoInicial() != null) {
				Predicate date = builder.greaterThanOrEqualTo(root.get("creation"),
						intimacaoFiltro.getDataCriacaoInicial());
				predicates.add(date);
			}

			if (intimacaoFiltro.getDataCriacaoFinal() != null) {
				Predicate date = builder.lessThanOrEqualTo(root.get("creation"), intimacaoFiltro.getDataCriacaoFinal());
				predicates.add(date);
			}

			// if (intimacaoFiltro.getDataCriacaoInicial() != null) {
			// predicates.add(builder.greaterThanOrEqualTo(root.get("creation"),
			// builder.function("TO_DATE", Date.class,
			// builder.literal(intimacaoFiltro.getDataCriacaoInicial()),
			// builder.literal("yyyy-MM-dd"))));
			// }
			//
			// if (intimacaoFiltro.getDataCriacaoFinal() != null) {
			// predicates.add(builder.lessThanOrEqualTo(root.get("creation"),
			// builder.function("TO_DATE", Date.class,
			// builder.literal(intimacaoFiltro.getDataCriacaoFinal()),
			// builder.literal("yyyy-MM-dd"))));
			// }

			if (StringUtils.isNotBlank(intimacaoFiltro.getCpf()) || StringUtils.isNotBlank(intimacaoFiltro.getNome())
					|| StringUtils.isNotBlank(intimacaoFiltro.getNumeroProcesso())) {

				Join<IntimacaoJudicial, DadosIntimacao> dadosIntimacao = root.join("dadosIntimacao", JoinType.INNER);

				Join<DadosIntimacao, ProcessoJudicial> processoJudicial = dadosIntimacao.join("processo",
						JoinType.INNER);

				Join<ProcessoJudicial, Titular> dadosTitular = processoJudicial.join("titular", JoinType.INNER);

				if (StringUtils.isNotBlank(intimacaoFiltro.getCpf())) {
					predicates.add(builder.equal(dadosTitular.get("cpf"), intimacaoFiltro.getCpf()));
				}

				if (StringUtils.isNotBlank(intimacaoFiltro.getNome())) {
					predicates.add(builder.like(dadosTitular.get("nome"), "%" + intimacaoFiltro.getNome() + "%"));
				}

				if (StringUtils.isNotBlank(intimacaoFiltro.getNumeroProcesso())) {
					predicates.add(builder.equal(processoJudicial.get("numero"), intimacaoFiltro.getNumeroProcesso()));
				}

			}

			if (StringUtils.isNotBlank(intimacaoFiltro.getNumeroProtocolo())) {

				ProtocoloIntimacao protocoloIntimacao = recuperaUltimoProtocolo(intimacaoFiltro.getNumeroProtocolo());

				Join<IntimacaoJudicial, ProtocoloIntimacao> pedidoProtocolo = root.join("protocolos", JoinType.INNER);
				predicates.add(builder.equal(pedidoProtocolo.get("numeroProtocoloDataPrev"),
						intimacaoFiltro.getNumeroProtocolo()));

				if (hasContent(protocoloIntimacao)) {

					predicates.add(builder.equal(pedidoProtocolo.get("id"), protocoloIntimacao.getId()));

				}

			}

			// Ordenando registros por id decrescente
			List<Order> orderList = new ArrayList<Order>();
			orderList.add(builder.desc(root.get("id")));
			query.orderBy(orderList);

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	private ProtocoloIntimacao recuperaUltimoProtocolo(String numeroProtocoloDataPrev) {

		return repositoryProtocolo.findOne((Specification<ProtocoloIntimacao>) (root, query, builder) -> {

			List<Predicate> predicates = new ArrayList<>();

			Subquery<Long> subquery = query.subquery(Long.class);
			Root<ProtocoloIntimacao> p = subquery.from(ProtocoloIntimacao.class);
			subquery.select(builder.max(p.get("id")))
					.where(builder.equal(p.get("numeroProtocoloDataPrev"), numeroProtocoloDataPrev));

			predicates.add(builder.equal(root.get("id"), subquery));
			return builder.and(predicates.toArray(new Predicate[0]));

		}).orElse(null);

	}

	public IntimacaoJudicial obterPor(Long id) {

		IntimacaoJudicial intimacaoJudicial = repository.findById(id).orElse(null);

		try {

			if (intimacaoJudicial != null) {
//				String urlDownload = recuperaUrlDocumentoRepositorio(intimacaoJudicial.getUrlDownloadSentencaS3Aws());
//				intimacaoJudicial.setUrlDownloadSentenca(urlDownload);				
			}

		} catch (Exception e) {
		}

		return intimacaoJudicial;
	}

	public InformacoesIntimacao realizarExtracaoInformacoesSentenca(InputStream input)
			throws IOException, TikaException, SAXException, ParserConfigurationException {

		PDDocument pd = PDDocument.load(input);
		
		int totalPages = pd.getNumberOfPages();
		
		InformacoesIntimacao informacoesIntimacao = new InformacoesIntimacao();
		
		for (int index = 1; index <= totalPages; index++) {

			ObjectExtractor oe = new ObjectExtractor(pd);
			SpreadsheetExtractionAlgorithm sea = new SpreadsheetExtractionAlgorithm();			
			technology.tabula.Page page = oe.extract(index);

			// extract text from the table after detecting
			List<Table> table = sea.extract(page);
			
			for (Table tables : table) {
				
				List<List<RectangularTextContainer>> rows = tables.getRows();

				for (int i = 0; i < rows.size(); i++) {

					List<RectangularTextContainer> cells = rows.get(i);
					
					for (int j = 0; j < cells.size(); j++) {
						
						System.out.print(cells.get(j).getText() + "|");
						
						if (StringUtils.contains(cells.get(j).getText(), "SÚMULA")) {
							break;
						}											
						
						if (StringUtils.contains(cells.get(j).getText(), "PROCESSO")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setNumeroProcesso(value != null ? value.trim() : null);
							informacoesIntimacao.setNumeroProcessoEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "ORDEM")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setOrdem(value != null ? value.trim() : null);
							informacoesIntimacao.setOrdemEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "ESPÉCIE")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)",
									"");
							informacoesIntimacao.setEspecieBeneficio(value != null ? value.trim() : null);
							informacoesIntimacao.setEspecieBeneficioEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "NB")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setNumeroBeneficio(value != null ? value.trim() : null);
							informacoesIntimacao.setNumeroBeneficioEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "DIB")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setDib(value != null ? value.trim() : null);
							informacoesIntimacao.setDibEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "DCB")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setDcb(value != null ? value.trim() : null);
							informacoesIntimacao.setDcbEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "DIP")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setDip(value != null ? value.trim() : null);
							informacoesIntimacao.setDipEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "RMI")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "").replace(".R$", "");
							informacoesIntimacao.setRmi(value != null ? value.trim() : null);
							informacoesIntimacao.setRmiEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "RMA")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "").replace(".R$", "");
							informacoesIntimacao.setRma(value != null ? value.trim() : null);
							informacoesIntimacao.setRmaEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "DII")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setDii(value != null ? value.trim() : null);
							informacoesIntimacao.setDiiEncontradoTabela(true);
							break;
						}

						if (StringUtils.contains(cells.get(j).getText(), "CID")) {
							String value = cells.get(j+1).getText().replace("(*)", "").replace("(**)", "");
							informacoesIntimacao.setCid(value != null ? value.trim() : null);
							informacoesIntimacao.setCidEncontradoTabela(true);
							break;
						}

						if ( StringUtils.contains(cells.get(j).getText(), "SEGURADO ESPECIAL")) {
							String value = cells.get(j+1).getText().replace("(*)", "")
									.replace("(**)", "");
							informacoesIntimacao.setSeguradoEspecial(value != null ? value.trim() : null);
							informacoesIntimacao.setSeguradoEspecialEncontradoTabela(true);
							break;
						}

						if ( StringUtils.contains(cells.get(j).getText(), "PRAZO PARA CUMPRIMENTO")) {
							String value = cells.get(j+1).getText().replace("(*)", "")
									.replace("(**)", "").replace("(DIAS)", "");
							informacoesIntimacao.setPrazoCumprimentoDias(value != null ? value.trim() : null);
							informacoesIntimacao.setPrazoCumprimentoDiasEncontradoTabela(true);
							break;
						}
						
					}

//					System.out.println();
				}
			}

		}

		
		return informacoesIntimacao;
/**		
		Metadata metadata = new Metadata();
		// ParseContext pcontext = new ParseContext();

		// PhoneExtractingContentHandler handlerTeste = new
		// PhoneExtractingContentHandler(new BodyContentHandler(), metadata);

		// Analisador de detecção automática, que descobre automaticamente que tipo de
		// conteúdo
		AutoDetectParser parser = new AutoDetectParser();
		BodyContentHandler handler = new BodyContentHandler(-1);

		// Html parser
//		HtmlParser htmlparser = new HtmlParser();
//		htmlparser.parse(input, handler, metadata, parser);
// 		PDF paser
//		PDFParser pdfparser = new PDFParser();

		parser.parse(input, handler, metadata);
		
		InformacoesIntimacao result = new InformacoesIntimacao();
		
//		String[] metadataNames = metadata.names();		
//		
//		for (String name : metadataNames) {
//
//			if (name.equals("TIPO_SENTENCA")) {
//				result.setTipoSentenca(metadata.get(name));
//			}
//
//			if (name.equals("NUMERO_PROCESSO")) {
//				result.setNumeroProcesso(metadata.get(name));
//			}
//
//			if (name.equals("ESPECIE_BENEFICIO")) {
//				result.setEspecieBeneficio(metadata.get(name));
//			}
//
//			if (name.equals("NUMERO_BENEFICIO") || name.equals("NB")) {
//				result.setNumeroBeneficio(metadata.get(name));
//			}
//
//			if (name.equals("RMA")) {
//				result.setRma(metadata.get(name));
//			}
//
//			if (name.equals("RMI")) {
//				result.setRmi(metadata.get(name));
//			}
//
//			if (name.equals("DIB")) {
//				result.setDib(metadata.get(name));
//			}
//
//			if (name.equals("DIP")) {
//				result.setDip(metadata.get(name));
//			}
//
//			if (name.equals("CID")) {
//				result.setCid(metadata.get(name));
//			}
//
//			if (name.equals("ACORDO")) {
//				result.setAcordo(metadata.get(name));
//			}
//
//			if (name.equals("CODIGO_FORUM")) {
//				result.setCodigoForum(metadata.get(name));
//			}
//
//			if (name.equals("SENTENCA_TRANSITADO_JULGADO")) {
//				result.setSentencaTrasitadoJulgado(metadata.get(name));
//			}
//
//			if (name.equals("PRAZO_EXECUCAO_DATA_INICIO")) {
//				result.setPrazoExecucaoDataInicio(metadata.get(name));
//			}
//
//			if (name.equals("PRAZO_EXECUCAO_DATA_FIM")) {
//				result.setPrazoExecucaoDataFim(metadata.get(name));
//			}
//
//			if (name.equals("DCB")) {
//				result.setDcb(metadata.get(name));
//			}
//
//			if (name.equals("ATRASADOS")) {
//				result.setAtrasados(metadata.get(name));
//			}
//
//			if (name.equals("DATA_CALCULO")) {
//				result.setDataCalculo(metadata.get(name));
//			}
//
//		}
		// realiza a segunda tentativa de extração, no body do documento
		extraiInformacoesComplementaresSentenca(result, handler.toString());

		return result;
**/
		
	}

	public void extraiInformacoesComplementaresSentenca(InformacoesIntimacao informacoesIntimacao, InputStream inputStream)
			throws IOException, SAXException, TikaException {

		Metadata metadata = new Metadata();
		AutoDetectParser parser = new AutoDetectParser();
		BodyContentHandler handler = new BodyContentHandler(-1);

		parser.parse(inputStream, handler, metadata);
		
		String body = handler.toString();
		
		//System.out.println(body);

		if (StringUtils.contains(body, "SÚMULA")) {

			if (!informacoesIntimacao.isNumeroProcessoEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getNumeroProcesso())
					&& StringUtils.contains(body, "PROCESSO")) {
				String value = StringUtils.substringBetween(body, "PROCESSO", "\n").replace("(*)", "").replace("(**)",
						"");
				informacoesIntimacao.setNumeroProcesso(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isOrdemEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getOrdem()) && StringUtils.contains(body, "ORDEM")) {
				String value = StringUtils.substringBetween(body, "ORDEM", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setOrdem(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isEspecieBeneficioEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getEspecieBeneficio())
					&& StringUtils.contains(body, "ESPÉCIE")) {
				String value = StringUtils.substringBetween(body, "ESPÉCIE", "\n").replace("(*)", "").replace("(**)",
						"");
				informacoesIntimacao.setEspecieBeneficio(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isNumeroBeneficioEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getNumeroBeneficio()) && StringUtils.contains(body, "NB")) {
				String value = StringUtils.substringBetween(body, "NB", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setNumeroBeneficio(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isDibEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getDib()) && StringUtils.contains(body, "DIB")) {
				String value = StringUtils.substringBetween(body, "DIB", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setDib(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isDcbEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getDcb()) && StringUtils.contains(body, "DCB")) {
				String value = StringUtils.substringBetween(body, "DCB", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setDcb(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isDipEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getDip()) && StringUtils.contains(body, "DIP")) {
				String value = StringUtils.substringBetween(body, "DIP", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setDip(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isRmiEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getRmi()) && StringUtils.contains(body, "RMI")) {
				String value = StringUtils.substringBetween(body, "RMI", "\n").replace("(*)", "").replace("(**)", "").replace(".R$", "");
				informacoesIntimacao.setRmi(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isRmaEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getRma()) && StringUtils.contains(body, "RMA")) {
				String value = StringUtils.substringBetween(body, "RMA", "\n").replace("(*)", "").replace("(**)", "").replace(".R$", "");
				informacoesIntimacao.setRma(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isDiiEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getDii()) && StringUtils.contains(body, "DII")) {
				String value = StringUtils.substringBetween(body, "DII", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setDii(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isCidEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getCid()) && StringUtils.contains(body, "CID")) {
				String value = StringUtils.substringBetween(body, "CID", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setCid(value != null ? value.trim() : null);
			}

			if (!informacoesIntimacao.isSeguradoEspecialEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getSeguradoEspecial())
					&& StringUtils.contains(body, "SEGURADO ESPECIAL")) {
				String value = StringUtils.substringBetween(body, "SEGURADO ESPECIAL", "\n").replace("(*)", "").replace("(**)", "");
				informacoesIntimacao.setSeguradoEspecial(value != null ? value.trim() : null);
			}
		
			if (!informacoesIntimacao.isPrazoCumprimentoDiasEncontradoTabela() && StringUtils.isBlank(informacoesIntimacao.getPrazoCumprimentoDias())
					&& StringUtils.contains(body, "PRAZO PARA CUMPRIMENTO")) {
				String value = StringUtils.substringBetween(body, "PRAZO PARA CUMPRIMENTO", "\n").replace("(*)", "")
						.replace("(**)", "").replace("(DIAS)", "");
				informacoesIntimacao.setPrazoCumprimentoDias(value != null ? value.trim() : null);
			}

//			if (StringUtils.isBlank(informacoesIntimacao.getAtrasados()) && StringUtils.contains(body, "ATRASADOS")) {
//				String value = StringUtils.substringBetween(body, "ATRASADOS", "\n");
//				informacoesIntimacao.setAtrasados(value != null ? value.trim() : null);
//			}
//
//			if (StringUtils.isBlank(informacoesIntimacao.getDataCalculo())) {
//				String value = StringUtils.substringBetween(body, "DATA DO CÁLCULO", "\n");
//				informacoesIntimacao.setDataCalculo(value != null ? value.trim() : null);
//			}

		}
	}

//	public InformacoesIntimacao realizarExtracaoXMLInformacoesSentenca(InputStream
//	 input)
//	 throws IOException, TikaException, SAXException, ParserConfigurationException
//	 {
//	
//	
//	 // Instantiate the Factory
//	 DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
//	
//	 // parse XML file
//	 DocumentBuilder db = dbf.newDocumentBuilder();
//	
//	 // read from a project's resources folder
//	 Document doc = db.parse(input);
//	
//	 System.out.println("Root Element :" +
//	 doc.getDocumentElement().getNodeName());
//	 System.out.println("------");
//	
//	 if (doc.hasChildNodes()) {
//	 // recupera o DATA_RECORD
//	 List<IntimcaoExtracaoInput> list = getDataRecord(doc.getChildNodes());
//	
//	 for (IntimcaoExtracaoInput intimacaoExtracaoInput : list) {
//	
//	 //detecting the file type
//	 BodyContentHandler handler = new BodyContentHandler();
//	 Metadata metadata = new Metadata();
//	 FileInputStream inputstream = new
//	 FileInputStream("C:\\TESTE\\ENC__sentenças\\Sentença APTS.html");
//	// InputStream inputstream = new ByteArrayInputStream(
//	// intimcaoExtracaoInput.getDsModeloDocumento().getBytes());
//	 ParseContext pcontext = new ParseContext();
//	 try {
//	 //Html parser
//	 HtmlParser htmlparser = new HtmlParser();
//	 htmlparser.parse(inputstream, handler, metadata,pcontext);
//	 System.out.println("Contents of the document:" + handler.toString());
//	 System.out.println("Metadata of the document:");
//	 String[] metadataNames = metadata.names();
//	
//	 for(String name : metadataNames) {
//	 System.out.println(name + ": " + metadata.get(name));
//	 }
//	
//	 }catch (Exception e) {
//	 // TODO: handle exception
//	 e.printStackTrace();
//	 }
//	
//	 }
//	
//	// Metadata metadata = new Metadata();
//	// ParseContext pcontext = new ParseContext();
//	//
//	// // Html parser
//	// HtmlParser htmlparser = new HtmlParser();
//	//
//	// ToHTMLContentHandler handler = new ToHTMLContentHandler();
//	//
//	// for (IntimcaoExtracaoInput intimcaoExtracaoInput : list) {
//	//
//	// System.out.println("HTML ---- " +
//	 intimcaoExtracaoInput.getDsModeloDocumento());
//	// InputStream htmlStream = new ByteArrayInputStream(
//	// intimcaoExtracaoInput.getDsModeloDocumento().getBytes());
//	//
//	// htmlparser.parse(htmlStream, handler, metadata, pcontext);
//	//
//	// System.out.println("Contents of the document:" + handler.toString());
//	// System.out.println("Metadata of the document:");
//	// String[] metadataNames = metadata.names();
//	//
//	// for (String name : metadataNames) {
//	// System.out.println(name + ": " + metadata.get(name));
//	// }
//	//
//	// }
//	
//	 }
//	
//	 return new InformacoesIntimacao();
//	 }
//
//	private List<IntimcaoExtracaoInput> getDataRecord(NodeList nodeList) {
//
//		List<IntimcaoExtracaoInput> list = new ArrayList<IntimcaoExtracaoInput>();
//
//		for (int count = 0; count < nodeList.getLength(); count++) {
//
//			Node tempNode = nodeList.item(count);
//
//			// make sure it's element node.
//			if (tempNode.getNodeType() == Node.ELEMENT_NODE && tempNode.hasChildNodes()) {
//				// get node name and value
//				System.out.println("\nNode Name =" + tempNode.getNodeName() + " [OPEN]");
//				for (int countChild = 0; countChild < tempNode.getChildNodes().getLength(); countChild++) {
//					Node tempNodeChild = tempNode.getChildNodes().item(countChild);
//					if (tempNodeChild.getNodeName().equals("DATA_RECORD") && tempNodeChild.hasChildNodes()) {
//						IntimcaoExtracaoInput intimcaoExtracaoInput = new IntimcaoExtracaoInput();
//						for (int countChild2 = 0; countChild2 < tempNodeChild.getChildNodes()
//								.getLength(); countChild2++) {
//							Node tempNodeChild2 = tempNodeChild.getChildNodes().item(countChild2);
//							if (tempNodeChild2.getNodeName().equals("nr_processo")) {
//								intimcaoExtracaoInput.setNrProcesso(tempNodeChild2.getTextContent());
//							}
//							if (tempNodeChild2.getNodeName().equals("id_processo_documento")) {
//								intimcaoExtracaoInput.setIdProcessoDocumento(tempNodeChild2.getTextContent());
//							}
//							if (tempNodeChild2.getNodeName().equals("ds_modelo_documento")) {
//								intimcaoExtracaoInput.setDsModeloDocumento(tempNodeChild2.getTextContent());
//							}
//						}
//						list.add(intimcaoExtracaoInput);
//					}
//				}
//				System.out.println("Node Name =" + tempNode.getNodeName() + " [CLOSE]");
//			}
//		}
//		return list;
//	}

	public EnvelopeResponse<DadosIntimacaoJudicial> getDadosIntimacaoByNumeroProcesso(
			String X_PDPJ_CPF_USUARIO_OPERADOR, String numeroProcesso)
			throws JsonMappingException, FeignServerException, JsonProcessingException {

		try {

			boolean isValid = NumeroProcessoUtil.numeroProcessoValido(numeroProcesso);

			if (!isValid) {
				String json = createJsonMessage(HttpStatus.NOT_ACCEPTABLE.value(), "O número do processo inválido");
				return new EnvelopeResponse<>(HttpStatus.NOT_ACCEPTABLE.value(), json);
			}

			RestTemplate template = new RestTemplate();

			HttpHeaders headers = new HttpHeaders();
			// headers.add(HttpHeaders.AUTHORIZATION, "Basic
			// b48aa6cc-fc5e-4742-882b-2468ba323dba");
			headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
			headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

			MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
			// remover form.add("response_type", "token");

			// STG
			// form.add("grant_type", "client_credentials");
			// form.add("client_id", "previdenciario");
			// form.add("client_secret", "b48aa6cc-fc5e-4742-882b-2468ba323dba");

			// PRD
			form.add("grant_type", "client_credentials");
			form.add("client_id", keycloakResource);
			form.add("client_secret", keycloakCredentialsSecret);

			ResponseEntity<OutputDataPrevToken> token = template.exchange(
					keycloakAuthServerUrl + "/realms/" + keycloakRealm + "/protocol/openid-connect/token",
					HttpMethod.POST, new HttpEntity<>(form, headers), OutputDataPrevToken.class);

			String access_token = token.getBody().getAccessToken();

			/* Retorna dados do processo por numero do processo */
			ResponseEntity<ProcessoDTO> processo = apiCabecalhoProcessual.getProcessoByNumeroProcesso(
					"Bearer " + access_token, X_PDPJ_CPF_USUARIO_OPERADOR, numeroProcesso, false);

			DadosIntimacaoJudicial dadosIntimacaoJudicial = null;

			String codigoForum = StringUtils.right(numeroProcesso, 4);

			if (processo.getBody() != null && processo.getBody().getFaseAtual() != null) {

				Long idOrgaoJulgador = processo.getBody().getFaseAtual().getIdOrgaoJulgador();

				String nomeOrgaoJulgador = processo.getBody().getFaseAtual().getNomeOrgaoJulgador();

				String numeroVara = nomeOrgaoJulgador.replaceAll("\\D+", "");

				Long idNumeroVara = Long.parseLong(numeroVara);

				Long idCodigoForum = Long.parseLong(codigoForum);

				/*
				 * gerar substring
				 */
				// processo.getBody().getFaseAtual().getNomeOrgaoJulgador();

				dadosIntimacaoJudicial = new DadosIntimacaoJudicial(idOrgaoJulgador);

				dadosIntimacaoJudicial.setCodigoForum(idCodigoForum);
				dadosIntimacaoJudicial.setNumeroVara(idNumeroVara);
				dadosIntimacaoJudicial.setNomeOrgaoJulgador(nomeOrgaoJulgador);

				if (processo.getBody().getFaseAtual().getPartes().size() > 1) {

					List<ParteDTO> partes = processo.getBody().getFaseAtual().getPartes();

//					List<ParticipanteDTO> representantes = partes.get(0).getParticipantes();
//					for (ParticipanteDTO r : representantes) {
//
//						System.out.println(r.getPessoa().getNome());
//						System.out.println(r.getPessoa().getNumeroDocumentoPrincipal());
//						System.out.println(r.getModalidadeParticipacao());
//
//					}

					String numeroDocumentoPrincipal = partes.get(0).getPessoa().getNumeroDocumentoPrincipal();

					try {

						ResponseEntity<PessoaFisicaDTO> pessoa = apiCadastroPessoas.getPessoaFisicaPorCpf(
								"Bearer " + access_token, X_PDPJ_CPF_USUARIO_OPERADOR, numeroDocumentoPrincipal);

						dadosIntimacaoJudicial.setCpf(pessoa.getBody().getCpf());
						dadosIntimacaoJudicial.setNome(pessoa.getBody().getNome());

						if (pessoa.getBody().getEnderecos().size() > 0) {

							Long idEndereco = pessoa.getBody().getEnderecos().get(0).getIdEndereco();

							try {

								ResponseEntity<EnderecoDTO> endereco = apiEnderecos.getEnderecoById(
										"Bearer " + access_token, X_PDPJ_CPF_USUARIO_OPERADOR, idEndereco);

								dadosIntimacaoJudicial.setBairro(endereco.getBody().getBairro());
								dadosIntimacaoJudicial.setCep(StringUtils.leftPad(endereco.getBody().getCep(), 8, "0"));

								dadosIntimacaoJudicial.setComplemento(endereco.getBody().getComplemento());
								dadosIntimacaoJudicial.setLogradouro(endereco.getBody().getLogradouro());

								MunicipioDTO municipio = endereco.getBody().getMunicipio();

								dadosIntimacaoJudicial.setCodigoIbge(municipio.getCodigoIbge());
								dadosIntimacaoJudicial.setMunicipio(municipio.getNome());

								/*
								 * REMOVER
								 */
								dadosIntimacaoJudicial.setUf(municipio.getEstado().getSigla());

							} catch (Exception e) {
								e.printStackTrace();
							}

						}

					} catch (Exception e) {
						e.printStackTrace();
					}

				}

			}

			if (dadosIntimacaoJudicial != null) {
				return new EnvelopeResponse<DadosIntimacaoJudicial>(dadosIntimacaoJudicial, HttpStatus.OK.value());
			}

			HashMap<String, String> mensagem = new HashMap<String, String>();
			mensagem.put("Intimação", HttpStatus.NOT_FOUND.getReasonPhrase());

			MensagemTO message = new MensagemTO(HttpStatus.NOT_FOUND.value(), mensagem);

			return new EnvelopeResponse(message, HttpStatus.NOT_FOUND.value());

		} catch (FeignException e) {
			e.printStackTrace();
			return extrairMensagemFeignException(e);

		}

	}

	// TODO manter
	public List<IntimacaoJudicial> recuperaIntimacoesParaDownload() {

		IntimacaoJudicial filtro = new IntimacaoJudicial();

		ExampleMatcher matcher = ExampleMatcher.matching().withNullHandler(ExampleMatcher.NullHandler.IGNORE)
				.withStringMatcher(ExampleMatcher.StringMatcher.EXACT).withIgnoreCase().withIgnoreNullValues();

		Specification<IntimacaoJudicial> spec = getSpecFrom(Example.of(filtro, matcher));

		return repository.findAll(spec);

	}

	private Specification<IntimacaoJudicial> getSpecFrom(Example<IntimacaoJudicial> example) {

		return (Specification<IntimacaoJudicial>) (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();

			predicates.add(builder.equal(root.get("active"), true));

			predicates.add(builder.isNotNull(root.get("urlDownloadSentenca")));

			predicates.add(builder.isNull(root.get("urlDownloadSentencaS3Aws")));

			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));

			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

}
