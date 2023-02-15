package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoRepresentanteEnum {
	TUTOR("TUTOR"), 
	CURADOR("CURADOR"), 
	TUTOR_NATO("TUTOR_NATO"), 
	TERMO_DE_GUARDA("TUTOR_DE_GUARDA"), 
	ADMINISTRADOR_PROVISORIO("ADMINISTRADOR_PROVISORIO");

	private String value;

	TipoRepresentanteEnum(String value) {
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
	public static TipoRepresentanteEnum fromValue(String text) {
		for (TipoRepresentanteEnum b : TipoRepresentanteEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
