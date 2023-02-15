package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoTrabalhadorAvulsoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoTrabalhadorAvulsoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private EmpregadorTO empregadorTO;
	private List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO;

	public PeriodoTrabalhadorAvulsoTO() {
		// Intencionalmente deixado em branco
	}

	public EmpregadorTO getEmpregadorTO() {
		return empregadorTO;
	}

	public void setEmpregadorTO(EmpregadorTO empregadorTO) {
		this.empregadorTO = empregadorTO;
	}

	public List<RemuneracaoOcupacaoTO> getListaRemuneracoesOcupacoesTO() {
		return listaRemuneracoesOcupacoesTO;
	}

	public void setListaRemuneracoesOcupacoesTO(List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO) {
		this.listaRemuneracoesOcupacoesTO = listaRemuneracoesOcupacoesTO;
	}

	public Boolean possuiRemuneracoesOcupacoes() {
		return getListaRemuneracoesOcupacoesTO() != null && !getListaRemuneracoesOcupacoesTO().isEmpty();
	}

}
