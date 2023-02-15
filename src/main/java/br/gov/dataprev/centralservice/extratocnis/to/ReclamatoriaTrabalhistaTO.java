package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "reclamatoriaTrabalhistaTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class ReclamatoriaTrabalhistaTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Date inicio;
	private Date fim;
	private Integer vara;
	private Long processo;
	private Integer juizo;

	public ReclamatoriaTrabalhistaTO() {
		// Intencionalmente deixado em branco
	}

	public void setInicio(Date inicio) {
		this.inicio = inicio;
	}

	public void setFim(Date fim) {
		this.fim = fim;
	}

	public void setVara(Integer vara) {
		this.vara = vara;
	}

	public void setProcesso(Long processo) {
		this.processo = processo;
	}

	public void setJuizo(Integer juizo) {
		this.juizo = juizo;
	}

	public Date getInicio() {
		return inicio;
	}

	public Date getFim() {
		return fim;
	}

	public Integer getVara() {
		return vara;
	}

	public Long getProcesso() {
		return processo;
	}

	public Integer getJuizo() {
		return juizo;
	}

}
