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
@XmlRootElement(name = "indices")
@XmlAccessorType(XmlAccessType.FIELD)
public class IndiceTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String seq;
	private String data;
	private String salario;
	private String indice;
	private String salarioCorrig;
	private String obs;
	private Boolean ehUltimoIndice;

	public String getSeq() {
		return seq;
	}

	public void setSeq(String seq) {
		this.seq = seq;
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

	public String getSalarioCorrig() {
		return salarioCorrig;
	}

	public void setSalarioCorrig(String salarioCorrig) {
		this.salarioCorrig = salarioCorrig;
	}

	public String getObs() {
		return obs;
	}

	public void setObs(String obs) {
		this.obs = obs;
	}

	public Boolean getEhUltimoIndice() {
		return ehUltimoIndice;
	}

	public void setEhUltimoIndice(Boolean ehUltimoIndice) {
		this.ehUltimoIndice = ehUltimoIndice;
	}

}
