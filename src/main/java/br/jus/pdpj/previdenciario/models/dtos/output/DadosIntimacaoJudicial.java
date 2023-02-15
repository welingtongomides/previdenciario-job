package br.jus.pdpj.previdenciario.models.dtos.output;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

public class DadosIntimacaoJudicial {

	@JsonProperty("codigoForum")
	private Long codigoForum = null;
	
	@JsonProperty("idOrgaoJulgador")
	private Long idOrgaoJulgador = null;
	
	@JsonProperty("nomeOrgaoJulgador")
	private String nomeOrgaoJulgador = null;
	
	@JsonProperty("numeroVara")
	private Long numeroVara = null;

	@JsonProperty("cpf")
	private String cpf = null;

	@JsonProperty("nome")
	private String nome = null;

	@JsonProperty("bairro")
	private String bairro = null;

	@JsonProperty("cep")
	private String cep = null;

	@JsonProperty("complemento")
	private String complemento = null;

	@JsonProperty("logradouro")
	private String logradouro = null;

	@JsonProperty("codigoIbge")
	private String codigoIbge = null;

	@JsonProperty("uf")
	private String uf = null;

	@JsonProperty("municipio")
	private String municipio = null;



	public DadosIntimacaoJudicial(Long idOrgaoJulgador) {
		this.idOrgaoJulgador = idOrgaoJulgador;
	}

	/**
	 * O código do fórum conforme cadastrado no CNJ Corporativo
	 * @return codigoForum
	 **/
	@ApiModelProperty(value = "Código do fórum conforme cadastrado no CNJ Corporativo")
	public Long getCodigoForum() {
		return codigoForum;
	}

	public void setCodigoForum(Long codigoForum) {
		this.codigoForum = codigoForum;
	}

	/**
	 * O id do órgão julgador conforme cadastrado no CNJ Corporativo
	 * @return idOrgaoJulgadorCorporativo
	 **/
	@ApiModelProperty(value = "O id do órgão julgador conforme cadastrado no CNJ Corporativo")
	public Long getIdOrgaoJulgador() {
		return idOrgaoJulgador;
	}

	public String getNomeOrgaoJulgador() {
		return nomeOrgaoJulgador;
	}

	public void setNomeOrgaoJulgador(String nomeOrgaoJulgador) {
		this.nomeOrgaoJulgador = nomeOrgaoJulgador;
	}

	public void setIdOrgaoJulgador(Long idOrgaoJulgador) {
		this.idOrgaoJulgador = idOrgaoJulgador;
	}

	
	@ApiModelProperty(value = "Numeração da Vara")
	public Long getNumeroVara() {
		return numeroVara;
	}

	public void setNumeroVara(Long numeroVara) {
		this.numeroVara = numeroVara;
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

	@ApiModelProperty(required = true, value = "Nome do bairro")
	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	@ApiModelProperty(value = "Número do CEP")
	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	@ApiModelProperty(value = "Complemento, se houver")
	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	@ApiModelProperty(value = "Logradouro do endereço")
	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	@ApiModelProperty(value = "Código do IBGE")
	public String getCodigoIbge() {
		return codigoIbge;
	}

	public void setCodigoIbge(String codigoIbge) {
		this.codigoIbge = codigoIbge;
	}

	@ApiModelProperty(required = true, value = "Nome do município")
	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	@ApiModelProperty(required = true, value = "Sigla do Estado, com dois caracteres (ex: RN)")
	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}





}
