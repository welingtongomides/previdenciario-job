package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ContribuicaoConsolidadaTO
 */
@Validated
 


public class ContribuicaoConsolidadaTO   {
  @JsonProperty("nit")
  private Long nit = null;

  @JsonProperty("codigoPagamento")
  private String codigoPagamento = null;

  @JsonProperty("competencia")
  private String competencia = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataPagamento")
  private Date dataPagamento = null;

  @JsonProperty("valorContribuicao")
  private Double valorContribuicao = null;

  @JsonProperty("salarioContribuicao")
  private Double salarioContribuicao = null;

  @JsonProperty("indicadores")
  private String indicadores = null;

  @JsonProperty("inPgtoAtraso")
  private Boolean inPgtoAtraso = null;

  @JsonProperty("csNaturezaOcupacao")
  private CsNaturezaOcupacao csNaturezaOcupacao = null;

  @JsonProperty("listaIndicadoresTO")
  @Valid
  private List<IndicadorTO> listaIndicadoresTO = null;

  @JsonProperty("listaPendenciasTO")
  @Valid
  private List<PendenciaTO> listaPendenciasTO = null;

  @JsonProperty("inRecolhimentoLei123")
  private Boolean inRecolhimentoLei123 = null;

  @JsonProperty("inDASMEI")
  private Boolean inDASMEI = null;

  @JsonProperty("nitFormatado")
  private String nitFormatado = null;

  public ContribuicaoConsolidadaTO nit(Long nit) {
    this.nit = nit;
    return this;
  }

  /**
   * Get nit
   * @return nit
  **/
  @ApiModelProperty(value = "")


  public Long getNit() {
    return nit;
  }

  public void setNit(Long nit) {
    this.nit = nit;
  }

  public ContribuicaoConsolidadaTO codigoPagamento(String codigoPagamento) {
    this.codigoPagamento = codigoPagamento;
    return this;
  }

  /**
   * Get codigoPagamento
   * @return codigoPagamento
  **/
  @ApiModelProperty(value = "")


  public String getCodigoPagamento() {
    return codigoPagamento;
  }

  public void setCodigoPagamento(String codigoPagamento) {
    this.codigoPagamento = codigoPagamento;
  }

  public ContribuicaoConsolidadaTO competencia(String competencia) {
    this.competencia = competencia;
    return this;
  }

  /**
   * Get competencia
   * @return competencia
  **/
  @ApiModelProperty(value = "")


  public String getCompetencia() {
    return competencia;
  }

  public void setCompetencia(String competencia) {
    this.competencia = competencia;
  }

  public ContribuicaoConsolidadaTO dataPagamento(Date dataPagamento) {
    this.dataPagamento = dataPagamento;
    return this;
  }

  /**
   * Get dataPagamento
   * @return dataPagamento
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataPagamento() {
    return dataPagamento;
  }

  public void setDataPagamento(Date dataPagamento) {
    this.dataPagamento = dataPagamento;
  }

  public ContribuicaoConsolidadaTO valorContribuicao(Double valorContribuicao) {
    this.valorContribuicao = valorContribuicao;
    return this;
  }

  /**
   * Get valorContribuicao
   * @return valorContribuicao
  **/
  @ApiModelProperty(value = "")


  public Double getValorContribuicao() {
    return valorContribuicao;
  }

  public void setValorContribuicao(Double valorContribuicao) {
    this.valorContribuicao = valorContribuicao;
  }

  public ContribuicaoConsolidadaTO salarioContribuicao(Double salarioContribuicao) {
    this.salarioContribuicao = salarioContribuicao;
    return this;
  }

  /**
   * Get salarioContribuicao
   * @return salarioContribuicao
  **/
  @ApiModelProperty(value = "")


  public Double getSalarioContribuicao() {
    return salarioContribuicao;
  }

  public void setSalarioContribuicao(Double salarioContribuicao) {
    this.salarioContribuicao = salarioContribuicao;
  }

