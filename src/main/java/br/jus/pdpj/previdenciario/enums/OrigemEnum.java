package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Sigla identificadora da aplicação de origem da intimação judical.
 */
public enum OrigemEnum {

	PJE("PJE"),
	
	PDPJ("PDPJ"),

	EPROC_TRF2("EPROC_TRF2"),

	EPROC_TRF4("EPROC_TRF4"),

	EPROC_JFES("EPROC_JFES"),

	EPROC_JFRJ("EPROC_JFRJ"),

	EPROC_JFPR("EPROC_JFPR"),

	EPROC_JFRS("EPROC_JFRS"),

	EPROC_JFSC("EPROC_JFSC");

	private String value;

	OrigemEnum(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static OrigemEnum fromValue(String text) {
		for (OrigemEnum b : OrigemEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
