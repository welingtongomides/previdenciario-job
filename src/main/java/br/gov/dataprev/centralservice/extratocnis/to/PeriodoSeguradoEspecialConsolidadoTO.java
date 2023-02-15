package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoSeguradoEspecialConsolidadoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoSeguradoEspecialConsolidadoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;
	private static final String ORIGEM_VINCULO = "PERÍODO DE ATIVIDADE DE SEGURADO ESPECIAL";

	private String situacao;
	private String indicadores;
	private List<IndicadorTO> listaIndicadoresTO;

	public PeriodoSeguradoEspecialConsolidadoTO() {
		// Intencionalmente deixado em branco
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

	@XmlTransient
	public String getOrigemVinculo() {
		return ORIGEM_VINCULO;
	}

}
