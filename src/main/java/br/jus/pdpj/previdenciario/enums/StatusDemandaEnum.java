package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Status da demanda judicial.
 */
public enum StatusDemandaEnum {
	RECEBIDA("RECEBIDA"),
	PROTOCOLADA("PROTOCOLADA"),
	ORDEM_CUMPRIDA("ORDEM_CUMPRIDA"),
	RESPONDIDA_COM_JUSTIFICATIVA("RESPONDIDA_COM_JUSTIFICATIVA");

	private String value;

	StatusDemandaEnum(String value) {
		this.value = value;
	}

	@JsonValue
	public String getValue() {
		return value;
	}

	@Override
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static StatusDemandaEnum fromValue(String text) {
		for (StatusDemandaEnum b : StatusDemandaEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}

}