package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Status da intimação judicial.
 */

public enum StatusProtocoloCumprimentoIntimacao {

	ORDEM_CUMPRIDA("ORDEM_CUMPRIDA"),

	RESPONDIDA_COM_JUSTIFICATIVA("RESPONDIDA_COM_JUSTIFICATIVA");

	private String value;

	StatusProtocoloCumprimentoIntimacao(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static StatusProtocoloCumprimentoIntimacao fromValue(String text) {
		for (StatusProtocoloCumprimentoIntimacao b : StatusProtocoloCumprimentoIntimacao.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
	
}
