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
@XmlRootElement(name = "descartes")
@XmlAccessorType(XmlAccessType.FIELD)
public class DescarteTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String salarioCorrigido;
	private String fator;
	private String coeficiente;
	private String data;
	private String seq;
	private String descarte;
	private String media;
	private String rmi;

	public String getSalarioCorrigido() {
		return salarioCorrigido;
	}

	public void setSalarioCorrigido(String salarioCorrigido) {
		this.salarioCorrigido = salarioCorrigido;
	}

	public String getFator() {
		return fator;
	}

	public void setFator(String fator) {
		this.fator = fator;
	}

	public String getCoeficiente() {
		return coeficiente;
	}

	public void setCoeficiente(String coeficiente) {
		this.coeficiente = coeficiente;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getSeq() {
		return seq;
	}

	public void setSeq(String seq) {
		this.seq = seq;
	}

	public String getDescarte() {
		return descarte;
	}

	public void setDescarte(String descarte) {
		this.descarte = descarte;
	}

	public String getMedia() {
		return media;
	}

	public void setMedia(String media) {
		this.media = media;
	}

	public String getRmi() {
		return rmi;
	}

	public void setRmi(String rmi) {
		this.rmi = rmi;
	}

}