  public ContribuicaoConsolidadaTO indicadores(String indicadores) {
    this.indicadores = indicadores;
    return this;
  }

  /**
   * Get indicadores
   * @return indicadores
  **/
  @ApiModelProperty(value = "")


  public String getIndicadores() {
    return indicadores;
  }

  public void setIndicadores(String indicadores) {
    this.indicadores = indicadores;
  }

  public ContribuicaoConsolidadaTO inPgtoAtraso(Boolean inPgtoAtraso) {
    this.inPgtoAtraso = inPgtoAtraso;
    return this;
  }

  /**
   * Get inPgtoAtraso
   * @return inPgtoAtraso
  **/
  @ApiModelProperty(value = "")


  public Boolean isInPgtoAtraso() {
    return inPgtoAtraso;
  }

  public void setInPgtoAtraso(Boolean inPgtoAtraso) {
    this.inPgtoAtraso = inPgtoAtraso;
  }

  public ContribuicaoConsolidadaTO csNaturezaOcupacao(CsNaturezaOcupacao csNaturezaOcupacao) {
    this.csNaturezaOcupacao = csNaturezaOcupacao;
    return this;
  }

  /**
   * Get csNaturezaOcupacao
   * @return csNaturezaOcupacao
  **/
  @ApiModelProperty(value = "")

  @Valid

  public CsNaturezaOcupacao getCsNaturezaOcupacao() {
    return csNaturezaOcupacao;
  }

  public void setCsNaturezaOcupacao(CsNaturezaOcupacao csNaturezaOcupacao) {
    this.csNaturezaOcupacao = csNaturezaOcupacao;
  }

