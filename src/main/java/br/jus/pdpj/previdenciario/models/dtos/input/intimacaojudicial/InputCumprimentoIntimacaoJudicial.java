package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.annotations.EnumPattern;
import br.jus.pdpj.previdenciario.enums.StatusProtocoloCumprimentoIntimacao;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Protocolo de recebimento da intimação judicial
 */
@ApiModel(description = "Protocolo de recebimento da intimação judicial")
@Validated
public class InputCumprimentoIntimacaoJudicial {

	@JsonProperty("numero")
	private String numero = null;

	@JsonProperty("ordem")
	private Integer ordem = null;

	@JsonProperty("numeroProcesso")
	private String numeroProcesso = null;

	@JsonProperty("status")
	@EnumPattern(enumClass = StatusProtocoloCumprimentoIntimacao.class, error = "O valor informado para status é inválido.")
	private StatusProtocoloCumprimentoIntimacao status = null;

	@JsonProperty("tarefa")
	private Tarefa tarefa = null;

	
	public InputCumprimentoIntimacaoJudicial numero(String numero) {
		this.numero = numero;
		return this;
	}

	/**
	 * Número do protocolo da intimação judicial.
	 * 
	 * @return numero
	 **/
	@ApiModelProperty(example = "b01431d3-02d9-4b57-9960-b8d1a1cf29f5", required = true, value = "Número do protocolo da intimação judicial.")
	@NotNull
	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public InputCumprimentoIntimacaoJudicial ordem(Integer ordem) {
		this.ordem = ordem;
		return this;
	}

	/**
	 * Número de ordem do processo judicial.
	 * 
	 * @return ordem
	 **/
	@ApiModelProperty(example = "1", required = false, value = "Número de ordem do processo judicial.")	
	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}

	public InputCumprimentoIntimacaoJudicial numeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
		return this;
	}

	/**
	 * Número do processo judicial.
	 * 
	 * @return numeroProcesso
	 **/
	@ApiModelProperty(example = "0016023-47.2019.4.03.6301", required = true, value = "Número do processo judicial.")
	@NotNull
	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	public InputCumprimentoIntimacaoJudicial status(StatusProtocoloCumprimentoIntimacao status) {
		this.status = status;
		return this;
	}

	/**
	 * Status da intimação judicial.
	 * 
	 * @return status
	 **/
	@ApiModelProperty(example = "ORDEM_CUMPRIDA", required = true, value = "Status da intimação judicial.")	
	public StatusProtocoloCumprimentoIntimacao getStatus() {
		return status;
	}

	public void setStatus(StatusProtocoloCumprimentoIntimacao status) {
		this.status = status;
	}

	public InputCumprimentoIntimacaoJudicial tarefa(Tarefa tarefa) {
		this.tarefa = tarefa;
		return this;
	}

	/**
	 * Get tarefa
	 * 
	 * @return tarefa
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Tarefa getTarefa() {
		return tarefa;
	}

	public void setTarefa(Tarefa tarefa) {
		this.tarefa = tarefa;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		InputCumprimentoIntimacaoJudicial protocoloIntimacao = (InputCumprimentoIntimacaoJudicial) o;
		return Objects.equals(this.numero, protocoloIntimacao.numero)
				&& Objects.equals(this.ordem, protocoloIntimacao.ordem)
				&& Objects.equals(this.numeroProcesso, protocoloIntimacao.numeroProcesso)
				&& Objects.equals(this.status, protocoloIntimacao.status)
				&& Objects.equals(this.tarefa, protocoloIntimacao.tarefa);
				
	}

	@Override
	public int hashCode() {
		return Objects.hash(numero, ordem, numeroProcesso, status, tarefa);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProtocoloIntimacao {\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    ordem: ").append(toIndentedString(ordem)).append("\n");
		sb.append("    numeroProcesso: ").append(toIndentedString(numeroProcesso)).append("\n");
		sb.append("    status: ").append(toIndentedString(status)).append("\n");
		sb.append("    tarefa: ").append(toIndentedString(tarefa)).append("\n");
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
