package br.jus.pdpj.previdenciario.models.laudomedico;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RetornoDossieMedicoTO
 */
@Validated
@Deprecated
public class RetornoDossieMedicoTO {
	@JsonProperty("cabecalho")
	private CabecalhoTO cabecalho = null;

	@JsonProperty("processamentoTO")
	private ProcessamentoTO processamentoTO = null;

	@JsonProperty("dossieMedico")
	private DossieMedicoTO dossieMedico = null;

	public RetornoDossieMedicoTO cabecalho(CabecalhoTO cabecalho) {
		this.cabecalho = cabecalho;
		return this;
	}

	/**
	 * Get cabecalho
	 * 
	 * @return cabecalho
	 **/
	@ApiModelProperty(value =  "")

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
	@ApiModelProperty(value =  "")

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
	@ApiModelProperty(value =  "")

	@Valid

	public DossieMedicoTO getDossieMedico() {
		return dossieMedico;
	}

	public void setDossieMedico(DossieMedicoTO dossieMedico) {
		this.dossieMedico = dossieMedico;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RetornoDossieMedicoTO retornoDossieMedicoTO = (RetornoDossieMedicoTO) o;
		return Objects.equals(this.cabecalho, retornoDossieMedicoTO.cabecalho)
				&& Objects.equals(this.processamentoTO, retornoDossieMedicoTO.processamentoTO)
				&& Objects.equals(this.dossieMedico, retornoDossieMedicoTO.dossieMedico);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cabecalho, processamentoTO, dossieMedico);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RetornoDossieMedicoTO {\n");

		sb.append("    cabecalho: ").append(toIndentedString(cabecalho)).append("\n");
		sb.append("    processamentoTO: ").append(toIndentedString(processamentoTO)).append("\n");
		sb.append("    dossieMedico: ").append(toIndentedString(dossieMedico)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
