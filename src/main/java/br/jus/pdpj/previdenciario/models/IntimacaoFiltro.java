package br.jus.pdpj.previdenciario.models;

import java.util.Date;

import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.jus.pdpj.previdenciario.annotations.CpfCnpjValido;
import io.swagger.annotations.ApiModelProperty;

/**
 * 
 * @author Murillo Pontes
 *
 */
public class IntimacaoFiltro {

	@ApiModelProperty(name = "xPdpjCpfUsuarioOperador", value = "X-PDPJ-CPF-USUARIO-OPERADOR", example = "'93758798412'")
	private String xPdpjCpfUsuarioOperador;
	
	@ApiModelProperty(example = "'41509031073'", value = "CPF da pessoa física titular da ação.")
	@CpfCnpjValido(error="CPF invalido: ${validatedValue}.", type="CPF")
	private String cpf;

	@ApiModelProperty(example = "DANIEL GODINHO DE CAMARGO", value = "Nome da pessoa física titular da ação.")
	@Size(max = 200, message = "O nome do titular, Ultrapassou o limite de 200 caracteres.")
	private String nome;
	
	@ApiModelProperty(name = "dataCriacaoInicial", value = "Data Inicial de criação", example = "2022-01-01T00:00:00")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", locale = "pt-BR", timezone = "Brazil/East")
	private Date dataCriacaoInicial;

	@ApiModelProperty(name = "dataCriacaoFinal", value = "Data Final de criação", example = "2022-01-31T23:59:59")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", locale = "pt-BR", timezone = "Brazil/East")
	private Date dataCriacaoFinal;

	@ApiModelProperty(name = "dataTransitadoJulgado", value = "Parametro utilizado na solicitação de um Dossiê. Geralmente um CPF", example = "2022-01-31")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private String dataTransitadoJulgado;

	@ApiModelProperty(name = "numeroProtocoloPDPJ", value = "Nº do Protocolo PDPJ.", example = "f5135682-3597-4fde-8a69-49e632210fce")
	private String numeroProtocolo;

	@ApiModelProperty(name = "numeroProcesso", value = "Nº do Processo", example = "0016023-47.2019.4.03.1153")
	private String numeroProcesso;
	
	public String getxPdpjCpfUsuarioOperador() {
		return xPdpjCpfUsuarioOperador;
	}

	public void setxPdpjCpfUsuarioOperador(String xPdpjCpfUsuarioOperador) {
		this.xPdpjCpfUsuarioOperador = xPdpjCpfUsuarioOperador;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Date getDataCriacaoInicial() {
		return dataCriacaoInicial;
	}


	public void setDataCriacaoInicial(Date dataCriacaoInicial) {
		this.dataCriacaoInicial = dataCriacaoInicial;
	}

	public Date getDataCriacaoFinal() {
		return dataCriacaoFinal;
	}

	public void setDataCriacaoFinal(Date dataCriacaoFinal) {
		this.dataCriacaoFinal = dataCriacaoFinal;
	}

	public String getDataTransitadoJulgado() {
		return dataTransitadoJulgado;
	}

	public void setDataTransitadoJulgado(String dataTransitadoJulgado) {
		this.dataTransitadoJulgado = dataTransitadoJulgado;
	}

	public String getNumeroProtocolo() {
		return numeroProtocolo;
	}

	public void setNumeroProtocolo(String numeroProtocolo) {
		this.numeroProtocolo = numeroProtocolo;
	}

	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

}
