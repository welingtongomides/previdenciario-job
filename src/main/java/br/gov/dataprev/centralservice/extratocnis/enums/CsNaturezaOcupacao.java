package br.gov.dataprev.centralservice.extratocnis.enums;

//import br.gov.dataprev.formdin.anotacoes.client.MetaDado;

public enum CsNaturezaOcupacao {

								URBANO((byte) 1, "Urbana"),
								RURAL((byte) 2, "Rural"),
								NAO_INFORMADO((byte) 3, "Não Identificado");

	private final Byte codigo;

	private final String descricao;

	private CsNaturezaOcupacao(Byte codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static CsNaturezaOcupacao valueOf(Byte codigo) {
		for (CsNaturezaOcupacao tipo : values()) {
			if (tipo.getCodigo().equals(codigo)) {
				return tipo;
			}
		}
		return null;
	}

	//@MetaDado(descricao = "Código")
	public Byte getCodigo() {
		return codigo;
	}

	//@MetaDado(descricao = "Descrição")
	public String getDescricao() {
		return descricao;
	}

	/**
	 * @see java.lang.Enum#toString()
	 */
	@Override
	public String toString() {
		return descricao;
	}

}
