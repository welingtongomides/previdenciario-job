package br.jus.pdpj.previdenciario.enums;

public enum TipoDossieEnum {

	MEDICO(1, "MEDICO"), PREVIDENCIARIO(2, "PREVIDENCIARIO");

	private final Integer codigo;

	private final String desricao;

	private TipoDossieEnum(Integer codigo, String desricao) {
		this.codigo = codigo;
		this.desricao = desricao;
	}

	public Integer getCodigo() {
		return this.codigo;
	}

	public String getDesricao() {
		return desricao;
	}

	public static TipoDossieEnum fromCodigo(Integer codigo) {
		switch (codigo) {
		case 1:
			return TipoDossieEnum.PREVIDENCIARIO;
		default:
			throw new IllegalArgumentException("Codigo [" + codigo + "] não suportado.");
		}
	}
}
