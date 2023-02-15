package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ContatoTO
 */
@Validated

public class ContatoTO {
	@JsonProperty("ddi")
	private Integer ddi = null;

	@JsonProperty("ddd")
	private Integer ddd = null;

	@JsonProperty("numero")
	private Long numero = null;

	public ContatoTO ddi(Integer ddi) {
		this.ddi = ddi;
		return this;
	}

	/**
	 * Get ddi
	 * 
	 * @return ddi
	 **/
	@ApiModelProperty(value = "")

	public Integer getDdi() {
		return ddi;
	}

	public void setDdi(Integer ddi) {
		this.ddi = ddi;
	}

	public ContatoTO ddd(Integer ddd) {
		this.ddd = ddd;
		return this;
	}

	/**
	 * Get ddd
	 * 
	 * @return ddd
	 **/
	@ApiModelProperty(value = "")

	public Integer getDdd() {
		return ddd;
	}

	public void setDdd(Integer ddd) {
		this.ddd = ddd;
	}

	public ContatoTO numero(Long numero) {
		this.numero = numero;
		return this;
	}

	/**
	 * Get numero
	 * 
	 * @return numero
	 **/
	@ApiModelProperty(value = "")

	public Long getNumero() {
		return numero;
	}

	public void setNumero(Long numero) {
		this.numero = numero;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ContatoTO contatoTO = (ContatoTO) o;
		return Objects.equals(this.ddi, contatoTO.ddi) && Objects.equals(this.ddd, contatoTO.ddd)
				&& Objects.equals(this.numero, contatoTO.numero);
	}

	@Override
	public int hashCode() {
		return Objects.hash(ddi, ddd, numero);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ContatoTO {\n");

		sb.append("    ddi: ").append(toIndentedString(ddi)).append("\n");
		sb.append("    ddd: ").append(toIndentedString(ddd)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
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
