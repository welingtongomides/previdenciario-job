package br.jus.pdpj.previdenciario.services;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.servlet.http.HttpServletRequest;

import org.codehaus.jettison.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.previdenciario.client.IIntegracaoDataPrevApi;
import br.jus.pdpj.previdenciario.client.IIntegracaoDataPrevApiHML;
import br.jus.pdpj.previdenciario.client.IRepositorioApi;
import br.jus.pdpj.previdenciario.clients.inss.model.OutputDataPrevToken;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.MensagemTO;
import br.jus.pdpj.previdenciario.models.dtos.output.RetornoRelatorio;
import br.jus.pdpj.previdenciario.models.repositorio.DownloadDTO;
import br.jus.pdpj.previdenciario.utils.ClientUtil;
import br.jus.pdpj.previdenciario.utils.Util;
import feign.FeignException;
import feign.FeignException.FeignServerException;

public class PrevidenciarioBaseService {

	public static final String CPF_USUARIO_OPERADOR_HEADER = "X-PDPJ-CPF-USUARIO-OPERADOR";
	
	public static final String CPF_USUARIO_AUTENTICADO_HEADER = "X-PDPJ-CPF-USUARIO-AUTENTICADO";

	private static final Logger logger = LoggerFactory.getLogger(PrevidenciarioBaseService.class);

//	@Value("${dataprev-config.authorization.dossie.token}")
//	private String authorizationToken;

	@Value("${dataprev-config.ignore-certificates}")
	private boolean ignoreCertificates;

	@Value("${server.tomcat.connection-timeout}")
	private int connectionTimeoutDefault;
	
	@Value("${dataprev-config.authorization.hml.token}")
	private String tokenCredentialsDataprevHml;
	
	@Value("${dataprev-config.authorization.prd.token}")
	private String tokenCredentialsDataprevPrd;
	
	@Value("${cnj-config.repositorio.client-id}")
	private String clientIdRepositorio;
	
	@Value("${cnj-config.repositorio.client-secret}")
	private String clientSecretRepositorio;
	
	@Value("${keycloak.auth-server-url}")
	private String keycloakAuthServerUrl;
	
	@Value("${keycloak.realm}")
	private String keycloakRealm;

	
	@Autowired
	private HttpServletRequest request;

	@Autowired
	private IIntegracaoDataPrevApi iIntegracaoDataPrevApi;
	
	@Autowired
	private IIntegracaoDataPrevApiHML iIntegracaoDataPrevApiHml;

	@Autowired
	private IRepositorioApi apiRepositorio;

	/**
	 * Retorna o valor constante no cabeçaho 'X-PDPJ-CPF-USUARIO-OPERADOR' da
	 * requisição HTTP. Esse header personalizado deve ser informado na requisição
	 * aos serviços estruturantes para indicar em nome de qual usuário a operação
	 * está sendo realizada. No caso de operações automatizadas, recomenda-se
	 * informar o CPF do usuário que determinou a operação ou ainda o juiz que
	 * proferiu a decisão causadora da ação automatizada.
	 * 
	 * @return
	 */
	public String getCpfUsuarioOperador() {
		return Util.limpaCpfCnpj(request.getHeader(CPF_USUARIO_OPERADOR_HEADER));
	}
	
	/**
	 * Retorna o valor constante no cabeçaho 'X-PDPJ-CPF-USUARIO-AUTENTICADO' da
	 * requisição HTTP. Esse header personalizado deve ser informado na requisição
	 * aos serviços estruturantes para indicar em nome de qual usuário a operação
	 * está sendo realizada. No caso de operações automatizadas, recomenda-se
	 * informar o CPF do usuário que determinou a operação ou ainda o juiz que
	 * proferiu a decisão causadora da ação automatizada.
	 * 
	 * @return
	 */
	public String getCpfUsuarioAutenticado() {
		return Util.limpaCpfCnpj(request.getHeader(CPF_USUARIO_AUTENTICADO_HEADER));
	}

	/**
	 * 
	 * Retorna o RestTemplate configurado com o timeout Default da aplicação.
	 * 
	 * @return
	 */
	public RestTemplate getRestTemplate() {

		RestTemplate restTemplate = new RestTemplate();

		((SimpleClientHttpRequestFactory) restTemplate.getRequestFactory()).setConnectTimeout(connectionTimeoutDefault);

		((SimpleClientHttpRequestFactory) restTemplate.getRequestFactory()).setReadTimeout(connectionTimeoutDefault);

		return restTemplate;
	}

