package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "atividadeTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class AtividadeTO extends DadosConsultaTO {
	private static final long serialVersionUID = 1L;

	private String descricaoTipoFiliado;
	private List<PeriodoOcupacaoTO> listaPeriodoOcupacaoTO;

	public AtividadeTO() {
		// Intencionalmente deixado em branco
	}

	public AtividadeTO(String descricaoTipoFiliado, List<PeriodoOcupacaoTO> listaPeriodoOcupacaoTO) {
		this.descricaoTipoFiliado = descricaoTipoFiliado;
		this.listaPeriodoOcupacaoTO = listaPeriodoOcupacaoTO;
	}

	public String getDescricaoTipoFiliado() {
		return descricaoTipoFiliado;
	}

	public void setDescricaoTipoFiliado(String descricaoTipoFiliado) {
		this.descricaoTipoFiliado = descricaoTipoFiliado;
	}

	public List<PeriodoOcupacaoTO> getListaPeriodoOcupacaoTO() {
		return listaPeriodoOcupacaoTO;
	}

	public void setListaPeriodoOcupacaoTO(List<PeriodoOcupacaoTO> listaPeriodoOcupacaoTO) {
		this.listaPeriodoOcupacaoTO = listaPeriodoOcupacaoTO;
	}
}