  public ContribuicaoConsolidadaTO listaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
    this.listaIndicadoresTO = listaIndicadoresTO;
    return this;
  }

  public ContribuicaoConsolidadaTO addListaIndicadoresTOItem(IndicadorTO listaIndicadoresTOItem) {
    if (this.listaIndicadoresTO == null) {
      this.listaIndicadoresTO = new ArrayList<IndicadorTO>();
    }
    this.listaIndicadoresTO.add(listaIndicadoresTOItem);
    return this;
  }

  /**
   * Get listaIndicadoresTO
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

  public ContribuicaoConsolidadaTO listaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
    this.listaPendenciasTO = listaPendenciasTO;
    return this;
  }

  public ContribuicaoConsolidadaTO addListaPendenciasTOItem(PendenciaTO listaPendenciasTOItem) {
    if (this.listaPendenciasTO == null) {
      this.listaPendenciasTO = new ArrayList<PendenciaTO>();
    }
    this.listaPendenciasTO.add(listaPendenciasTOItem);
    return this;
  }

  /**
   * Get listaPendenciasTO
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

  public ContribuicaoConsolidadaTO inRecolhimentoLei123(Boolean inRecolhimentoLei123) {
    this.inRecolhimentoLei123 = inRecolhimentoLei123;
    return this;
  }

  /**
   * Get inRecolhimentoLei123
   * @return inRecolhimentoLei123
  **/
  @ApiModelProperty(value = "")


  public Boolean isInRecolhimentoLei123() {
    return inRecolhimentoLei123;
  }

  public void setInRecolhimentoLei123(Boolean inRecolhimentoLei123) {
    this.inRecolhimentoLei123 = inRecolhimentoLei123;
  }

  public ContribuicaoConsolidadaTO inDASMEI(Boolean inDASMEI) {
    this.inDASMEI = inDASMEI;
    return this;
  }

  /**
   * Get inDASMEI
   * @return inDASMEI
  **/
  @ApiModelProperty(value = "")


  public Boolean isInDASMEI() {
    return inDASMEI;
  }

  public void setInDASMEI(Boolean inDASMEI) {
    this.inDASMEI = inDASMEI;
  }

  public ContribuicaoConsolidadaTO nitFormatado(String nitFormatado) {
    this.nitFormatado = nitFormatado;
    return this;
  }

  /**
   * Get nitFormatado
   * @return nitFormatado
  **/
  @ApiModelProperty(value = "")


  public String getNitFormatado() {
    return nitFormatado;
  }

  public void setNitFormatado(String nitFormatado) {
    this.nitFormatado = nitFormatado;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ContribuicaoConsolidadaTO contribuicaoConsolidadaTO = (ContribuicaoConsolidadaTO) o;
    return Objects.equals(this.nit, contribuicaoConsolidadaTO.nit) &&
        Objects.equals(this.codigoPagamento, contribuicaoConsolidadaTO.codigoPagamento) &&
        Objects.equals(this.competencia, contribuicaoConsolidadaTO.competencia) &&
        Objects.equals(this.dataPagamento, contribuicaoConsolidadaTO.dataPagamento) &&
        Objects.equals(this.valorContribuicao, contribuicaoConsolidadaTO.valorContribuicao) &&
        Objects.equals(this.salarioContribuicao, contribuicaoConsolidadaTO.salarioContribuicao) &&
        Objects.equals(this.indicadores, contribuicaoConsolidadaTO.indicadores) &&
        Objects.equals(this.inPgtoAtraso, contribuicaoConsolidadaTO.inPgtoAtraso) &&
        Objects.equals(this.csNaturezaOcupacao, contribuicaoConsolidadaTO.csNaturezaOcupacao) &&
        Objects.equals(this.listaIndicadoresTO, contribuicaoConsolidadaTO.listaIndicadoresTO) &&
        Objects.equals(this.listaPendenciasTO, contribuicaoConsolidadaTO.listaPendenciasTO) &&
        Objects.equals(this.inRecolhimentoLei123, contribuicaoConsolidadaTO.inRecolhimentoLei123) &&
        Objects.equals(this.inDASMEI, contribuicaoConsolidadaTO.inDASMEI) &&
        Objects.equals(this.nitFormatado, contribuicaoConsolidadaTO.nitFormatado);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nit, codigoPagamento, competencia, dataPagamento, valorContribuicao, salarioContribuicao, indicadores, inPgtoAtraso, csNaturezaOcupacao, listaIndicadoresTO, listaPendenciasTO, inRecolhimentoLei123, inDASMEI, nitFormatado);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContribuicaoConsolidadaTO {\n");
    
    sb.append("    nit: ").append(toIndentedString(nit)).append("\n");
    sb.append("    codigoPagamento: ").append(toIndentedString(codigoPagamento)).append("\n");
    sb.append("    competencia: ").append(toIndentedString(competencia)).append("\n");
    sb.append("    dataPagamento: ").append(toIndentedString(dataPagamento)).append("\n");
    sb.append("    valorContribuicao: ").append(toIndentedString(valorContribuicao)).append("\n");
    sb.append("    salarioContribuicao: ").append(toIndentedString(salarioContribuicao)).append("\n");
    sb.append("    indicadores: ").append(toIndentedString(indicadores)).append("\n");
    sb.append("    inPgtoAtraso: ").append(toIndentedString(inPgtoAtraso)).append("\n");
    sb.append("    csNaturezaOcupacao: ").append(toIndentedString(csNaturezaOcupacao)).append("\n");
    sb.append("    listaIndicadoresTO: ").append(toIndentedString(listaIndicadoresTO)).append("\n");
    sb.append("    listaPendenciasTO: ").append(toIndentedString(listaPendenciasTO)).append("\n");
    sb.append("    inRecolhimentoLei123: ").append(toIndentedString(inRecolhimentoLei123)).append("\n");
    sb.append("    inDASMEI: ").append(toIndentedString(inDASMEI)).append("\n");
    sb.append("    nitFormatado: ").append(toIndentedString(nitFormatado)).append("\n");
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
}

