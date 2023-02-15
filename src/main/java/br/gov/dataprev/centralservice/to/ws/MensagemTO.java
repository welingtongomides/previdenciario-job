package br.gov.dataprev.centralservice.to.ws;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * Simples classe para encapsulamento de uma mensagem de retorno dos serviços
 * 
 * @author DATAPREV/DIT/DEAT/DIAS
 * @since 2014-09-12
 */
@XmlRootElement(name = "mensagemTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class MensagemTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String result;
	private Integer httpCode;

	public MensagemTO() {
		super();
	}

	public MensagemTO(String result) {
		super();
		this.result = result;
	}

	public MensagemTO(String result, Integer httpCode) {
		super();
		this.result = result;
		this.httpCode = httpCode;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public Integer getHttpCode() {
		return httpCode;
	}

	public void setHttpCode(Integer httpCode) {
		this.httpCode = httpCode;
	}

}
