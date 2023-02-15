package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoContribuicaoConsolidadoTO
 */
@Validated

public class PeriodoContribuicaoConsolidadoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("listaContribuicoesConsolidadas")
	@Valid
	private List<ContribuicaoConsolidadaTO> listaContribuicoesConsolidadas = null;

	@JsonProperty("origemVinculo")
	private String origemVinculo = null;

	public PeriodoContribuicaoConsolidadoTO listaContribuicoesConsolidadas(
			List<ContribuicaoConsolidadaTO> listaContribuicoesConsolidadas) {
		this.listaContribuicoesConsolidadas = listaContribuicoesConsolidadas;
		return this;
	}

	public PeriodoContribuicaoConsolidadoTO addListaContribuicoesConsolidadasItem(
			ContribuicaoConsolidadaTO listaContribuicoesConsolidadasItem) {
		if (this.listaContribuicoesConsolidadas == null) {
			this.listaContribuicoesConsolidadas = new ArrayList<ContribuicaoConsolidadaTO>();
		}
		this.listaContribuicoesConsolidadas.add(listaContribuicoesConsolidadasItem);
		return this;
	}

	/**
	 * Get listaContribuicoesConsolidadas
	 * 
	 * @return listaContribuicoesConsolidadas
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public List<ContribuicaoConsolidadaTO> getListaContribuicoesConsolidadas() {
		return listaContribuicoesConsolidadas;
	}

	public void setListaContribuicoesConsolidadas(List<ContribuicaoConsolidadaTO> listaContribuicoesConsolidadas) {
		this.listaContribuicoesConsolidadas = listaContribuicoesConsolidadas;
	}

	public PeriodoContribuicaoConsolidadoTO origemVinculo(String origemVinculo) {
		this.origemVinculo = origemVinculo;
		return this;
	}

	/**
	 * Get origemVinculo
	 * 
	 * @return origemVinculo
	 **/
	@ApiModelProperty(value = "")
	public String getOrigemVinculo() {
		return origemVinculo;
	}

	public void setOrigemVinculo(String origemVinculo) {
		this.origemVinculo = origemVinculo;
	}

	public Boolean possuiContribuicoes() {
		return getListaContribuicoesConsolidadas() != null && !getListaContribuicoesConsolidadas().isEmpty();
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		PeriodoContribuicaoConsolidadoTO periodoContribuicaoConsolidadoTO = (PeriodoContribuicaoConsolidadoTO) o;
		return Objects.equals(this.listaContribuicoesConsolidadas,
				periodoContribuicaoConsolidadoTO.listaContribuicoesConsolidadas)
				&& Objects.equals(this.origemVinculo, periodoContribuicaoConsolidadoTO.origemVinculo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(listaContribuicoesConsolidadas, origemVinculo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PeriodoContribuicaoConsolidadoTO {\n");

		sb.append("    listaContribuicoesConsolidadas: ").append(toIndentedString(listaContribuicoesConsolidadas))
				.append("\n");
		sb.append("    origemVinculo: ").append(toIndentedString(origemVinculo)).append("\n");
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
