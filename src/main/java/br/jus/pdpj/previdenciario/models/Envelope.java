package br.jus.pdpj.previdenciario.models;

import java.io.Serializable;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.lang.Nullable;
import org.springframework.util.MultiValueMap;

/**
 * 
 * @author Murillo Pontes
 *
 * @param <T>
 */
public abstract class Envelope<T> implements Serializable {

	@Nullable
	MultiValueMap<String, String> headers;
	@Valid
	private T body;

	public Envelope() {
	}

	public Envelope(@Nullable MultiValueMap<String, String> headers) {
		this.headers = headers;
	}

	public Envelope(@Valid @NotNull T body) {
		this.body = body;
	}

	public Envelope(T body, @Nullable MultiValueMap<String, String> headers) {
		this.body = body;
		this.headers = headers;
	}

	public T getBody() {
		return body;
	}

	public void setBody(T body) {
		this.body = body;
	}

	@Nullable
	public MultiValueMap<String, String> getHeaders() {
		return headers;
	}

	public void setHeaders(@Nullable MultiValueMap<String, String> headers) {
		this.headers = headers;
	}
}
