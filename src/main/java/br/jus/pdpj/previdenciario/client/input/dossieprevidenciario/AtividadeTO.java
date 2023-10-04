package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * AtividadeTO
 */
@Validated

public class AtividadeTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("descricaoTipoFiliado")
	private String descricaoTipoFiliado = null;

	@JsonProperty("listaPeriodoOcupacaoTO")
	@Valid
	private List<PeriodoOcupacaoTO> listaPeriodoOcupacaoTO = null;

	public AtividadeTO descricaoTipoFiliado(String descricaoTipoFiliado) {
		this.descricaoTipoFiliado = descricaoTipoFiliado;
		return this;
	}

	/**
	 * Get descricaoTipoFiliado
	 * 
	 * @return descricaoTipoFiliado
	 **/
	@ApiModelProperty(value = "")

	public String getDescricaoTipoFiliado() {
		return descricaoTipoFiliado;
	}

	public void setDescricaoTipoFiliado(String descricaoTipoFiliado) {
		this.descricaoTipoFiliado = descricaoTipoFiliado;
	}

	public AtividadeTO listaPeriodoOcupacaoTO(List<PeriodoOcupacaoTO> listaPeriodoOcupacaoTO) {
		this.listaPeriodoOcupacaoTO = listaPeriodoOcupacaoTO;
		return this;
	}

	public AtividadeTO addListaPeriodoOcupacaoTOItem(PeriodoOcupacaoTO listaPeriodoOcupacaoTOItem) {
		if (this.listaPeriodoOcupacaoTO == null) {
			this.listaPeriodoOcupacaoTO = new ArrayList<PeriodoOcupacaoTO>();
		}
		this.listaPeriodoOcupacaoTO.add(listaPeriodoOcupacaoTOItem);
		return this;
	}

	/**
	 * Get listaPeriodoOcupacaoTO
	 * 
	 * @return listaPeriodoOcupacaoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PeriodoOcupacaoTO> getListaPeriodoOcupacaoTO() {
		return listaPeriodoOcupacaoTO;
	}

	public void setListaPeriodoOcupacaoTO(List<PeriodoOcupacaoTO> listaPeriodoOcupacaoTO) {
		this.listaPeriodoOcupacaoTO = listaPeriodoOcupacaoTO;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		AtividadeTO atividadeTO = (AtividadeTO) o;
		return Objects.equals(this.descricaoTipoFiliado, atividadeTO.descricaoTipoFiliado)
				&& Objects.equals(this.listaPeriodoOcupacaoTO, atividadeTO.listaPeriodoOcupacaoTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(descricaoTipoFiliado, listaPeriodoOcupacaoTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AtividadeTO {\n");

		sb.append("    descricaoTipoFiliado: ").append(toIndentedString(descricaoTipoFiliado)).append("\n");
		sb.append("    listaPeriodoOcupacaoTO: ").append(toIndentedString(listaPeriodoOcupacaoTO)).append("\n");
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
