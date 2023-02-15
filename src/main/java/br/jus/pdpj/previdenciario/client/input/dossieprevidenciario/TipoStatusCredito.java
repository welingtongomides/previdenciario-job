package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets TipoStatusCredito
 */
public enum TipoStatusCredito {

	PAGO("Pago"),

	N_O_PAGO("Não Pago"),

	PROVISIONADO("Provisionado"),

	N_O_PROVISIONADO("Não Provisionado"),

	REJEITADO("Rejeitado");

	private int tipo;
	private String nome;

	private String value;

	TipoStatusCredito(String value) {
		this.value = value;
	}

	public String getNomeVisualizacao() {
		switch (this.tipo) {
		case 0:
			return "Pago";
		case 1:
			return "Não Pago";
		case 2:
			return "Provisionado";
		case 3:
			return "Não Provisionado";
		case 4:
			return "Rejeitado";
		default:
			return "";
		}
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static TipoStatusCredito fromValue(String text) {
		for (TipoStatusCredito b : TipoStatusCredito.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}

}

