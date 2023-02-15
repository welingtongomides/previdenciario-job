package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Código do erro de validação.
 */
public enum CodigoEnum {

	VALOR_NAO_INFORMADO("VALOR_NAO_INFORMADO"), 
	VALOR_INVALIDO("VALOR_INVALIDO"), 
	ERRO_INTERNO("ERRO_INTERNO"),
	DADO_NAO_ENCONTRADO("DADO_NAO_ENCONTRADO");

	private String value;

	CodigoEnum(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static CodigoEnum fromValue(String text) {
		for (CodigoEnum b : CodigoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
