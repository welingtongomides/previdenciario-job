package br.jus.pdpj.previdenciario.exceptions;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;
import javax.validation.Path;

import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.hibernate.exception.GenericJDBCException;
import org.hibernate.validator.internal.engine.path.PathImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import br.jus.pdpj.starter.exceptions.BusinessException;
import feign.FeignException;
import feign.FeignException.FeignServerException;

@ControllerAdvice(value = {"br.jus.pdpj.previdenciario.controllers.intimacaojudicial"})
public class IntimacaoJudicialExceptionHandler {

	private Logger log = LoggerFactory.getLogger(this.getClass());
	private int status = 503;
	
	
	@ExceptionHandler(IllegalAccessException.class)
	public ResponseEntity<String> handlerIllegalAccessException(IllegalAccessException ex) throws JSONException {
		
		log.error("[" + ex.getClass().getName() + "]", ex);
		
		JSONObject json = new JSONObject();		

		Pattern validationReportPattern = Pattern.compile("/\\[(Arquivo de hash .+ ja existe no repositorio)\\]/");
		Matcher validationReportMatcher = validationReportPattern.matcher(ex.getLocalizedMessage());
		
		if (validationReportMatcher.find()){
			
			json.getJSONObject(validationReportMatcher.group(1));								
			
		} else if (StringUtils.contains(ex.getMessage(), "Arquivo de hash")) {

			json.put("result", HttpStatus.NOT_ACCEPTABLE.getReasonPhrase());
			json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());
			status = HttpStatus.NOT_ACCEPTABLE.value();
		}
		
