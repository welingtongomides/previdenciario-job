package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

public enum TipoStatusCredito {
	PAGO(0, "Pago"), NAO_PAGO(1, "Não Pago"), PROVISIONADO(2, "Provisionado"), NAO_PROVISIONADO(3, "Não Provisionado"),
	REJEITADO(4, "Rejeitado");

	private int tipo;
	private String nome;

	private TipoStatusCredito(int tipo, String nome) {
		this.tipo = tipo;
		this.nome = nome;
	}

	public int getTipo() {
		return this.tipo;
	}

	public String getNome() {
		return this.nome;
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

	public static TipoStatusCredito getTipoStatusCredito(int valor) {
		for (TipoStatusCredito tipoStatusCredito : values()) {
			if (tipoStatusCredito.tipo == valor) {
				return tipoStatusCredito;
			}
		}
		throw new IllegalArgumentException("TipoStatusCredito não encontrado: " + valor);
	}

	@Override
	public String toString() {
		return this.nome;
	}
}
