package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RespostaConcalTO
 */
@Validated

public class RespostaConcalTO {
	
	@JsonProperty("beneficioPosReforma2019")
	private Boolean beneficioPosReforma2019 = null;

	@JsonProperty("cabecalhoConcalTO")
	private CabecalhoConcalTO cabecalhoConcalTO = null;

	@JsonProperty("detalheConcalTO")
	private DetalheConcalTO detalheConcalTO = null;

	@JsonProperty("erro")
	private String erro = null;

	public RespostaConcalTO beneficioPosReforma2019(Boolean beneficioPosReforma2019) {
		this.beneficioPosReforma2019 = beneficioPosReforma2019;
		return this;
	}

	/**
	 * Get beneficioPosReforma2019
	 * 
	 * @return beneficioPosReforma2019
	 **/
	@ApiModelProperty(value = "")

	public Boolean isBeneficioPosReforma2019() {
		return beneficioPosReforma2019;
	}

	public Boolean getBeneficioPosReforma2019() {
		return beneficioPosReforma2019;
	}

	public void setBeneficioPosReforma2019(Boolean beneficioPosReforma2019) {
		this.beneficioPosReforma2019 = beneficioPosReforma2019;
	}

	public RespostaConcalTO cabecalhoConcalTO(CabecalhoConcalTO cabecalhoConcalTO) {
		this.cabecalhoConcalTO = cabecalhoConcalTO;
		return this;
	}

	/**
	 * Get cabecalhoConcalTO
	 * 
	 * @return cabecalhoConcalTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public CabecalhoConcalTO getCabecalhoConcalTO() {
		return cabecalhoConcalTO;
	}

	public void setCabecalhoConcalTO(CabecalhoConcalTO cabecalhoConcalTO) {
		this.cabecalhoConcalTO = cabecalhoConcalTO;
	}

	public RespostaConcalTO detalheConcalTO(DetalheConcalTO detalheConcalTO) {
		this.detalheConcalTO = detalheConcalTO;
		return this;
	}

	/**
	 * Get detalheConcalTO
	 * 
	 * @return detalheConcalTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public DetalheConcalTO getDetalheConcalTO() {
		return detalheConcalTO;
	}

	public void setDetalheConcalTO(DetalheConcalTO detalheConcalTO) {
		this.detalheConcalTO = detalheConcalTO;
	}

	public RespostaConcalTO erro(String erro) {
		this.erro = erro;
		return this;
	}

	/**
	 * Get erro
	 * 
	 * @return erro
	 **/
	@ApiModelProperty(value = "")

	public String getErro() {
		return erro;
	}

	public void setErro(String erro) {
		this.erro = erro;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RespostaConcalTO respostaConcalTO = (RespostaConcalTO) o;
		return Objects.equals(this.beneficioPosReforma2019, respostaConcalTO.beneficioPosReforma2019)
				&& Objects.equals(this.cabecalhoConcalTO, respostaConcalTO.cabecalhoConcalTO)
				&& Objects.equals(this.detalheConcalTO, respostaConcalTO.detalheConcalTO)
				&& Objects.equals(this.erro, respostaConcalTO.erro);
	}

	@Override
	public int hashCode() {
		return Objects.hash(beneficioPosReforma2019, cabecalhoConcalTO, detalheConcalTO, erro);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RespostaConcalTO {\n");

		sb.append("    beneficioPosReforma2019: ").append(toIndentedString(beneficioPosReforma2019)).append("\n");
		sb.append("    cabecalhoConcalTO: ").append(toIndentedString(cabecalhoConcalTO)).append("\n");
		sb.append("    detalheConcalTO: ").append(toIndentedString(detalheConcalTO)).append("\n");
		sb.append("    erro: ").append(toIndentedString(erro)).append("\n");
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
