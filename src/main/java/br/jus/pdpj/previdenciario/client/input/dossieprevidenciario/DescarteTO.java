package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * DescarteTO
 */
@Validated
 


public class DescarteTO   {
  @JsonProperty("salarioCorrigido")
  private String salarioCorrigido = null;

  @JsonProperty("fator")
  private String fator = null;

  @JsonProperty("coeficiente")
  private String coeficiente = null;

  @JsonProperty("data")
  private String data = null;

  @JsonProperty("seq")
  private String seq = null;

  @JsonProperty("descarte")
  private String descarte = null;

  @JsonProperty("media")
  private String media = null;

  @JsonProperty("rmi")
  private String rmi = null;

  public DescarteTO salarioCorrigido(String salarioCorrigido) {
    this.salarioCorrigido = salarioCorrigido;
    return this;
  }

  /**
   * Get salarioCorrigido
   * @return salarioCorrigido
  **/
  @ApiModelProperty(value = "")


  public String getSalarioCorrigido() {
    return salarioCorrigido;
  }

  public void setSalarioCorrigido(String salarioCorrigido) {
    this.salarioCorrigido = salarioCorrigido;
  }

  public DescarteTO fator(String fator) {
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

  public DescarteTO coeficiente(String coeficiente) {
    this.coeficiente = coeficiente;
    return this;
  }

  /**
   * Get coeficiente
   * @return coeficiente
  **/
  @ApiModelProperty(value = "")


  public String getCoeficiente() {
    return coeficiente;
  }

  public void setCoeficiente(String coeficiente) {
    this.coeficiente = coeficiente;
  }

  public DescarteTO data(String data) {
    this.data = data;
    return this;
  }

  /**
   * Get data
   * @return data
  **/
  @ApiModelProperty(value = "")


  public String getData() {
    return data;
  }

  public void setData(String data) {
    this.data = data;
  }

  public DescarteTO seq(String seq) {
    this.seq = seq;
    return this;
  }

  /**
   * Get seq
   * @return seq
  **/
  @ApiModelProperty(value = "")


  public String getSeq() {
    return seq;
  }

  public void setSeq(String seq) {
    this.seq = seq;
  }

  public DescarteTO descarte(String descarte) {
    this.descarte = descarte;
    return this;
  }

  /**
   * Get descarte
   * @return descarte
  **/
  @ApiModelProperty(value = "")


  public String getDescarte() {
    return descarte;
  }

  public void setDescarte(String descarte) {
    this.descarte = descarte;
  }

  public DescarteTO media(String media) {
    this.media = media;
    return this;
  }

  /**
   * Get media
   * @return media
  **/
  @ApiModelProperty(value = "")


  public String getMedia() {
    return media;
  }

  public void setMedia(String media) {
    this.media = media;
  }

  public DescarteTO rmi(String rmi) {
    this.rmi = rmi;
    return this;
  }

  /**
   * Get rmi
   * @return rmi
  **/
  @ApiModelProperty(value = "")


  public String getRmi() {
    return rmi;
  }

  public void setRmi(String rmi) {
    this.rmi = rmi;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DescarteTO descarteTO = (DescarteTO) o;
    return Objects.equals(this.salarioCorrigido, descarteTO.salarioCorrigido) &&
        Objects.equals(this.fator, descarteTO.fator) &&
        Objects.equals(this.coeficiente, descarteTO.coeficiente) &&
        Objects.equals(this.data, descarteTO.data) &&
        Objects.equals(this.seq, descarteTO.seq) &&
        Objects.equals(this.descarte, descarteTO.descarte) &&
        Objects.equals(this.media, descarteTO.media) &&
        Objects.equals(this.rmi, descarteTO.rmi);
  }

  @Override
  public int hashCode() {
    return Objects.hash(salarioCorrigido, fator, coeficiente, data, seq, descarte, media, rmi);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DescarteTO {\n");
    
    sb.append("    salarioCorrigido: ").append(toIndentedString(salarioCorrigido)).append("\n");
    sb.append("    fator: ").append(toIndentedString(fator)).append("\n");
    sb.append("    coeficiente: ").append(toIndentedString(coeficiente)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    seq: ").append(toIndentedString(seq)).append("\n");
    sb.append("    descarte: ").append(toIndentedString(descarte)).append("\n");
    sb.append("    media: ").append(toIndentedString(media)).append("\n");
    sb.append("    rmi: ").append(toIndentedString(rmi)).append("\n");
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

