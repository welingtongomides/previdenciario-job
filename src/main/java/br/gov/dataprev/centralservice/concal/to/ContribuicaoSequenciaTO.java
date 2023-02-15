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
@XmlRootElement(name = "contribuicaoSequenciaTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class ContribuicaoSequenciaTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String numSequencia;
	private String data;
	private String salario;
	private String indice;
	private String salCor;
	private String obs;
	private String carencia;
	private String t1;
	private String t2;
	private String t3;

	public String getNumSequencia() {
		return numSequencia;
	}

	public void setNumSequencia(String numSequencia) {
		this.numSequencia = numSequencia;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getSalario() {
		return salario;
	}

	public void setSalario(String salario) {
		this.salario = salario;
	}

	public String getIndice() {
		return indice;
	}

	public void setIndice(String indice) {
		this.indice = indice;
	}

	public String getSalCor() {
		return salCor;
	}

	public void setSalCor(String salCor) {
		this.salCor = salCor;
	}

	public String getObs() {
		return obs;
	}

	public void setObs(String obs) {
		this.obs = obs;
	}

	public String getCarencia() {
		return carencia;
	}

	public void setCarencia(String carencia) {
		this.carencia = carencia;
	}

	public String getT1() {
		return t1;
	}

	public void setT1(String t1) {
		this.t1 = t1;
	}

	public String getT2() {
		return t2;
	}

	public void setT2(String t2) {
		this.t2 = t2;
	}

	public String getT3() {
		return t3;
	}

	public void setT3(String t3) {
		this.t3 = t3;
	}

}
