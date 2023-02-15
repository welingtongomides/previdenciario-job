package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RegraTO
 */
@Validated
 


public class RegraTO   {
  @JsonProperty("regra")
  private String regra = null;

  @JsonProperty("tempoExigido")
  private String tempoExigido = null;

  @JsonProperty("tempoCumprido")
  private String tempoCumprido = null;

  @JsonProperty("idadeExigida")
  private String idadeExigida = null;

  @JsonProperty("pontosExigidos")
  private String pontosExigidos = null;

  @JsonProperty("pontosCumpridos")
  private String pontosCumpridos = null;

  @JsonProperty("fator")
  private String fator = null;

  @JsonProperty("rmiSemDescartes")
  private String rmiSemDescartes = null;

  @JsonProperty("info")
  private String info = null;

  @JsonProperty("anosTempoCumprido")
  private String anosTempoCumprido = null;

  @JsonProperty("mesesTempoCumprido")
  private String mesesTempoCumprido = null;

  @JsonProperty("diasTempoCumprido")
  private String diasTempoCumprido = null;

  @JsonProperty("anosPontosCumpridos")
  private String anosPontosCumpridos = null;

  @JsonProperty("mesesPontosCumpridos")
  private String mesesPontosCumpridos = null;

  @JsonProperty("diasPontosCumpridos")
  private String diasPontosCumpridos = null;

  @JsonProperty("anosTempoExigido")
  private String anosTempoExigido = null;

  @JsonProperty("mesesTempoExigido")
  private String mesesTempoExigido = null;

  @JsonProperty("diasTempoExigido")
  private String diasTempoExigido = null;

  @JsonProperty("anosPontosExigidos")
  private String anosPontosExigidos = null;

  @JsonProperty("mesesPontosExigidos")
  private String mesesPontosExigidos = null;

  @JsonProperty("diasPontosExigidos")
  private String diasPontosExigidos = null;

  @JsonProperty("fatorPercentual")
  private String fatorPercentual = null;

  public RegraTO regra(String regra) {
    this.regra = regra;
    return this;
  }

  /**
   * Get regra
   * @return regra
  **/
  @ApiModelProperty(value = "")


  public String getRegra() {
    return regra;
  }

  public void setRegra(String regra) {
    this.regra = regra;
  }

  public RegraTO tempoExigido(String tempoExigido) {
    this.tempoExigido = tempoExigido;
    return this;
  }

  /**
   * Get tempoExigido
   * @return tempoExigido
  **/
  @ApiModelProperty(value = "")


  public String getTempoExigido() {
    return tempoExigido;
  }

  public void setTempoExigido(String tempoExigido) {
    this.tempoExigido = tempoExigido;
  }

  public RegraTO tempoCumprido(String tempoCumprido) {
    this.tempoCumprido = tempoCumprido;
    return this;
  }

  /**
   * Get tempoCumprido
   * @return tempoCumprido
  **/
  @ApiModelProperty(value = "")


  public String getTempoCumprido() {
    return tempoCumprido;
  }

  public void setTempoCumprido(String tempoCumprido) {
    this.tempoCumprido = tempoCumprido;
  }

  public RegraTO idadeExigida(String idadeExigida) {
    this.idadeExigida = idadeExigida;
    return this;
  }

  /**
   * Get idadeExigida
   * @return idadeExigida
  **/
  @ApiModelProperty(value = "")


  public String getIdadeExigida() {
    return idadeExigida;
  }

  public void setIdadeExigida(String idadeExigida) {
    this.idadeExigida = idadeExigida;
  }

  public RegraTO pontosExigidos(String pontosExigidos) {
    this.pontosExigidos = pontosExigidos;
    return this;
  }

  /**
   * Get pontosExigidos
   * @return pontosExigidos
  **/
  @ApiModelProperty(value = "")


  public String getPontosExigidos() {
    return pontosExigidos;
  }

  public void setPontosExigidos(String pontosExigidos) {
    this.pontosExigidos = pontosExigidos;
  }

  public RegraTO pontosCumpridos(String pontosCumpridos) {
    this.pontosCumpridos = pontosCumpridos;
    return this;
  }

  /**
   * Get pontosCumpridos
   * @return pontosCumpridos
  **/
  @ApiModelProperty(value = "")