		return new ResponseEntity<String>(json.toString(4), HttpStatus.valueOf(status));	
		
		
	}
	
	@ExceptionHandler(GenericJDBCException.class)
	public ResponseEntity<String> databaseExceptionHandler(HttpServletRequest req, GenericJDBCException ex) throws JSONException {

		log.error("[" + ex.getClass().getName() + "]", ex);
				
		JSONObject json = new JSONObject();		

		Pattern validationReportPattern = Pattern.compile("(\\[\\{.*}])");
		Matcher validationReportMatcher = validationReportPattern.matcher(ex.getMessage());
		String messageFromServer = ex.getLocalizedMessage();
		String message = "";

		if (validationReportMatcher.find()){
			
			messageFromServer = validationReportMatcher.group(1);
			json.getJSONObject(messageFromServer);					
			message = json.toString(4);
			
		} else if (StringUtils.startsWith(ex.getMessage(), "JSON parse error")) {

			json.put("result", "JSON parse error: "+HttpStatus.NOT_ACCEPTABLE.getReasonPhrase());
			json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());
			message = json.toString(4);
			status = HttpStatus.NOT_ACCEPTABLE.value();
			
			
		} else {
			
			json.put("result", "Não foi possível estabelecer uma conexão com o banco de dados");
			json.put("httpCode", HttpStatus.SERVICE_UNAVAILABLE.value());
			message = json.toString(4);			
		}
		
		return new ResponseEntity<String>(message, HttpStatus.valueOf(status));		
		
	}
	
	@ExceptionHandler(FeignException.class)
	public ResponseEntity<String>  dataprevExceptionHandler(HttpServletRequest req, FeignException ex) throws JSONException {
		
		log.error("[" + ex.getClass().getName() + "]", ex);
		
		JSONObject json = new JSONObject();
		JSONArray  array = new JSONArray();
		
		Pattern validationReportPattern = Pattern.compile("(\\[\\{.*}])");
		Matcher validationReportMatcher = validationReportPattern.matcher(ex.getMessage());
		String messageFromServer = ex.getLocalizedMessage();
		String message = "";
		
		if (validationReportMatcher.find()){
			
			messageFromServer = validationReportMatcher.group(1);
						
			array = new JSONArray(messageFromServer);
			
			try {
				
				JSONObject object = array.getJSONObject(0);
				JSONObject erro = object.getJSONObject("erro");
				json.put("result", erro.getString("mensagem"));
				
			} catch (Exception e) {
				json.put("result", array);
			}

			json.put("httpCode", ex.status());
			
			status = ex.status();
			
			message = json.toString(4);
			
		} else if (StringUtils.startsWith(ex.getMessage(), "JSON parse error")) {

			json.put("result", "JSON parse error: "+HttpStatus.NOT_ACCEPTABLE.getReasonPhrase());
			json.put("httpCode", status);
			message = json.toString(4);
			
		} else {
			
			json.put("result", "Serviço indisponivel no momento: "+ex.getLocalizedMessage());
			json.put("httpCode", status);
			message = json.toString(4);
			
		}
		
		return new ResponseEntity<String>(message, HttpStatus.valueOf(status));		
		
	}

	@ExceptionHandler(FeignServerException.class)
	public ResponseEntity<String>  dataprevExceptionHandler(HttpServletRequest req, FeignServerException ex) throws JSONException {

		log.error("[" + ex.getClass().getName() + "]", ex);
		
		JSONObject json = new JSONObject();

		Pattern validationReportPattern = Pattern.compile("(\\[\\{.*}])");
		Matcher validationReportMatcher = validationReportPattern.matcher(ex.getMessage());
		String messageFromServer = ex.getLocalizedMessage();
		String message = "";
		
		

		if (validationReportMatcher.find()){
			
			messageFromServer = validationReportMatcher.group(1);
			json.getJSONObject(messageFromServer);					
			message = json.toString(4);
			
		} else if (StringUtils.startsWith(ex.getMessage(), "JSON parse error")) {

			json.put("result", "JSON parse error: "+HttpStatus.NOT_ACCEPTABLE.getReasonPhrase());
			json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());
			message = json.toString(4);
			status = HttpStatus.NOT_ACCEPTABLE.value();
			
		} else {
			
			json.put("result", "Serviço indisponivel no momento: "+ex.getLocalizedMessage());
			json.put("httpCode", HttpStatus.SERVICE_UNAVAILABLE.value());
			message = json.toString(4);
			status = HttpStatus.SERVICE_UNAVAILABLE.value();
			
		}
		
		return new ResponseEntity<String>(message, HttpStatus.valueOf(status));		
		
	}


	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<String> defaultErrorHandler(HttpServletRequest req, HttpMessageNotReadableException ex) throws JSONException {

		JSONObject json = new JSONObject();

		Pattern validationReportPattern = Pattern.compile("(\\[\\{.*}])");
		Matcher validationReportMatcher = validationReportPattern.matcher(ex.getMessage());
		String messageFromServer = ex.getLocalizedMessage();
		String message = "";

		if (validationReportMatcher.find()){
			
			messageFromServer = validationReportMatcher.group(1);
			json.getJSONObject(messageFromServer);					
			message = json.toString(4);
			
		} else if (StringUtils.startsWith(ex.getMessage(), "JSON parse error")) {

			json.put("result", "A JSON parse error: "+HttpStatus.NOT_ACCEPTABLE.getReasonPhrase());
			json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());
			message = json.toString(4);
			status = HttpStatus.NOT_ACCEPTABLE.value();
			
		} else {
			
			json.put("result", "Serviço indisponivel no momento: "+ex.getLocalizedMessage());
			json.put("httpCode", HttpStatus.SERVICE_UNAVAILABLE.value());
			message = json.toString(4);
			status = HttpStatus.SERVICE_UNAVAILABLE.value();
			
		}
		
		return new ResponseEntity<String>(message, HttpStatus.valueOf(status));		

	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> defaultErrorHandler(HttpServletRequest req, 
			Exception ex) throws JSONException {
		log.error("[" + ex.getClass().getName() + "]", ex);

		JSONObject json = new JSONObject();	
		Pattern validationReportPattern = Pattern.compile("(\\[\\{.*}])");
		Matcher validationReportMatcher = validationReportPattern.matcher(ex.getMessage());
		String messageFromServer = ex.getLocalizedMessage();
		String message = ""; 

		if (validationReportMatcher.find()){
			
			messageFromServer = validationReportMatcher.group(1);
			
			json.put("result", ex.getCause().getLocalizedMessage());
			json.put("httpCode", status);
			json.getJSONObject(messageFromServer);
			message = json.toString(4);
						
		} else {
			json.put("result", messageFromServer);
			json.put("httpCode", status);
			message = json.toString(4);
		}
		
		return new ResponseEntity<>(message, HttpStatus.valueOf(status));
	
	}

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<Object> businessExceptionHandler(final BusinessException ex,
			final WebRequest request) {
		
		log.error("[" + ex.getClass().getName() + "]", ex);
		
		JSONObject json = new JSONObject();	
		String messagem = "";
		
		try {
			
			json.put("result", ex.getMessage());
			json.put("httpCode", HttpStatus.BAD_REQUEST.value());
			messagem = json.toString(4);
			status = HttpStatus.BAD_REQUEST.value();
			
		} catch (Exception e) {}
		
		return new ResponseEntity<>(messagem, HttpStatus.valueOf(status));
		
	}

	@ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<String> handleValidationExceptions(
			MethodArgumentNotValidException ex) throws JSONException, JsonMappingException, JsonProcessingException {

		/*
		 * Captura a primeira campo vaidado com erro e retorna pra tela.
		 * {
		 *   "result": [
		 *    		{
		 *             "field": "cpf",
		 *             "error": "Número do CPF a ser consultado não pode ser nulo ou vazio."
		 *    		},  
		 *    ],
		 *    "httpCode": 406
		 *    }
		 */
//		String firstErrorMessage = "";		 
//		Optional<ObjectError> firstError = ex.getBindingResult().getAllErrors().stream().findFirst();
//
//		if (firstError.isPresent()) {
//			firstErrorMessage = firstError.get().getDefaultMessage();
//		}
//		JSONObject json = new JSONObject();
//		json.put("result", firstErrorMessage);
//		json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());


		/* Valida e retona um objeto com os erros
		 * {
		 *   "result": 
		 *        {             
		 *           "cpf": "Número do CPF a ser consultado não pode ser nulo ou vazio.".
		 *           "origem": "A Origem informada é inválida."
		 *   	   },
		 *    "httpCode": 406
		 *  }
		 */
		JSONObject json = new JSONObject();
		JSONArray  array = new JSONArray();
		JSONObject item = new JSONObject();
		ex.getBindingResult().getAllErrors().forEach((error) -> {	    	
			try {
				item.put(((FieldError) error).getField(), error.getDefaultMessage());
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		array.put(item);
		json.put("result", array);
		json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());
		status = HttpStatus.NOT_ACCEPTABLE.value();

		/* Apreentando mensagem de erro de campos obrigatorios ou incorretos
		 * {
		 *   "result": [
		 *    		{
		 *             "field": "cpf",
		 *             "error": "Número do CPF a ser consultado não pode ser nulo ou vazio."
		 *    		},
		 *    		{
		 *             "field": "origem",
		 *             "error": "A Origem informada é inválida."
		 *    		},    
		 *    ],
		 *    "httpCode": 406
		 *    }
		 */
		//		List<Map<String, String>> errors = new ArrayList<>();
		//
		//		ex.getBindingResult().getAllErrors().forEach((error) -> {
		//			Map<String, String> transformedError = new HashMap<>();
		//
		//			String fieldName = ((FieldError) error).getField();
		//			transformedError.put("field", fieldName);
		//			transformedError.put("error", error.getDefaultMessage());
		//			errors.add(transformedError);
		//		});
		//		JSONObject json = new JSONObject();
		//		json.put("result", errors);
		//		json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());

		return new ResponseEntity<String>(json.toString(), HttpStatus.valueOf(status));

	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Object> handleConstraintViolation(ConstraintViolationException ex, WebRequest request)
			throws JSONException, JsonMappingException, JsonProcessingException {


		JSONObject json = new JSONObject();
		JSONObject item = new JSONObject();
		ex.getConstraintViolations().forEach((error) -> {	    	
			try {
				item.accumulate(getCampoValidado(error.getPropertyPath()), error.getMessage());
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		json.put("result", item);
		json.put("httpCode", HttpStatus.NOT_ACCEPTABLE.value());
		status = HttpStatus.NOT_ACCEPTABLE.value();

		return new ResponseEntity<>(json.toString(4), HttpStatus.valueOf(status));
	}

	private String getCampoValidado(Path fieldPath) {
		PathImpl pathImpl = (PathImpl) fieldPath;
		return pathImpl.getLeafNode().toString();
	}


}
