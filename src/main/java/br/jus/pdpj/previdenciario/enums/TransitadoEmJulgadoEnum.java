package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TransitadoEmJulgadoEnum {

	SIM("SIM"),

	NAO("NAO");

	private String value;

	TransitadoEmJulgadoEnum(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static TransitadoEmJulgadoEnum fromValue(String text) {
		for (TransitadoEmJulgadoEnum b : TransitadoEmJulgadoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
