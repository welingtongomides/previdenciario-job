package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;

public class DependenteConcalTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String seq;
	private String nome;
	private String dtnasc;
	private String vinculo;
	private String dtexti;
	private String causa;

	public String getSeq() {
		return seq;
	}

	public void setSeq(String seq) {
		this.seq = seq;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDtnasc() {
		return dtnasc;
	}

	public void setDtnasc(String dtnasc) {
		this.dtnasc = dtnasc;
	}

	public String getVinculo() {
		return vinculo;
	}

	public void setVinculo(String vinculo) {
		this.vinculo = vinculo;
	}

	public String getDtexti() {
		return dtexti;
	}

	public void setDtexti(String dtexti) {
		this.dtexti = dtexti;
	}

	public String getCausa() {
		return causa;
	}

	public void setCausa(String causa) {
		this.causa = causa;
	}

}
