package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.extratocnis.enums.CsNaturezaOcupacao;
import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoOcupacaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoOcupacaoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String descricao;
	private Date dataInicio;
	private Date dataFim;
	private String naturezaOcupacao;
	private CsNaturezaOcupacao csNaturezaOcupacao;
	private String ocupacao;
	private String categoriaESocial;

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataFim() {
		return dataFim;
	}

	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	@Deprecated
	public String getNaturezaOcupacao() {
		return naturezaOcupacao;
	}

	@Deprecated
	public void setNaturezaOcupacao(String naturezaOcupacao) {
		this.naturezaOcupacao = naturezaOcupacao;
	}

	public CsNaturezaOcupacao getCsNaturezaOcupacao() {
		return csNaturezaOcupacao;
	}

	public void setCsNaturezaOcupacao(CsNaturezaOcupacao csNaturezaOcupacao) {
		this.csNaturezaOcupacao = csNaturezaOcupacao;
	}

	public String getOcupacao() {
		return ocupacao;
	}

	public void setOcupacao(String ocupacao) {
		this.ocupacao = ocupacao;
	}

	public String getCategoriaESocial() {
		return categoriaESocial;
	}

	public void setCategoriaESocial(String categoriaESocial) {
		this.categoriaESocial = categoriaESocial;
	}

}
