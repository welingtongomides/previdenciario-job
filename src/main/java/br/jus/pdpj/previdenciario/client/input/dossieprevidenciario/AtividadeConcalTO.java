package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * AtividadeConcalTO
 */
@Validated

public class AtividadeConcalTO {
	@JsonProperty("tpCalculo")
	private String tpCalculo = null;

	@JsonProperty("tipoAtividade")
	private String tipoAtividade = null;

	@JsonProperty("tituloAtividade")
	private String tituloAtividade = null;

	@JsonProperty("tituloAtividadePosReforma2019")
	private String tituloAtividadePosReforma2019 = null;

	@JsonProperty("tituloAtividadePosReforma2019B42")
	private String tituloAtividadePosReforma2019B42 = null;

	@JsonProperty("dataInicioContribuicoes")
	private String dataInicioContribuicoes = null;

	@JsonProperty("dataFimContribuicoes")
	private String dataFimContribuicoes = null;

	@JsonProperty("contribuicoesTO")
	@Valid
	private List<ContribuicaoSequenciaTO> contribuicoesTO = null;

	@JsonProperty("resumoTO")
	private ResumoTO resumoTO = null;

	public AtividadeConcalTO tpCalculo(String tpCalculo) {
		this.tpCalculo = tpCalculo;
		return this;
	}

	/**
	 * Get tpCalculo
	 * 
	 * @return tpCalculo
	 **/
	@ApiModelProperty(value = "")

	public String getTpCalculo() {
		return tpCalculo;
	}

	public void setTpCalculo(String tpCalculo) {
		this.tpCalculo = tpCalculo;
	}

	public AtividadeConcalTO tipoAtividade(String tipoAtividade) {
		this.tipoAtividade = tipoAtividade;
		return this;
	}

	/**
	 * Get tipoAtividade
	 * 
	 * @return tipoAtividade
	 **/
	@ApiModelProperty(value = "")

	public String getTipoAtividade() {
		return tipoAtividade;
	}

	public void setTipoAtividade(String tipoAtividade) {
		this.tipoAtividade = tipoAtividade;
	}

	public AtividadeConcalTO tituloAtividade(String tituloAtividade) {
		this.tituloAtividade = tituloAtividade;
		return this;
	}

	/**
	 * Get tituloAtividade
	 * 
	 * @return tituloAtividade
	 **/
	@ApiModelProperty(value = "")

	public String getTituloAtividade() {
		return tituloAtividade;
	}

	public void setTituloAtividade(String tituloAtividade) {
		this.tituloAtividade = tituloAtividade;
	}

	public AtividadeConcalTO tituloAtividadePosReforma2019(String tituloAtividadePosReforma2019) {
		this.tituloAtividadePosReforma2019 = tituloAtividadePosReforma2019;
		return this;
	}

	/**
	 * Get tituloAtividadePosReforma2019
	 * 
	 * @return tituloAtividadePosReforma2019
	 **/
	@ApiModelProperty(value = "")

	public String getTituloAtividadePosReforma2019() {
		return tituloAtividadePosReforma2019;
	}

	public void setTituloAtividadePosReforma2019(String tituloAtividadePosReforma2019) {
		this.tituloAtividadePosReforma2019 = tituloAtividadePosReforma2019;
	}

	public AtividadeConcalTO tituloAtividadePosReforma2019B42(String tituloAtividadePosReforma2019B42) {
		this.tituloAtividadePosReforma2019B42 = tituloAtividadePosReforma2019B42;
		return this;
	}

	/**
	 * Get tituloAtividadePosReforma2019B42
	 * 
	 * @return tituloAtividadePosReforma2019B42
	 **/
	@ApiModelProperty(value = "")

	public String getTituloAtividadePosReforma2019B42() {
		return tituloAtividadePosReforma2019B42;
	}

	public void setTituloAtividadePosReforma2019B42(String tituloAtividadePosReforma2019B42) {
		this.tituloAtividadePosReforma2019B42 = tituloAtividadePosReforma2019B42;
	}

	public AtividadeConcalTO dataInicioContribuicoes(String dataInicioContribuicoes) {
		this.dataInicioContribuicoes = dataInicioContribuicoes;
		return this;
	}

	/**
	 * Get dataInicioContribuicoes
	 * 
	 * @return dataInicioContribuicoes
	 **/
	@ApiModelProperty(value = "")

	public String getDataInicioContribuicoes() {
		return dataInicioContribuicoes;
	}

