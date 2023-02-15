package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "remuneracaoOcupacaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RemuneracaoOcupacaoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private RemuneracaoTO remuneracaoTO;
	private PeriodoOcupacaoTO periodoOcupacaoTO;

	public RemuneracaoOcupacaoTO() {
		// Intencionalmente deixado em branco
	}

	public RemuneracaoTO getRemuneracaoTO() {
		return remuneracaoTO;
	}

	public void setRemuneracaoTO(RemuneracaoTO remuneracaoTO) {
		this.remuneracaoTO = remuneracaoTO;
	}

	public PeriodoOcupacaoTO getPeriodoOcupacaoTO() {
		return periodoOcupacaoTO;
	}

	public void setPeriodoOcupacaoTO(PeriodoOcupacaoTO periodoOcupacaoTO) {
		this.periodoOcupacaoTO = periodoOcupacaoTO;
	}

}
