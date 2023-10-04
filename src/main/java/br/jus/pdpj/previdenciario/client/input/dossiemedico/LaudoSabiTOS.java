package br.jus.pdpj.previdenciario.client.input.dossiemedico;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.MensagemTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * LaudoSabiTOS
 */
@Validated
public class LaudoSabiTOS {
	@JsonProperty("listaLaudoSABITO")
	@Valid
	private List<LaudoSabiTO> listaLaudoSABITO = null;

	@JsonProperty("mensagemTO")
	private MensagemTO mensagemTO = null;

	public LaudoSabiTOS listaLaudoSABITO(List<LaudoSabiTO> listaLaudoSABITO) {
		this.listaLaudoSABITO = listaLaudoSABITO;
		return this;
	}

	public LaudoSabiTOS addListaLaudoSABITOItem(LaudoSabiTO listaLaudoSABITOItem) {
		if (this.listaLaudoSABITO == null) {
			this.listaLaudoSABITO = new ArrayList<LaudoSabiTO>();
		}
		this.listaLaudoSABITO.add(listaLaudoSABITOItem);
		return this;
	}

	/**
	 * Get listaLaudoSABITO
	 * 
	 * @return listaLaudoSABITO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<LaudoSabiTO> getListaLaudoSABITO() {
		return listaLaudoSABITO;
	}

	public void setListaLaudoSABITO(List<LaudoSabiTO> listaLaudoSABITO) {
		this.listaLaudoSABITO = listaLaudoSABITO;
	}

	public LaudoSabiTOS mensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
		return this;
	}

	/**
	 * Get mensagemTO
	 * 
	 * @return mensagemTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public MensagemTO getMensagemTO() {
		return mensagemTO;
	}

	public void setMensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		LaudoSabiTOS laudoSabiTOS = (LaudoSabiTOS) o;
		return Objects.equals(this.listaLaudoSABITO, laudoSabiTOS.listaLaudoSABITO)
				&& Objects.equals(this.mensagemTO, laudoSabiTOS.mensagemTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(listaLaudoSABITO, mensagemTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LaudoSabiTOS {\n");

		sb.append("    listaLaudoSABITO: ").append(toIndentedString(listaLaudoSABITO)).append("\n");
		sb.append("    mensagemTO: ").append(toIndentedString(mensagemTO)).append("\n");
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
