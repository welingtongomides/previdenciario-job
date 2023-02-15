package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoContribuicaoConsolidadoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoContribuicaoConsolidadoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private List<ContribuicaoConsolidadaTO> listaContribuicoesConsolidadas;

	private String origemVinculo;

	public PeriodoContribuicaoConsolidadoTO() {
		// Intencionalmente deixado em branco
	}

	public List<ContribuicaoConsolidadaTO> getListaContribuicoesConsolidadas() {
		return listaContribuicoesConsolidadas;
	}

	public void setListaContribuicoesConsolidadas(List<ContribuicaoConsolidadaTO> listaContribuicoesConsolidadas) {
		this.listaContribuicoesConsolidadas = listaContribuicoesConsolidadas;
	}

	public String getOrigemVinculo() {
		return origemVinculo;
	}

	public void setOrigemVinculo(String origemVinculo) {
		this.origemVinculo = origemVinculo;
	}

	public Boolean possuiContribuicoes() {
		return getListaContribuicoesConsolidadas() != null && !getListaContribuicoesConsolidadas().isEmpty();
	}

}