	/**
	 * 
	 * Retorna o RestTemplate configurado com o timeout informado, para serviços de
	 * integração que necessitem de um tempo maior.
	 * 
	 * @param customTimeout
	 * @return
	 */
	public RestTemplate getRestTemplate(int customTimeout) {

		RestTemplate restTemplate = new RestTemplate();

		((SimpleClientHttpRequestFactory) restTemplate.getRequestFactory()).setConnectTimeout(customTimeout);

		((SimpleClientHttpRequestFactory) restTemplate.getRequestFactory()).setReadTimeout(customTimeout);

		return restTemplate;
	}

	/**
	 * 
	 * @param responseEntity
	 * @return
	 */
	// TODO manter
	public boolean isRespostaSucesso(ResponseEntity<?> responseEntity) {
		return (responseEntity.getStatusCodeValue() == HttpStatus.OK.value()) && responseEntity.getBody() != null;
	}

	/**
	 * 
	 * @param envelopeResponse
	 * @return
	 */
	public boolean isRespostaSucesso(EnvelopeResponse<?> envelopeResponse) {
		return (envelopeResponse.getCode() == HttpStatus.OK.value()) && envelopeResponse.getBody() != null;
	}

	public boolean isRespostaSucessoCreated(ResponseEntity<?> responseEntity) {
		return (responseEntity.getStatusCodeValue() == HttpStatus.CREATED.value()) && responseEntity.getBody() != null;
	}

	public boolean isRespostaSemConteudo(ResponseEntity<?> responseEntity) {
		return (responseEntity.getStatusCodeValue() == HttpStatus.NO_CONTENT.value())
				&& responseEntity.getBody() == null;
	}

	// FIXME murillo.marinho, solução paleativa ate resolvermos a questão do
	// certificado valido
	public void ignoreCertificates() {

		if (ignoreCertificates) {
			TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
				@Override
				public X509Certificate[] getAcceptedIssuers() {
					return null;
				}

				@Override
				public void checkClientTrusted(X509Certificate[] certs, String authType) {
				}

				@Override
				public void checkServerTrusted(X509Certificate[] certs, String authType) {
				}
			} };

