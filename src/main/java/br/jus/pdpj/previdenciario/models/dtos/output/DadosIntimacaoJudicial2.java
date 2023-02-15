package br.jus.pdpj.previdenciario.models.dtos.output;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas.EnderecoDTO;
import br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas.MunicipioDTO;
import io.swagger.annotations.ApiModelProperty;

public class DadosIntimacaoJudicial2 {

	@JsonProperty("numeroProcesso")
	private String numeroProcesso = null;

	@JsonProperty("idOrgaoJulgadorCorporativo")
	private Long idOrgaoJulgadorCorporativo = null;

	@JsonProperty("cpf")
	private String cpf = null;

	@JsonProperty("nome")
	private String nome = null;

	@JsonProperty("enderecos")
	@Valid
	private List<EnderecoDTO> enderecos = null;

	@JsonProperty("municipio")
	private MunicipioDTO municipio = null;

	public DadosIntimacaoJudicial2(Long idOrgaoJulgadorCorporativo) {
		 this.idOrgaoJulgadorCorporativo = idOrgaoJulgadorCorporativo;
	}

	/**
	 * Número do processo no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais. Ou seja, admite formatado ou somente números.
	 * @return numeroProcesso
	 **/
	@ApiModelProperty(required = true, value = "Número do processo no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais. Ou seja, admite formatado ou somente números.")
	@NotNull
	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	/**
	 * O id do órgão julgador conforme cadastrado no CNJ Corporativo
	 * @return idOrgaoJulgadorCorporativo
	 **/
	@ApiModelProperty(value = "O id do órgão julgador conforme cadastrado no CNJ Corporativo")
	public Long getIdOrgaoJulgadorCorporativo() {
		return idOrgaoJulgadorCorporativo;
	}

	public void setIdOrgaoJulgadorCorporativo(Long idOrgaoJulgadorCorporativo) {
		this.idOrgaoJulgadorCorporativo = idOrgaoJulgadorCorporativo;
	}

	/**
	 * Nome da pessoa física
	 * @return nome
	 **/
	@ApiModelProperty(required = true, value = "Nome da pessoa física")
	@NotNull
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}


	/**
	 * Número do Cadastro de Pessoas Físicas da Receita Federal
	 * @return cpf
	 **/
	@ApiModelProperty(value = "Número do Cadastro de Pessoas Físicas da Receita Federal")
	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	/**
	 * Lista de endereços da pessoa
	 * @return enderecos
	 **/
	@ApiModelProperty(value = "Lista de endereços da pessoa")
	@Valid
	public List<EnderecoDTO> getEnderecos() {
		return enderecos;
	}

	public void setEnderecos(List<EnderecoDTO> enderecos) {
		this.enderecos = enderecos;
	}


	/**
	 * Município do endereço
	 * @return municipio
	 **/
	@ApiModelProperty(value = "Município do endereço")
	@Valid
	public MunicipioDTO getMunicipio() {
		return municipio;
	}

	public void setMunicipio(MunicipioDTO municipio) {
		this.municipio = municipio;
	}



}
