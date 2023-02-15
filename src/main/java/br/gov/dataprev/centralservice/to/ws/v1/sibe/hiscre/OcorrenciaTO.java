package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "ocorrenciaTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class OcorrenciaTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer idOcorrencia;
	private String nomeOcorrencia;
	private String textoOcorrencia;

	public Integer getIdOcorrencia() {
		return idOcorrencia;
	}

	public void setIdOcorrencia(Integer idOcorrencia) {
		this.idOcorrencia = idOcorrencia;
	}

	public String getNomeOcorrencia() {
		return nomeOcorrencia;
	}

	public void setNomeOcorrencia(String nomeOcorrencia) {
		this.nomeOcorrencia = nomeOcorrencia;
	}

	public String getTextoOcorrencia() {
		return textoOcorrencia;
	}

	public void setTextoOcorrencia(String textoOcorrencia) {
		this.textoOcorrencia = textoOcorrencia;
	}
}
