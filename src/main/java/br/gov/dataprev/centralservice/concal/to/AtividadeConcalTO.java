package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "atividadeConcalTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class AtividadeConcalTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String tpCalculo;
	private String tipoAtividade; // PRINCIPAL ou SECUNDARIA
	private String tituloAtividade; // Cálculo de Benefícios segundo a Lei.....
	private String tituloAtividadePosReforma2019;
	private String tituloAtividadePosReforma2019B42;
	private String dataInicioContribuicoes;
	private String dataFimContribuicoes;
	private List<ContribuicaoSequenciaTO> contribuicoesTO;
	private ResumoTO resumoTO;

	public String getTpCalculo() {
		return tpCalculo;
	}

	public void setTpCalculo(String tpCalculo) {
		this.tpCalculo = tpCalculo;
	}

	public String getTipoAtividade() {
		return tipoAtividade;
	}

	public void setTipoAtividade(String tipoAtividade) {
		this.tipoAtividade = tipoAtividade;
	}

	public String getTituloAtividade() {
		return tituloAtividade;
	}

	public void setTituloAtividade(String tituloAtividade) {
		this.tituloAtividade = tituloAtividade;
	}

	public String getTituloAtividadePosReforma2019() {
		return tituloAtividadePosReforma2019;
	}

	public void setTituloAtividadePosReforma2019(String tituloAtividadePosReforma2019) {
		this.tituloAtividadePosReforma2019 = tituloAtividadePosReforma2019;
	}

	public String getTituloAtividadePosReforma2019B42() {
		return tituloAtividadePosReforma2019B42;
	}

	public void setTituloAtividadePosReforma2019B42(String tituloAtividadePosReforma2019B42) {
		this.tituloAtividadePosReforma2019B42 = tituloAtividadePosReforma2019B42;
	}

	public String getDataInicioContribuicoes() {
		return dataInicioContribuicoes;
	}

	public void setDataInicioContribuicoes(String dataInicioContribuicoes) {
		this.dataInicioContribuicoes = dataInicioContribuicoes;
	}

	public String getDataFimContribuicoes() {
		return dataFimContribuicoes;
	}

	public void setDataFimContribuicoes(String dataFimContribuicoes) {
		this.dataFimContribuicoes = dataFimContribuicoes;
	}

	public List<ContribuicaoSequenciaTO> getContribuicoesTO() {
		return contribuicoesTO;
	}

	public void setContribuicoesTO(List<ContribuicaoSequenciaTO> contribuicoesTO) {
		this.contribuicoesTO = contribuicoesTO;
	}

	public ResumoTO getResumoTO() {
		return resumoTO;
	}

	public void setResumoTO(ResumoTO resumoTO) {
		this.resumoTO = resumoTO;
	}

}
