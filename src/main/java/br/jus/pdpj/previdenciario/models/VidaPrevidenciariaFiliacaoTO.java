package br.jus.pdpj.previdenciario.models;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class VidaPrevidenciariaFiliacaoTO {

	private Integer indiceSequencia;

	private String tipo;
	
	private String cnpjEmpregador;
	
	private String nomeEmpregador;
	
	private Boolean vinculoTrabalhista;

	private Boolean vinculoBeneficio;

	private Boolean vinculoContribuicao;

	private Boolean vinculoTrabalhadorAvulso;

	private Boolean vinculoPrestadorServico;

	private Boolean vinculoSeguradoEspecial;
	
	private Integer quantidadeMeses = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataInicio")
	private Date dataInicio = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataFim")
	private Date dataFim = null;

	public Integer getIndiceSequencia() {
		return indiceSequencia;
	}

	public void setIndiceSequencia(Integer indiceSequencia) {
		this.indiceSequencia = indiceSequencia;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getCnpjEmpregador() {
		return cnpjEmpregador;
	}

	public void setCnpjEmpregador(String cnpjEmpregador) {
		this.cnpjEmpregador = cnpjEmpregador;
	}

	public String getNomeEmpregador() {
		return nomeEmpregador;
	}

	public void setNomeEmpregador(String nomeEmpregador) {
		this.nomeEmpregador = nomeEmpregador;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataFim() {
		return dataFim;
	}

	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	public Boolean getVinculoTrabalhista() {
		return vinculoTrabalhista;
	}

	public void setVinculoTrabalhista(Boolean vinculoTrabalhista) {
		this.vinculoTrabalhista = vinculoTrabalhista;
	}

	public Boolean getVinculoBeneficio() {
		return vinculoBeneficio;
	}

	public void setVinculoBeneficio(Boolean vinculoBeneficio) {
		this.vinculoBeneficio = vinculoBeneficio;
	}

	public Boolean getVinculoContribuicao() {
		return vinculoContribuicao;
	}

	public void setVinculoContribuicao(Boolean vinculoContribuicao) {
		this.vinculoContribuicao = vinculoContribuicao;
	}

	public Boolean getVinculoTrabalhadorAvulso() {
		return vinculoTrabalhadorAvulso;
	}

	public void setVinculoTrabalhadorAvulso(Boolean vinculoTrabalhadorAvulso) {
		this.vinculoTrabalhadorAvulso = vinculoTrabalhadorAvulso;
	}

	public Boolean getVinculoPrestadorServico() {
		return vinculoPrestadorServico;
	}

	public void setVinculoPrestadorServico(Boolean vinculoPrestadorServico) {
		this.vinculoPrestadorServico = vinculoPrestadorServico;
	}

	public Boolean getVinculoSeguradoEspecial() {
		return vinculoSeguradoEspecial;
	}

	public void setVinculoSeguradoEspecial(Boolean vinculoSeguradoEspecial) {
		this.vinculoSeguradoEspecial = vinculoSeguradoEspecial;
	}

	public Integer getQuantidadeMeses() {
		return quantidadeMeses;
	}

	public void setQuantidadeMeses(Integer quantidadeMeses) {
		this.quantidadeMeses = quantidadeMeses;
	}

	
	
}
