package br.jus.pdpj.previdenciario.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import feign.Response;
import feign.codec.ErrorDecoder;

public class DataprevClientErrorDecoder implements ErrorDecoder {

	private final ErrorDecoder defaultErrorDecoder = new Default();
	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public Exception decode(String methodKey, Response response) {

		switch (response.status()) {

			case 400: {
				logger.error("Status code " + response.status() + ", methodKey = " + methodKey);
			}
			
			case 404: {
				logger.error("Error took place when using Feign client to send HTTP Request. Status code " + response.status() + ", methodKey = " + methodKey);
				return new ResponseStatusException( HttpStatus.valueOf(response.status()), "<You can add error message description here>"); 
			}
			
			case 500: {
				logger.error("Error took place when using Feign client to send HTTP Request. Status code " + response.status() + ", methodKey = " + methodKey);
				return new ResponseStatusException( HttpStatus.SERVICE_UNAVAILABLE, "O serviço temporariamente indisponível"); 
			}
			
			default:
				return defaultErrorDecoder.decode(methodKey, response);
		} 


	}
}