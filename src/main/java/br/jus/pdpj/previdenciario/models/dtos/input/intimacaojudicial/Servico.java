package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Serviço do GET habilitados para criação de intimações judiciais
 */
@ApiModel(description = "Serviço do GET habilitados para criação de intimações judiciais")
@Validated
public class Servico {

	@JsonProperty("sigla")
	private String sigla = null;

	@JsonProperty("nome")
	private String nome = null;

	@JsonProperty("ativo")
	private Boolean ativo = null;

	@JsonProperty("especie")
	private Integer especie = null;

	public Servico sigla(String sigla) {
		this.sigla = sigla;
		return this;
	}

	/**
	 * Sigla do serviço de tarefa
	 * 
	 * @return sigla
	 **/
	@ApiModelProperty(example = "JUDBAI", required = true, value = "Sigla do serviço de tarefa")
	@NotNull
	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public Servico nome(String nome) {
		this.nome = nome;
		return this;
	}

	/**
	 * Nome do serviço de tarefa
	 * 
	 * @return nome
	 **/
	@ApiModelProperty(example = "JUD - Implantar Benefício Assistencial ao Idoso", required = true, value = "Nome do serviço de tarefa")
	@NotNull
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Servico ativo(Boolean ativo) {
		this.ativo = ativo;
		return this;
	}

	/**
	 * Indicador se unidade SAPIENS está ativa para integração.
	 * 
	 * @return ativo
	 **/
	@ApiModelProperty(required = true, value = "Indicador se unidade SAPIENS está ativa para integração.")
	@NotNull
	public Boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Integer getEspecie() {
		return especie;
	}

	public void setEspecie(Integer especie) {
		this.especie = especie;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Servico servico = (Servico) o;
		return Objects.equals(this.sigla, servico.sigla) && Objects.equals(this.nome, servico.nome)
				&& Objects.equals(this.ativo, servico.ativo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(sigla, nome, ativo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Servico {\n");
		sb.append("    sigla: ").append(toIndentedString(sigla)).append("\n");
		sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
		sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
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
