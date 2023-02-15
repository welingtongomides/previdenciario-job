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
@XmlRootElement(name = "comDescartes")
@XmlAccessorType(XmlAccessType.FIELD)
public class ComDescarteTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String somaSalarios;
	private String qtContrib;
	private String mediaSalariosContrib;
	private String carencia;

	public String getSomaSalarios() {
		return somaSalarios;
	}

	public void setSomaSalarios(String somaSalarios) {
		this.somaSalarios = somaSalarios;
	}

	public String getQtContrib() {
		return qtContrib;
	}

	public void setQtContrib(String qtContrib) {
		this.qtContrib = qtContrib;
	}

	public String getMediaSalariosContrib() {
		return mediaSalariosContrib;
	}

	public void setMediaSalariosContrib(String mediaSalariosContrib) {
		this.mediaSalariosContrib = mediaSalariosContrib;
	}

	public String getCarencia() {
		return carencia;
	}

	public void setCarencia(String carencia) {
		this.carencia = carencia;
	}

}
