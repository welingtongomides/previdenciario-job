package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.MensagemTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * CartaConcessaoTO
 */
@Validated

public class CartaConcessaoTO {
	@JsonProperty("listaRespostaConcalTO")
	@Valid
	private List<RespostaConcalTO> listaRespostaConcalTO = null;

	@JsonProperty("mensagemTO")
	@Valid
	private List<MensagemTO> mensagemTO = null;

	public CartaConcessaoTO listaRespostaConcalTO(List<RespostaConcalTO> listaRespostaConcalTO) {
		this.listaRespostaConcalTO = listaRespostaConcalTO;
		return this;
	}

	public CartaConcessaoTO addListaRespostaConcalTOItem(RespostaConcalTO listaRespostaConcalTOItem) {
		if (this.listaRespostaConcalTO == null) {
			this.listaRespostaConcalTO = new ArrayList<RespostaConcalTO>();
		}
		this.listaRespostaConcalTO.add(listaRespostaConcalTOItem);
		return this;
	}

	/**
	 * Get listaRespostaConcalTO
	 * 
	 * @return listaRespostaConcalTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<RespostaConcalTO> getListaRespostaConcalTO() {
		return listaRespostaConcalTO;
	}

	public void setListaRespostaConcalTO(List<RespostaConcalTO> listaRespostaConcalTO) {
		this.listaRespostaConcalTO = listaRespostaConcalTO;
	}

	public CartaConcessaoTO mensagemTO(List<MensagemTO> mensagemTO) {
		this.mensagemTO = mensagemTO;
		return this;
	}

	public CartaConcessaoTO addMensagemTOItem(MensagemTO mensagemTOItem) {
		if (this.mensagemTO == null) {
			this.mensagemTO = new ArrayList<MensagemTO>();
		}
		this.mensagemTO.add(mensagemTOItem);
		return this;
	}

	/**
	 * Get mensagemTO
	 * 
	 * @return mensagemTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<MensagemTO> getMensagemTO() {
		return mensagemTO;
	}

	public void setMensagemTO(List<MensagemTO> mensagemTO) {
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
		CartaConcessaoTO cartaConcessaoTO = (CartaConcessaoTO) o;
		
		System.out.println(cartaConcessaoTO.mensagemTO);
		
		return Objects.equals(this.listaRespostaConcalTO, cartaConcessaoTO.listaRespostaConcalTO)
				&& Objects.equals(this.mensagemTO, cartaConcessaoTO.mensagemTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(listaRespostaConcalTO, mensagemTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CartaConcessaoTO {\n");

		sb.append("    listaRespostaConcalTO: ").append(toIndentedString(listaRespostaConcalTO)).append("\n");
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
