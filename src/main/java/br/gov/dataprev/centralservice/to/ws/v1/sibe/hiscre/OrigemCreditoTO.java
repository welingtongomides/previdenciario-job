package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "origemCreditoTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class OrigemCreditoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer tipoOrigemCredito;
	private String nomeOrigemCredito;
	private String textoOrigemCredito;

	public Integer getTipoOrigemCredito() {
		return tipoOrigemCredito;
	}

	public void setTipoOrigemCredito(Integer tipoOrigemCredito) {
		this.tipoOrigemCredito = tipoOrigemCredito;
	}

	public String getNomeOrigemCredito() {
		return nomeOrigemCredito;
	}

	public void setNomeOrigemCredito(String nomeOrigemCredito) {
		this.nomeOrigemCredito = nomeOrigemCredito;
	}

	public String getTextoOrigemCredito() {
		return textoOrigemCredito;
	}

	public void setTextoOrigemCredito(String textoOrigemCredito) {
		this.textoOrigemCredito = textoOrigemCredito;
	}

}
