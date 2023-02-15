package br.jus.pdpj.previdenciario.models;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class VidaPrevidenciariaBeneficiosTO {

	@JsonProperty("indiceBeneficio")
	private Integer indiceBeneficio = null;
	
	private Integer quantidadeIntervalo = 0;	

	private Integer quantidadeMeses = 0;
	
	private Integer quantidadePintura = 0;
	
	private String colorPintura = "";

	@JsonProperty("numero")
	private String numero = null;

	@JsonProperty("especie")
	private String especie = null;

	@JsonProperty("codigoEspecie")
	private Integer codigoEspecie = null;

	@JsonProperty("situacao")
	private String situacao = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataInicio")
	private Date dataInicio = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataCessacao")
	private Date dataCessacao = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataProcessoIndeferido")
	private Date dataProcessoIndeferido = null;
	
	public Integer getIndiceBeneficio() {
		return indiceBeneficio;
	}

	public void setIndiceBeneficio(Integer indiceBeneficio) {
		this.indiceBeneficio = indiceBeneficio;
	}
	
	public Integer getQuantidadeIntervalo() {
		return quantidadeIntervalo;
	}

	public void setQuantidadeIntervalo(Integer quantidadeIntervalo) {
		this.quantidadeIntervalo = quantidadeIntervalo;
	}

	public Integer getQuantidadeMeses() {
		return quantidadeMeses;
	}

	public void setQuantidadeMeses(Integer quantidadeMeses) {
		this.quantidadeMeses = quantidadeMeses;
	}

	public Integer getQuantidadePintura() {
		return quantidadePintura;
	}

	public void setQuantidadePintura(Integer quantidadePintura) {
		this.quantidadePintura = quantidadePintura;
	}

	public String getColorPintura() {
		return colorPintura;
	}

	public void setColorPintura(String colorPintura) {
		this.colorPintura = colorPintura;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public Integer getCodigoEspecie() {
		return codigoEspecie;
	}

	public void setCodigoEspecie(Integer codigoEspecie) {
		this.codigoEspecie = codigoEspecie;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataCessacao() {
		return dataCessacao;
	}

	public void setDataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
	}

	public Date getDataProcessoIndeferido() {
		return dataProcessoIndeferido;
	}

	public void setDataProcessoIndeferido(Date dataProcessoIndeferido) {
		this.dataProcessoIndeferido = dataProcessoIndeferido;
	}

}
