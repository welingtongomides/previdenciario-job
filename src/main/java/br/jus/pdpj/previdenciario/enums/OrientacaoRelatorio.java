package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * orientação do relatorio
 */
public enum OrientacaoRelatorio {

	PORTRAIT("Blank_Portrait_A4"),

	LANDSCAPE("Blank_Landscape_A4");

	private String value;

	OrientacaoRelatorio(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static OrientacaoRelatorio fromValue(String text) {
		for (OrientacaoRelatorio b : OrientacaoRelatorio.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