	public void setDataInicioContribuicoes(String dataInicioContribuicoes) {
		this.dataInicioContribuicoes = dataInicioContribuicoes;
	}

	public AtividadeConcalTO dataFimContribuicoes(String dataFimContribuicoes) {
		this.dataFimContribuicoes = dataFimContribuicoes;
		return this;
	}

	/**
	 * Get dataFimContribuicoes
	 * 
	 * @return dataFimContribuicoes
	 **/
	@ApiModelProperty(value = "")

	public String getDataFimContribuicoes() {
		return dataFimContribuicoes;
	}

	public void setDataFimContribuicoes(String dataFimContribuicoes) {
		this.dataFimContribuicoes = dataFimContribuicoes;
	}

	public AtividadeConcalTO contribuicoesTO(List<ContribuicaoSequenciaTO> contribuicoesTO) {
		this.contribuicoesTO = contribuicoesTO;
		return this;
	}

	public AtividadeConcalTO addContribuicoesTOItem(ContribuicaoSequenciaTO contribuicoesTOItem) {
		if (this.contribuicoesTO == null) {
			this.contribuicoesTO = new ArrayList<ContribuicaoSequenciaTO>();
		}
		this.contribuicoesTO.add(contribuicoesTOItem);
		return this;
	}

	/**
	 * Get contribuicoesTO
	 * 
	 * @return contribuicoesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<ContribuicaoSequenciaTO> getContribuicoesTO() {
		return contribuicoesTO;
	}

	public void setContribuicoesTO(List<ContribuicaoSequenciaTO> contribuicoesTO) {
		this.contribuicoesTO = contribuicoesTO;
	}

	public AtividadeConcalTO resumoTO(ResumoTO resumoTO) {
		this.resumoTO = resumoTO;
		return this;
	}

	/**
	 * Get resumoTO
	 * 
	 * @return resumoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ResumoTO getResumoTO() {
		return resumoTO;
	}

	public void setResumoTO(ResumoTO resumoTO) {
		this.resumoTO = resumoTO;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		AtividadeConcalTO atividadeConcalTO = (AtividadeConcalTO) o;
		return Objects.equals(this.tpCalculo, atividadeConcalTO.tpCalculo)
				&& Objects.equals(this.tipoAtividade, atividadeConcalTO.tipoAtividade)
				&& Objects.equals(this.tituloAtividade, atividadeConcalTO.tituloAtividade)
				&& Objects.equals(this.tituloAtividadePosReforma2019, atividadeConcalTO.tituloAtividadePosReforma2019)
				&& Objects.equals(this.tituloAtividadePosReforma2019B42,
						atividadeConcalTO.tituloAtividadePosReforma2019B42)
				&& Objects.equals(this.dataInicioContribuicoes, atividadeConcalTO.dataInicioContribuicoes)
				&& Objects.equals(this.dataFimContribuicoes, atividadeConcalTO.dataFimContribuicoes)
				&& Objects.equals(this.contribuicoesTO, atividadeConcalTO.contribuicoesTO)
				&& Objects.equals(this.resumoTO, atividadeConcalTO.resumoTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(tpCalculo, tipoAtividade, tituloAtividade, tituloAtividadePosReforma2019,
				tituloAtividadePosReforma2019B42, dataInicioContribuicoes, dataFimContribuicoes, contribuicoesTO,
				resumoTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AtividadeConcalTO {\n");

		sb.append("    tpCalculo: ").append(toIndentedString(tpCalculo)).append("\n");
		sb.append("    tipoAtividade: ").append(toIndentedString(tipoAtividade)).append("\n");
		sb.append("    tituloAtividade: ").append(toIndentedString(tituloAtividade)).append("\n");
		sb.append("    tituloAtividadePosReforma2019: ").append(toIndentedString(tituloAtividadePosReforma2019))
				.append("\n");
		sb.append("    tituloAtividadePosReforma2019B42: ").append(toIndentedString(tituloAtividadePosReforma2019B42))
				.append("\n");
		sb.append("    dataInicioContribuicoes: ").append(toIndentedString(dataInicioContribuicoes)).append("\n");
		sb.append("    dataFimContribuicoes: ").append(toIndentedString(dataFimContribuicoes)).append("\n");
		sb.append("    contribuicoesTO: ").append(toIndentedString(contribuicoesTO)).append("\n");
		sb.append("    resumoTO: ").append(toIndentedString(resumoTO)).append("\n");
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
