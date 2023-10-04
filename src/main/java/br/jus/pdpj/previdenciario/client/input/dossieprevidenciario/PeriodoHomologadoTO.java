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
 * PeriodoHomologadoTO
 */
@Validated
public class PeriodoHomologadoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("origemVinculo")
	private String origemVinculo = null;

	@JsonProperty("listaPeriodosOcupacoesTO")
	@Valid
	private List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO = null;

	public PeriodoHomologadoTO origemVinculo(String origemVinculo) {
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

	public PeriodoHomologadoTO listaPeriodosOcupacoesTO(List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO) {
		this.listaPeriodosOcupacoesTO = listaPeriodosOcupacoesTO;
		return this;
	}

	public PeriodoHomologadoTO addListaPeriodosOcupacoesTOItem(PeriodoOcupacaoTO listaPeriodosOcupacoesTOItem) {
		if (this.listaPeriodosOcupacoesTO == null) {
			this.listaPeriodosOcupacoesTO = new ArrayList<PeriodoOcupacaoTO>();
		}
		this.listaPeriodosOcupacoesTO.add(listaPeriodosOcupacoesTOItem);
		return this;
	}

	/**
	 * Get listaPeriodosOcupacoesTO
	 * 
	 * @return listaPeriodosOcupacoesTO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public List<PeriodoOcupacaoTO> getListaPeriodosOcupacoesTO() {
		return listaPeriodosOcupacoesTO;
	}

	public void setListaPeriodosOcupacoesTO(List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO) {
		this.listaPeriodosOcupacoesTO = listaPeriodosOcupacoesTO;
	}

	public Boolean possuiPeriodosOcupacoes() {
		return getListaPeriodosOcupacoesTO() != null && !getListaPeriodosOcupacoesTO().isEmpty();
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		PeriodoHomologadoTO periodoHomologadoTO = (PeriodoHomologadoTO) o;
		return Objects.equals(this.origemVinculo, periodoHomologadoTO.origemVinculo)
				&& Objects.equals(this.listaPeriodosOcupacoesTO, periodoHomologadoTO.listaPeriodosOcupacoesTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(origemVinculo, listaPeriodosOcupacoesTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PeriodoHomologadoTO {\n");

		sb.append("    origemVinculo: ").append(toIndentedString(origemVinculo)).append("\n");
		sb.append("    listaPeriodosOcupacoesTO: ").append(toIndentedString(listaPeriodosOcupacoesTO)).append("\n");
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
