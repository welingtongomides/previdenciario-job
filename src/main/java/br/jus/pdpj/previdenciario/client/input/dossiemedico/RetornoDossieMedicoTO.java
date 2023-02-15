package br.jus.pdpj.previdenciario.client.input.dossiemedico;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RetornoDossieMedicoTO
 */
@Validated
public class RetornoDossieMedicoTO {

	@JsonProperty("cabecalho")
	private CabecalhoTO cabecalho = null;

	@JsonProperty("processamentoTO")
	private ProcessamentoTO processamentoTO = null;

	@JsonProperty("dossieMedico")
	private DossieMedicoTO dossieMedico = null;

	@JsonProperty("dossieMedicoPDF")
	private String dossieMedicoPDF;

	public RetornoDossieMedicoTO cabecalho(CabecalhoTO cabecalho) {
		this.cabecalho = cabecalho;
		return this;
	}

	/**
	 * Get cabecalho
	 * 
	 * @return cabecalho
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public CabecalhoTO getCabecalho() {
		return cabecalho;
	}

	public void setCabecalho(CabecalhoTO cabecalho) {
		this.cabecalho = cabecalho;
	}

	public RetornoDossieMedicoTO processamentoTO(ProcessamentoTO processamentoTO) {
		this.processamentoTO = processamentoTO;
		return this;
	}

	/**
	 * Get processamentoTO
	 * 
	 * @return processamentoTO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public ProcessamentoTO getProcessamentoTO() {
		return processamentoTO;
	}

	public void setProcessamentoTO(ProcessamentoTO processamentoTO) {
		this.processamentoTO = processamentoTO;
	}

	public RetornoDossieMedicoTO dossieMedico(DossieMedicoTO dossieMedico) {
		this.dossieMedico = dossieMedico;
		return this;
	}

	/**
	 * Get dossieMedico
	 * 
	 * @return dossieMedico
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public DossieMedicoTO getDossieMedico() {
		return dossieMedico;
	}

	public void setDossieMedico(DossieMedicoTO dossieMedico) {
		this.dossieMedico = dossieMedico;
	}

	/**
	 * Get getDossieMedicoPDF
	 * 
	 * @return dossieMedico
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public String getDossieMedicoPDF() {
		return dossieMedicoPDF;
	}

	public void setDossieMedicoPDF(String dossieMedicoPDF) {
		this.dossieMedicoPDF = dossieMedicoPDF;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cabecalho, dossieMedico, dossieMedicoPDF, processamentoTO);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RetornoDossieMedicoTO other = (RetornoDossieMedicoTO) obj;
		return Objects.equals(cabecalho, other.cabecalho) && Objects.equals(dossieMedico, other.dossieMedico)
				&& Objects.equals(dossieMedicoPDF, other.dossieMedicoPDF)
				&& Objects.equals(processamentoTO, other.processamentoTO);
	}

	@Override
	public String toString() {
		return "RetornoDossieMedicoTO [cabecalho=" + cabecalho + ", processamentoTO=" + processamentoTO
				+ ", dossieMedico=" + dossieMedico + ", dossieMedicoPDF=" + dossieMedicoPDF + "]";
	}

}
