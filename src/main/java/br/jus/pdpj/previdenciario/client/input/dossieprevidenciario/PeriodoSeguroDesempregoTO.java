package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoSeguroDesempregoTO
 */
@Validated
 


public class PeriodoSeguroDesempregoTO   {
  @JsonProperty("tipoSeguroDesemprego")
  private String tipoSeguroDesemprego = null;

  @JsonProperty("orgaoSeguroDesemprego")
  private String orgaoSeguroDesemprego = null;

  @JsonProperty("competenciaInicial")
  private String competenciaInicial = null;

  @JsonProperty("competenciaFinal")
  private String competenciaFinal = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataRegistroSine")
  private Date dataRegistroSine = null;

  @JsonProperty("origemVinculo")
  private String origemVinculo = null;

  public PeriodoSeguroDesempregoTO tipoSeguroDesemprego(String tipoSeguroDesemprego) {
    this.tipoSeguroDesemprego = tipoSeguroDesemprego;
    return this;
  }

  /**
   * Get tipoSeguroDesemprego
   * @return tipoSeguroDesemprego
  **/
  @ApiModelProperty(value = "")


  public String getTipoSeguroDesemprego() {
    return tipoSeguroDesemprego;
  }

  public void setTipoSeguroDesemprego(String tipoSeguroDesemprego) {
    this.tipoSeguroDesemprego = tipoSeguroDesemprego;
  }

  public PeriodoSeguroDesempregoTO orgaoSeguroDesemprego(String orgaoSeguroDesemprego) {
    this.orgaoSeguroDesemprego = orgaoSeguroDesemprego;
    return this;
  }

  /**
   * Get orgaoSeguroDesemprego
   * @return orgaoSeguroDesemprego
  **/
  @ApiModelProperty(value = "")


  public String getOrgaoSeguroDesemprego() {
    return orgaoSeguroDesemprego;
  }

  public void setOrgaoSeguroDesemprego(String orgaoSeguroDesemprego) {
    this.orgaoSeguroDesemprego = orgaoSeguroDesemprego;
  }

  public PeriodoSeguroDesempregoTO competenciaInicial(String competenciaInicial) {
    this.competenciaInicial = competenciaInicial;
    return this;
  }

  /**
   * Get competenciaInicial
   * @return competenciaInicial
  **/
  @ApiModelProperty(value = "")


  public String getCompetenciaInicial() {
    return competenciaInicial;
  }

  public void setCompetenciaInicial(String competenciaInicial) {
    this.competenciaInicial = competenciaInicial;
  }

  public PeriodoSeguroDesempregoTO competenciaFinal(String competenciaFinal) {
    this.competenciaFinal = competenciaFinal;
    return this;
  }

  /**
   * Get competenciaFinal
   * @return competenciaFinal
  **/
  @ApiModelProperty(value = "")


  public String getCompetenciaFinal() {
    return competenciaFinal;
  }

  public void setCompetenciaFinal(String competenciaFinal) {
    this.competenciaFinal = competenciaFinal;
  }

  public PeriodoSeguroDesempregoTO dataRegistroSine(Date dataRegistroSine) {
    this.dataRegistroSine = dataRegistroSine;
    return this;
  }

  /**
   * Get dataRegistroSine
   * @return dataRegistroSine
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataRegistroSine() {
    return dataRegistroSine;
  }

  public void setDataRegistroSine(Date dataRegistroSine) {
    this.dataRegistroSine = dataRegistroSine;
  }

  public PeriodoSeguroDesempregoTO origemVinculo(String origemVinculo) {
    this.origemVinculo = origemVinculo;
    return this;
  }

  /**
   * Get origemVinculo
   * @return origemVinculo
  **/
  @ApiModelProperty(value = "")


  public String getOrigemVinculo() {
    return origemVinculo;
  }

  public void setOrigemVinculo(String origemVinculo) {
    this.origemVinculo = origemVinculo;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PeriodoSeguroDesempregoTO periodoSeguroDesempregoTO = (PeriodoSeguroDesempregoTO) o;
    return Objects.equals(this.tipoSeguroDesemprego, periodoSeguroDesempregoTO.tipoSeguroDesemprego) &&
        Objects.equals(this.orgaoSeguroDesemprego, periodoSeguroDesempregoTO.orgaoSeguroDesemprego) &&
        Objects.equals(this.competenciaInicial, periodoSeguroDesempregoTO.competenciaInicial) &&
        Objects.equals(this.competenciaFinal, periodoSeguroDesempregoTO.competenciaFinal) &&
        Objects.equals(this.dataRegistroSine, periodoSeguroDesempregoTO.dataRegistroSine) &&
        Objects.equals(this.origemVinculo, periodoSeguroDesempregoTO.origemVinculo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tipoSeguroDesemprego, orgaoSeguroDesemprego, competenciaInicial, competenciaFinal, dataRegistroSine, origemVinculo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoSeguroDesempregoTO {\n");
    
    sb.append("    tipoSeguroDesemprego: ").append(toIndentedString(tipoSeguroDesemprego)).append("\n");
    sb.append("    orgaoSeguroDesemprego: ").append(toIndentedString(orgaoSeguroDesemprego)).append("\n");
    sb.append("    competenciaInicial: ").append(toIndentedString(competenciaInicial)).append("\n");
    sb.append("    competenciaFinal: ").append(toIndentedString(competenciaFinal)).append("\n");
    sb.append("    dataRegistroSine: ").append(toIndentedString(dataRegistroSine)).append("\n");
    sb.append("    origemVinculo: ").append(toIndentedString(origemVinculo)).append("\n");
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