  public String getPontosCumpridos() {
    return pontosCumpridos;
  }

  public void setPontosCumpridos(String pontosCumpridos) {
    this.pontosCumpridos = pontosCumpridos;
  }

  public RegraTO fator(String fator) {
    this.fator = fator;
    return this;
  }

  /**
   * Get fator
   * @return fator
  **/
  @ApiModelProperty(value = "")


  public String getFator() {
    return fator;
  }

  public void setFator(String fator) {
    this.fator = fator;
  }

  public RegraTO rmiSemDescartes(String rmiSemDescartes) {
    this.rmiSemDescartes = rmiSemDescartes;
    return this;
  }

  /**
   * Get rmiSemDescartes
   * @return rmiSemDescartes
  **/
  @ApiModelProperty(value = "")


  public String getRmiSemDescartes() {
    return rmiSemDescartes;
  }

  public void setRmiSemDescartes(String rmiSemDescartes) {
    this.rmiSemDescartes = rmiSemDescartes;
  }

  public RegraTO info(String info) {
    this.info = info;
    return this;
  }

  /**
   * Get info
   * @return info
  **/
  @ApiModelProperty(value = "")


  public String getInfo() {
    return info;
  }

  public void setInfo(String info) {
    this.info = info;
  }

  public RegraTO anosTempoCumprido(String anosTempoCumprido) {
    this.anosTempoCumprido = anosTempoCumprido;
    return this;
  }

  /**
   * Get anosTempoCumprido
   * @return anosTempoCumprido
  **/
  @ApiModelProperty(value = "")


  public String getAnosTempoCumprido() {
    return anosTempoCumprido;
  }

  public void setAnosTempoCumprido(String anosTempoCumprido) {
    this.anosTempoCumprido = anosTempoCumprido;
  }

  public RegraTO mesesTempoCumprido(String mesesTempoCumprido) {
    this.mesesTempoCumprido = mesesTempoCumprido;
    return this;
  }

  /**
   * Get mesesTempoCumprido
   * @return mesesTempoCumprido
  **/
  @ApiModelProperty(value = "")


  public String getMesesTempoCumprido() {
    return mesesTempoCumprido;
  }

  public void setMesesTempoCumprido(String mesesTempoCumprido) {
    this.mesesTempoCumprido = mesesTempoCumprido;
  }

  public RegraTO diasTempoCumprido(String diasTempoCumprido) {
    this.diasTempoCumprido = diasTempoCumprido;
    return this;
  }

  /**
   * Get diasTempoCumprido
   * @return diasTempoCumprido
  **/
  @ApiModelProperty(value = "")


  public String getDiasTempoCumprido() {
    return diasTempoCumprido;
  }

  public void setDiasTempoCumprido(String diasTempoCumprido) {
    this.diasTempoCumprido = diasTempoCumprido;
  }

  public RegraTO anosPontosCumpridos(String anosPontosCumpridos) {
    this.anosPontosCumpridos = anosPontosCumpridos;
    return this;
  }

  /**
   * Get anosPontosCumpridos
   * @return anosPontosCumpridos
  **/
  @ApiModelProperty(value = "")


  public String getAnosPontosCumpridos() {
    return anosPontosCumpridos;
  }

  public void setAnosPontosCumpridos(String anosPontosCumpridos) {
    this.anosPontosCumpridos = anosPontosCumpridos;
  }

  public RegraTO mesesPontosCumpridos(String mesesPontosCumpridos) {
    this.mesesPontosCumpridos = mesesPontosCumpridos;
    return this;
  }

  /**
   * Get mesesPontosCumpridos
   * @return mesesPontosCumpridos
  **/
  @ApiModelProperty(value = "")


  public String getMesesPontosCumpridos() {
    return mesesPontosCumpridos;
  }

  public void setMesesPontosCumpridos(String mesesPontosCumpridos) {
    this.mesesPontosCumpridos = mesesPontosCumpridos;
  }

  public RegraTO diasPontosCumpridos(String diasPontosCumpridos) {
    this.diasPontosCumpridos = diasPontosCumpridos;
    return this;
  }

  /**
   * Get diasPontosCumpridos
   * @return diasPontosCumpridos
  **/
  @ApiModelProperty(value = "")


  public String getDiasPontosCumpridos() {
    return diasPontosCumpridos;
  }

