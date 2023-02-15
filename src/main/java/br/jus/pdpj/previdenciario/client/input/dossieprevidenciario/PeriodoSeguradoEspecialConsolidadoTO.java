package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoSeguradoEspecialConsolidadoTO
 */
@Validated

public class PeriodoSeguradoEspecialConsolidadoTO {
	@JsonProperty("situacao")
	private String situacao = null;

	@JsonProperty("indicadores")
	private String indicadores = null;

	@JsonProperty("listaIndicadoresTO")
	@Valid
	private List<IndicadorTO> listaIndicadoresTO = null;

	@JsonProperty("origemVinculo")
	private String origemVinculo = null;

	public PeriodoSeguradoEspecialConsolidadoTO situacao(String situacao) {
		this.situacao = situacao;
		return this;
	}

	/**
	 * Get situacao
	 * 
	 * @return situacao
	 **/
	@ApiModelProperty(value = "")

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public PeriodoSeguradoEspecialConsolidadoTO indicadores(String indicadores) {
		this.indicadores = indicadores;
		return this;
	}

	/**
	 * Get indicadores
	 * 
	 * @return indicadores
	 **/
	@ApiModelProperty(value = "")

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	public PeriodoSeguradoEspecialConsolidadoTO listaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
		return this;
	}

	public PeriodoSeguradoEspecialConsolidadoTO addListaIndicadoresTOItem(IndicadorTO listaIndicadoresTOItem) {
		if (this.listaIndicadoresTO == null) {
			this.listaIndicadoresTO = new ArrayList<IndicadorTO>();
		}
		this.listaIndicadoresTO.add(listaIndicadoresTOItem);
		return this;
	}

	/**
	 * Get listaIndicadoresTO
	 * 
	 * @return listaIndicadoresTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

	public PeriodoSeguradoEspecialConsolidadoTO origemVinculo(String origemVinculo) {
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

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		PeriodoSeguradoEspecialConsolidadoTO periodoSeguradoEspecialConsolidadoTO = (PeriodoSeguradoEspecialConsolidadoTO) o;
		return Objects.equals(this.situacao, periodoSeguradoEspecialConsolidadoTO.situacao)
				&& Objects.equals(this.indicadores, periodoSeguradoEspecialConsolidadoTO.indicadores)
				&& Objects.equals(this.listaIndicadoresTO, periodoSeguradoEspecialConsolidadoTO.listaIndicadoresTO)
				&& Objects.equals(this.origemVinculo, periodoSeguradoEspecialConsolidadoTO.origemVinculo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(situacao, indicadores, listaIndicadoresTO, origemVinculo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PeriodoSeguradoEspecialConsolidadoTO {\n");

		sb.append("    situacao: ").append(toIndentedString(situacao)).append("\n");
		sb.append("    indicadores: ").append(toIndentedString(indicadores)).append("\n");
		sb.append("    listaIndicadoresTO: ").append(toIndentedString(listaIndicadoresTO)).append("\n");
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
