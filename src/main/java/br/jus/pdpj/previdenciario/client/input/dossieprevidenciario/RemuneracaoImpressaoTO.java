package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * RemuneracaoImpressaoTO
 */
@Validated

public class RemuneracaoImpressaoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("remuneracaoTO1")
	private RemuneracaoTO remuneracaoTO1 = null;

	@JsonProperty("remuneracaoTO2")
	private RemuneracaoTO remuneracaoTO2 = null;

	@JsonProperty("remuneracaoTO3")
	private RemuneracaoTO remuneracaoTO3 = null;

	public RemuneracaoImpressaoTO remuneracaoTO1(RemuneracaoTO remuneracaoTO1) {
		this.remuneracaoTO1 = remuneracaoTO1;
		return this;
	}

	public RemuneracaoImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public RemuneracaoImpressaoTO(List<RemuneracaoTO> listaRemuneracaoTO) {
		if (CollectionUtils.isEmpty(listaRemuneracaoTO)) {
			return;
		}
		setRemuneracaoTO1(listaRemuneracaoTO.get(0));
		if (listaRemuneracaoTO.size() > 1) {
			setRemuneracaoTO2(listaRemuneracaoTO.get(1));
			if (listaRemuneracaoTO.size() > 2) {
				setRemuneracaoTO3(listaRemuneracaoTO.get(2));
			}
		}
	}

	/**
	 * Get remuneracaoTO1
	 * 
	 * @return remuneracaoTO1
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public RemuneracaoTO getRemuneracaoTO1() {
		return remuneracaoTO1;
	}

	public void setRemuneracaoTO1(RemuneracaoTO remuneracaoTO1) {
		this.remuneracaoTO1 = remuneracaoTO1;
	}

	public RemuneracaoImpressaoTO remuneracaoTO2(RemuneracaoTO remuneracaoTO2) {
		this.remuneracaoTO2 = remuneracaoTO2;
		return this;
	}

	/**
	 * Get remuneracaoTO2
	 * 
	 * @return remuneracaoTO2
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public RemuneracaoTO getRemuneracaoTO2() {
		return remuneracaoTO2;
	}

	public void setRemuneracaoTO2(RemuneracaoTO remuneracaoTO2) {
		this.remuneracaoTO2 = remuneracaoTO2;
	}

	public RemuneracaoImpressaoTO remuneracaoTO3(RemuneracaoTO remuneracaoTO3) {
		this.remuneracaoTO3 = remuneracaoTO3;
		return this;
	}

	/**
	 * Get remuneracaoTO3
	 * 
	 * @return remuneracaoTO3
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public RemuneracaoTO getRemuneracaoTO3() {
		return remuneracaoTO3;
	}

	public void setRemuneracaoTO3(RemuneracaoTO remuneracaoTO3) {
		this.remuneracaoTO3 = remuneracaoTO3;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RemuneracaoImpressaoTO remuneracaoImpressaoTO = (RemuneracaoImpressaoTO) o;
		return Objects.equals(this.remuneracaoTO1, remuneracaoImpressaoTO.remuneracaoTO1)
				&& Objects.equals(this.remuneracaoTO2, remuneracaoImpressaoTO.remuneracaoTO2)
				&& Objects.equals(this.remuneracaoTO3, remuneracaoImpressaoTO.remuneracaoTO3);
	}

	@Override
	public int hashCode() {
		return Objects.hash(remuneracaoTO1, remuneracaoTO2, remuneracaoTO3);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RemuneracaoImpressaoTO {\n");

		sb.append("    remuneracaoTO1: ").append(toIndentedString(remuneracaoTO1)).append("\n");
		sb.append("    remuneracaoTO2: ").append(toIndentedString(remuneracaoTO2)).append("\n");
		sb.append("    remuneracaoTO3: ").append(toIndentedString(remuneracaoTO3)).append("\n");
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
