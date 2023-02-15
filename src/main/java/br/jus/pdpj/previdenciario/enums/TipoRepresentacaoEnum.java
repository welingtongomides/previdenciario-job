package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Tipo da representação do representante legal
 */
public enum TipoRepresentacaoEnum {
	
	REPRESENTANTE_LEGAL("REPRESENTANTE_LEGAL"), 
	PROCURADOR("PROCURADOR");

	private String value;

	TipoRepresentacaoEnum(String value) {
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
	public static TipoRepresentacaoEnum fromValue(String text) {
		for (TipoRepresentacaoEnum b : TipoRepresentacaoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
