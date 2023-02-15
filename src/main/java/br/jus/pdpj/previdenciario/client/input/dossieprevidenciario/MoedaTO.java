package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MoedaTO
 */
@Validated
 


public class MoedaTO   {
  @JsonProperty("idMoeda")
  private Integer idMoeda = null;

  @JsonProperty("sgMoeda")
  private String sgMoeda = null;

  @JsonProperty("teMoeda")
  private String teMoeda = null;

  @JsonProperty("vlMoeda")
  private Double vlMoeda = null;

  @JsonProperty("dtInicVali")
  private String dtInicVali = null;

  @JsonProperty("dtFimVali")
  private String dtFimVali = null;

  @JsonProperty("dtCompetencia")
  private String dtCompetencia = null;

  public MoedaTO idMoeda(Integer idMoeda) {
    this.idMoeda = idMoeda;
    return this;
  }

  /**
   * Get idMoeda
   * @return idMoeda
  **/
  @ApiModelProperty(value = "")


  public Integer getIdMoeda() {
    return idMoeda;
  }

  public void setIdMoeda(Integer idMoeda) {
    this.idMoeda = idMoeda;
  }

  public MoedaTO sgMoeda(String sgMoeda) {
    this.sgMoeda = sgMoeda;
    return this;
  }

  /**
   * Get sgMoeda
   * @return sgMoeda
  **/
  @ApiModelProperty(value = "")


  public String getSgMoeda() {
    return sgMoeda;
  }

  public void setSgMoeda(String sgMoeda) {
    this.sgMoeda = sgMoeda;
  }

  public MoedaTO teMoeda(String teMoeda) {
    this.teMoeda = teMoeda;
    return this;
  }

  /**
   * Get teMoeda
   * @return teMoeda
  **/
  @ApiModelProperty(value = "")


  public String getTeMoeda() {
    return teMoeda;
  }

  public void setTeMoeda(String teMoeda) {
    this.teMoeda = teMoeda;
  }

  public MoedaTO vlMoeda(Double vlMoeda) {
    this.vlMoeda = vlMoeda;
    return this;
  }

  /**
   * Get vlMoeda
   * @return vlMoeda
  **/
  @ApiModelProperty(value = "")


  public Double getVlMoeda() {
    return vlMoeda;
  }

  public void setVlMoeda(Double vlMoeda) {
    this.vlMoeda = vlMoeda;
  }

  public MoedaTO dtInicVali(String dtInicVali) {
    this.dtInicVali = dtInicVali;
    return this;
  }

  /**
   * Get dtInicVali
   * @return dtInicVali
  **/
  @ApiModelProperty(value = "")


  public String getDtInicVali() {
    return dtInicVali;
  }

  public void setDtInicVali(String dtInicVali) {
    this.dtInicVali = dtInicVali;
  }

  public MoedaTO dtFimVali(String dtFimVali) {
    this.dtFimVali = dtFimVali;
    return this;
  }

  /**
   * Get dtFimVali
   * @return dtFimVali
  **/
  @ApiModelProperty(value = "")


  public String getDtFimVali() {
    return dtFimVali;
  }

  public void setDtFimVali(String dtFimVali) {
    this.dtFimVali = dtFimVali;
  }

  public MoedaTO dtCompetencia(String dtCompetencia) {
    this.dtCompetencia = dtCompetencia;
    return this;
  }

  /**
   * Get dtCompetencia
   * @return dtCompetencia
  **/
  @ApiModelProperty(value = "")


  public String getDtCompetencia() {
    return dtCompetencia;
  }

  public void setDtCompetencia(String dtCompetencia) {
    this.dtCompetencia = dtCompetencia;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MoedaTO moedaTO = (MoedaTO) o;
    return Objects.equals(this.idMoeda, moedaTO.idMoeda) &&
        Objects.equals(this.sgMoeda, moedaTO.sgMoeda) &&
        Objects.equals(this.teMoeda, moedaTO.teMoeda) &&
        Objects.equals(this.vlMoeda, moedaTO.vlMoeda) &&
        Objects.equals(this.dtInicVali, moedaTO.dtInicVali) &&
        Objects.equals(this.dtFimVali, moedaTO.dtFimVali) &&
        Objects.equals(this.dtCompetencia, moedaTO.dtCompetencia);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idMoeda, sgMoeda, teMoeda, vlMoeda, dtInicVali, dtFimVali, dtCompetencia);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MoedaTO {\n");
    
    sb.append("    idMoeda: ").append(toIndentedString(idMoeda)).append("\n");
    sb.append("    sgMoeda: ").append(toIndentedString(sgMoeda)).append("\n");
    sb.append("    teMoeda: ").append(toIndentedString(teMoeda)).append("\n");
    sb.append("    vlMoeda: ").append(toIndentedString(vlMoeda)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
    sb.append("    dtFimVali: ").append(toIndentedString(dtFimVali)).append("\n");
    sb.append("    dtCompetencia: ").append(toIndentedString(dtCompetencia)).append("\n");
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

