package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Objects;

import javax.validation.constraints.Size;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.annotations.Conditional;
import br.jus.pdpj.previdenciario.annotations.CpfCnpjValido;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Titular do processo judicial
 */
@ApiModel(description = "Titular do processo judicial")
@Validated
@Conditional(selected = "cpf", required = {"nome"})
@Conditional(selected = "cnpj", required = {"nomeFantasia", "razaoSocial"})
public class Titular {

	@JsonProperty("cpf")
	//@CpfCnpjValido(error="CPF invalido: ${validatedValue}.", required=true, type="CPF")
	@CpfCnpjValido(error="CPF invalido: ${validatedValue}.", type="CPF")
	private String cpf = null;

	@JsonProperty("cnpj")
//	@CpfCnpjValido(error="CNPJ invalido: ${validatedValue}.",  required=false, type="CNPJ")
	@CpfCnpjValido(error="CNPJ invalido: ${validatedValue}.", type="CNPJ")
	private String cnpj = null;

	@JsonProperty("nome")
	@Size(max = 200, message = "O nome do titular, Ultrapassou o limite de 200 caracteres.")
	private String nome = null;

	@JsonProperty("nomeFantasia")
	private String nomeFantasia = null;

	@JsonProperty("razaoSocial")
	private String razaoSocial = null;

	@JsonProperty("endereco")
	private String endereco = null;

	@JsonProperty("cep")
	private String cep = null;

	@JsonProperty("codigoIbgeMunicipio")
	private Long codigoIbgeMunicipio = null;

	@JsonProperty("municipio")
	private String municipio = null;

	public Titular cpf(String cpf) {
		this.cpf = cpf;
		return this;
	}

	/**
	 * CPF da pessoa física titular da ação.
	 * 
	 * @return cpf
	 **/
	@ApiModelProperty(example = "'41509031073'", value = "CPF da pessoa física titular da ação.")
	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Titular cnpj(String cnpj) {
		this.cnpj = cnpj;
		return this;
	}

	/**
	 * CNPJ da pessoa jurídica titular da ação.
	 * 
	 * @return cnpj
	 **/
	@ApiModelProperty(example = "'81531956000111'", value = "CNPJ da pessoa jurídica titular da ação.")
	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public Titular nome(String nome) {
		this.nome = nome;
		return this;
	}

	/**
	 * Nome da pessoa física titular da ação.
	 * 
	 * @return nome
	 **/
	@ApiModelProperty(example = "DANIEL GODINHO DE CAMARGO", value = "Nome da pessoa física titular da ação.")
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Titular nomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
		return this;
	}

	/**
	 * Nome fantasia da pessoa jurídica titular da ação.
	 * 
	 * @return nomeFantasia
	 **/
	@ApiModelProperty(example = "F & C REPRESENTAÇÕES", value = "Nome fantasia da pessoa jurídica titular da ação.")
	public String getNomeFantasia() {
		return nomeFantasia;
	}

	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public Titular razaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
		return this;
	}

	/**
	 * Razão social da pessoa jurídica titular da ação.
	 * 
	 * @return razaoSocial
	 **/
	@ApiModelProperty(example = "FULANO E CICRANO REPRESENTAÇÕES LTDA.", value = "Razão social da pessoa jurídica titular da ação.")
	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public Titular endereco(String endereco) {
		this.endereco = endereco;
		return this;
	}

	/**
	 * Endereço do titular do benefício e autor da ação.
	 * 
	 * @return endereco
	 **/
	@ApiModelProperty(example = "RUA FRANCISCO SERAFIM GODINHO, 36 - DOS BARNABES", required = true, value = "Endereço do titular do benefício e autor da ação.")
	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public Titular cep(String cep) {
		this.cep = cep;
		return this;
	}

	/**
	 * CEP do titular do benefício e autor da ação.
	 * 
	 * @return cep
	 **/
	@ApiModelProperty(example = "06950000", value = "CEP do titular do benefício e autor da ação.")
	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public Titular codigoIbgeMunicipio(Long codigoIbgeMunicipio) {
		this.codigoIbgeMunicipio = codigoIbgeMunicipio;
		return this;
	}

	/**
	 * Código IBGE do município de residência do titular do benefício e autor da
	 * ação.
	 * 
	 * @return codigoIbgeMunicipio
	 **/
	@ApiModelProperty(example = "3526209", value = "Código IBGE do município de residência do titular do benefício e autor da ação.")
	public Long getCodigoIbgeMunicipio() {
		return codigoIbgeMunicipio;
	}

	public void setCodigoIbgeMunicipio(Long codigoIbgeMunicipio) {
		this.codigoIbgeMunicipio = codigoIbgeMunicipio;
	}

	public Titular municipio(String municipio) {
		this.municipio = municipio;
		return this;
	}

	/**
	 * Município de residência do titular do benefício e autor da ação.
	 * 
	 * @return municipio
	 **/
	@ApiModelProperty(example = "JUQUITIBA", value = "Município de residência do titular do benefício e autor da ação.")
	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Titular titular = (Titular) o;
		return Objects.equals(this.cpf, titular.cpf) && Objects.equals(this.cnpj, titular.cnpj)
				&& Objects.equals(this.nome, titular.nome) && Objects.equals(this.nomeFantasia, titular.nomeFantasia)
				&& Objects.equals(this.razaoSocial, titular.razaoSocial)
				&& Objects.equals(this.endereco, titular.endereco) && Objects.equals(this.cep, titular.cep)
				&& Objects.equals(this.codigoIbgeMunicipio, titular.codigoIbgeMunicipio)
				&& Objects.equals(this.municipio, titular.municipio);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cpf, cnpj, nome, nomeFantasia, razaoSocial, endereco, cep, codigoIbgeMunicipio, municipio);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Titular {\n");
		sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
		sb.append("    cnpj: ").append(toIndentedString(cnpj)).append("\n");
		sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
		sb.append("    nomeFantasia: ").append(toIndentedString(nomeFantasia)).append("\n");
		sb.append("    razaoSocial: ").append(toIndentedString(razaoSocial)).append("\n");
		sb.append("    endereco: ").append(toIndentedString(endereco)).append("\n");
		sb.append("    cep: ").append(toIndentedString(cep)).append("\n");
		sb.append("    codigoIbgeMunicipio: ").append(toIndentedString(codigoIbgeMunicipio)).append("\n");
		sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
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
