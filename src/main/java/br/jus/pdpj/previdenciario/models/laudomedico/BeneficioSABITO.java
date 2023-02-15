package br.jus.pdpj.previdenciario.models.laudomedico;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * BeneficioSABITO
 */
@Validated
@Deprecated
public class BeneficioSABITO {
	@JsonProperty("dsBeneficio")
	private String dsBeneficio = null;

	public BeneficioSABITO dsBeneficio(String dsBeneficio) {
		this.dsBeneficio = dsBeneficio;
		return this;
	}

	/**
	 * Get dsBeneficio
	 * 
	 * @return dsBeneficio
	 **/
	@ApiModelProperty(value =  "")

	public String getDsBeneficio() {
		return dsBeneficio;
	}

	public void setDsBeneficio(String dsBeneficio) {
		this.dsBeneficio = dsBeneficio;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		BeneficioSABITO beneficioSABITO = (BeneficioSABITO) o;
		return Objects.equals(this.dsBeneficio, beneficioSABITO.dsBeneficio);
	}

	@Override
	public int hashCode() {
		return Objects.hash(dsBeneficio);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class BeneficioSABITO {\n");

		sb.append("    dsBeneficio: ").append(toIndentedString(dsBeneficio)).append("\n");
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
