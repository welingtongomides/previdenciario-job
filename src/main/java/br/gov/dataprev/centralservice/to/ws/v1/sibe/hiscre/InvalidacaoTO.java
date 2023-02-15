package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "invalidacaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class InvalidacaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idCredito;
	private Long dtCompetenciaCredito;
	private Long criterioInvalidacao;
	private Long origemInvalidacao;
	private String dtInicioPeriodo;
	private String dtFimPeriodo;
	private String dtSolicitacao;
	private Boolean motivoInvalidacao;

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

	public Long getCriterioInvalidacao() {
		return criterioInvalidacao;
	}

	public void setCriterioInvalidacao(Long criterioInvalidacao) {
		this.criterioInvalidacao = criterioInvalidacao;
	}

	public Long getOrigemInvalidacao() {
		return origemInvalidacao;
	}

	public void setOrigemInvalidacao(Long origemInvalidacao) {
		this.origemInvalidacao = origemInvalidacao;
	}

	public String getDtInicioPeriodo() {
		return dtInicioPeriodo;
	}

	public void setDtInicioPeriodo(String dtInicioPeriodo) {
		this.dtInicioPeriodo = dtInicioPeriodo;
	}

	public String getDtFimPeriodo() {
		return dtFimPeriodo;
	}

	public void setDtFimPeriodo(String dtFimPeriodo) {
		this.dtFimPeriodo = dtFimPeriodo;
	}

	public String getDtSolicitacao() {
		return dtSolicitacao;
	}

	public void setDtSolicitacao(String dtSolicitacao) {
		this.dtSolicitacao = dtSolicitacao;
	}

	public Boolean getMotivoInvalidacao() {
		return motivoInvalidacao;
	}

	public void setMotivoInvalidacao(Boolean motivoInvalidacao) {
		this.motivoInvalidacao = motivoInvalidacao;
	}

}
