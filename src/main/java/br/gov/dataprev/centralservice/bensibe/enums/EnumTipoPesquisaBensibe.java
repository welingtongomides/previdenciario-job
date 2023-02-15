package br.gov.dataprev.centralservice.bensibe.enums;

public enum EnumTipoPesquisaBensibe {
										TITULAR_POR_NIT("1"),
										INSTITUIDOR_POR_NIT("2"),
										TITULAR_POR_CPF("3"),
										TITULAR_POR_FONETICO("4"),
										INSTITUIDOR_POR_FONETICO("5"),
										REQUERIDO_HABILITADO_POR_NIT("6");

	private String codigo;

	private EnumTipoPesquisaBensibe(String codigo) {
		this.codigo = codigo;
	}

	public String getCodigo() {
		return codigo;
	}

	public static EnumTipoPesquisaBensibe findByCodigo(String codigo) {
		for (EnumTipoPesquisaBensibe e : EnumTipoPesquisaBensibe.values()) {
			if (e.codigo.equals(codigo)) {
				return e;
			}
		}
		return null;
	}
}
