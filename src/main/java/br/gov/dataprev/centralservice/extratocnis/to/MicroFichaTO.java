package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "microFichaTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class MicroFichaTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long nit;
	private String teCompetEmissao;
	private String teCompetContribuicao;

	public MicroFichaTO() {
		// Intencionalmente deixado em branco
	}

	public MicroFichaTO(Long nit, String teCompetEmissao, String teCompetContribuicao) {
		this.nit = nit;
		this.teCompetEmissao = teCompetEmissao;
		this.teCompetContribuicao = teCompetContribuicao;
	}

	public Long getNit() {
		return nit;
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	public String getTeCompetEmissao() {
		return teCompetEmissao;
	}

	public void setTeCompetEmissao(String teCompetEmissao) {
		this.teCompetEmissao = teCompetEmissao;
	}

	public String getTeCompetContribuicao() {
		return teCompetContribuicao;
	}

	public void setTeCompetContribuicao(String teCompetContribuicao) {
		this.teCompetContribuicao = teCompetContribuicao;
	}

}