			try {
				SSLContext sc = SSLContext.getInstance("TLS");
				sc.init(null, trustAllCerts, new SecureRandom());
				HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

//	public String getAuthorizationToken() {
//		return authorizationToken;
//	}
//
//	public void setAuthorizationToken(String authorizationToken) {
//		this.authorizationToken = authorizationToken;
//	}

//	public String getBasicAccessToken() {
//		OutputDataPrevToken token = iIntegracaoDataPrevApi
//				.obterTokenClientCredentials(ClientUtil.geraBasicAuthorizationHeader(getAuthorizationToken()));
//		return ClientUtil.geraBasicAuthorizationHeader(token.getAccessToken());
//	}

	// TODO manter
	public String getBearerAccessToken(boolean ambienteProducao) {
		
		if (ambienteProducao) {
			
			OutputDataPrevToken token = iIntegracaoDataPrevApi
					.obterTokenClientCredentials(ClientUtil.geraBasicAuthorizationHeader(tokenCredentialsDataprevPrd));
			return ClientUtil.geraBearerAuthorization(token.getAccessToken());
			
		} 
		
		OutputDataPrevToken token = iIntegracaoDataPrevApiHml
				.obterTokenClientCredentialsHML(ClientUtil.geraBasicAuthorizationHeader(tokenCredentialsDataprevHml));
		
		return ClientUtil.geraBearerAuthorization(token.getAccessToken());
		
	}
	
	
	public RetornoRelatorio getRetornoRelatorio(byte[] relatorio, String numeroProtocolo) {
		RetornoRelatorio retornoRelatorio = new RetornoRelatorio();
		retornoRelatorio.setDataRequisicao(new Date());
		retornoRelatorio.setProtocoloRequisicao(numeroProtocolo);
		retornoRelatorio.setPdfBase64(Base64.getEncoder().encodeToString(relatorio));
		return retornoRelatorio;
	}

	@SuppressWarnings("rawtypes")
	public EnvelopeResponse extrairMensagemFeignException(final FeignException e)
			throws JsonProcessingException, JsonMappingException, FeignServerException {

		try {

			int httpCode = e.status();

			MensagemTO message = new MensagemTO();
			message.setResult(e.getLocalizedMessage());
			message.setHttpCode(httpCode);

			if (httpCode <= 100) {
				message = new MensagemTO(HttpStatus.REQUEST_TIMEOUT.value(),
						HttpStatus.REQUEST_TIMEOUT.getReasonPhrase());
				return new EnvelopeResponse<>(message.getHttpCode(), message.getResult());
			}

			if (isJSONValid(e.contentUTF8())) {

				JSONObject json = new JSONObject(e.contentUTF8());

				if (json.has("httpCode") && json.has("result")) {

					message.setHttpCode(json.getInt("httpCode"));

					String str = json.getString("result");
					message.setResult(str.replaceAll("\\[|\\]|\"", ""));
				}

				if (json.has("code") && (json.has("message") || json.has("messages"))) {

					message.setHttpCode(json.getInt("code"));

					if (json.has("message")) {
						String str = json.getString("messages");
						message.setResult(str.replaceAll("\\[|\\]|\"", ""));

					} else {
						String str = json.getString("messages");
						message.setResult(str.replaceAll("\\[|\\]|\"", ""));
					}

				}

				return new EnvelopeResponse<>(httpCode, message.getResult());

			} else if (isJSONValid(e.getLocalizedMessage())) {

				JSONObject json = new JSONObject(e.getLocalizedMessage());

				if (json.has("message")) {
					message.setResult(json.getString("message"));
				}

				if (json.has("result")) {
					message.setResult(json.getString("result"));
				}

				message.setResult(CPF_USUARIO_OPERADOR_HEADER);

			} else if (HttpStatus.SERVICE_UNAVAILABLE.value() == httpCode
					|| HttpStatus.INTERNAL_SERVER_ERROR.value() == httpCode) {

				message.setResult(HttpStatus.valueOf(httpCode).getReasonPhrase());

			}

			return new EnvelopeResponse(httpCode, message.getResult());

		} catch (Exception ex) {

			// realizar melhorias nesses tratamentos, adicionando um intervalo de codigos de
			// errros
			if (e.status() == HttpStatus.REQUEST_TIMEOUT.value() || e.status() == HttpStatus.UNAUTHORIZED.value()) {
				return new EnvelopeResponse(e.status(), e.getMessage());
			}

			return new EnvelopeResponse<>(e.status(), e.getLocalizedMessage());
		}
	}

	// Tratar erros do Feign retornando o status corretos.
	public FeignException errorFeignException(FeignException e) {

		int httpCode = e.status();
		String message = "{}";

		if (httpCode <= 100) {

			MensagemTO msg = new MensagemTO(HttpStatus.SERVICE_UNAVAILABLE.value(),
					HttpStatus.REQUEST_TIMEOUT.getReasonPhrase());
			return new FeignServerException(msg.getHttpCode(), msg.toMessagem(), e.request(), null);

		}

		if (isJSONValid(e.contentUTF8())) {

			ObjectMapper mapper = new ObjectMapper();
			MensagemTO msg;
			try {

				msg = mapper.readValue(e.contentUTF8(), MensagemTO.class);
				return new FeignServerException(msg.getHttpCode(), msg.toMessagem(), e.request(), null);

			} catch (JsonMappingException e1) {
			} catch (JsonProcessingException e1) {
			}

		} else if (isJSONValid(e.getLocalizedMessage())) {

			ObjectMapper mapper = new ObjectMapper();
			MensagemTO msg;

			try {
				msg = mapper.readValue(e.getLocalizedMessage(), MensagemTO.class);
				return new FeignServerException(msg.getHttpCode(), msg.toMessagem(), e.request(), null);

			} catch (JsonMappingException e1) {
			} catch (JsonProcessingException e1) {
			}

		} else if (HttpStatus.SERVICE_UNAVAILABLE.value() == httpCode
				|| HttpStatus.INTERNAL_SERVER_ERROR.value() == httpCode) {

			message = HttpStatus.valueOf(httpCode).getReasonPhrase();
		}

		MensagemTO msg = new MensagemTO();
		msg.setHttpCode(httpCode);
		msg.setResult(message);

		return new FeignServerException(msg.getHttpCode(), msg.toMessagem(), e.request(), null);

	}

	public static boolean isJSONValid(String jsonInString) {
		try {
			final ObjectMapper mapper = new ObjectMapper();
			mapper.readTree(jsonInString);
			return true;
		} catch (IOException e) {
			return false;
		}
	}

	public static String createFromLocalizedMessage(String messageLocalized) {

		String regex = "(\\[(?:\\[??[^\\[]*?\\]))";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(messageLocalized);

		if (matcher.find()) {
			return matcher.group(1);
		}

		return null;
	}

	// TODO manter
	public static String setencaFromURL(String urlDownloadSentenca) {

		try {

			URL url = new URL(urlDownloadSentenca);			
			URLConnection uc = url.openConnection();
			// 5 min para baixar a sentenca
			uc.setConnectTimeout(300000);
			uc.addRequestProperty("User-Agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.0)");
			uc.connect();

			InputStream is = uc.getInputStream();
			try (is) {
				return Base64.getEncoder().encodeToString(is.readAllBytes());
			}

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	protected static String createJsonMessage(int status, String message) {

		JSONObject json = new JSONObject();

		try {

			json.put("result", message);
			json.put("httpCode", status);
			message = json.toString(4);

		} catch (Exception e) {
		}

		return message;
	}

	public static boolean isNotBase64(String valida) {

		String patternBase64 = "^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$";
		Pattern r = Pattern.compile(patternBase64);
		Matcher m = r.matcher(valida);

		if (m.find()) {
			return false;
		} else {
			return true;
		}

	}

	public boolean hasContent(Object object) {

		if (object instanceof List<?>) {
			List<?> list = (List<?>) object;
			return (list != null && list.size() > 0);
		} else if (object instanceof Collection) {
			Collection<?> list = (Collection<?>) object;
			return (list != null && list.size() > 0);
		} else {
			return (object != null);
		}

	}

	/**
	 * TODO remover parametros fixos e levar para o application.yaml
	 * 
	 * @return
	 */
	private String getTokenRepositorioPDPJ() {

		RestTemplate template = new RestTemplate();

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

		MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
		form.add("grant_type", "client_credentials");
		form.add("client_id", clientIdRepositorio);
		//STH
		//form.add("client_secret", "6bad04e2-d60e-4f99-8704-0d8801b741dc");
		//PRD
		form.add("client_secret", clientSecretRepositorio);
		
		ResponseEntity<OutputDataPrevToken> token = template.exchange(
				keycloakAuthServerUrl+"/realms/"+keycloakRealm+"/protocol/openid-connect/token", HttpMethod.POST,
				new HttpEntity<>(form, headers), OutputDataPrevToken.class);

//		ResponseEntity<OutputDataPrevToken> token = template.exchange(
//				"https://sso.cloud.pje.jus.br/auth/realms/pje/protocol/openid-connect/token", HttpMethod.POST,
//				new HttpEntity<>(form, headers), OutputDataPrevToken.class);

		return token.getBody().getAccessToken();
	}

	// TODO manter
	public String armazenarDocumentoRepositorio(String documentoBase64, String contentType)
			throws IllegalAccessException {

		String hash = null;

		try {
			
			hash = getJsonSHA1(documentoBase64);
			
			String acees_token = getTokenRepositorioPDPJ();
			
			String urlUploald = (apiRepositorio.getUrlParaUpload("Bearer " + acees_token, hash, contentType, "000"))
					.getBody();

			//HttpHeaders headers = new HttpHeaders();
			//HttpEntity<?> request = new HttpEntity<>(headers);

			getRestTemplate().put(new URI(urlUploald), documentoBase64);

			/**FIXME Remover essa implementação**/
			//ResponseEntity<DownloadDTO> urlDownload = apiRepositorio.getUrlParaDownload("Bearer " + acees_token, hash);
			//return urlDownload.getBody().getUrl();

		} catch (FeignException | RestClientException | URISyntaxException e) {
			e.printStackTrace();
			//logger.error(e.getMessage(), e);
		}

		return hash;

	}


	public String recuperaUrlDocumentoRepositorio(String hash)
			throws IllegalAccessException {

		try {

			String acees_token = getTokenRepositorioPDPJ();

			//HttpHeaders headers = new HttpHeaders();
			//HttpEntity<?> request = new HttpEntity<>(headers);
			ResponseEntity<DownloadDTO> urlDownload = apiRepositorio.getUrlParaDownload("Bearer " + acees_token, hash);
			return urlDownload.getBody().getUrl();

		} catch (FeignException | RestClientException e) {
			//logger.error(e.getMessage(), e);
		}

		return null;

	}

	private String getJsonSHA1(String sentenca) {

		try {

			MessageDigest digest = MessageDigest.getInstance("SHA-1");

			byte[] bytes = digest.digest(sentenca.getBytes(StandardCharsets.UTF_8));

			return bytesToHex(bytes);

		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;

	}

	private static String bytesToHex(byte[] hash) {
		StringBuilder hexString = new StringBuilder(2 * hash.length);
		for (int i = 0; i < hash.length; i++) {
			String hex = Integer.toHexString(0xff & hash[i]);
			if (hex.length() == 1) {
				hexString.append('0');
			}
			hexString.append(hex);
		}
		return hexString.toString();
	}

}