  public void setDiasPontosCumpridos(String diasPontosCumpridos) {
    this.diasPontosCumpridos = diasPontosCumpridos;
  }

  public RegraTO anosTempoExigido(String anosTempoExigido) {
    this.anosTempoExigido = anosTempoExigido;
    return this;
  }

  /**
   * Get anosTempoExigido
   * @return anosTempoExigido
  **/
  @ApiModelProperty(value = "")


  public String getAnosTempoExigido() {
    return anosTempoExigido;
  }

  public void setAnosTempoExigido(String anosTempoExigido) {
    this.anosTempoExigido = anosTempoExigido;
  }

  public RegraTO mesesTempoExigido(String mesesTempoExigido) {
    this.mesesTempoExigido = mesesTempoExigido;
    return this;
  }

  /**
   * Get mesesTempoExigido
   * @return mesesTempoExigido
  **/
  @ApiModelProperty(value = "")


  public String getMesesTempoExigido() {
    return mesesTempoExigido;
  }

  public void setMesesTempoExigido(String mesesTempoExigido) {
    this.mesesTempoExigido = mesesTempoExigido;
  }

  public RegraTO diasTempoExigido(String diasTempoExigido) {
    this.diasTempoExigido = diasTempoExigido;
    return this;
  }

  /**
   * Get diasTempoExigido
   * @return diasTempoExigido
  **/
  @ApiModelProperty(value = "")


  public String getDiasTempoExigido() {
    return diasTempoExigido;
  }

  public void setDiasTempoExigido(String diasTempoExigido) {
    this.diasTempoExigido = diasTempoExigido;
  }

  public RegraTO anosPontosExigidos(String anosPontosExigidos) {
    this.anosPontosExigidos = anosPontosExigidos;
    return this;
  }

  /**
   * Get anosPontosExigidos
   * @return anosPontosExigidos
  **/
  @ApiModelProperty(value = "")


  public String getAnosPontosExigidos() {
    return anosPontosExigidos;
  }

  public void setAnosPontosExigidos(String anosPontosExigidos) {
    this.anosPontosExigidos = anosPontosExigidos;
  }

  public RegraTO mesesPontosExigidos(String mesesPontosExigidos) {
    this.mesesPontosExigidos = mesesPontosExigidos;
    return this;
  }

  /**
   * Get mesesPontosExigidos
   * @return mesesPontosExigidos
  **/
  @ApiModelProperty(value = "")


  public String getMesesPontosExigidos() {
    return mesesPontosExigidos;
  }

  public void setMesesPontosExigidos(String mesesPontosExigidos) {
    this.mesesPontosExigidos = mesesPontosExigidos;
  }

  public RegraTO diasPontosExigidos(String diasPontosExigidos) {
    this.diasPontosExigidos = diasPontosExigidos;
    return this;
  }

  /**
   * Get diasPontosExigidos
   * @return diasPontosExigidos
  **/
  @ApiModelProperty(value = "")


  public String getDiasPontosExigidos() {
    return diasPontosExigidos;
  }

  public void setDiasPontosExigidos(String diasPontosExigidos) {
    this.diasPontosExigidos = diasPontosExigidos;
  }

  public RegraTO fatorPercentual(String fatorPercentual) {
    this.fatorPercentual = fatorPercentual;
    return this;
  }

  /**
   * Get fatorPercentual
   * @return fatorPercentual
  **/
  @ApiModelProperty(value = "")


  public String getFatorPercentual() {
    return fatorPercentual;
  }

