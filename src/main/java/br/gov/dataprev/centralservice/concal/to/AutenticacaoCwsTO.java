package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "autenticacaoCwsTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class AutenticacaoCwsTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String numeroBeneficio;
	private String dataNascimento;
	private String nomeBeneficiario;
	private String cpfBeneficiario;
	private Boolean senhaCorreta; // null = não tem senha, true = acertou e false = errou

	public String getNumeroBeneficio() {
		return numeroBeneficio;
	}

	public void setNumeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getNomeBeneficiario() {
		return nomeBeneficiario;
	}

	public void setNomeBeneficiario(String nomeBeneficiario) {
		this.nomeBeneficiario = nomeBeneficiario;
	}

	public String getCpfBeneficiario() {
		return cpfBeneficiario;
	}

	public void setCpfBeneficiario(String cpfBeneficiario) {
		this.cpfBeneficiario = cpfBeneficiario;
	}

	public Boolean getSenhaCorreta() {
		return senhaCorreta;
	}

	public void setSenhaCorreta(Boolean senhaCorreta) {
		this.senhaCorreta = senhaCorreta;
	}

}
