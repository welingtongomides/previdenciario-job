package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import br.jus.pdpj.previdenciario.models.MensagemTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * ConsultaFiliadoTO
 */
@Validated

public class ConsultaFiliadoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("filiadoTO")
	private FiliadoTO filiadoTO = null;

	@JsonProperty("listaEloTO")
	@Valid
	private List<EloTO> listaEloTO = null;

	@JsonProperty("mensagemTO")
	private MensagemTO mensagemTO = null;

	public ConsultaFiliadoTO filiadoTO(FiliadoTO filiadoTO) {
		this.filiadoTO = filiadoTO;
		return this;
	}

	/**
	 * Get filiadoTO
	 * 
	 * @return filiadoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public FiliadoTO getFiliadoTO() {
		return filiadoTO;
	}

	public void setFiliadoTO(FiliadoTO filiadoTO) {
		this.filiadoTO = filiadoTO;
	}

	public ConsultaFiliadoTO listaEloTO(List<EloTO> listaEloTO) {
		this.listaEloTO = listaEloTO;
		return this;
	}

	public ConsultaFiliadoTO addListaEloTOItem(EloTO listaEloTOItem) {
		if (this.listaEloTO == null) {
			this.listaEloTO = new ArrayList<EloTO>();
		}
		this.listaEloTO.add(listaEloTOItem);
		return this;
	}

	/**
	 * Get listaEloTO
	 * 
	 * @return listaEloTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<EloTO> getListaEloTO() {
		return listaEloTO;
	}

	public void setListaEloTO(List<EloTO> listaEloTO) {
		this.listaEloTO = listaEloTO;
	}

	public ConsultaFiliadoTO mensagemTO(MensagemTO mensagemTO) {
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
		ConsultaFiliadoTO consultaFiliadoTO = (ConsultaFiliadoTO) o;
		return Objects.equals(this.filiadoTO, consultaFiliadoTO.filiadoTO)
				&& Objects.equals(this.listaEloTO, consultaFiliadoTO.listaEloTO)
				&& Objects.equals(this.mensagemTO, consultaFiliadoTO.mensagemTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(filiadoTO, listaEloTO, mensagemTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ConsultaFiliadoTO {\n");

		sb.append("    filiadoTO: ").append(toIndentedString(filiadoTO)).append("\n");
		sb.append("    listaEloTO: ").append(toIndentedString(listaEloTO)).append("\n");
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
