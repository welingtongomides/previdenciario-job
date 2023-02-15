package br.gov.dataprev.centralservice.cnis.pf.to;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

public class CartorioTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String nome;
	private String municipio;
	private String uf;

	public CartorioTO() {
		// Intencionalmente deixado em branco
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

}
