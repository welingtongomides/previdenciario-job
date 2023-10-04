package br.jus.pdpj.previdenciario.models;

import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.util.MultiValueMap;

import io.swagger.annotations.ApiModelProperty;

/**
 * 
 * @author Murillo Pontes
 *
 * @param <T>
 */
public class EnvelopeResponse<T> extends Envelope<T> {

	@ApiModelProperty(value = "HTTP response status code")
	private Integer code;
	
	@ApiModelProperty(value = "Status response")
	private Boolean error;
	
	@ApiModelProperty(value = "HTTP response status")
	private String message;

	public EnvelopeResponse(MultiValueMap<String, String> headers, T body, Integer code) {
		super(body, headers);
		setSuccess(code, HttpStatus.valueOf(code).getReasonPhrase());
	}

	public EnvelopeResponse(MultiValueMap<String, String> headers, T body, Integer code, String message) {
		super(body, headers);
		setSuccess(code, message);
	}

	public EnvelopeResponse(T body, Integer code) {
		super(body);
		setSuccess(code, HttpStatus.valueOf(code).getReasonPhrase());
	}

	public EnvelopeResponse(T body, Integer code, String message) {
		super(body);
		setSuccess(code, message);
	}

	public EnvelopeResponse(MultiValueMap<String, String> headers, Integer code, String message) {
		super(headers);
		setError(code, message);
	}

	public EnvelopeResponse(Integer code, String message) {
		setError(code, message);
	}

	public EnvelopeResponse(MultiValueMap<String, String> headers, Exception ex) {
		super(headers);
		setError(500, ex.getMessage());
	}

	public EnvelopeResponse(Exception ex) {
		setError(500, ex.getMessage());
	}

	public EnvelopeResponse(MultiValueMap<String, String> headers, T body) {
		super(body, headers);
		setSuccess(HttpStatus.OK.value(), HttpStatus.OK.getReasonPhrase());
	}

	public EnvelopeResponse(T body) {
		super(body);
		setSuccess(HttpStatus.OK.value(), HttpStatus.OK.getReasonPhrase());
	}

	public EnvelopeResponse() {
	}

	private void setSuccess(Integer code, String message) {
		setCode(code);
		setMessage(message);
		setError(false);
	}

	private void setError(Integer code, String message) {
		setBody(null);
		setCode(code);
		setMessage(message);
		setError(true);
	}

	public Integer getCode() {
		return code;
	}

	public void setCode(Integer code) {
		this.code = code;
	}

	public Boolean getError() {
		return error;
	}

	public void setError(Boolean error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		EnvelopeResponse<?> that = (EnvelopeResponse<?>) o;
		return Objects.equals(code, that.code) && Objects.equals(error, that.error)
				&& Objects.equals(message, that.message);
	}

	@Override
	public int hashCode() {
		return Objects.hash(code, error, message);
	}

	@Override
	public String toString() {
		return "EnvelopeResponse{" + "code=" + code + ", error=" + error + ", message='" + message + '\'' + '}';
	}
}
