package br.jus.pdpj.previdenciario.models.laudomedico;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RequerimentoSABITO
 */
@Validated
@Deprecated
public class RequerimentoSABITO {
	@JsonProperty("requerenteSABITO")
	private RequerenteSABITO requerenteSABITO = null;

	@JsonProperty("beneficioSABITO")
	private BeneficioSABITO beneficioSABITO = null;

	public RequerimentoSABITO requerenteSABITO(RequerenteSABITO requerenteSABITO) {
		this.requerenteSABITO = requerenteSABITO;
		return this;
	}

	/**
	 * Get requerenteSABITO
	 * 
	 * @return requerenteSABITO
	 **/
	@ApiModelProperty(value =  "")

	@Valid

	public RequerenteSABITO getRequerenteSABITO() {
		return requerenteSABITO;
	}

	public void setRequerenteSABITO(RequerenteSABITO requerenteSABITO) {
		this.requerenteSABITO = requerenteSABITO;
	}

	public RequerimentoSABITO beneficioSABITO(BeneficioSABITO beneficioSABITO) {
		this.beneficioSABITO = beneficioSABITO;
		return this;
	}

	/**
	 * Get beneficioSABITO
	 * 
	 * @return beneficioSABITO
	 **/
	@ApiModelProperty(value =  "")

	@Valid

	public BeneficioSABITO getBeneficioSABITO() {
		return beneficioSABITO;
	}

	public void setBeneficioSABITO(BeneficioSABITO beneficioSABITO) {
		this.beneficioSABITO = beneficioSABITO;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RequerimentoSABITO requerimentoSABITO = (RequerimentoSABITO) o;
		return Objects.equals(this.requerenteSABITO, requerimentoSABITO.requerenteSABITO)
				&& Objects.equals(this.beneficioSABITO, requerimentoSABITO.beneficioSABITO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requerenteSABITO, beneficioSABITO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RequerimentoSABITO {\n");

		sb.append("    requerenteSABITO: ").append(toIndentedString(requerenteSABITO)).append("\n");
		sb.append("    beneficioSABITO: ").append(toIndentedString(beneficioSABITO)).append("\n");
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
