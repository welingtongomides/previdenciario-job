package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class MunicipioTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private int idMunicipioPrev;
	private int nuMunicipioIBGE;
	private short nuMunicipioSERPRO;
	private String nmMunicipio;
	private int nuCEP;
	private int idMunicipioECT;
	private UnidadeFederacaoTO uf;
	private Boolean inNmMunicipioIgual;
	private Boolean inMap;
	private String dtInicVali;
	private int dtFimVali;
	private String nmRegiaoMetropolitana;
	private byte nuDDD;
	private int qtPopulacao;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + getIdMunicipioPrev();
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (super.getClass() != obj.getClass()) {
			return false;
		}
		MunicipioTO other = (MunicipioTO) obj;

		return (getIdMunicipioPrev() == other.getIdMunicipioPrev());
	}

	public void setIdMunicipioPrev(int idMunicipioPrev) {
		this.idMunicipioPrev = idMunicipioPrev;
	}

	public int getIdMunicipioPrev() {
		return this.idMunicipioPrev;
	}

	public void setNuMunicipioIBGE(int nuMunicipioIBGE) {
		this.nuMunicipioIBGE = nuMunicipioIBGE;
	}

	public int getNuMunicipioIBGE() {
		return this.nuMunicipioIBGE;
	}

	public void setNuMunicipioSERPRO(short nuMunicipioSERPRO) {
		this.nuMunicipioSERPRO = nuMunicipioSERPRO;
	}

	public short getNuMunicipioSERPRO() {
		return this.nuMunicipioSERPRO;
	}

	public void setNmMunicipio(String nmMunicipio) {
		this.nmMunicipio = nmMunicipio;
	}

	public String getNmMunicipio() {
		return this.nmMunicipio;
	}

	public void setIdMunicipioECT(int idMunicipioECT) {
		this.idMunicipioECT = idMunicipioECT;
	}

	public int getIdMunicipioECT() {
		return this.idMunicipioECT;
	}

	public void setInNmMunicipioIgual(Boolean inNmMunicipioIgual) {
		this.inNmMunicipioIgual = inNmMunicipioIgual;
	}

	public Boolean getInNmMunicipioIgual() {
		return this.inNmMunicipioIgual;
	}

	public void setInMap(Boolean inMap) {
		this.inMap = inMap;
	}

	public Boolean getInMap() {
		return this.inMap;
	}

	public void setNuDDD(byte nuDDD) {
		this.nuDDD = nuDDD;
	}

	public byte getNuDDD() {
		return this.nuDDD;
	}

	public void setQtPopulacao(int qtPopulacao) {
		this.qtPopulacao = qtPopulacao;
	}

	public int getQtPopulacao() {
		return this.qtPopulacao;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	public void setDtFimVali(int dtFimVali) {
		this.dtFimVali = dtFimVali;
	}

	public int getDtFimVali() {
		return this.dtFimVali;
	}

	public String getNmRegiaoMetropolitana() {
		return nmRegiaoMetropolitana;
	}

	public void setNmRegiaoMetropolitana(String nmRegiaoMetropolitana) {
		this.nmRegiaoMetropolitana = nmRegiaoMetropolitana;
	}

	public void setNuCEP(int nuCEP) {
		this.nuCEP = nuCEP;
	}

	public int getNuCEP() {
		return this.nuCEP;
	}

	public void setUf(UnidadeFederacaoTO uf) {
		this.uf = uf;
	}

	public UnidadeFederacaoTO getUf() {
		return this.uf;
	}

	// public RegiaoMetropolitanaTO getRegiaoMetropolitana() {
	// return this.regiaoMetropolitana;
	// }
	//
	// public void setRegiaoMetropolitana(RegiaoMetropolitanaTO regiaoMetropolitana)
	// {
	// this.regiaoMetropolitana = regiaoMetropolitana;
	// }
}
