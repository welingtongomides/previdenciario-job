package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Tipo do representante legal
 */
public enum TipoEnum {

	TUTOR("TUTOR"),

	CURADOR("CURADOR"),

	TUTOR_NATO("TUTOR_NATO"),

	TERMO_DE_GUARDA("TERMO_DE_GUARDA"),

	ADMINISTRADOR_PROVISORIO("ADMINISTRADOR_PROVISORIO");

	private String value;

	TipoEnum(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static TipoEnum fromValue(String text) {
		for (TipoEnum b : TipoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
