package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

@XmlRootElement(name = "rubricaCreditoTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RubricaCreditoTO implements Serializable, Comparable<RubricaCreditoTO> {

	private static final long serialVersionUID = 1L;

	private Long idCredito;
	private Long dtCompetenciaCredito;
	private Long codigoRubrica;
	private Long numSequencialRubrica;
	private BigDecimal valorRubrica;
	private CreditoTO creditoTO;
	@JsonProperty("rubricaTO")
	@JsonAlias("rubrica")
	private RubricaTO rubricaTO;

	public Long getIdCredito() {
		return idCredito;
	}

	public void setIdCredito(Long idCredito) {
		this.idCredito = idCredito;
	}

	public Long getDtCompetenciaCredito() {
		return dtCompetenciaCredito;
	}

	public void setDtCompetenciaCredito(Long dtCompetenciaCredito) {
		this.dtCompetenciaCredito = dtCompetenciaCredito;
	}

	public Long getCodigoRubrica() {
		return codigoRubrica;
	}

	public void setCodigoRubrica(Long codigoRubrica) {
		this.codigoRubrica = codigoRubrica;
	}

	public Long getNumSequencialRubrica() {
		return numSequencialRubrica;
	}

	public void setNumSequencialRubrica(Long numSequencialRubrica) {
		this.numSequencialRubrica = numSequencialRubrica;
	}

	public BigDecimal getValorRubrica() {
		return valorRubrica;
	}

	public void setValorRubrica(BigDecimal valorRubrica) {
		this.valorRubrica = valorRubrica;
	}

	public CreditoTO getCreditoTO() {
		return creditoTO;
	}

	public void setCreditoTO(CreditoTO credito) {
		this.creditoTO = credito;
	}

	public RubricaTO getRubricaTO() {
		return rubricaTO;
	}

	public void setRubricaTO(RubricaTO rubrica) {
		this.rubricaTO = rubrica;
	}

	@Override
	public int compareTo(RubricaCreditoTO o) {
		if (this.codigoRubrica == null) {
			if (o.getCodigoRubrica() == null) {
				return 0;
			} else {
				return -1;
			}
		} else if (o.getCodigoRubrica() == null) {
			return 1;
		}
		return this.codigoRubrica.compareTo(o.getCodigoRubrica());
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((codigoRubrica == null) ? 0 : codigoRubrica.hashCode());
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
		if (getClass() != obj.getClass()) {
			return false;
		}
		RubricaCreditoTO other = (RubricaCreditoTO) obj;
		if (codigoRubrica == null) {
			if (other.codigoRubrica != null) {
				return false;
			}
		} else if (!codigoRubrica.equals(other.codigoRubrica)) {
			return false;
		}
		return true;
	}

}
