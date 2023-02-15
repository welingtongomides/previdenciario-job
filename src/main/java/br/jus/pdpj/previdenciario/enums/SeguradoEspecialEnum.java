package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Indica que se trata de um segurado especial.
 */
public enum SeguradoEspecialEnum {

	SIM("SIM"),

	NAO("NAO");

	private String value;

	SeguradoEspecialEnum(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static SeguradoEspecialEnum fromValue(String text) {
		for (SeguradoEspecialEnum b : SeguradoEspecialEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
