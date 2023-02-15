package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "unidadeFederacaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class UnidadeFederacaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private byte idUFPrev;
	private byte nuUFIBGE;
	private String nmUF;
	private String sgUF;
	private byte csTipoUF;
	private MunicipioTO capital;
	private String dtInicVali;
	private String dtFimVali;
	private byte csRegiaoGeograficaIBGE;
	private byte csRegiaoGeograficaINSS;

	// private UnidadeOrganicaSRPTO regiaoFiscal;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + getIdUFPrev();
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
		if (!(obj.getClass() == this.getClass())) {
			return false;
		}
		UnidadeFederacaoTO other = (UnidadeFederacaoTO) obj;

		return (getIdUFPrev() == other.getIdUFPrev());
	}

	public void setIdUFPrev(byte idUFPrev) {
		this.idUFPrev = idUFPrev;
	}

	public byte getIdUFPrev() {
		return this.idUFPrev;
	}

	public void setNuUFIBGE(byte nuUFIBGE) {
		this.nuUFIBGE = nuUFIBGE;
	}

	public byte getNuUFIBGE() {
		return this.nuUFIBGE;
	}

	public void setNmUF(String nmUF) {
		this.nmUF = nmUF;
	}

	public String getNmUF() {
		return this.nmUF;
	}

	public void setSgUF(String sgUF) {
		this.sgUF = sgUF;
	}

	public String getSgUF() {
		return this.sgUF;
	}

	public void setCsTipoUF(byte csTipoUF) {
		this.csTipoUF = csTipoUF;
	}

	public byte getCsTipoUF() {
		return this.csTipoUF;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	public void setDtFimVali(String dtFimVali) {
		this.dtFimVali = dtFimVali;
	}

	public String getDtFimVali() {
		return this.dtFimVali;
	}

	public void setCsRegiaoGeograficaIBGE(byte csRegiaoGeograficaIBGE) {
		this.csRegiaoGeograficaIBGE = csRegiaoGeograficaIBGE;
	}

	public byte getCsRegiaoGeograficaIBGE() {
		return this.csRegiaoGeograficaIBGE;
	}

	public void setCsRegiaoGeograficaINSS(byte csRegiaoGeograficaINSS) {
		this.csRegiaoGeograficaINSS = csRegiaoGeograficaINSS;
	}

	public byte getCsRegiaoGeograficaINSS() {
		return this.csRegiaoGeograficaINSS;
	}

	public void setCapital(MunicipioTO capital) {
		this.capital = capital;
	}

	public MunicipioTO getCapital() {
		return this.capital;
	}

	// public UnidadeOrganicaSRPTO getRegiaoFiscal() {
	// return this.regiaoFiscal;
	// }
	//
	// public void setRegiaoFiscal(UnidadeOrganicaSRPTO regiaoFiscal) {
	// this.regiaoFiscal = regiaoFiscal;
	// }
}
