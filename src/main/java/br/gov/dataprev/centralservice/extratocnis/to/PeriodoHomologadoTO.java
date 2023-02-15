package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoHomologadoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoHomologadoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String origemVinculo;
	private List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO;

	public PeriodoHomologadoTO() {
		// Intencionalmente deixado em branco
	}

	public String getOrigemVinculo() {
		return origemVinculo;
	}

	public void setOrigemVinculo(String origemVinculo) {
		this.origemVinculo = origemVinculo;
	}

	public List<PeriodoOcupacaoTO> getListaPeriodosOcupacoesTO() {
		return listaPeriodosOcupacoesTO;
	}

	public void setListaPeriodosOcupacoesTO(List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO) {
		this.listaPeriodosOcupacoesTO = listaPeriodosOcupacoesTO;
	}

	public Boolean possuiPeriodosOcupacoes() {
		return getListaPeriodosOcupacoesTO() != null && !getListaPeriodosOcupacoesTO().isEmpty();
	}

}
