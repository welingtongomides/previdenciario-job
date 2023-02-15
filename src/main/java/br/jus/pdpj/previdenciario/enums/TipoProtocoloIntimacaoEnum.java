package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoProtocoloIntimacaoEnum {

	PDPJ("PDPJ"),

	DATA_PREV("DATA_PREV");

	private String value;

	TipoProtocoloIntimacaoEnum(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static TipoProtocoloIntimacaoEnum fromValue(String text) {
		for (TipoProtocoloIntimacaoEnum b : TipoProtocoloIntimacaoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
