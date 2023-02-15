package br.gov.dataprev.centralservice.bensibe.enums;

public enum EnumTipoRetornoBensibe {
									EXISTE(1),
									MAIS_DE_30(2),
									NAO_EXISTE(9);

	private Integer codigo;

	private EnumTipoRetornoBensibe(Integer codigo) {
		this.codigo = codigo;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public static EnumTipoRetornoBensibe findByCodigo(Integer codigo) {
		for (EnumTipoRetornoBensibe e : EnumTipoRetornoBensibe.values()) {
			if (e.codigo.equals(codigo)) {
				return e;
			}
		}
		return null;
	}
}
