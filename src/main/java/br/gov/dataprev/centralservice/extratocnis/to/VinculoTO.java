package br.gov.dataprev.centralservice.extratocnis.to;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.extratocnis.enums.CsTipoFiliado;
import br.gov.dataprev.centralservice.extratocnis.enums.CsTipoFonteInformacao;
import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.FormatUtils;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RemuneracaoImpressaoTO;

@XmlRootElement(name = "vinculoTO")
@XmlAccessorType(XmlAccessType.FIELD)
@Deprecated
public class VinculoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;
	private static final String NAO_CADASTRADO = "NÃO CADASTRADO";

	private Integer sequencia;
	private Long nit;
	private String tipoFiliado;
	private CsTipoFiliado csTipoFiliado;
	private String fonteInformacao;
	private CsTipoFonteInformacao csTipoFonteInformacao;
	private Long numeroDocumento;
	private BigInteger nuEventoESocial;
	private Date dataInicio;
	private Date dataFim;
	private String indicadores;
	private RelacaoTrabalhistaTO relacaoTrabalhistaTO;
	private PeriodoBeneficioTO periodoBeneficioTO;
	private PeriodoContribuicaoConsolidadoTO periodoContribuicaoConsolidadoTO;
	private PeriodoSeguradoEspecialConsolidadoTO periodoSeguradoEspecialConsolidadoTO;
	private PeriodoTrabalhadorAvulsoTO periodoTrabalhadorAvulsoTO;
	private PeriodoPrestadorServicoTO periodoPrestadorServicoTO;
	private PeriodoBeneficioExteriorTO periodoBeneficioExteriorTO;
	private PeriodoServicoExteriorTO periodoServicoExteriorTO;
	private PeriodoReclusaoTO periodoReclusaoTO;
	private PeriodoSeguroDesempregoTO periodoSeguroDesempregoTO;
	private PeriodoHomologadoTO periodoHomologadoTO;
	private List<PendenciaTO> listaPendenciasTO;
	private List<AcertoTO> listaAcertosTO;
	private List<IndicadorTO> listaIndicadoresTO;
	private List<SituacaoIrregularTO> listaSituacoesIrregularesTO;
	private List<PeriodoMarcaCtcTO> listaPeriodosMarcaCtcTO;

	public VinculoTO() {
		// Intencionalmente deixado em branco
	}

	public Integer getSequencia() {
		return sequencia;
	}

	public void setSequencia(Integer sequencia) {
		this.sequencia = sequencia;
	}

	public Long getNit() {
		return nit;
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	@Deprecated
	public String getTipoFiliado() {
		return tipoFiliado;
	}

	@Deprecated
	public void setTipoFiliado(String tipoFiliado) {
		this.tipoFiliado = tipoFiliado;
	}

	public CsTipoFiliado getCsTipoFiliado() {
		return csTipoFiliado;
	}

	public void setCsTipoFiliado(CsTipoFiliado csTipoFiliado) {
		this.csTipoFiliado = csTipoFiliado;
	}

	/**
	 * O campo fonteInformacao foi deprecado, utilizar o campo
	 * csTipoFonteInformacao.
	 * 
	 * @return String
	 */
	@Deprecated
	public String getFonteInformacao() {
		return fonteInformacao;
	}

	@Deprecated
	public void setFonteInformacao(String fonteInformacao) {
		this.fonteInformacao = fonteInformacao;
	}

	public CsTipoFonteInformacao getCsTipoFonteInformacao() {
		return csTipoFonteInformacao;
	}

	public void setCsTipoFonteInformacao(CsTipoFonteInformacao csTipoFonteInformacao) {
		this.csTipoFonteInformacao = csTipoFonteInformacao;
	}

	public void setTipoFonteInformacao(Byte codigo) {
		csTipoFonteInformacao = CsTipoFonteInformacao.valueOf(codigo);
	}

	public Long getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public BigInteger getNuEventoESocial() {
		return nuEventoESocial;
	}

	public void setNuEventoESocial(BigInteger nuEventoESocial) {
		this.nuEventoESocial = nuEventoESocial;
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

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	public RelacaoTrabalhistaTO getRelacaoTrabalhistaTO() {
		return relacaoTrabalhistaTO;
	}

	public void setRelacaoTrabalhistaTO(RelacaoTrabalhistaTO relacaoTrabalhistaTO) {
		this.relacaoTrabalhistaTO = relacaoTrabalhistaTO;
	}

	public PeriodoBeneficioTO getPeriodoBeneficioTO() {
		return periodoBeneficioTO;
	}

	public void setPeriodoBeneficioTO(PeriodoBeneficioTO periodoBeneficioTO) {
		this.periodoBeneficioTO = periodoBeneficioTO;
	}

	public PeriodoContribuicaoConsolidadoTO getPeriodoContribuicaoConsolidadoTO() {
		return periodoContribuicaoConsolidadoTO;
	}

	public void setPeriodoContribuicaoConsolidadoTO(PeriodoContribuicaoConsolidadoTO periodoContribuicaoConsolidadoTO) {
		this.periodoContribuicaoConsolidadoTO = periodoContribuicaoConsolidadoTO;
	}

	public PeriodoSeguradoEspecialConsolidadoTO getPeriodoSeguradoEspecialConsolidadoTO() {
		return periodoSeguradoEspecialConsolidadoTO;
	}

	public void setPeriodoSeguradoEspecialConsolidadoTO(
			PeriodoSeguradoEspecialConsolidadoTO periodoSeguradoEspecialConsolidadoTO) {
		this.periodoSeguradoEspecialConsolidadoTO = periodoSeguradoEspecialConsolidadoTO;
	}

	public PeriodoTrabalhadorAvulsoTO getPeriodoTrabalhadorAvulsoTO() {
		return periodoTrabalhadorAvulsoTO;
	}

	public void setPeriodoTrabalhadorAvulsoTO(PeriodoTrabalhadorAvulsoTO periodoTrabalhadorAvulsoTO) {
		this.periodoTrabalhadorAvulsoTO = periodoTrabalhadorAvulsoTO;
	}

	public PeriodoPrestadorServicoTO getPeriodoPrestadorServicoTO() {
		return periodoPrestadorServicoTO;
	}

	public void setPeriodoPrestadorServicoTO(PeriodoPrestadorServicoTO periodoPrestadorServicoTO) {
		this.periodoPrestadorServicoTO = periodoPrestadorServicoTO;
	}

	public PeriodoBeneficioExteriorTO getPeriodoBeneficioExteriorTO() {
		return periodoBeneficioExteriorTO;
	}

	public void setPeriodoBeneficioExteriorTO(PeriodoBeneficioExteriorTO periodoBeneficioExteriorTO) {
		this.periodoBeneficioExteriorTO = periodoBeneficioExteriorTO;
	}

	public PeriodoServicoExteriorTO getPeriodoServicoExteriorTO() {
		return periodoServicoExteriorTO;
	}

	public void setPeriodoServicoExteriorTO(PeriodoServicoExteriorTO periodoServicoExteriorTO) {
		this.periodoServicoExteriorTO = periodoServicoExteriorTO;
	}

	public PeriodoReclusaoTO getPeriodoReclusaoTO() {
		return periodoReclusaoTO;
	}

	public void setPeriodoReclusaoTO(PeriodoReclusaoTO periodoReclusaoTO) {
		this.periodoReclusaoTO = periodoReclusaoTO;
	}

	public PeriodoSeguroDesempregoTO getPeriodoSeguroDesempregoTO() {
		return periodoSeguroDesempregoTO;
	}

	public void setPeriodoSeguroDesempregoTO(PeriodoSeguroDesempregoTO periodoSeguroDesempregoTO) {
		this.periodoSeguroDesempregoTO = periodoSeguroDesempregoTO;
	}

	public PeriodoHomologadoTO getPeriodoHomologadoTO() {
		return periodoHomologadoTO;
	}

	public void setPeriodoHomologadoTO(PeriodoHomologadoTO periodoHomologadoTO) {
		this.periodoHomologadoTO = periodoHomologadoTO;
	}

	public List<PendenciaTO> getListaPendenciasTO() {
		return listaPendenciasTO;
	}

	public void setListaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
		this.listaPendenciasTO = listaPendenciasTO;
	}

	public List<AcertoTO> getListaAcertosTO() {
		return listaAcertosTO;
	}

	public void setListaAcertosTO(List<AcertoTO> listaAcertosTO) {
		this.listaAcertosTO = listaAcertosTO;
	}

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

	public List<SituacaoIrregularTO> getListaSituacoesIrregularesTO() {
		return listaSituacoesIrregularesTO;
	}

	public void setListaSituacoesIrregularesTO(List<SituacaoIrregularTO> listaSituacoesIrregularesTO) {
		this.listaSituacoesIrregularesTO = listaSituacoesIrregularesTO;
	}

	public List<PeriodoMarcaCtcTO> getListaPeriodosMarcaCtcTO() {
		return listaPeriodosMarcaCtcTO;
	}

	public void setListaPeriodosMarcaCtcTO(List<PeriodoMarcaCtcTO> listaPeriodosMarcaCtcTO) {
		this.listaPeriodosMarcaCtcTO = listaPeriodosMarcaCtcTO;
	}

	public String getNitFormatado() {
		return FormatUtils.getNitFormatado(getNit());
	}

	public String getCodigoVinculo() {
		if (isVinculoTrabalhista() && getRelacaoTrabalhistaTO().getEmpregadorTO() != null) {
			return getRelacaoTrabalhistaTO().getEmpregadorTO().getCodigoEmpregadorFormatado();
		}
		if (isVinculoBeneficio()) {
			return getPeriodoBeneficioTO().getNumeroBeneficio();
		}
		if (isVinculoTrabalhadorAvulso()) {
			return getPeriodoTrabalhadorAvulsoTO().getEmpregadorTO().getCodigoEmpregadorFormatado();
		}
		if (isVinculoPrestadorServico()) {
			return getPeriodoPrestadorServicoTO().getEmpregadorTO().getCodigoEmpregadorFormatado();
		}
		return null;
	}

	public String getNomeVinculo() {
		if (isVinculoTrabalhista()) {
			if (getRelacaoTrabalhistaTO().getEmpregadorTO() != null) {
				final String nomeEmpregador = getRelacaoTrabalhistaTO().getEmpregadorTO().getNomeEmpregador();
				return nomeEmpregador != null && !nomeEmpregador.isEmpty() ? nomeEmpregador : NAO_CADASTRADO;
			}
			if (getRelacaoTrabalhistaTO().isRelacaoTrabalhistaServicoMilitar()) {
				return getRelacaoTrabalhistaTO().getOrgaoMinisterioDefesa();
			}
		}
		if (isVinculoBeneficio()) {
			return getPeriodoBeneficioTO().getNomeBeneficio();
		}
		if (isVinculoContribuicao()) {
			return getPeriodoContribuicaoConsolidadoTO().getOrigemVinculo();
		}
		if (isVinculoSeguradoEspecial()) {
			return getPeriodoSeguradoEspecialConsolidadoTO().getOrigemVinculo();
		}
		if (isVinculoTrabalhadorAvulso()) {
			return getPeriodoTrabalhadorAvulsoTO().getEmpregadorTO().getNomeEmpregador();
		}
		if (isVinculoPrestadorServico()) {
			return getPeriodoPrestadorServicoTO().getEmpregadorTO().getNomeEmpregador();
		}
		if (isVinculoBeneficioExterior()) {
			return getPeriodoBeneficioExteriorTO().getOrigemVinculo();
		}
		if (isVinculoServicoExterior()) {
			return getPeriodoServicoExteriorTO().getOrigemVinculo();
		}
		if (isVinculoReclusao()) {
			return getPeriodoReclusaoTO().getOrigemVinculo();
		}
		if (isVinculoSeguroDesemprego()) {
			return getPeriodoSeguroDesempregoTO().getOrigemVinculo();
		}
		if (isVinculoPeriodoHomologado()) {
			return getPeriodoHomologadoTO().getOrigemVinculo();
		}
		return null;
	}

	public String getUltimaRemuneracao() {
		if (isVinculoTrabalhista()) {
			return getRelacaoTrabalhistaTO().getUltimaRemuneracao();
		}
		return null;
	}

	public List<PeriodoOcupacaoTO> getListaPeriodosOcupacoes() {
		if (isVinculoTrabalhista()) {
			return getRelacaoTrabalhistaTO().getListaPeriodosOcupacoesTO();
		}
		if (isVinculoPeriodoHomologado()) {
			return getPeriodoHomologadoTO().getListaPeriodosOcupacoesTO();
		}
		return null;
	}

	public Boolean isVinculoTrabalhista() {
		return getRelacaoTrabalhistaTO() != null;
	}

	public Boolean isVinculoBeneficio() {
		return getPeriodoBeneficioTO() != null;
	}

	public Boolean isVinculoContribuicao() {
		return getPeriodoContribuicaoConsolidadoTO() != null;
	}

	public Boolean isVinculoSeguradoEspecial() {
		return getPeriodoSeguradoEspecialConsolidadoTO() != null;
	}

	public Boolean isVinculoTrabalhadorAvulso() {
		return getPeriodoTrabalhadorAvulsoTO() != null;
	}

	public Boolean isVinculoPrestadorServico() {
		return getPeriodoPrestadorServicoTO() != null;
	}

	public Boolean isVinculoBeneficioExterior() {
		return getPeriodoBeneficioExteriorTO() != null;
	}

	public Boolean isVinculoServicoExterior() {
		return getPeriodoServicoExteriorTO() != null;
	}

	public Boolean isVinculoReclusao() {
		return getPeriodoReclusaoTO() != null;
	}

	public Boolean isVinculoSeguroDesemprego() {
		return getPeriodoSeguroDesempregoTO() != null;
	}

	public Boolean isVinculoPeriodoHomologado() {
		return getPeriodoHomologadoTO() != null;
	}

	public Boolean possuiRemuneracoes() {
		Boolean condicao1 = isVinculoTrabalhista() && getRelacaoTrabalhistaTO().possuiQualquerRemuneracao();
		Boolean condicao2 = isVinculoBeneficio() && getPeriodoBeneficioTO().possuiRemuneracoes();
		return condicao1 || condicao2;
	}

	public Boolean possuiRemuneracoesOcupacoes() {
		Boolean condicao1 = isVinculoTrabalhadorAvulso()
				&& getPeriodoTrabalhadorAvulsoTO().possuiRemuneracoesOcupacoes();
		Boolean condicao2 = isVinculoPrestadorServico() && getPeriodoPrestadorServicoTO().possuiRemuneracoesOcupacoes();
		return condicao1 || condicao2;
	}

	public Boolean possuiPeriodosOcupacoes() {
		return (isVinculoTrabalhista() && getRelacaoTrabalhistaTO().possuiPeriodosOcupacoes())
				|| (isVinculoPeriodoHomologado() && getPeriodoHomologadoTO().possuiPeriodosOcupacoes());
	}

	public Boolean possuiSituacoesIrregulares() {
		return getListaSituacoesIrregularesTO() != null && !getListaSituacoesIrregularesTO().isEmpty();
	}

	public Boolean possuiPeriodosMarcaCtc() {
		return getListaPeriodosMarcaCtcTO() != null && !getListaPeriodosMarcaCtcTO().isEmpty();
	}

	public Boolean possuiAfastamentos() {
		return (isVinculoTrabalhista() && getRelacaoTrabalhistaTO().possuiAfastamentos());
	}

	public Boolean possuiContribuicoes() {
		return isVinculoContribuicao() && getPeriodoContribuicaoConsolidadoTO().possuiContribuicoes();
	}

	public Boolean possuiQualquerRemuneracao() {
		return possuiRemuneracoes() || possuiRemuneracoesOcupacoes() || possuiContribuicoes();
	}

	public List<RemuneracaoTO> getListaRemuneracoesTO() {
		if (isVinculoTrabalhista()) {
			return getRelacaoTrabalhistaTO().getListaRemuneracoesTO();
		}
		if (isVinculoBeneficio()) {
			return getPeriodoBeneficioTO().getListaRemuneracoesTO();
		}
		return null;
	}

	public List<RemuneracaoOcupacaoTO> getListaRemuneracoesOcupacoesTO() {
		if (isVinculoTrabalhadorAvulso()) {
			return getPeriodoTrabalhadorAvulsoTO().getListaRemuneracoesOcupacoesTO();
		}
		if (isVinculoPrestadorServico()) {
			return getPeriodoPrestadorServicoTO().getListaRemuneracoesOcupacoesTO();
		}
		return null;
	}

	public List<RemuneracaoTO> getListaRemuneracoesDecimoTerceiroTO() {
		if (isVinculoTrabalhista()) {
			return getRelacaoTrabalhistaTO().getListaRemuneracoesDecimoTerceiroTO();
		}
		return null;
	}

	public List<ContribuicaoConsolidadaTO> getListaContribuicoesTO() {
		if (isVinculoContribuicao()) {
			return getPeriodoContribuicaoConsolidadoTO().getListaContribuicoesConsolidadas();
		}
		return null;
	}

	public List<ContribuicaoImpressaoTO> getListaContribuicaoImpressaoTO() {
		// FIXME murillo.marinho erros de compilação adicionado parametro na mão
//		return RelatorioUtils.obterListaContribuicaoImpressaoTOV2(getListaContribuicoesTO());
//		return RelatorioUtils.obterListaContribuicaoImpressaoTOV2(getListaContribuicoesTO(), Boolean.TRUE);
		return null;
	}

	public List<RemuneracaoImpressaoTO> getListaRemuneracaoImpressaoTO() {
//		return RelatorioUtils.obterListaRemuneracaoImpressaoTOV2(getListaRemuneracoesTO());
		return null;
	}

	public List<RemuneracaoOcupacaoImpressaoTO> getListaRemuneracaoOcupacaoImpressaoTO() {
//		return RelatorioUtils.obterListaRemuneracaoOcupacaoImpressaoTOV2(getListaRemuneracoesOcupacoesTO());
		return null;
	}

}
