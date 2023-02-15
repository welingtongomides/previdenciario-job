package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "remuneracaoESocialTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RemuneracaoESocialTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private RemuneracaoTO remuneracaoTO;

	public RemuneracaoTO getRemuneracaoTO() {
		return remuneracaoTO;
	}

	public void setRemuneracaoTO(RemuneracaoTO remuneracaoTO) {
		this.remuneracaoTO = remuneracaoTO;
	}

}
