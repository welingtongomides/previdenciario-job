package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * OrgaoPagadorTO
 */
@Validated

public class OrgaoPagadorTO {
	@JsonProperty("banco")
	private String banco = null;

	@JsonProperty("agencia")
	private String agencia = null;

	@JsonProperty("agenciaNumero")
	private String agenciaNumero = null;

	@JsonProperty("agenciaDescricao")
	private String agenciaDescricao = null;

	@JsonProperty("endereco")
	private String endereco = null;

	@JsonProperty("bairro")
	private String bairro = null;

	public OrgaoPagadorTO banco(String banco) {
		this.banco = banco;
		return this;
	}

	/**
	 * Get banco
	 * 
	 * @return banco
	 **/
	@ApiModelProperty(value = "")

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public OrgaoPagadorTO agencia(String agencia) {
		this.agencia = agencia;
		return this;
	}

	/**
	 * Get agencia
	 * 
	 * @return agencia
	 **/
	@ApiModelProperty(value = "")

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public OrgaoPagadorTO agenciaNumero(String agenciaNumero) {
		this.agenciaNumero = agenciaNumero;
		return this;
	}

	/**
	 * Get agenciaNumero
	 * 
	 * @return agenciaNumero
	 **/
	@ApiModelProperty(value = "")

	public String getAgenciaNumero() {
		return agenciaNumero;
	}

	public void setAgenciaNumero(String agenciaNumero) {
		this.agenciaNumero = agenciaNumero;
	}

	public OrgaoPagadorTO agenciaDescricao(String agenciaDescricao) {
		this.agenciaDescricao = agenciaDescricao;
		return this;
	}

	/**
	 * Get agenciaDescricao
	 * 
	 * @return agenciaDescricao
	 **/
	@ApiModelProperty(value = "")

	public String getAgenciaDescricao() {
		return agenciaDescricao;
	}

	public void setAgenciaDescricao(String agenciaDescricao) {
		this.agenciaDescricao = agenciaDescricao;
	}

	public OrgaoPagadorTO endereco(String endereco) {
		this.endereco = endereco;
		return this;
	}

	/**
	 * Get endereco
	 * 
	 * @return endereco
	 **/
	@ApiModelProperty(value = "")

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public OrgaoPagadorTO bairro(String bairro) {
		this.bairro = bairro;
		return this;
	}

	/**
	 * Get bairro
	 * 
	 * @return bairro
	 **/
	@ApiModelProperty(value = "")

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		OrgaoPagadorTO orgaoPagadorTO = (OrgaoPagadorTO) o;
		return Objects.equals(this.banco, orgaoPagadorTO.banco) && Objects.equals(this.agencia, orgaoPagadorTO.agencia)
				&& Objects.equals(this.agenciaNumero, orgaoPagadorTO.agenciaNumero)
				&& Objects.equals(this.agenciaDescricao, orgaoPagadorTO.agenciaDescricao)
				&& Objects.equals(this.endereco, orgaoPagadorTO.endereco)
				&& Objects.equals(this.bairro, orgaoPagadorTO.bairro);
	}

	@Override
	public int hashCode() {
		return Objects.hash(banco, agencia, agenciaNumero, agenciaDescricao, endereco, bairro);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class OrgaoPagadorTO {\n");

		sb.append("    banco: ").append(toIndentedString(banco)).append("\n");
		sb.append("    agencia: ").append(toIndentedString(agencia)).append("\n");
		sb.append("    agenciaNumero: ").append(toIndentedString(agenciaNumero)).append("\n");
		sb.append("    agenciaDescricao: ").append(toIndentedString(agenciaDescricao)).append("\n");
		sb.append("    endereco: ").append(toIndentedString(endereco)).append("\n");
		sb.append("    bairro: ").append(toIndentedString(bairro)).append("\n");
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
