package br.gov.dataprev.centralservice.extratocnis.enums;

//import br.gov.dataprev.formdin.anotacoes.client.MetaDado;

public enum CsRegimePrevidenciario {

									RPPS((byte) 1, "RPPS"),
									RGPS((byte) 2, "RGPS"),
									RPSE((byte) 3, "RPSE"),
									INDETERMINADO((byte) 0, "Indeterminado");

	private final Byte codigo;

	private final String descricao;

	private CsRegimePrevidenciario(Byte codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	/**
	 * @return o valor do atributo codigo
	 */
	//@MetaDado(descricao = "Código")
	public Byte getCodigo() {
		return codigo;
	}

	/**
	 * @return o valor do atributo descricao
	 */
	//@MetaDado(descricao = "Descrição")
	public String getDescricao() {
		return descricao;
	}

	public static CsRegimePrevidenciario valueOf(Byte codigo) {
		for (CsRegimePrevidenciario tipo : values()) {
			if (tipo.getCodigo().equals(codigo)) {
				return tipo;
			}
		}
		return null;
	}

	/**
	 * @see java.lang.Enum#toString()
	 */
	@Override
	public String toString() {
		return descricao;
	}

}
