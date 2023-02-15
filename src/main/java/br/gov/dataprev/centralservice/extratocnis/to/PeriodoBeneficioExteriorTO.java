package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoBeneficioExteriorTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoBeneficioExteriorTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;
	private static final String ORIGEM_VINCULO = "TEMPO DE BENEFÍCIO DO EXTERIOR";

	private String tipoBeneficio;
	private String paisAcordante;

	public PeriodoBeneficioExteriorTO() {
		// Intencionalmente deixado em branco
	}

	public String getTipoBeneficio() {
		return tipoBeneficio;
	}

	public void setTipoBeneficio(String tipoBeneficio) {
		this.tipoBeneficio = tipoBeneficio;
	}

	public String getPaisAcordante() {
		return paisAcordante;
	}

	public void setPaisAcordante(String paisAcordante) {
		this.paisAcordante = paisAcordante;
	}

	@XmlTransient
	public String getOrigemVinculo() {
		return ORIGEM_VINCULO;
	}

}
