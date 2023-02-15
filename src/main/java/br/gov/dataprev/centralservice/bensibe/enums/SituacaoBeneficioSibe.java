package br.gov.dataprev.centralservice.bensibe.enums;

public enum SituacaoBeneficioSibe {

									ATIVO("ATIVO"),
									CESSADO("CESSADO"),
									SUSPENSO("SUSPENSO"),
									INDEFERIDO("INDEFERIDO"),
									EM_EXIGENCIA("EM EXIGÊNCIA"),
									EM_ANALISE("EM ANÁLISE"),
									CANCELADO("CANCELADO"),
									DIREITO_RECONHECIDO("DIREITO RECONHECIDO"),
									DIREITO_NAO_RECONHECIDO("DIREITO NÃO RECONHECIDO"),
									DIREITO_RECONHECIDO_AGUARDANDO_INDICE("DIREITO RECONHECIDO - AGUARDANDO ÍNDICE");

	private String nome;

	private SituacaoBeneficioSibe(String nome) {
		this.nome = nome;
	}

	public String getNome() {
		return nome;
	}

}
