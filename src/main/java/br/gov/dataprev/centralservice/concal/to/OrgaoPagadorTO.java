package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author tiago.nonoai
 */
@XmlRootElement(name = "orgaoPagadorTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class OrgaoPagadorTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String banco;
	private String agencia;
	private String agenciaNumero;
	private String agenciaDescricao;
	private String endereco;
	private String bairro;

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public String getAgenciaNumero() {
		return agenciaNumero;
	}

	public void setAgenciaNumero(String agenciaNumero) {
		this.agenciaNumero = agenciaNumero;
	}

	public String getAgenciaDescricao() {
		return agenciaDescricao;
	}

	public void setAgenciaDescricao(String agenciaDescricao) {
		this.agenciaDescricao = agenciaDescricao;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

}
