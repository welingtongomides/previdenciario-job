package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "moedaTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class MoedaTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private short idMoeda;
	private String sgMoeda;
	private String teMoeda;
	private BigDecimal vlMoeda;
	private String dtInicVali;
	private String dtFimVali;
	private String dtCompetencia;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + getIdMoeda();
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
		MoedaTO other = (MoedaTO) obj;

		return (getIdMoeda() == other.getIdMoeda());
	}

	public void setIdMoeda(short idMoeda) {
		this.idMoeda = idMoeda;
	}

	public short getIdMoeda() {
		return this.idMoeda;
	}

	public void setSgMoeda(String sgMoeda) {
		this.sgMoeda = sgMoeda;
	}

	public String getSgMoeda() {
		return this.sgMoeda;
	}

	public void setTeMoeda(String teMoeda) {
		this.teMoeda = teMoeda;
	}

	public String getTeMoeda() {
		return this.teMoeda;
	}

	public void setVlMoeda(BigDecimal vlMoeda) {
		this.vlMoeda = vlMoeda;
	}

	public BigDecimal getVlMoeda() {
		return this.vlMoeda;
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

	public void setDtCompetencia(String dtCompetencia) {
		this.dtCompetencia = dtCompetencia;
	}

	public String getDtCompetencia() {
		return this.dtCompetencia;
	}
}
