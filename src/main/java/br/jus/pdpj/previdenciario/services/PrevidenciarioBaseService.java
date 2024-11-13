package br.jus.pdpj.previdenciario.services;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.Base64;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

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
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.util.Base64Utils;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.jus.pdpj.previdenciario.client.IIntegracaoDataPrevApi;
import br.jus.pdpj.previdenciario.clients.inss.model.OutputDataPrevToken;
import br.jus.pdpj.previdenciario.models.EnvelopeResponse;
import br.jus.pdpj.previdenciario.models.MensagemTO;
import br.jus.pdpj.previdenciario.utils.ClientUtil;
import br.jus.pdpj.previdenciario.utils.Util;
import feign.FeignException;
import feign.FeignException.FeignServerException;

import static br.jus.pdpj.previdenciario.utils.ClientUtil.geraBearerAuthorization;

public class PrevidenciarioBaseService {

	public static final String CPF_USUARIO_OPERADOR_HEADER = "X-PDPJ-CPF-USUARIO-OPERADOR";

	public static final String CPF_USUARIO_AUTENTICADO_HEADER = "X-PDPJ-CPF-USUARIO-AUTENTICADO";

	private static final Logger logger = LoggerFactory.getLogger(PrevidenciarioBaseService.class);

	@Value("${dataprev-config.ignore-certificates}")
	private boolean ignoreCertificates;

	@Value("${server.tomcat.connection-timeout}")
	private int connectionTimeoutDefault;

	@Value("${dataprev-config.authorization.token}")
	private String tokenCredentialsDataprev;

	@Value("${pdpj.publishRabbitMQ.messageAppName}")
	private String appName;

	@Autowired
	private HttpServletRequest request;

	@Autowired
	private IIntegracaoDataPrevApi iIntegracaoDataPrevApi;

    @Autowired
    private RestTemplateBuilder restTemplate;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Value("${dataprev-config.authorization.consumerKey}")
    private String consumerKey;

    @Value("${dataprev-config.authorization.consumerSecret}")
    private String consumerSecret;

    @Value("${dataprev-config.authorization.username}")
    private String username;

    @Value("${dataprev-config.authorization.password}")
    private String password;


    private static final String TOKEN_KEY = "auth_token_dataprev";
    private static final long DURATION_MINUTES = 60;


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
				logger.error(e.getMessage(), e);
			}
		}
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
			logger.error(e.getMessage(), e);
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
			logger.error(e.getMessage(), e);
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

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}


    public String getBearerAccessToken() {

        String token = redisTemplate.opsForValue().get(TOKEN_KEY);

        if (token == null || isTokenExpired()) {
            logger.info("O token atual espirou!");
            token = requestNewToken();
            redisTemplate.opsForValue().set(TOKEN_KEY, token, DURATION_MINUTES, TimeUnit.MINUTES);
        }
        logger.info("Token retornado com sucesso: {}",token);


        return token;
    }

    private String requestNewToken() {

        ignoreCertificates();

        try {

            logger.info("Iniciando solicitação de novo token para o cliente: ");


            String authHeader = "Basic " + Base64Utils.encodeToString((consumerKey + ":" + consumerSecret).getBytes());
            String grantType = "password";

            OutputDataPrevToken token = iIntegracaoDataPrevApi.obterTokenClientCredentials(authHeader, grantType, username, password);
            //Armazena o token no redis
            redisTemplate.opsForValue().set("AccessToken", token.getAccessToken().trim(),
                Duration.ofMinutes(DURATION_MINUTES));

            logger.info("Novo token solicitado com sucesso!");
            return geraBearerAuthorization(token.getAccessToken());

        } catch (Exception e) {
            logger.info("Não foi possível obter um token para o clientid ");
            logger.info("Foi retornado uma mensagem "+e.getMessage());
            return null;
        }

    }

    private boolean isTokenExpired() {
        Long expiration = redisTemplate.getExpire(TOKEN_KEY, TimeUnit.SECONDS);

        return expiration == null || expiration <= 0;
    }


    public boolean isCreationMoreThanTenDaysOld( Date creationDate) {
        LocalDate creationLocalDate = creationDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate currentDate = LocalDate.now();
        LocalDate tenDaysAgo = currentDate.minusDays(10);
        return creationLocalDate.isBefore(tenDaysAgo);
    }


}
