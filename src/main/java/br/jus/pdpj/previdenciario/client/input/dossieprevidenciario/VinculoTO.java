package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import br.jus.pdpj.previdenciario.utils.RelatorioUtils;
import io.swagger.annotations.ApiModelProperty;

/**
 * VinculoTO
 */
@Validated

public class VinculoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@JsonProperty("sequencia")
	private Integer sequencia = null;

	@JsonProperty("nit")
	private Long nit = null;

	@JsonProperty("tipoFiliado")
	private String tipoFiliado = null;

	@JsonProperty("csTipoFiliado")
	private CsTipoFiliado csTipoFiliado = null;

	@JsonProperty("fonteInformacao")
	private String fonteInformacao = null;

	@JsonProperty("csTipoFonteInformacao")
	private CsTipoFonteInformacao csTipoFonteInformacao = null;

	@JsonProperty("numeroDocumento")
	private Long numeroDocumento = null;

	@JsonProperty("nuEventoESocial")
	private BigInteger nuEventoESocial = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataInicio")
	private Date dataInicio = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataFim")
	private Date dataFim = null;

	@JsonProperty("indicadores")
	private String indicadores = null;

	@JsonProperty("relacaoTrabalhistaTO")
	private RelacaoTrabalhistaTO relacaoTrabalhistaTO = null;

	@JsonProperty("periodoBeneficioTO")
	private PeriodoBeneficioTO periodoBeneficioTO = null;

	@JsonProperty("periodoContribuicaoConsolidadoTO")
	private PeriodoContribuicaoConsolidadoTO periodoContribuicaoConsolidadoTO = null;

	@JsonProperty("periodoSeguradoEspecialConsolidadoTO")
	private PeriodoSeguradoEspecialConsolidadoTO periodoSeguradoEspecialConsolidadoTO = null;

	@JsonProperty("periodoTrabalhadorAvulsoTO")
	private PeriodoTrabalhadorAvulsoTO periodoTrabalhadorAvulsoTO = null;

	@JsonProperty("periodoPrestadorServicoTO")
	private PeriodoPrestadorServicoTO periodoPrestadorServicoTO = null;

	@JsonProperty("periodoBeneficioExteriorTO")
	private PeriodoBeneficioExteriorTO periodoBeneficioExteriorTO = null;

	@JsonProperty("periodoServicoExteriorTO")
	private PeriodoServicoExteriorTO periodoServicoExteriorTO = null;

	@JsonProperty("periodoReclusaoTO")
	private PeriodoReclusaoTO periodoReclusaoTO = null;

	@JsonProperty("periodoSeguroDesempregoTO")
	private PeriodoSeguroDesempregoTO periodoSeguroDesempregoTO = null;

	@JsonProperty("periodoHomologadoTO")
	private PeriodoHomologadoTO periodoHomologadoTO = null;

	@JsonProperty("listaPendenciasTO")
	@Valid
	private List<PendenciaTO> listaPendenciasTO = null;

	@JsonProperty("listaAcertosTO")
	@Valid
	private List<AcertoTO> listaAcertosTO = null;

	@JsonProperty("listaIndicadoresTO")
	@Valid
	private List<IndicadorTO> listaIndicadoresTO = null;

	@JsonProperty("listaSituacoesIrregularesTO")
	@Valid
	private List<SituacaoIrregularTO> listaSituacoesIrregularesTO = null;

	@JsonProperty("listaPeriodosMarcaCtcTO")
	@Valid
	private List<PeriodoMarcaCtcTO> listaPeriodosMarcaCtcTO = null;

	@JsonProperty("nitFormatado")
	private String nitFormatado = null;

	@JsonProperty("codigoVinculo")
	private String codigoVinculo = null;

	@JsonProperty("nomeVinculo")
	private String nomeVinculo = null;

	@JsonProperty("ultimaRemuneracao")
	private String ultimaRemuneracao = null;

	@JsonProperty("listaPeriodosOcupacoes")
	@Valid
	private List<PeriodoOcupacaoTO> listaPeriodosOcupacoes = null;

	@JsonProperty("vinculoTrabalhista")
	private Boolean vinculoTrabalhista = null;

	@JsonProperty("vinculoBeneficio")
	private Boolean vinculoBeneficio = null;

	@JsonProperty("vinculoContribuicao")
	private Boolean vinculoContribuicao = null;

	@JsonProperty("vinculoTrabalhadorAvulso")
	private Boolean vinculoTrabalhadorAvulso = null;

	@JsonProperty("vinculoPrestadorServico")
	private Boolean vinculoPrestadorServico = null;

	@JsonProperty("vinculoSeguradoEspecial")
	private Boolean vinculoSeguradoEspecial = null;

	@JsonProperty("tipoFonteInformacao")
	private String tipoFonteInformacao = null;

	@JsonProperty("vinculoBeneficioExterior")
	private Boolean vinculoBeneficioExterior = null;

	@JsonProperty("vinculoServicoExterior")
	private Boolean vinculoServicoExterior = null;

	@JsonProperty("vinculoReclusao")
	private Boolean vinculoReclusao = null;

	@JsonProperty("vinculoSeguroDesemprego")
	private Boolean vinculoSeguroDesemprego = null;

	@JsonProperty("vinculoPeriodoHomologado")
	private Boolean vinculoPeriodoHomologado = null;

	@JsonProperty("listaRemuneracoesTO")
	@Valid
	private List<RemuneracaoTO> listaRemuneracoesTO = null;

	@JsonProperty("listaRemuneracoesOcupacoesTO")
	@Valid
	private List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO = null;

	@JsonProperty("listaRemuneracoesDecimoTerceiroTO")
	@Valid
	private List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO = null;

	@JsonProperty("listaContribuicoesTO")
	@Valid
	private List<ContribuicaoConsolidadaTO> listaContribuicoesTO = null;

	@JsonProperty("listaContribuicaoImpressaoTO")
	@Valid
	private List<ContribuicaoImpressaoTO> listaContribuicaoImpressaoTO = null;

	@JsonProperty("listaRemuneracaoImpressaoTO")
	@Valid
	private List<RemuneracaoImpressaoTO> listaRemuneracaoImpressaoTO = null;

	@JsonProperty("listaRemuneracaoOcupacaoImpressaoTO")
	@Valid
	private List<RemuneracaoOcupacaoImpressaoTO> listaRemuneracaoOcupacaoImpressaoTO = null;

	public VinculoTO sequencia(Integer sequencia) {
		this.sequencia = sequencia;
		return this;
	}

	/**
	 * Get sequencia
	 * 
	 * @return sequencia
	 **/
	@ApiModelProperty(value = "")

	public Integer getSequencia() {
		return sequencia;
	}

	public void setSequencia(Integer sequencia) {
		this.sequencia = sequencia;
	}

	public VinculoTO nit(Long nit) {
		this.nit = nit;
		return this;
	}

	/**
	 * Get nit
	 * 
	 * @return nit
	 **/
	@ApiModelProperty(value = "")

	public Long getNit() {
		return nit;
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	public VinculoTO tipoFiliado(String tipoFiliado) {
		this.tipoFiliado = tipoFiliado;
		return this;
	}

	/**
	 * Get tipoFiliado
	 * 
	 * @return tipoFiliado
	 **/
	@ApiModelProperty(value = "")

	public String getTipoFiliado() {
		return tipoFiliado;
	}

	public void setTipoFiliado(String tipoFiliado) {
		this.tipoFiliado = tipoFiliado;
	}

	public VinculoTO csTipoFiliado(CsTipoFiliado csTipoFiliado) {
		this.csTipoFiliado = csTipoFiliado;
		return this;
	}

	/**
	 * Get csTipoFiliado
	 * 
	 * @return csTipoFiliado
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public CsTipoFiliado getCsTipoFiliado() {
		return csTipoFiliado;
	}

	public void setCsTipoFiliado(CsTipoFiliado csTipoFiliado) {
		this.csTipoFiliado = csTipoFiliado;
	}

	public VinculoTO fonteInformacao(String fonteInformacao) {
		this.fonteInformacao = fonteInformacao;
		return this;
	}

	/**
	 * Get fonteInformacao
	 * 
	 * @return fonteInformacao
	 **/
	@ApiModelProperty(value = "")

	public String getFonteInformacao() {
		return fonteInformacao;
	}

	public void setFonteInformacao(String fonteInformacao) {
		this.fonteInformacao = fonteInformacao;
	}

	public VinculoTO csTipoFonteInformacao(CsTipoFonteInformacao csTipoFonteInformacao) {
		this.csTipoFonteInformacao = csTipoFonteInformacao;
		return this;
	}

	/**
	 * Get csTipoFonteInformacao
	 * 
	 * @return csTipoFonteInformacao
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public CsTipoFonteInformacao getCsTipoFonteInformacao() {
		return csTipoFonteInformacao;
	}

	public void setCsTipoFonteInformacao(CsTipoFonteInformacao csTipoFonteInformacao) {
		this.csTipoFonteInformacao = csTipoFonteInformacao;
	}

	public VinculoTO numeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
		return this;
	}

	/**
	 * Get numeroDocumento
	 * 
	 * @return numeroDocumento
	 **/
	@ApiModelProperty(value = "")

	public Long getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public VinculoTO nuEventoESocial(BigInteger nuEventoESocial) {
		this.nuEventoESocial = nuEventoESocial;
		return this;
	}

	/**
	 * Get nuEventoESocial
	 * 
	 * @return nuEventoESocial
	 **/
	@ApiModelProperty(value = "")
	public BigInteger getNuEventoESocial() {
		return nuEventoESocial;
	}

	public void setNuEventoESocial(BigInteger nuEventoESocial) {
		this.nuEventoESocial = nuEventoESocial;
	}

	public VinculoTO dataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
		return this;
	}

	/**
	 * Get dataInicio
	 * 
	 * @return dataInicio
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public VinculoTO dataFim(Date dataFim) {
		this.dataFim = dataFim;
		return this;
	}

	/**
	 * Get dataFim
	 * 
	 * @return dataFim
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataFim() {
		return dataFim;
	}

	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	public VinculoTO indicadores(String indicadores) {
		this.indicadores = indicadores;
		return this;
	}

	/**
	 * Get indicadores
	 * 
	 * @return indicadores
	 **/
	@ApiModelProperty(value = "")

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	public VinculoTO relacaoTrabalhistaTO(RelacaoTrabalhistaTO relacaoTrabalhistaTO) {
		this.relacaoTrabalhistaTO = relacaoTrabalhistaTO;
		return this;
	}

	/**
	 * Get relacaoTrabalhistaTO
	 * 
	 * @return relacaoTrabalhistaTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public RelacaoTrabalhistaTO getRelacaoTrabalhistaTO() {
		return relacaoTrabalhistaTO;
	}

	public void setRelacaoTrabalhistaTO(RelacaoTrabalhistaTO relacaoTrabalhistaTO) {
		this.relacaoTrabalhistaTO = relacaoTrabalhistaTO;
	}

	public VinculoTO periodoBeneficioTO(PeriodoBeneficioTO periodoBeneficioTO) {
		this.periodoBeneficioTO = periodoBeneficioTO;
		return this;
	}

	/**
	 * Get periodoBeneficioTO
	 * 
	 * @return periodoBeneficioTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoBeneficioTO getPeriodoBeneficioTO() {
		return periodoBeneficioTO;
	}

	public void setPeriodoBeneficioTO(PeriodoBeneficioTO periodoBeneficioTO) {
		this.periodoBeneficioTO = periodoBeneficioTO;
	}

	public VinculoTO periodoContribuicaoConsolidadoTO(
			PeriodoContribuicaoConsolidadoTO periodoContribuicaoConsolidadoTO) {
		this.periodoContribuicaoConsolidadoTO = periodoContribuicaoConsolidadoTO;
		return this;
	}

	/**
	 * Get periodoContribuicaoConsolidadoTO
	 * 
	 * @return periodoContribuicaoConsolidadoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoContribuicaoConsolidadoTO getPeriodoContribuicaoConsolidadoTO() {
		return periodoContribuicaoConsolidadoTO;
	}

	public void setPeriodoContribuicaoConsolidadoTO(PeriodoContribuicaoConsolidadoTO periodoContribuicaoConsolidadoTO) {
		this.periodoContribuicaoConsolidadoTO = periodoContribuicaoConsolidadoTO;
	}

	public VinculoTO periodoSeguradoEspecialConsolidadoTO(
			PeriodoSeguradoEspecialConsolidadoTO periodoSeguradoEspecialConsolidadoTO) {
		this.periodoSeguradoEspecialConsolidadoTO = periodoSeguradoEspecialConsolidadoTO;
		return this;
	}

	/**
	 * Get periodoSeguradoEspecialConsolidadoTO
	 * 
	 * @return periodoSeguradoEspecialConsolidadoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoSeguradoEspecialConsolidadoTO getPeriodoSeguradoEspecialConsolidadoTO() {
		return periodoSeguradoEspecialConsolidadoTO;
	}

	public void setPeriodoSeguradoEspecialConsolidadoTO(
			PeriodoSeguradoEspecialConsolidadoTO periodoSeguradoEspecialConsolidadoTO) {
		this.periodoSeguradoEspecialConsolidadoTO = periodoSeguradoEspecialConsolidadoTO;
	}

	public VinculoTO periodoTrabalhadorAvulsoTO(PeriodoTrabalhadorAvulsoTO periodoTrabalhadorAvulsoTO) {
		this.periodoTrabalhadorAvulsoTO = periodoTrabalhadorAvulsoTO;
		return this;
	}

	/**
	 * Get periodoTrabalhadorAvulsoTO
	 * 
	 * @return periodoTrabalhadorAvulsoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoTrabalhadorAvulsoTO getPeriodoTrabalhadorAvulsoTO() {
		return periodoTrabalhadorAvulsoTO;
	}

	public void setPeriodoTrabalhadorAvulsoTO(PeriodoTrabalhadorAvulsoTO periodoTrabalhadorAvulsoTO) {
		this.periodoTrabalhadorAvulsoTO = periodoTrabalhadorAvulsoTO;
	}

	public VinculoTO periodoPrestadorServicoTO(PeriodoPrestadorServicoTO periodoPrestadorServicoTO) {
		this.periodoPrestadorServicoTO = periodoPrestadorServicoTO;
		return this;
	}

	/**
	 * Get periodoPrestadorServicoTO
	 * 
	 * @return periodoPrestadorServicoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoPrestadorServicoTO getPeriodoPrestadorServicoTO() {
		return periodoPrestadorServicoTO;
	}

	public void setPeriodoPrestadorServicoTO(PeriodoPrestadorServicoTO periodoPrestadorServicoTO) {
		this.periodoPrestadorServicoTO = periodoPrestadorServicoTO;
	}

	public VinculoTO periodoBeneficioExteriorTO(PeriodoBeneficioExteriorTO periodoBeneficioExteriorTO) {
		this.periodoBeneficioExteriorTO = periodoBeneficioExteriorTO;
		return this;
	}

	/**
	 * Get periodoBeneficioExteriorTO
	 * 
	 * @return periodoBeneficioExteriorTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoBeneficioExteriorTO getPeriodoBeneficioExteriorTO() {
		return periodoBeneficioExteriorTO;
	}

	public void setPeriodoBeneficioExteriorTO(PeriodoBeneficioExteriorTO periodoBeneficioExteriorTO) {
		this.periodoBeneficioExteriorTO = periodoBeneficioExteriorTO;
	}

	public VinculoTO periodoServicoExteriorTO(PeriodoServicoExteriorTO periodoServicoExteriorTO) {
		this.periodoServicoExteriorTO = periodoServicoExteriorTO;
		return this;
	}

	/**
	 * Get periodoServicoExteriorTO
	 * 
	 * @return periodoServicoExteriorTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoServicoExteriorTO getPeriodoServicoExteriorTO() {
		return periodoServicoExteriorTO;
	}

	public void setPeriodoServicoExteriorTO(PeriodoServicoExteriorTO periodoServicoExteriorTO) {
		this.periodoServicoExteriorTO = periodoServicoExteriorTO;
	}

	public VinculoTO periodoReclusaoTO(PeriodoReclusaoTO periodoReclusaoTO) {
		this.periodoReclusaoTO = periodoReclusaoTO;
		return this;
	}

	/**
	 * Get periodoReclusaoTO
	 * 
	 * @return periodoReclusaoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoReclusaoTO getPeriodoReclusaoTO() {
		return periodoReclusaoTO;
	}

	public void setPeriodoReclusaoTO(PeriodoReclusaoTO periodoReclusaoTO) {
		this.periodoReclusaoTO = periodoReclusaoTO;
	}

	public VinculoTO periodoSeguroDesempregoTO(PeriodoSeguroDesempregoTO periodoSeguroDesempregoTO) {
		this.periodoSeguroDesempregoTO = periodoSeguroDesempregoTO;
		return this;
	}

	/**
	 * Get periodoSeguroDesempregoTO
	 * 
	 * @return periodoSeguroDesempregoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PeriodoSeguroDesempregoTO getPeriodoSeguroDesempregoTO() {
		return periodoSeguroDesempregoTO;
	}

	public void setPeriodoSeguroDesempregoTO(PeriodoSeguroDesempregoTO periodoSeguroDesempregoTO) {
		this.periodoSeguroDesempregoTO = periodoSeguroDesempregoTO;
	}

	public VinculoTO periodoHomologadoTO(PeriodoHomologadoTO periodoHomologadoTO) {
		this.periodoHomologadoTO = periodoHomologadoTO;
		return this;
	}

	/**
	 * Get periodoHomologadoTO
	 * 
	 * @return periodoHomologadoTO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public PeriodoHomologadoTO getPeriodoHomologadoTO() {
		return periodoHomologadoTO;
	}

	public void setPeriodoHomologadoTO(PeriodoHomologadoTO periodoHomologadoTO) {
		this.periodoHomologadoTO = periodoHomologadoTO;
	}

	public VinculoTO listaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
		this.listaPendenciasTO = listaPendenciasTO;
		return this;
	}

	public VinculoTO addListaPendenciasTOItem(PendenciaTO listaPendenciasTOItem) {
		if (this.listaPendenciasTO == null) {
			this.listaPendenciasTO = new ArrayList<PendenciaTO>();
		}
		this.listaPendenciasTO.add(listaPendenciasTOItem);
		return this;
	}

	/**
	 * Get listaPendenciasTO
	 * 
	 * @return listaPendenciasTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PendenciaTO> getListaPendenciasTO() {
		return listaPendenciasTO;
	}

	public void setListaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
		this.listaPendenciasTO = listaPendenciasTO;
	}

	public VinculoTO listaAcertosTO(List<AcertoTO> listaAcertosTO) {
		this.listaAcertosTO = listaAcertosTO;
		return this;
	}

	public VinculoTO addListaAcertosTOItem(AcertoTO listaAcertosTOItem) {
		if (this.listaAcertosTO == null) {
			this.listaAcertosTO = new ArrayList<AcertoTO>();
		}
		this.listaAcertosTO.add(listaAcertosTOItem);
		return this;
	}

	/**
	 * Get listaAcertosTO
	 * 
	 * @return listaAcertosTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<AcertoTO> getListaAcertosTO() {
		return listaAcertosTO;
	}

	public void setListaAcertosTO(List<AcertoTO> listaAcertosTO) {
		this.listaAcertosTO = listaAcertosTO;
	}

	public VinculoTO listaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
		return this;
	}

	public VinculoTO addListaIndicadoresTOItem(IndicadorTO listaIndicadoresTOItem) {
		if (this.listaIndicadoresTO == null) {
			this.listaIndicadoresTO = new ArrayList<IndicadorTO>();
		}
		this.listaIndicadoresTO.add(listaIndicadoresTOItem);
		return this;
	}

	/**
	 * Get listaIndicadoresTO
	 * 
	 * @return listaIndicadoresTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

	public VinculoTO listaSituacoesIrregularesTO(List<SituacaoIrregularTO> listaSituacoesIrregularesTO) {
		this.listaSituacoesIrregularesTO = listaSituacoesIrregularesTO;
		return this;
	}

	public VinculoTO addListaSituacoesIrregularesTOItem(SituacaoIrregularTO listaSituacoesIrregularesTOItem) {
		if (this.listaSituacoesIrregularesTO == null) {
			this.listaSituacoesIrregularesTO = new ArrayList<SituacaoIrregularTO>();
		}
		this.listaSituacoesIrregularesTO.add(listaSituacoesIrregularesTOItem);
		return this;
	}

	/**
	 * Get listaSituacoesIrregularesTO
	 * 
	 * @return listaSituacoesIrregularesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<SituacaoIrregularTO> getListaSituacoesIrregularesTO() {
		return listaSituacoesIrregularesTO;
	}

	public void setListaSituacoesIrregularesTO(List<SituacaoIrregularTO> listaSituacoesIrregularesTO) {
		this.listaSituacoesIrregularesTO = listaSituacoesIrregularesTO;
	}

	public VinculoTO listaPeriodosMarcaCtcTO(List<PeriodoMarcaCtcTO> listaPeriodosMarcaCtcTO) {
		this.listaPeriodosMarcaCtcTO = listaPeriodosMarcaCtcTO;
		return this;
	}

	public VinculoTO addListaPeriodosMarcaCtcTOItem(PeriodoMarcaCtcTO listaPeriodosMarcaCtcTOItem) {
		if (this.listaPeriodosMarcaCtcTO == null) {
			this.listaPeriodosMarcaCtcTO = new ArrayList<PeriodoMarcaCtcTO>();
		}
		this.listaPeriodosMarcaCtcTO.add(listaPeriodosMarcaCtcTOItem);
		return this;
	}

	/**
	 * Get listaPeriodosMarcaCtcTO
	 * 
	 * @return listaPeriodosMarcaCtcTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PeriodoMarcaCtcTO> getListaPeriodosMarcaCtcTO() {
		return listaPeriodosMarcaCtcTO;
	}

	public void setListaPeriodosMarcaCtcTO(List<PeriodoMarcaCtcTO> listaPeriodosMarcaCtcTO) {
		this.listaPeriodosMarcaCtcTO = listaPeriodosMarcaCtcTO;
	}

	public VinculoTO nitFormatado(String nitFormatado) {
		this.nitFormatado = nitFormatado;
		return this;
	}

	/**
	 * Get nitFormatado
	 * 
	 * @return nitFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getNitFormatado() {
		return nitFormatado;
	}

	public void setNitFormatado(String nitFormatado) {
		this.nitFormatado = nitFormatado;
	}

	public VinculoTO codigoVinculo(String codigoVinculo) {
		this.codigoVinculo = codigoVinculo;
		return this;
	}

	/**
	 * Get codigoVinculo
	 * 
	 * @return codigoVinculo
	 **/
	@ApiModelProperty(value = "")

	public String getCodigoVinculo() {
		return codigoVinculo;
	}

	public void setCodigoVinculo(String codigoVinculo) {
		this.codigoVinculo = codigoVinculo;
	}

	public VinculoTO nomeVinculo(String nomeVinculo) {
		this.nomeVinculo = nomeVinculo;
		return this;
	}

	/**
	 * Get nomeVinculo
	 * 
	 * @return nomeVinculo
	 **/
	@ApiModelProperty(value = "")

	public String getNomeVinculo() {
		return nomeVinculo;
	}

	public void setNomeVinculo(String nomeVinculo) {
		this.nomeVinculo = nomeVinculo;
	}

	public VinculoTO ultimaRemuneracao(String ultimaRemuneracao) {
		this.ultimaRemuneracao = ultimaRemuneracao;
		return this;
	}

	/**
	 * Get ultimaRemuneracao
	 * 
	 * @return ultimaRemuneracao
	 **/
	@ApiModelProperty(value = "")

	public String getUltimaRemuneracao() {
		return ultimaRemuneracao;
	}

	public void setUltimaRemuneracao(String ultimaRemuneracao) {
		this.ultimaRemuneracao = ultimaRemuneracao;
	}

	public VinculoTO listaPeriodosOcupacoes(List<PeriodoOcupacaoTO> listaPeriodosOcupacoes) {
		this.listaPeriodosOcupacoes = listaPeriodosOcupacoes;
		return this;
	}

	public VinculoTO addListaPeriodosOcupacoesItem(PeriodoOcupacaoTO listaPeriodosOcupacoesItem) {
		if (this.listaPeriodosOcupacoes == null) {
			this.listaPeriodosOcupacoes = new ArrayList<PeriodoOcupacaoTO>();
		}
		this.listaPeriodosOcupacoes.add(listaPeriodosOcupacoesItem);
		return this;
	}

	/**
	 * Get listaPeriodosOcupacoes
	 * 
	 * @return listaPeriodosOcupacoes
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PeriodoOcupacaoTO> getListaPeriodosOcupacoes() {
		return listaPeriodosOcupacoes;
	}

	public void setListaPeriodosOcupacoes(List<PeriodoOcupacaoTO> listaPeriodosOcupacoes) {
		this.listaPeriodosOcupacoes = listaPeriodosOcupacoes;
	}

	public VinculoTO vinculoTrabalhista(Boolean vinculoTrabalhista) {
		this.vinculoTrabalhista = vinculoTrabalhista;
		return this;
	}

	public void setVinculoTrabalhista(Boolean vinculoTrabalhista) {
		this.vinculoTrabalhista = vinculoTrabalhista;
	}

	public VinculoTO vinculoBeneficio(Boolean vinculoBeneficio) {
		this.vinculoBeneficio = vinculoBeneficio;
		return this;
	}

	public void setVinculoBeneficio(Boolean vinculoBeneficio) {
		this.vinculoBeneficio = vinculoBeneficio;
	}

	public VinculoTO vinculoContribuicao(Boolean vinculoContribuicao) {
		this.vinculoContribuicao = vinculoContribuicao;
		return this;
	}

	public void setVinculoContribuicao(Boolean vinculoContribuicao) {
		this.vinculoContribuicao = vinculoContribuicao;
	}

	public VinculoTO vinculoTrabalhadorAvulso(Boolean vinculoTrabalhadorAvulso) {
		this.vinculoTrabalhadorAvulso = vinculoTrabalhadorAvulso;
		return this;
	}

	public void setVinculoTrabalhadorAvulso(Boolean vinculoTrabalhadorAvulso) {
		this.vinculoTrabalhadorAvulso = vinculoTrabalhadorAvulso;
	}

	public VinculoTO vinculoPrestadorServico(Boolean vinculoPrestadorServico) {
		this.vinculoPrestadorServico = vinculoPrestadorServico;
		return this;
	}

	public void setVinculoPrestadorServico(Boolean vinculoPrestadorServico) {
		this.vinculoPrestadorServico = vinculoPrestadorServico;
	}

	public VinculoTO vinculoSeguradoEspecial(Boolean vinculoSeguradoEspecial) {
		this.vinculoSeguradoEspecial = vinculoSeguradoEspecial;
		return this;
	}

	public void setVinculoSeguradoEspecial(Boolean vinculoSeguradoEspecial) {
		this.vinculoSeguradoEspecial = vinculoSeguradoEspecial;
	}

	public VinculoTO tipoFonteInformacao(String tipoFonteInformacao) {
		this.tipoFonteInformacao = tipoFonteInformacao;
		return this;
	}

	/**
	 * Get tipoFonteInformacao
	 * 
	 * @return tipoFonteInformacao
	 **/
	@ApiModelProperty(value = "")

	public String getTipoFonteInformacao() {
		return tipoFonteInformacao;
	}

	public void setTipoFonteInformacao(String tipoFonteInformacao) {
		this.tipoFonteInformacao = tipoFonteInformacao;
	}

	public VinculoTO vinculoBeneficioExterior(Boolean vinculoBeneficioExterior) {
		this.vinculoBeneficioExterior = vinculoBeneficioExterior;
		return this;
	}

	public void setVinculoBeneficioExterior(Boolean vinculoBeneficioExterior) {
		this.vinculoBeneficioExterior = vinculoBeneficioExterior;
	}

	public VinculoTO vinculoServicoExterior(Boolean vinculoServicoExterior) {
		this.vinculoServicoExterior = vinculoServicoExterior;
		return this;
	}

	public void setVinculoServicoExterior(Boolean vinculoServicoExterior) {
		this.vinculoServicoExterior = vinculoServicoExterior;
	}

	public VinculoTO vinculoReclusao(Boolean vinculoReclusao) {
		this.vinculoReclusao = vinculoReclusao;
		return this;
	}

	public void setVinculoReclusao(Boolean vinculoReclusao) {
		this.vinculoReclusao = vinculoReclusao;
	}

	public VinculoTO vinculoSeguroDesemprego(Boolean vinculoSeguroDesemprego) {
		this.vinculoSeguroDesemprego = vinculoSeguroDesemprego;
		return this;
	}

	public void setVinculoSeguroDesemprego(Boolean vinculoSeguroDesemprego) {
		this.vinculoSeguroDesemprego = vinculoSeguroDesemprego;
	}

	public VinculoTO vinculoPeriodoHomologado(Boolean vinculoPeriodoHomologado) {
		this.vinculoPeriodoHomologado = vinculoPeriodoHomologado;
		return this;
	}

	public void setVinculoPeriodoHomologado(Boolean vinculoPeriodoHomologado) {
		this.vinculoPeriodoHomologado = vinculoPeriodoHomologado;
	}

	public VinculoTO listaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
		return this;
	}

	public VinculoTO addListaRemuneracoesTOItem(RemuneracaoTO listaRemuneracoesTOItem) {
		if (this.listaRemuneracoesTO == null) {
			this.listaRemuneracoesTO = new ArrayList<RemuneracaoTO>();
		}
		this.listaRemuneracoesTO.add(listaRemuneracoesTOItem);
		return this;
	}

	public void setListaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
	}

	public VinculoTO listaRemuneracoesOcupacoesTO(List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO) {
		this.listaRemuneracoesOcupacoesTO = listaRemuneracoesOcupacoesTO;
		return this;
	}

	public VinculoTO addListaRemuneracoesOcupacoesTOItem(RemuneracaoOcupacaoTO listaRemuneracoesOcupacoesTOItem) {
		if (this.listaRemuneracoesOcupacoesTO == null) {
			this.listaRemuneracoesOcupacoesTO = new ArrayList<RemuneracaoOcupacaoTO>();
		}
		this.listaRemuneracoesOcupacoesTO.add(listaRemuneracoesOcupacoesTOItem);
		return this;
	}

	public void setListaRemuneracoesOcupacoesTO(List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO) {
		this.listaRemuneracoesOcupacoesTO = listaRemuneracoesOcupacoesTO;
	}

	public VinculoTO listaRemuneracoesDecimoTerceiroTO(List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO) {
		this.listaRemuneracoesDecimoTerceiroTO = listaRemuneracoesDecimoTerceiroTO;
		return this;
	}

	public VinculoTO addListaRemuneracoesDecimoTerceiroTOItem(RemuneracaoTO listaRemuneracoesDecimoTerceiroTOItem) {
		if (this.listaRemuneracoesDecimoTerceiroTO == null) {
			this.listaRemuneracoesDecimoTerceiroTO = new ArrayList<RemuneracaoTO>();
		}
		this.listaRemuneracoesDecimoTerceiroTO.add(listaRemuneracoesDecimoTerceiroTOItem);
		return this;
	}

	public void setListaRemuneracoesDecimoTerceiroTO(List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO) {
		this.listaRemuneracoesDecimoTerceiroTO = listaRemuneracoesDecimoTerceiroTO;
	}

	public VinculoTO listaContribuicoesTO(List<ContribuicaoConsolidadaTO> listaContribuicoesTO) {
		this.listaContribuicoesTO = listaContribuicoesTO;
		return this;
	}

	public VinculoTO addListaContribuicoesTOItem(ContribuicaoConsolidadaTO listaContribuicoesTOItem) {
		if (this.listaContribuicoesTO == null) {
			this.listaContribuicoesTO = new ArrayList<ContribuicaoConsolidadaTO>();
		}
		this.listaContribuicoesTO.add(listaContribuicoesTOItem);
		return this;
	}

	public void setListaContribuicoesTO(List<ContribuicaoConsolidadaTO> listaContribuicoesTO) {
		this.listaContribuicoesTO = listaContribuicoesTO;
	}

	public VinculoTO listaContribuicaoImpressaoTO(List<ContribuicaoImpressaoTO> listaContribuicaoImpressaoTO) {
		this.listaContribuicaoImpressaoTO = listaContribuicaoImpressaoTO;
		return this;
	}

	public VinculoTO addListaContribuicaoImpressaoTOItem(ContribuicaoImpressaoTO listaContribuicaoImpressaoTOItem) {
		if (this.listaContribuicaoImpressaoTO == null) {
			this.listaContribuicaoImpressaoTO = new ArrayList<ContribuicaoImpressaoTO>();
		}
		this.listaContribuicaoImpressaoTO.add(listaContribuicaoImpressaoTOItem);
		return this;
	}

	public void setListaContribuicaoImpressaoTO(List<ContribuicaoImpressaoTO> listaContribuicaoImpressaoTO) {
		this.listaContribuicaoImpressaoTO = listaContribuicaoImpressaoTO;
	}

	public VinculoTO listaRemuneracaoImpressaoTO(List<RemuneracaoImpressaoTO> listaRemuneracaoImpressaoTO) {
		this.listaRemuneracaoImpressaoTO = listaRemuneracaoImpressaoTO;
		return this;
	}

	public VinculoTO addListaRemuneracaoImpressaoTOItem(RemuneracaoImpressaoTO listaRemuneracaoImpressaoTOItem) {
		if (this.listaRemuneracaoImpressaoTO == null) {
			this.listaRemuneracaoImpressaoTO = new ArrayList<RemuneracaoImpressaoTO>();
		}
		this.listaRemuneracaoImpressaoTO.add(listaRemuneracaoImpressaoTOItem);
		return this;
	}

	public void setListaRemuneracaoImpressaoTO(List<RemuneracaoImpressaoTO> listaRemuneracaoImpressaoTO) {
		this.listaRemuneracaoImpressaoTO = listaRemuneracaoImpressaoTO;
	}

	public VinculoTO listaRemuneracaoOcupacaoImpressaoTO(
			List<RemuneracaoOcupacaoImpressaoTO> listaRemuneracaoOcupacaoImpressaoTO) {
		this.listaRemuneracaoOcupacaoImpressaoTO = listaRemuneracaoOcupacaoImpressaoTO;
		return this;
	}

	public VinculoTO addListaRemuneracaoOcupacaoImpressaoTOItem(
			RemuneracaoOcupacaoImpressaoTO listaRemuneracaoOcupacaoImpressaoTOItem) {
		if (this.listaRemuneracaoOcupacaoImpressaoTO == null) {
			this.listaRemuneracaoOcupacaoImpressaoTO = new ArrayList<RemuneracaoOcupacaoImpressaoTO>();
		}
		this.listaRemuneracaoOcupacaoImpressaoTO.add(listaRemuneracaoOcupacaoImpressaoTOItem);
		return this;
	}

	public void setListaRemuneracaoOcupacaoImpressaoTO(
			List<RemuneracaoOcupacaoImpressaoTO> listaRemuneracaoOcupacaoImpressaoTO) {
		this.listaRemuneracaoOcupacaoImpressaoTO = listaRemuneracaoOcupacaoImpressaoTO;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		VinculoTO vinculoTO = (VinculoTO) o;
		return Objects.equals(this.sequencia, vinculoTO.sequencia) && Objects.equals(this.nit, vinculoTO.nit)
				&& Objects.equals(this.tipoFiliado, vinculoTO.tipoFiliado)
				&& Objects.equals(this.csTipoFiliado, vinculoTO.csTipoFiliado)
				&& Objects.equals(this.fonteInformacao, vinculoTO.fonteInformacao)
				&& Objects.equals(this.csTipoFonteInformacao, vinculoTO.csTipoFonteInformacao)
				&& Objects.equals(this.numeroDocumento, vinculoTO.numeroDocumento)
				&& Objects.equals(this.nuEventoESocial, vinculoTO.nuEventoESocial)
				&& Objects.equals(this.dataInicio, vinculoTO.dataInicio)
				&& Objects.equals(this.dataFim, vinculoTO.dataFim)
				&& Objects.equals(this.indicadores, vinculoTO.indicadores)
				&& Objects.equals(this.relacaoTrabalhistaTO, vinculoTO.relacaoTrabalhistaTO)
				&& Objects.equals(this.periodoBeneficioTO, vinculoTO.periodoBeneficioTO)
				&& Objects.equals(this.periodoContribuicaoConsolidadoTO, vinculoTO.periodoContribuicaoConsolidadoTO)
				&& Objects.equals(this.periodoSeguradoEspecialConsolidadoTO,
						vinculoTO.periodoSeguradoEspecialConsolidadoTO)
				&& Objects.equals(this.periodoTrabalhadorAvulsoTO, vinculoTO.periodoTrabalhadorAvulsoTO)
				&& Objects.equals(this.periodoPrestadorServicoTO, vinculoTO.periodoPrestadorServicoTO)
				&& Objects.equals(this.periodoBeneficioExteriorTO, vinculoTO.periodoBeneficioExteriorTO)
				&& Objects.equals(this.periodoServicoExteriorTO, vinculoTO.periodoServicoExteriorTO)
				&& Objects.equals(this.periodoReclusaoTO, vinculoTO.periodoReclusaoTO)
				&& Objects.equals(this.periodoSeguroDesempregoTO, vinculoTO.periodoSeguroDesempregoTO)
				&& Objects.equals(this.periodoHomologadoTO, vinculoTO.periodoHomologadoTO)
				&& Objects.equals(this.listaPendenciasTO, vinculoTO.listaPendenciasTO)
				&& Objects.equals(this.listaAcertosTO, vinculoTO.listaAcertosTO)
				&& Objects.equals(this.listaIndicadoresTO, vinculoTO.listaIndicadoresTO)
				&& Objects.equals(this.listaSituacoesIrregularesTO, vinculoTO.listaSituacoesIrregularesTO)
				&& Objects.equals(this.listaPeriodosMarcaCtcTO, vinculoTO.listaPeriodosMarcaCtcTO)
				&& Objects.equals(this.nitFormatado, vinculoTO.nitFormatado)
				&& Objects.equals(this.codigoVinculo, vinculoTO.codigoVinculo)
				&& Objects.equals(this.nomeVinculo, vinculoTO.nomeVinculo)
				&& Objects.equals(this.ultimaRemuneracao, vinculoTO.ultimaRemuneracao)
				&& Objects.equals(this.listaPeriodosOcupacoes, vinculoTO.listaPeriodosOcupacoes)
				&& Objects.equals(this.vinculoTrabalhista, vinculoTO.vinculoTrabalhista)
				&& Objects.equals(this.vinculoBeneficio, vinculoTO.vinculoBeneficio)
				&& Objects.equals(this.vinculoContribuicao, vinculoTO.vinculoContribuicao)
				&& Objects.equals(this.vinculoTrabalhadorAvulso, vinculoTO.vinculoTrabalhadorAvulso)
				&& Objects.equals(this.vinculoPrestadorServico, vinculoTO.vinculoPrestadorServico)
				&& Objects.equals(this.vinculoSeguradoEspecial, vinculoTO.vinculoSeguradoEspecial)
				&& Objects.equals(this.tipoFonteInformacao, vinculoTO.tipoFonteInformacao)
				&& Objects.equals(this.vinculoBeneficioExterior, vinculoTO.vinculoBeneficioExterior)
				&& Objects.equals(this.vinculoServicoExterior, vinculoTO.vinculoServicoExterior)
				&& Objects.equals(this.vinculoReclusao, vinculoTO.vinculoReclusao)
				&& Objects.equals(this.vinculoSeguroDesemprego, vinculoTO.vinculoSeguroDesemprego)
				&& Objects.equals(this.vinculoPeriodoHomologado, vinculoTO.vinculoPeriodoHomologado)
				&& Objects.equals(this.listaRemuneracoesTO, vinculoTO.listaRemuneracoesTO)
				&& Objects.equals(this.listaRemuneracoesOcupacoesTO, vinculoTO.listaRemuneracoesOcupacoesTO)
				&& Objects.equals(this.listaRemuneracoesDecimoTerceiroTO, vinculoTO.listaRemuneracoesDecimoTerceiroTO)
				&& Objects.equals(this.listaContribuicoesTO, vinculoTO.listaContribuicoesTO)
				&& Objects.equals(this.listaContribuicaoImpressaoTO, vinculoTO.listaContribuicaoImpressaoTO)
				&& Objects.equals(this.listaRemuneracaoImpressaoTO, vinculoTO.listaRemuneracaoImpressaoTO)
				&& Objects.equals(this.listaRemuneracaoOcupacaoImpressaoTO,
						vinculoTO.listaRemuneracaoOcupacaoImpressaoTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(sequencia, nit, tipoFiliado, csTipoFiliado, fonteInformacao, csTipoFonteInformacao,
				numeroDocumento, nuEventoESocial, dataInicio, dataFim, indicadores, relacaoTrabalhistaTO,
				periodoBeneficioTO, periodoContribuicaoConsolidadoTO, periodoSeguradoEspecialConsolidadoTO,
				periodoTrabalhadorAvulsoTO, periodoPrestadorServicoTO, periodoBeneficioExteriorTO,
				periodoServicoExteriorTO, periodoReclusaoTO, periodoSeguroDesempregoTO, periodoHomologadoTO,
				listaPendenciasTO, listaAcertosTO, listaIndicadoresTO, listaSituacoesIrregularesTO,
				listaPeriodosMarcaCtcTO, nitFormatado, codigoVinculo, nomeVinculo, ultimaRemuneracao,
				listaPeriodosOcupacoes, vinculoTrabalhista, vinculoBeneficio, vinculoContribuicao,
				vinculoTrabalhadorAvulso, vinculoPrestadorServico, vinculoSeguradoEspecial, tipoFonteInformacao,
				vinculoBeneficioExterior, vinculoServicoExterior, vinculoReclusao, vinculoSeguroDesemprego,
				vinculoPeriodoHomologado, listaRemuneracoesTO, listaRemuneracoesOcupacoesTO,
				listaRemuneracoesDecimoTerceiroTO, listaContribuicoesTO, listaContribuicaoImpressaoTO,
				listaRemuneracaoImpressaoTO, listaRemuneracaoOcupacaoImpressaoTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class VinculoTO {\n");

		sb.append("    sequencia: ").append(toIndentedString(sequencia)).append("\n");
		sb.append("    nit: ").append(toIndentedString(nit)).append("\n");
		sb.append("    tipoFiliado: ").append(toIndentedString(tipoFiliado)).append("\n");
		sb.append("    csTipoFiliado: ").append(toIndentedString(csTipoFiliado)).append("\n");
		sb.append("    fonteInformacao: ").append(toIndentedString(fonteInformacao)).append("\n");
		sb.append("    csTipoFonteInformacao: ").append(toIndentedString(csTipoFonteInformacao)).append("\n");
		sb.append("    numeroDocumento: ").append(toIndentedString(numeroDocumento)).append("\n");
		sb.append("    nuEventoESocial: ").append(toIndentedString(nuEventoESocial)).append("\n");
		sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
		sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
		sb.append("    indicadores: ").append(toIndentedString(indicadores)).append("\n");
		sb.append("    relacaoTrabalhistaTO: ").append(toIndentedString(relacaoTrabalhistaTO)).append("\n");
		sb.append("    periodoBeneficioTO: ").append(toIndentedString(periodoBeneficioTO)).append("\n");
		sb.append("    periodoContribuicaoConsolidadoTO: ").append(toIndentedString(periodoContribuicaoConsolidadoTO))
				.append("\n");
		sb.append("    periodoSeguradoEspecialConsolidadoTO: ")
				.append(toIndentedString(periodoSeguradoEspecialConsolidadoTO)).append("\n");
		sb.append("    periodoTrabalhadorAvulsoTO: ").append(toIndentedString(periodoTrabalhadorAvulsoTO)).append("\n");
		sb.append("    periodoPrestadorServicoTO: ").append(toIndentedString(periodoPrestadorServicoTO)).append("\n");
		sb.append("    periodoBeneficioExteriorTO: ").append(toIndentedString(periodoBeneficioExteriorTO)).append("\n");
		sb.append("    periodoServicoExteriorTO: ").append(toIndentedString(periodoServicoExteriorTO)).append("\n");
		sb.append("    periodoReclusaoTO: ").append(toIndentedString(periodoReclusaoTO)).append("\n");
		sb.append("    periodoSeguroDesempregoTO: ").append(toIndentedString(periodoSeguroDesempregoTO)).append("\n");
		sb.append("    periodoHomologadoTO: ").append(toIndentedString(periodoHomologadoTO)).append("\n");
		sb.append("    listaPendenciasTO: ").append(toIndentedString(listaPendenciasTO)).append("\n");
		sb.append("    listaAcertosTO: ").append(toIndentedString(listaAcertosTO)).append("\n");
		sb.append("    listaIndicadoresTO: ").append(toIndentedString(listaIndicadoresTO)).append("\n");
		sb.append("    listaSituacoesIrregularesTO: ").append(toIndentedString(listaSituacoesIrregularesTO))
				.append("\n");
		sb.append("    listaPeriodosMarcaCtcTO: ").append(toIndentedString(listaPeriodosMarcaCtcTO)).append("\n");
		sb.append("    nitFormatado: ").append(toIndentedString(nitFormatado)).append("\n");
		sb.append("    codigoVinculo: ").append(toIndentedString(codigoVinculo)).append("\n");
		sb.append("    nomeVinculo: ").append(toIndentedString(nomeVinculo)).append("\n");
		sb.append("    ultimaRemuneracao: ").append(toIndentedString(ultimaRemuneracao)).append("\n");
		sb.append("    listaPeriodosOcupacoes: ").append(toIndentedString(listaPeriodosOcupacoes)).append("\n");
		sb.append("    vinculoTrabalhista: ").append(toIndentedString(vinculoTrabalhista)).append("\n");
		sb.append("    vinculoBeneficio: ").append(toIndentedString(vinculoBeneficio)).append("\n");
		sb.append("    vinculoContribuicao: ").append(toIndentedString(vinculoContribuicao)).append("\n");
		sb.append("    vinculoTrabalhadorAvulso: ").append(toIndentedString(vinculoTrabalhadorAvulso)).append("\n");
		sb.append("    vinculoPrestadorServico: ").append(toIndentedString(vinculoPrestadorServico)).append("\n");
		sb.append("    vinculoSeguradoEspecial: ").append(toIndentedString(vinculoSeguradoEspecial)).append("\n");
		sb.append("    tipoFonteInformacao: ").append(toIndentedString(tipoFonteInformacao)).append("\n");
		sb.append("    vinculoBeneficioExterior: ").append(toIndentedString(vinculoBeneficioExterior)).append("\n");
		sb.append("    vinculoServicoExterior: ").append(toIndentedString(vinculoServicoExterior)).append("\n");
		sb.append("    vinculoReclusao: ").append(toIndentedString(vinculoReclusao)).append("\n");
		sb.append("    vinculoSeguroDesemprego: ").append(toIndentedString(vinculoSeguroDesemprego)).append("\n");
		sb.append("    vinculoPeriodoHomologado: ").append(toIndentedString(vinculoPeriodoHomologado)).append("\n");
		sb.append("    listaRemuneracoesTO: ").append(toIndentedString(listaRemuneracoesTO)).append("\n");
		sb.append("    listaRemuneracoesOcupacoesTO: ").append(toIndentedString(listaRemuneracoesOcupacoesTO))
				.append("\n");
		sb.append("    listaRemuneracoesDecimoTerceiroTO: ").append(toIndentedString(listaRemuneracoesDecimoTerceiroTO))
				.append("\n");
		sb.append("    listaContribuicoesTO: ").append(toIndentedString(listaContribuicoesTO)).append("\n");
		sb.append("    listaContribuicaoImpressaoTO: ").append(toIndentedString(listaContribuicaoImpressaoTO))
				.append("\n");
		sb.append("    listaRemuneracaoImpressaoTO: ").append(toIndentedString(listaRemuneracaoImpressaoTO))
				.append("\n");
		sb.append("    listaRemuneracaoOcupacaoImpressaoTO: ")
				.append(toIndentedString(listaRemuneracaoOcupacaoImpressaoTO)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}

	public Boolean isVinculoTrabalhista() {
		return getRelacaoTrabalhistaTO() != null;
	}

	public Boolean getVinculoTrabalhista() {
		return vinculoTrabalhista;
	}

	public Boolean isVinculoBeneficio() {
		return getPeriodoBeneficioTO() != null;
	}

	public Boolean getVinculoBeneficio() {
		return vinculoBeneficio;
	}

	public Boolean isVinculoContribuicao() {
		return getPeriodoContribuicaoConsolidadoTO() != null;
	}

	public Boolean getVinculoContribuicao() {
		return vinculoContribuicao;
	}

	public Boolean isVinculoSeguradoEspecial() {
		return getPeriodoSeguradoEspecialConsolidadoTO() != null;
	}

	public Boolean getVinculoSeguradoEspecial() {
		return vinculoSeguradoEspecial;
	}

	public Boolean isVinculoTrabalhadorAvulso() {
		return getPeriodoTrabalhadorAvulsoTO() != null;
	}

	public Boolean getVinculoTrabalhadorAvulso() {
		return vinculoTrabalhadorAvulso;
	}

	public Boolean isVinculoPrestadorServico() {
		return getPeriodoPrestadorServicoTO() != null;
	}

	public Boolean getVinculoPrestadorServico() {
		return vinculoPrestadorServico;
	}

	public Boolean isVinculoBeneficioExterior() {
		return getPeriodoBeneficioExteriorTO() != null;
	}

	public Boolean getVinculoServicoExterior() {
		return vinculoServicoExterior;
	}

	public Boolean getVinculoBeneficioExterior() {
		return vinculoBeneficioExterior;
	}

	public Boolean isVinculoServicoExterior() {
		return getPeriodoServicoExteriorTO() != null;
	}

	public Boolean isVinculoReclusao() {
		return getPeriodoReclusaoTO() != null;
	}

	public Boolean getVinculoReclusao() {
		return vinculoReclusao;
	}

	public Boolean isVinculoSeguroDesemprego() {
		return getPeriodoSeguroDesempregoTO() != null;
	}

	public Boolean getVinculoSeguroDesemprego() {
		return vinculoSeguroDesemprego;
	}

	public Boolean isVinculoPeriodoHomologado() {
		return getPeriodoHomologadoTO() != null;
	}

	public Boolean getVinculoPeriodoHomologado() {
		return vinculoPeriodoHomologado;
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
		return RelatorioUtils.obterListaContribuicaoImpressaoTOV2(getListaContribuicoesTO(), Boolean.TRUE);
	}

	public List<RemuneracaoImpressaoTO> getListaRemuneracaoImpressaoTO() {
		
		return RelatorioUtils.obterListaRemuneracaoImpressaoTOV2(getListaRemuneracoesTO(), Boolean.TRUE);
	}

	public List<RemuneracaoOcupacaoImpressaoTO> getListaRemuneracaoOcupacaoImpressaoTO() {
		
		return RelatorioUtils.obterListaRemuneracaoOcupacaoImpressaoTOV2(getListaRemuneracoesOcupacoesTO(),Boolean.TRUE);
	}

}
