package br.gov.dataprev.centralservice.extratocnis.to;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.extratocnis.enums.CsNaturezaOcupacao;
import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.FormatUtils;

@XmlRootElement(name = "contribuicaoConsolidadaTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class ContribuicaoConsolidadaTO extends DadosConsultaTO {

	public static final String SIGLA_IREC_INDPEND = "IREC-INDPEND";
	public static final String DESCRICAO_IREC_INDPEND = "Recolhimentos com indicadores/pendências";

	private static final long serialVersionUID = 1L;

	private Long nit;
	private String codigoPagamento;
	private String competencia;
	private Date dataPagamento;
	private BigDecimal valorContribuicao;
	private BigDecimal salarioContribuicao;
	private String indicadores;
	private Boolean inPgtoAtraso;
	private CsNaturezaOcupacao csNaturezaOcupacao;
	private List<IndicadorTO> listaIndicadoresTO;
	private List<PendenciaTO> listaPendenciasTO;
	private Boolean inRecolhimentoLei123 = Boolean.valueOf(false);
	private Boolean inDASMEI = Boolean.valueOf(false);

	public ContribuicaoConsolidadaTO() {
		// Intencionalmente deixado em branco
	}

	public Long getNit() {
		return nit;
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	public String getCodigoPagamento() {
		return codigoPagamento;
	}

	public void setCodigoPagamento(String codigoPagamento) {
		this.codigoPagamento = codigoPagamento;
	}

	public String getCompetencia() {
		return competencia;
	}

	public void setCompetencia(String competencia) {
		this.competencia = competencia;
	}

	public Date getDataPagamento() {
		return dataPagamento;
	}

	public void setDataPagamento(Date dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	public BigDecimal getValorContribuicao() {
		return valorContribuicao;
	}

	public void setValorContribuicao(BigDecimal valorContribuicao) {
		this.valorContribuicao = valorContribuicao;
	}

	public BigDecimal getSalarioContribuicao() {
		return salarioContribuicao;
	}

	public void setSalarioContribuicao(BigDecimal salarioContribuicao) {
		this.salarioContribuicao = salarioContribuicao;
	}

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	public Boolean getInPgtoAtraso() {
		return inPgtoAtraso;
	}

	public void setInPgtoAtraso(Boolean inPgtoAtraso) {
		this.inPgtoAtraso = inPgtoAtraso;
	}

	public CsNaturezaOcupacao getCsNaturezaOcupacao() {
		return csNaturezaOcupacao;
	}

	public void setCsNaturezaOcupacao(CsNaturezaOcupacao csNaturezaOcupacao) {
		this.csNaturezaOcupacao = csNaturezaOcupacao;
	}

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

	public List<PendenciaTO> getListaPendenciasTO() {
		return listaPendenciasTO;
	}

	public void setListaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
		this.listaPendenciasTO = listaPendenciasTO;
	}

	public String getNitFormatado() {
		return FormatUtils.getNitFormatado(getNit());
	}

	public Boolean getInRecolhimentoLei123() {
		return inRecolhimentoLei123;
	}

	public void setInRecolhimentoLei123(Boolean inRecolhimentoLei123) {
		this.inRecolhimentoLei123 = inRecolhimentoLei123;
	}

	public Boolean getInDASMEI() {
		return inDASMEI;
	}

	public void setInDASMEI(Boolean inDASMEI) {
		this.inDASMEI = inDASMEI;
	}

}
