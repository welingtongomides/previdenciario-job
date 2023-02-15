package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoExposicaoAgenteNocivoTO
 */
@Validated
 


public class PeriodoExposicaoAgenteNocivoTO   {
  @JsonProperty("fonteInformacao")
  private String fonteInformacao = null;

  @JsonProperty("numeroDocumento")
  private Long numeroDocumento = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicio")
  private Date dataInicio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataFim")
  private Date dataFim = null;

  @JsonProperty("tipoEnquadramento")
  private String tipoEnquadramento = null;

  @JsonProperty("numeroCodigo")
  private String numeroCodigo = null;

  @JsonProperty("decreto")
  private String decreto = null;

  @JsonProperty("anexo")
  private String anexo = null;

  @JsonProperty("tempoExposicao")
  private Integer tempoExposicao = null;

  public PeriodoExposicaoAgenteNocivoTO fonteInformacao(String fonteInformacao) {
    this.fonteInformacao = fonteInformacao;
    return this;
  }

  /**
   * Get fonteInformacao
   * @return fonteInformacao
  **/
  @ApiModelProperty(value = "")


  public String getFonteInformacao() {
    return fonteInformacao;
  }

  public void setFonteInformacao(String fonteInformacao) {
    this.fonteInformacao = fonteInformacao;
  }

  public PeriodoExposicaoAgenteNocivoTO numeroDocumento(Long numeroDocumento) {
    this.numeroDocumento = numeroDocumento;
    return this;
  }

  /**
   * Get numeroDocumento
   * @return numeroDocumento
  **/
  @ApiModelProperty(value = "")


  public Long getNumeroDocumento() {
    return numeroDocumento;
  }

  public void setNumeroDocumento(Long numeroDocumento) {
    this.numeroDocumento = numeroDocumento;
  }

  public PeriodoExposicaoAgenteNocivoTO dataInicio(Date dataInicio) {
    this.dataInicio = dataInicio;
    return this;
  }

  /**
   * Get dataInicio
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

  public PeriodoExposicaoAgenteNocivoTO dataFim(Date dataFim) {
    this.dataFim = dataFim;
    return this;
  }

  /**
   * Get dataFim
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

  public PeriodoExposicaoAgenteNocivoTO tipoEnquadramento(String tipoEnquadramento) {
    this.tipoEnquadramento = tipoEnquadramento;
    return this;
  }

  /**
   * Get tipoEnquadramento
   * @return tipoEnquadramento
  **/
  @ApiModelProperty(value = "")


  public String getTipoEnquadramento() {
    return tipoEnquadramento;
  }

  public void setTipoEnquadramento(String tipoEnquadramento) {
    this.tipoEnquadramento = tipoEnquadramento;
  }

  public PeriodoExposicaoAgenteNocivoTO numeroCodigo(String numeroCodigo) {
    this.numeroCodigo = numeroCodigo;
    return this;
  }

  /**
   * Get numeroCodigo
   * @return numeroCodigo
  **/
  @ApiModelProperty(value = "")


  public String getNumeroCodigo() {
    return numeroCodigo;
  }

  public void setNumeroCodigo(String numeroCodigo) {
    this.numeroCodigo = numeroCodigo;
  }

  public PeriodoExposicaoAgenteNocivoTO decreto(String decreto) {
    this.decreto = decreto;
    return this;
  }

  /**
   * Get decreto
   * @return decreto
  **/
  @ApiModelProperty(value = "")


  public String getDecreto() {
    return decreto;
  }

  public void setDecreto(String decreto) {
    this.decreto = decreto;
  }

  public PeriodoExposicaoAgenteNocivoTO anexo(String anexo) {
    this.anexo = anexo;
    return this;
  }

  /**
   * Get anexo
   * @return anexo
  **/
  @ApiModelProperty(value = "")


  public String getAnexo() {
    return anexo;
  }

  public void setAnexo(String anexo) {
    this.anexo = anexo;
  }

  public PeriodoExposicaoAgenteNocivoTO tempoExposicao(Integer tempoExposicao) {
    this.tempoExposicao = tempoExposicao;
    return this;
  }

  /**
   * Get tempoExposicao
   * @return tempoExposicao
  **/
  @ApiModelProperty(value = "")


  public Integer getTempoExposicao() {
    return tempoExposicao;
  }

  public void setTempoExposicao(Integer tempoExposicao) {
    this.tempoExposicao = tempoExposicao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PeriodoExposicaoAgenteNocivoTO periodoExposicaoAgenteNocivoTO = (PeriodoExposicaoAgenteNocivoTO) o;
    return Objects.equals(this.fonteInformacao, periodoExposicaoAgenteNocivoTO.fonteInformacao) &&
        Objects.equals(this.numeroDocumento, periodoExposicaoAgenteNocivoTO.numeroDocumento) &&
        Objects.equals(this.dataInicio, periodoExposicaoAgenteNocivoTO.dataInicio) &&
        Objects.equals(this.dataFim, periodoExposicaoAgenteNocivoTO.dataFim) &&
        Objects.equals(this.tipoEnquadramento, periodoExposicaoAgenteNocivoTO.tipoEnquadramento) &&
        Objects.equals(this.numeroCodigo, periodoExposicaoAgenteNocivoTO.numeroCodigo) &&
        Objects.equals(this.decreto, periodoExposicaoAgenteNocivoTO.decreto) &&
        Objects.equals(this.anexo, periodoExposicaoAgenteNocivoTO.anexo) &&
        Objects.equals(this.tempoExposicao, periodoExposicaoAgenteNocivoTO.tempoExposicao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fonteInformacao, numeroDocumento, dataInicio, dataFim, tipoEnquadramento, numeroCodigo, decreto, anexo, tempoExposicao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoExposicaoAgenteNocivoTO {\n");
    
    sb.append("    fonteInformacao: ").append(toIndentedString(fonteInformacao)).append("\n");
    sb.append("    numeroDocumento: ").append(toIndentedString(numeroDocumento)).append("\n");
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
    sb.append("    tipoEnquadramento: ").append(toIndentedString(tipoEnquadramento)).append("\n");
    sb.append("    numeroCodigo: ").append(toIndentedString(numeroCodigo)).append("\n");
    sb.append("    decreto: ").append(toIndentedString(decreto)).append("\n");
    sb.append("    anexo: ").append(toIndentedString(anexo)).append("\n");
    sb.append("    tempoExposicao: ").append(toIndentedString(tempoExposicao)).append("\n");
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

