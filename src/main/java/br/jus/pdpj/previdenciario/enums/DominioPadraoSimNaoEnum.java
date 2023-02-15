package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Indicador de implantação padronizada do benefício. Se o valor for NAO,
 * indicará que a implantação tem peculiaridades que exigem análise
 * individualizada.
 */
public enum DominioPadraoSimNaoEnum {
	SIM("SIM"), NAO("NAO");

	private String value;

	DominioPadraoSimNaoEnum(String value) {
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
	public static DominioPadraoSimNaoEnum fromValue(String text) {
		for (DominioPadraoSimNaoEnum b : DominioPadraoSimNaoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}

}
