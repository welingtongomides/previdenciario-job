package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * RetornoDossiePrevidenciarioTO
 */
@Validated
public class RetornoDossiePrevidenciarioTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	@JsonProperty("cabecalho")
	private CabecalhoTO cabecalho = null;

	@JsonProperty("processamentoTO")
	private ProcessamentoTO processamentoTO = null;

	@JsonProperty("dossiePrevidenciario")
	private DossiePrevidenciarioTO dossiePrevidenciario = null;

	public RetornoDossiePrevidenciarioTO cabecalho(CabecalhoTO cabecalho) {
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

	public RetornoDossiePrevidenciarioTO processamentoTO(ProcessamentoTO processamentoTO) {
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

	public RetornoDossiePrevidenciarioTO dossiePrevidenciario(DossiePrevidenciarioTO dossiePrevidenciario) {
		this.dossiePrevidenciario = dossiePrevidenciario;
		return this;
	}

	/**
	 * Get dossiePrevidenciario
	 * 
	 * @return dossiePrevidenciario
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public DossiePrevidenciarioTO getDossiePrevidenciario() {
		return dossiePrevidenciario;
	}

	public void setDossiePrevidenciario(DossiePrevidenciarioTO dossiePrevidenciario) {
		this.dossiePrevidenciario = dossiePrevidenciario;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RetornoDossiePrevidenciarioTO retornoDossiePrevidenciarioTO = (RetornoDossiePrevidenciarioTO) o;
		return Objects.equals(this.cabecalho, retornoDossiePrevidenciarioTO.cabecalho)
				&& Objects.equals(this.processamentoTO, retornoDossiePrevidenciarioTO.processamentoTO)
				&& Objects.equals(this.dossiePrevidenciario, retornoDossiePrevidenciarioTO.dossiePrevidenciario);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cabecalho, processamentoTO, dossiePrevidenciario);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RetornoDossiePrevidenciarioTO {\n");

		sb.append("    cabecalho: ").append(toIndentedString(cabecalho)).append("\n");
		sb.append("    processamentoTO: ").append(toIndentedString(processamentoTO)).append("\n");
		sb.append("    dossiePrevidenciario: ").append(toIndentedString(dossiePrevidenciario)).append("\n");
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
