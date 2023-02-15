package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Indicador de implantação padronizada do benefício. Se o valor for NAO,
 * indicará que a implantação tem peculiaridades que exigem análise
 * individualizada.
 */
public enum ImplantacaoPadraoEnum {

	SIM("SIM"),

	NAO("NAO");

	private String value;

	ImplantacaoPadraoEnum(String value) {
		this.value = value;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static ImplantacaoPadraoEnum fromValue(String text) {
		for (ImplantacaoPadraoEnum b : ImplantacaoPadraoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}
}