  public void setFatorPercentual(String fatorPercentual) {
    this.fatorPercentual = fatorPercentual;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RegraTO regraTO = (RegraTO) o;
    return Objects.equals(this.regra, regraTO.regra) &&
        Objects.equals(this.tempoExigido, regraTO.tempoExigido) &&
        Objects.equals(this.tempoCumprido, regraTO.tempoCumprido) &&
        Objects.equals(this.idadeExigida, regraTO.idadeExigida) &&
        Objects.equals(this.pontosExigidos, regraTO.pontosExigidos) &&
        Objects.equals(this.pontosCumpridos, regraTO.pontosCumpridos) &&
        Objects.equals(this.fator, regraTO.fator) &&
        Objects.equals(this.rmiSemDescartes, regraTO.rmiSemDescartes) &&
        Objects.equals(this.info, regraTO.info) &&
        Objects.equals(this.anosTempoCumprido, regraTO.anosTempoCumprido) &&
        Objects.equals(this.mesesTempoCumprido, regraTO.mesesTempoCumprido) &&
        Objects.equals(this.diasTempoCumprido, regraTO.diasTempoCumprido) &&
        Objects.equals(this.anosPontosCumpridos, regraTO.anosPontosCumpridos) &&
        Objects.equals(this.mesesPontosCumpridos, regraTO.mesesPontosCumpridos) &&
        Objects.equals(this.diasPontosCumpridos, regraTO.diasPontosCumpridos) &&
        Objects.equals(this.anosTempoExigido, regraTO.anosTempoExigido) &&
        Objects.equals(this.mesesTempoExigido, regraTO.mesesTempoExigido) &&
        Objects.equals(this.diasTempoExigido, regraTO.diasTempoExigido) &&
        Objects.equals(this.anosPontosExigidos, regraTO.anosPontosExigidos) &&
        Objects.equals(this.mesesPontosExigidos, regraTO.mesesPontosExigidos) &&
        Objects.equals(this.diasPontosExigidos, regraTO.diasPontosExigidos) &&
        Objects.equals(this.fatorPercentual, regraTO.fatorPercentual);
  }

  @Override
  public int hashCode() {
    return Objects.hash(regra, tempoExigido, tempoCumprido, idadeExigida, pontosExigidos, pontosCumpridos, fator, rmiSemDescartes, info, anosTempoCumprido, mesesTempoCumprido, diasTempoCumprido, anosPontosCumpridos, mesesPontosCumpridos, diasPontosCumpridos, anosTempoExigido, mesesTempoExigido, diasTempoExigido, anosPontosExigidos, mesesPontosExigidos, diasPontosExigidos, fatorPercentual);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RegraTO {\n");
    
    sb.append("    regra: ").append(toIndentedString(regra)).append("\n");
    sb.append("    tempoExigido: ").append(toIndentedString(tempoExigido)).append("\n");
    sb.append("    tempoCumprido: ").append(toIndentedString(tempoCumprido)).append("\n");
    sb.append("    idadeExigida: ").append(toIndentedString(idadeExigida)).append("\n");
    sb.append("    pontosExigidos: ").append(toIndentedString(pontosExigidos)).append("\n");
    sb.append("    pontosCumpridos: ").append(toIndentedString(pontosCumpridos)).append("\n");
    sb.append("    fator: ").append(toIndentedString(fator)).append("\n");
    sb.append("    rmiSemDescartes: ").append(toIndentedString(rmiSemDescartes)).append("\n");
    sb.append("    info: ").append(toIndentedString(info)).append("\n");
    sb.append("    anosTempoCumprido: ").append(toIndentedString(anosTempoCumprido)).append("\n");
    sb.append("    mesesTempoCumprido: ").append(toIndentedString(mesesTempoCumprido)).append("\n");
    sb.append("    diasTempoCumprido: ").append(toIndentedString(diasTempoCumprido)).append("\n");
    sb.append("    anosPontosCumpridos: ").append(toIndentedString(anosPontosCumpridos)).append("\n");
    sb.append("    mesesPontosCumpridos: ").append(toIndentedString(mesesPontosCumpridos)).append("\n");
    sb.append("    diasPontosCumpridos: ").append(toIndentedString(diasPontosCumpridos)).append("\n");
    sb.append("    anosTempoExigido: ").append(toIndentedString(anosTempoExigido)).append("\n");
    sb.append("    mesesTempoExigido: ").append(toIndentedString(mesesTempoExigido)).append("\n");
    sb.append("    diasTempoExigido: ").append(toIndentedString(diasTempoExigido)).append("\n");
    sb.append("    anosPontosExigidos: ").append(toIndentedString(anosPontosExigidos)).append("\n");
    sb.append("    mesesPontosExigidos: ").append(toIndentedString(mesesPontosExigidos)).append("\n");
    sb.append("    diasPontosExigidos: ").append(toIndentedString(diasPontosExigidos)).append("\n");
    sb.append("    fatorPercentual: ").append(toIndentedString(fatorPercentual)).append("\n");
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

