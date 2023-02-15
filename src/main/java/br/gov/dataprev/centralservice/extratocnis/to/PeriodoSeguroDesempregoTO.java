package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoSeguroDesempregoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoSeguroDesempregoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;
	private static final String ORIGEM_VINCULO = "SEGURO DESEMPREGO/SINE";

	private String tipoSeguroDesemprego;
	private String orgaoSeguroDesemprego;
	private String competenciaInicial;
	private String competenciaFinal;
	private Date dataRegistroSine;

	public PeriodoSeguroDesempregoTO() {
		// Intencionalmente deixado em branco
	}

	public String getTipoSeguroDesemprego() {
		return tipoSeguroDesemprego;
	}

	public void setTipoSeguroDesemprego(String tipoSeguroDesemprego) {
		this.tipoSeguroDesemprego = tipoSeguroDesemprego;
	}

	public String getOrgaoSeguroDesemprego() {
		return orgaoSeguroDesemprego;
	}

	public void setOrgaoSeguroDesemprego(String orgaoSeguroDesemprego) {
		this.orgaoSeguroDesemprego = orgaoSeguroDesemprego;
	}

	public String getCompetenciaInicial() {
		return competenciaInicial;
	}

	public void setCompetenciaInicial(String competenciaInicial) {
		this.competenciaInicial = competenciaInicial;
	}

	public String getCompetenciaFinal() {
		return competenciaFinal;
	}

	public void setCompetenciaFinal(String competenciaFinal) {
		this.competenciaFinal = competenciaFinal;
	}

	public Date getDataRegistroSine() {
		return dataRegistroSine;
	}

	public void setDataRegistroSine(Date dataRegistro) {
		this.dataRegistroSine = dataRegistro;
	}

	@XmlTransient
	public String getOrigemVinculo() {
		return ORIGEM_VINCULO;
	}

}
