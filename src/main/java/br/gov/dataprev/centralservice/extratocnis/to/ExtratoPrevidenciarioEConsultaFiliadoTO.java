package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.cnis.pf.to.ConsultaFiliadoTO;
import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "extratoPrevidenciarioEConsultaFiliadoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class ExtratoPrevidenciarioEConsultaFiliadoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	Integer especie;
	ExtratoPrevidenciarioTO extrato;
	ConsultaFiliadoTO consultaFiliado;

	public Integer getEspecie() {
		return especie;
	}

	public void setEspecie(Integer especie) {
		this.especie = especie;
	}

	public ExtratoPrevidenciarioTO getExtrato() {
		return extrato;
	}

	public void setExtrato(ExtratoPrevidenciarioTO extrato) {
		this.extrato = extrato;
	}

	public ConsultaFiliadoTO getConsultaFiliado() {
		return consultaFiliado;
	}

	public void setConsultaFiliado(ConsultaFiliadoTO consultaFiliado) {
		this.consultaFiliado = consultaFiliado;
	}

}
