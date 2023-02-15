package br.gov.dataprev.centralservice.bensibe.enums;

public enum EnumTipoSeguradoBensibe {
										TITULAR((short) 0),
										INSTITUIDOR((short) 1),
										INDEFERIDO((short) 2),
										REQUERIDO((short) 3);

	private Short codigo;

	private EnumTipoSeguradoBensibe(Short codigo) {
		this.codigo = codigo;
	}

	public Short getCodigo() {
		return codigo;
	}

	public static EnumTipoSeguradoBensibe findByCodigo(Short codigo) {
		for (EnumTipoSeguradoBensibe e : EnumTipoSeguradoBensibe.values()) {
			if (e.codigo.equals(codigo)) {
				return e;
			}
		}
		return null;
	}
}
