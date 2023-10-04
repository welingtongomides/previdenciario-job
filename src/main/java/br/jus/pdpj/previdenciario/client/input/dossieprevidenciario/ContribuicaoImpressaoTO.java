package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ContribuicaoImpressaoTO
 */
@Validated

public class ContribuicaoImpressaoTO {

	@JsonProperty("contribuicaoConsolidadaTO1")
	private ContribuicaoConsolidadaTO contribuicaoConsolidadaTO1 = null;

	@JsonProperty("contribuicaoConsolidadaTO2")
	private ContribuicaoConsolidadaTO contribuicaoConsolidadaTO2 = null;

	public ContribuicaoImpressaoTO contribuicaoConsolidadaTO1(ContribuicaoConsolidadaTO contribuicaoConsolidadaTO1) {
		this.contribuicaoConsolidadaTO1 = contribuicaoConsolidadaTO1;
		return this;
	}

	public ContribuicaoImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public ContribuicaoImpressaoTO(List<ContribuicaoConsolidadaTO> listaContribuicaoConsolidadaTO) {
		if (CollectionUtils.isEmpty(listaContribuicaoConsolidadaTO)) {
			return;
		}
		setContribuicaoConsolidadaTO1(listaContribuicaoConsolidadaTO.get(0));
		if (listaContribuicaoConsolidadaTO.size() > 1) {
			setContribuicaoConsolidadaTO2(listaContribuicaoConsolidadaTO.get(1));
		}
	}

	/**
	 * Get contribuicaoConsolidadaTO1
	 * 
	 * @return contribuicaoConsolidadaTO1
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public ContribuicaoConsolidadaTO getContribuicaoConsolidadaTO1() {
		return contribuicaoConsolidadaTO1;
	}

	public void setContribuicaoConsolidadaTO1(ContribuicaoConsolidadaTO contribuicaoConsolidadaTO1) {
		this.contribuicaoConsolidadaTO1 = contribuicaoConsolidadaTO1;
	}

	public ContribuicaoImpressaoTO contribuicaoConsolidadaTO2(ContribuicaoConsolidadaTO contribuicaoConsolidadaTO2) {
		this.contribuicaoConsolidadaTO2 = contribuicaoConsolidadaTO2;
		return this;
	}

	/**
	 * Get contribuicaoConsolidadaTO2
	 * 
	 * @return contribuicaoConsolidadaTO2
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ContribuicaoConsolidadaTO getContribuicaoConsolidadaTO2() {
		return contribuicaoConsolidadaTO2;
	}

	public void setContribuicaoConsolidadaTO2(ContribuicaoConsolidadaTO contribuicaoConsolidadaTO2) {
		this.contribuicaoConsolidadaTO2 = contribuicaoConsolidadaTO2;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ContribuicaoImpressaoTO contribuicaoImpressaoTO = (ContribuicaoImpressaoTO) o;
		return Objects.equals(this.contribuicaoConsolidadaTO1, contribuicaoImpressaoTO.contribuicaoConsolidadaTO1)
				&& Objects.equals(this.contribuicaoConsolidadaTO2, contribuicaoImpressaoTO.contribuicaoConsolidadaTO2);
	}

	@Override
	public int hashCode() {
		return Objects.hash(contribuicaoConsolidadaTO1, contribuicaoConsolidadaTO2);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ContribuicaoImpressaoTO {\n");

		sb.append("    contribuicaoConsolidadaTO1: ").append(toIndentedString(contribuicaoConsolidadaTO1)).append("\n");
		sb.append("    contribuicaoConsolidadaTO2: ").append(toIndentedString(contribuicaoConsolidadaTO2)).append("\n");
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
