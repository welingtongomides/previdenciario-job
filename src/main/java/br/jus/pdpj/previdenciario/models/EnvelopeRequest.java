package br.jus.pdpj.previdenciario.models;

import java.io.Serializable;

import javax.validation.constraints.PositiveOrZero;

/**
 * 
 * @author Murillo Pontes
 *
 * @param <T>
 */
public class EnvelopeRequest<T extends Serializable> extends Envelope<T> {

	@PositiveOrZero
	private long timeout = 10_000L;

	public EnvelopeRequest() {
	}

	public EnvelopeRequest(T input) {
		super(input);
	}

	public long getTimeout() {
		return timeout;
	}

	public void setTimeout(long timeout) {
		this.timeout = timeout;
	}
}
