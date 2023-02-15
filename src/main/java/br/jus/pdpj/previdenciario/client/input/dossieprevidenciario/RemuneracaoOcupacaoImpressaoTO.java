package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RemuneracaoOcupacaoImpressaoTO
 */
@Validated

public class RemuneracaoOcupacaoImpressaoTO {
	@JsonProperty("remuneracaoOcupacaoTO1")
	private RemuneracaoOcupacaoTO remuneracaoOcupacaoTO1 = null;

	@JsonProperty("remuneracaoOcupacaoTO2")
	private RemuneracaoOcupacaoTO remuneracaoOcupacaoTO2 = null;

	@JsonProperty("remuneracaoOcupacaoTO3")
	private RemuneracaoOcupacaoTO remuneracaoOcupacaoTO3 = null;

	public RemuneracaoOcupacaoImpressaoTO remuneracaoOcupacaoTO1(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO1) {
		this.remuneracaoOcupacaoTO1 = remuneracaoOcupacaoTO1;
		return this;
	}

	public RemuneracaoOcupacaoImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public RemuneracaoOcupacaoImpressaoTO(List<RemuneracaoOcupacaoTO> listaRemuneracaoOcupacaoTO) {
		if (CollectionUtils.isEmpty(listaRemuneracaoOcupacaoTO)) {
			return;
		}
		setRemuneracaoOcupacaoTO1(listaRemuneracaoOcupacaoTO.get(0));
		if (listaRemuneracaoOcupacaoTO.size() > 1) {
			setRemuneracaoOcupacaoTO2(listaRemuneracaoOcupacaoTO.get(1));
			if (listaRemuneracaoOcupacaoTO.size() > 2) {
				setRemuneracaoOcupacaoTO3(listaRemuneracaoOcupacaoTO.get(2));
			}
		}
	}
	
	/**
	 * Get remuneracaoOcupacaoTO1
	 * 
	 * @return remuneracaoOcupacaoTO1
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public RemuneracaoOcupacaoTO getRemuneracaoOcupacaoTO1() {
		return remuneracaoOcupacaoTO1;
	}

	public void setRemuneracaoOcupacaoTO1(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO1) {
		this.remuneracaoOcupacaoTO1 = remuneracaoOcupacaoTO1;
	}

	public RemuneracaoOcupacaoImpressaoTO remuneracaoOcupacaoTO2(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO2) {
		this.remuneracaoOcupacaoTO2 = remuneracaoOcupacaoTO2;
		return this;
	}

	/**
	 * Get remuneracaoOcupacaoTO2
	 * 
	 * @return remuneracaoOcupacaoTO2
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public RemuneracaoOcupacaoTO getRemuneracaoOcupacaoTO2() {
		return remuneracaoOcupacaoTO2;
	}

	public void setRemuneracaoOcupacaoTO2(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO2) {
		this.remuneracaoOcupacaoTO2 = remuneracaoOcupacaoTO2;
	}

	public RemuneracaoOcupacaoImpressaoTO remuneracaoOcupacaoTO3(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO3) {
		this.remuneracaoOcupacaoTO3 = remuneracaoOcupacaoTO3;
		return this;
	}

	/**
	 * Get remuneracaoOcupacaoTO3
	 * 
	 * @return remuneracaoOcupacaoTO3
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public RemuneracaoOcupacaoTO getRemuneracaoOcupacaoTO3() {
		return remuneracaoOcupacaoTO3;
	}

	public void setRemuneracaoOcupacaoTO3(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO3) {
		this.remuneracaoOcupacaoTO3 = remuneracaoOcupacaoTO3;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RemuneracaoOcupacaoImpressaoTO remuneracaoOcupacaoImpressaoTO = (RemuneracaoOcupacaoImpressaoTO) o;
		return Objects.equals(this.remuneracaoOcupacaoTO1, remuneracaoOcupacaoImpressaoTO.remuneracaoOcupacaoTO1)
				&& Objects.equals(this.remuneracaoOcupacaoTO2, remuneracaoOcupacaoImpressaoTO.remuneracaoOcupacaoTO2)
				&& Objects.equals(this.remuneracaoOcupacaoTO3, remuneracaoOcupacaoImpressaoTO.remuneracaoOcupacaoTO3);
	}

	@Override
	public int hashCode() {
		return Objects.hash(remuneracaoOcupacaoTO1, remuneracaoOcupacaoTO2, remuneracaoOcupacaoTO3);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RemuneracaoOcupacaoImpressaoTO {\n");

		sb.append("    remuneracaoOcupacaoTO1: ").append(toIndentedString(remuneracaoOcupacaoTO1)).append("\n");
		sb.append("    remuneracaoOcupacaoTO2: ").append(toIndentedString(remuneracaoOcupacaoTO2)).append("\n");
		sb.append("    remuneracaoOcupacaoTO3: ").append(toIndentedString(remuneracaoOcupacaoTO3)).append("\n");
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
