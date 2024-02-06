package br.jus.pdpj.previdenciario.utils;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;

import br.gov.dataprev.centralservice.util.Constants;
import br.jus.pdpj.commons.models.dtos.api.Response;

public final class Util {

	private Util() {
		// apenas para esconder o construtor público, já que esta é uma classe
		// utilitária
	}

//	/**
//	 * Elimina os pontos, traços e barras que porventuam constem do CPF ou CNPJ
//	 * informado como parâmetro.
//	 * 
//	 * @param cpfCnpj
//	 * @return A String sem caracteres não numéricos.
//	 */
//	public static String limpaCpfCnpj(String cpfCnpj) {
//		if (StringUtils.isNotBlank(cpfCnpj)) {
//			return cpfCnpj.replaceAll("\\D", "");	
//		} else {
//			return null;
//		}		
//		//return cpfCnpj.replace(".", "").replace("/", "").replace("-", "");
//	}
//	
//	/**
//	 * Método que retorna o CPF formatado.
//	 * 
//	 * @param value o valor do cpf sem a formatação
//	 * @return o cpf formatado, ou null
//	 */
//	public static String getCpfFormatado(Long value) {
//		
//		if (value != null) {
//			String sTemp = String.valueOf(value);
//			sTemp = StringUtils.leftPad(sTemp, 11, "0");
//			StringBuilder sb = new StringBuilder();
//			sb.append(sTemp.substring(0, 3));
//			sb.append(Constants.PONTO);
//			sb.append(sTemp.substring(3, 6));
//			sb.append(Constants.PONTO);
//			sb.append(sTemp.substring(6, 9));
//			sb.append(Constants.HIFEN);
//			sb.append(sTemp.substring(9, 11));
//			return sb.toString();
//		}
//		return null;
//	}
//	
//	/**
//	 * Método que retorna o CNPJ formatado.
//	 * 
//	 * @param value o cnpj a ser formatado
//	 * @return o CNPJ formatado
//	 */
//	public static String getCnpjFormatado(Long value) {
//		
//		if (value != null) {
//			String sTemp = String.valueOf(value);
//			sTemp = StringUtils.leftPad(sTemp, 14, "0");
//			StringBuilder sb = new StringBuilder();
//			sb.append(sTemp.substring(0, 2));
//			sb.append(Constants.PONTO);
//			sb.append(sTemp.substring(2, 5));
//			sb.append(Constants.PONTO);
//			sb.append(sTemp.substring(5, 8));
//			sb.append(Constants.BARRA);
//			sb.append(sTemp.substring(8, 12));
//			sb.append(Constants.HIFEN);
//			sb.append(sTemp.substring(12, 14));
//			return sb.toString();
//		}
//		return null;
//	}
//
//	/**
//	 * Método que retorna o CNPJ RAIZ formatado.
//	 * 
//	 * @param value o cnpj raiz a ser formatado
//	 * @return o CNPJ RAIZ formatado
//	 */
//	public static String getCnpjRaizFormatado(Long value) {
//		
//		if (value != null) {
//			String sTemp = String.valueOf(value);
//			sTemp = StringUtils.leftPad(sTemp, 8, "0");
//			StringBuilder sb = new StringBuilder();
//			sb.append(sTemp.substring(0, 2));
//			sb.append(Constants.PONTO);
//			sb.append(sTemp.substring(2, 5));
//			sb.append(Constants.PONTO);
//			sb.append(sTemp.substring(5, 8));
//			return sb.toString();
//		}
//		return null;
//	}
	
	
	public static String stringToJsonString(String content) {
		
		String message = content;
		JSONObject json = new JSONObject();

		if (content!=null) {

			try {
				
				Pattern validationReportPattern = Pattern.compile("(\\[\\{.*}])");
				Matcher validationReportMatcher = validationReportPattern.matcher(content);
				
				if (validationReportMatcher.find()){
					
					message = validationReportMatcher.group(1);
					json.getJSONObject(message);					
					message = json.toString(4);
					
				} else if (StringUtils.startsWith(content, "JSON parse error")) {

					json.put("result", "JSON parse error: "+HttpStatus.NOT_ACCEPTABLE.getReasonPhrase());
					json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());
					message = json.toString(4);
					
				} else {
					
					json.put("result", HttpStatus.SERVICE_UNAVAILABLE.getReasonPhrase());
					json.put("httpCode", HttpStatus.SERVICE_UNAVAILABLE.value());
					message = json.toString(4);
					
				}

			} catch (JSONException e) {
				//e.printStackTrace();
			}
		}
		return message;
	}

	/**
	 * Retorna o valor do cabeçalho 'X-Forwarded-For' ou, na ausência deste, da
	 * propriedade remoteAddr do objeto HttpServletRequest, uma vez que o valor
	 * deste último será o IP do último proxy pela qual a requisição passou, e não
	 * necessariamente o IP do cliente.
	 * 
	 * @param request
	 * @return
	 */
	public static String getIp(HttpServletRequest request) {
		if (request.getHeader("X-Forwarded-For") != null) {
			return request.getHeader("X-Forwarded-For");
		} else {
			return request.getRemoteAddr();
		}
	}

	/**
	 * Monta e devolve um objeto do tipo {@link Response}, com code 200 e status
	 * "ok".
	 * 
	 * @param <T>
	 * @param result
	 * @param mensagens
	 * @return
	 */
	public static <T> Response<T> montaResponseOk(@Nullable T result, @Nullable List<String> mensagens) {
		Response<T> response = new Response<>();
		response.setCode(HttpStatus.OK.value());
		response.setStatus(HttpStatus.OK.getReasonPhrase());
		response.setMessages(mensagens);
		response.setResult(result);
		return response;
	}

	/**
	 * Monta e devolve um objeto do tipo {@link Response}, com code 200 e status
	 * "ok".
	 * 
	 * @param <T>
	 * @param result
	 * @param mensagens
	 * @return
	 */
	public static <T> Response<List<T>> montaResponseOk(@Nullable List<T> result, @Nullable List<String> mensagens) {
		Response<List<T>> response = new Response<>();
		response.setCode(HttpStatus.OK.value());
		response.setStatus(HttpStatus.OK.getReasonPhrase());
		response.setMessages(mensagens);
		response.setResult(result);
		return response;
	}

	/**
	 * Monta e devolve um objeto do tipo {@link Response}, com code 200 e status
	 * "ok".
	 * 
	 * @param <T>
	 * @return
	 */
	public static <T> Response<T> montaResponseOk() {
		Response<T> response = new Response<>();
		response.setCode(HttpStatus.OK.value());
		response.setStatus(HttpStatus.OK.getReasonPhrase());
		return response;
	}

}
