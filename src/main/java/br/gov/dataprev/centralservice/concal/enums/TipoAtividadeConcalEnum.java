package br.gov.dataprev.centralservice.concal.enums;

/**
 * Enum para representar o Tipo de Atividade para cada vínculo retornado pelo serviço do Carta de Concessão e Memória de
 * Cálculo Beneficiário (CONCAL).
 */
// FIXME local para enums
public enum TipoAtividadeConcalEnum {
										UNICA("Única"),
										MULTIPLA("Múltipla");

	private String descricao;

	private TipoAtividadeConcalEnum(String descricao) {
		this.descricao = descricao;
	}

	// FIXME externalizar Enums
	// @MetaDado(descricao = "Tipo de Atividade")
	public String getDescricao() {
		return descricao;
	}

}
