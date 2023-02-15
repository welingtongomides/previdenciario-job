package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoReclusaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoReclusaoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private static final String ORIGEM_VINCULO = "RECLUSÃO";

	private String regime;

	public String getRegime() {
		return regime;
	}

	public void setRegime(String regime) {
		this.regime = regime;
	}

	@XmlTransient
	public String getOrigemVinculo() {
		return ORIGEM_VINCULO;
	}

}
