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
 * IndicadorImpressaoTO
 */
@Validated
public class IndicadorImpressaoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("indicadorTO1")
	private IndicadorTO indicadorTO1 = null;

	@JsonProperty("indicadorTO2")
	private IndicadorTO indicadorTO2 = null;

	public IndicadorImpressaoTO indicadorTO1(IndicadorTO indicadorTO1) {
		this.indicadorTO1 = indicadorTO1;
		return this;
	}

	public IndicadorImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public IndicadorImpressaoTO(List<IndicadorTO> listaIndicadorTO) {
		if (CollectionUtils.isEmpty(listaIndicadorTO)) {
			return;
		}
		setIndicadorTO1(listaIndicadorTO.get(0));
		if (listaIndicadorTO.size() > 1) {
			setIndicadorTO2(listaIndicadorTO.get(1));
		}
	}

	/**
	 * Get indicadorTO1
	 * 
	 * @return indicadorTO1
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public IndicadorTO getIndicadorTO1() {
		return indicadorTO1;
	}

	public void setIndicadorTO1(IndicadorTO indicadorTO1) {
		this.indicadorTO1 = indicadorTO1;
	}

	public IndicadorImpressaoTO indicadorTO2(IndicadorTO indicadorTO2) {
		this.indicadorTO2 = indicadorTO2;
		return this;
	}

	/**
	 * Get indicadorTO2
	 * 
	 * @return indicadorTO2
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public IndicadorTO getIndicadorTO2() {
		return indicadorTO2;
	}

	public void setIndicadorTO2(IndicadorTO indicadorTO2) {
		this.indicadorTO2 = indicadorTO2;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		IndicadorImpressaoTO indicadorImpressaoTO = (IndicadorImpressaoTO) o;
		return Objects.equals(this.indicadorTO1, indicadorImpressaoTO.indicadorTO1)
				&& Objects.equals(this.indicadorTO2, indicadorImpressaoTO.indicadorTO2);
	}

	@Override
	public int hashCode() {
		return Objects.hash(indicadorTO1, indicadorTO2);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class IndicadorImpressaoTO {\n");

		sb.append("    indicadorTO1: ").append(toIndentedString(indicadorTO1)).append("\n");
		sb.append("    indicadorTO2: ").append(toIndentedString(indicadorTO2)).append("\n");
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
