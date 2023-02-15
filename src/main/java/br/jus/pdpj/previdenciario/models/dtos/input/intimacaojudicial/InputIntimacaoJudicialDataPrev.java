package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.enums.OrigemEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Dados para registro da intimação judicial
 */
@ApiModel(description = "Dados para registro da intimação judicial")
@Validated
public class InputIntimacaoJudicialDataPrev {

	@JsonProperty("origem")
	private OrigemEnum origem = null;

	@JsonProperty("servico")
	private String servico = null;

	@JsonProperty("processo")
	private ProcessoJudicial processo = null;

	@JsonProperty("beneficio")
	private Beneficio beneficio = null;

	public InputIntimacaoJudicialDataPrev origem(OrigemEnum origem) {
		this.origem = origem;
		return this;
	}

	/**
	 * Sigla identificadora da aplicação de origem da intimação judical.
	 * 
	 * @return origem
	 **/
	@ApiModelProperty(example = "PJE", required = true, value = "Sigla identificadora da aplicação de origem da intimação judical.")
	@NotNull
	public OrigemEnum getOrigem() {
		return origem;
	}

	public void setOrigem(OrigemEnum origem) {
		this.origem = origem;
	}

	public InputIntimacaoJudicialDataPrev servico(String servico) {
		this.servico = servico;
		return this;
	}

	/**
	 * Sigla do serviço prestado pelo INSS.
	 * 
	 * @return servico
	 **/
	@ApiModelProperty(example = "JUDBAPD", required = true, value = "Sigla do serviço prestado pelo INSS.")
	@NotNull
	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public InputIntimacaoJudicialDataPrev processo(ProcessoJudicial processo) {
		this.processo = processo;
		return this;
	}

	/**
	 * Get processo
	 * 
	 * @return processo
	 **/
	@ApiModelProperty(value = "")
	//@NotNull
	@Valid
	public ProcessoJudicial getProcesso() {
		return processo;
	}

	public void setProcesso(ProcessoJudicial processo) {
		this.processo = processo;
	}

	public InputIntimacaoJudicialDataPrev beneficio(Beneficio beneficio) {
		this.beneficio = beneficio;
		return this;
	}

	/**
	 * Get beneficio
	 * 
	 * @return beneficio
	 **/
	@ApiModelProperty(required = true, value = "")
	@NotNull
	@Valid
	public Beneficio getBeneficio() {
		return beneficio;
	}

	public void setBeneficio(Beneficio beneficio) {
		this.beneficio = beneficio;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		InputIntimacaoJudicialDataPrev intimacaoInclusao = (InputIntimacaoJudicialDataPrev) o;
		return Objects.equals(this.origem, intimacaoInclusao.origem)
				&& Objects.equals(this.servico, intimacaoInclusao.servico)
				&& Objects.equals(this.processo, intimacaoInclusao.processo)
				&& Objects.equals(this.beneficio, intimacaoInclusao.beneficio);
	}

	@Override
	public int hashCode() {
		return Objects.hash(origem, servico, processo, beneficio);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class IntimacaoInclusao {\n");
		sb.append("    origem: ").append(toIndentedString(origem)).append("\n");
		sb.append("    servico: ").append(toIndentedString(servico)).append("\n");
		sb.append("    processo: ").append(toIndentedString(processo)).append("\n");
		sb.append("    beneficio: ").append(toIndentedString(beneficio)).append("\n");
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
