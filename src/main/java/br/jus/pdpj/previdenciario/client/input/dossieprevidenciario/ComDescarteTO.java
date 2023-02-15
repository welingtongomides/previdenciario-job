package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ComDescarteTO
 */
@Validated
 


public class ComDescarteTO   {
  @JsonProperty("somaSalarios")
  private String somaSalarios = null;

  @JsonProperty("qtContrib")
  private String qtContrib = null;

  @JsonProperty("mediaSalariosContrib")
  private String mediaSalariosContrib = null;

  @JsonProperty("carencia")
  private String carencia = null;

  public ComDescarteTO somaSalarios(String somaSalarios) {
    this.somaSalarios = somaSalarios;
    return this;
  }

  /**
   * Get somaSalarios
   * @return somaSalarios
  **/
  @ApiModelProperty(value = "")


  public String getSomaSalarios() {
    return somaSalarios;
  }

  public void setSomaSalarios(String somaSalarios) {
    this.somaSalarios = somaSalarios;
  }

  public ComDescarteTO qtContrib(String qtContrib) {
    this.qtContrib = qtContrib;
    return this;
  }

  /**
   * Get qtContrib
   * @return qtContrib
  **/
  @ApiModelProperty(value = "")


  public String getQtContrib() {
    return qtContrib;
  }

  public void setQtContrib(String qtContrib) {
    this.qtContrib = qtContrib;
  }

  public ComDescarteTO mediaSalariosContrib(String mediaSalariosContrib) {
    this.mediaSalariosContrib = mediaSalariosContrib;
    return this;
  }

  /**
   * Get mediaSalariosContrib
   * @return mediaSalariosContrib
  **/
  @ApiModelProperty(value = "")


  public String getMediaSalariosContrib() {
    return mediaSalariosContrib;
  }

  public void setMediaSalariosContrib(String mediaSalariosContrib) {
    this.mediaSalariosContrib = mediaSalariosContrib;
  }

  public ComDescarteTO carencia(String carencia) {
    this.carencia = carencia;
    return this;
  }

  /**
   * Get carencia
   * @return carencia
  **/
  @ApiModelProperty(value = "")


  public String getCarencia() {
    return carencia;
  }

  public void setCarencia(String carencia) {
    this.carencia = carencia;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ComDescarteTO comDescarteTO = (ComDescarteTO) o;
    return Objects.equals(this.somaSalarios, comDescarteTO.somaSalarios) &&
        Objects.equals(this.qtContrib, comDescarteTO.qtContrib) &&
        Objects.equals(this.mediaSalariosContrib, comDescarteTO.mediaSalariosContrib) &&
        Objects.equals(this.carencia, comDescarteTO.carencia);
  }

  @Override
  public int hashCode() {
    return Objects.hash(somaSalarios, qtContrib, mediaSalariosContrib, carencia);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ComDescarteTO {\n");
    
    sb.append("    somaSalarios: ").append(toIndentedString(somaSalarios)).append("\n");
    sb.append("    qtContrib: ").append(toIndentedString(qtContrib)).append("\n");
    sb.append("    mediaSalariosContrib: ").append(toIndentedString(mediaSalariosContrib)).append("\n");
    sb.append("    carencia: ").append(toIndentedString(carencia)).append("\n");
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

