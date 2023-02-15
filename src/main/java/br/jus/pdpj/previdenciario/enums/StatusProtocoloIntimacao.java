package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Status da intimação judicial.
 */

public enum StatusProtocoloIntimacao {

	RECEBIDA("RECEBIDA"),

	ORDEM_CUMPRIDA("ORDEM_CUMPRIDA"),

	RESPONDIDA_COM_JUSTIFICATIVA("RESPONDIDA_COM_JUSTIFICATIVA");

	private String value;

	StatusProtocoloIntimacao(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static StatusProtocoloIntimacao fromValue(String text) {
		for (StatusProtocoloIntimacao b : StatusProtocoloIntimacao.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
