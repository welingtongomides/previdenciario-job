package br.gov.dataprev.centralservice.cnis.pf.to;

import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "contatoTO")
public class ContatoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Short ddi;
	private Short ddd;
	private Long numero;

	public Short getDdi() {
		return ddi;
	}

	public void setDdi(Short ddi) {
		this.ddi = ddi;
	}

	public Short getDdd() {
		return ddd;
	}

	public void setDdd(Short ddd) {
		this.ddd = ddd;
	}

	public Long getNumero() {
		return numero;
	}

	public void setNumero(Long numero) {
		this.numero = numero;
	}

}
