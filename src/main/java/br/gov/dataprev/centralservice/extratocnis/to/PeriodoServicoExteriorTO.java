package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoServicoExteriorTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoServicoExteriorTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;
	private static final String ORIGEM_VINCULO = "TEMPO DE SERVIÇO DO EXTERIOR";

	private String paisAcordante;
	private Boolean filiacaoObrigatoria;

	public PeriodoServicoExteriorTO() {
		// Intencionalmente deixado em branco
	}

	public String getPaisAcordante() {
		return paisAcordante;
	}

	public void setPaisAcordante(String paisAcordante) {
		this.paisAcordante = paisAcordante;
	}

	public Boolean getFiliacaoObrigatoria() {
		return filiacaoObrigatoria;
	}

	public void setFiliacaoObrigatoria(Boolean filiacaoObrigatoria) {
		this.filiacaoObrigatoria = filiacaoObrigatoria;
	}

	@XmlTransient
	public String getDescricaoFiliacaoObrigatoria() {
		return getFiliacaoObrigatoria() != null && getFiliacaoObrigatoria() ? "Sim" : "Não";
	}

	@XmlTransient
	public String getOrigemVinculo() {
		return ORIGEM_VINCULO;
	}

}
