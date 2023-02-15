package br.gov.dataprev.centralservice.concal.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "respostaConcalTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RespostaConcalTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Boolean beneficioPosReforma2019;
	private CabecalhoConcalTO cabecalhoConcalTO;
	private DetalheConcalTO detalheConcalTO;
	private String erro;

	public Boolean getBeneficioPosReforma2019() {
		return beneficioPosReforma2019;
	}

	public void setBeneficioPosReforma2019(Boolean beneficioPosReforma2019) {
		this.beneficioPosReforma2019 = beneficioPosReforma2019;
	}

	public CabecalhoConcalTO getCabecalhoConcalTO() {
		return cabecalhoConcalTO;
	}

	public void setCabecalhoConcalTO(CabecalhoConcalTO cabecalhoConcalTO) {
		this.cabecalhoConcalTO = cabecalhoConcalTO;
	}

	public DetalheConcalTO getDetalheConcalTO() {
		return detalheConcalTO;
	}

	public void setDetalheConcalTO(DetalheConcalTO detalheConcalTO) {
		this.detalheConcalTO = detalheConcalTO;
	}

	public String getErro() {
		return erro;
	}

	public void setErro(String erro) {
		this.erro = erro;
	}

}
