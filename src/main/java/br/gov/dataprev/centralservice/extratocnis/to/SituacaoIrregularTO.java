package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "situacaoIrregularTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class SituacaoIrregularTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Date dataExpediente;
	private String numeroExpediente;
	private String tipoExpediente;
	private String orgaoDemandante;

	public SituacaoIrregularTO() {
		// Intencionalmente deixado em branco
	}

	public Date getDataExpediente() {
		return dataExpediente;
	}

	public void setDataExpediente(Date dataExpediente) {
		this.dataExpediente = dataExpediente;
	}

	public String getNumeroExpediente() {
		return numeroExpediente;
	}

	public void setNumeroExpediente(String numeroExpediente) {
		this.numeroExpediente = numeroExpediente;
	}

	public String getTipoExpediente() {
		return tipoExpediente;
	}

	public void setTipoExpediente(String tipoExpediente) {
		this.tipoExpediente = tipoExpediente;
	}

	public String getOrgaoDemandante() {
		return orgaoDemandante;
	}

	public void setOrgaoDemandante(String orgaoDemandante) {
		this.orgaoDemandante = orgaoDemandante;
	}

}
