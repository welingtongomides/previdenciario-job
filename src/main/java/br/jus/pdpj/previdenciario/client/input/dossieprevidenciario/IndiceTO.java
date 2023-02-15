package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * IndiceTO
 */
@Validated
 


public class IndiceTO   {
  @JsonProperty("seq")
  private String seq = null;

  @JsonProperty("data")
  private String data = null;

  @JsonProperty("salario")
  private String salario = null;

  @JsonProperty("indice")
  private String indice = null;

  @JsonProperty("salarioCorrig")
  private String salarioCorrig = null;

  @JsonProperty("obs")
  private String obs = null;

  @JsonProperty("ehUltimoIndice")
  private Boolean ehUltimoIndice = null;

  public IndiceTO seq(String seq) {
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

  public IndiceTO data(String data) {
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

  public IndiceTO salario(String salario) {
    this.salario = salario;
    return this;
  }

  /**
   * Get salario
   * @return salario
  **/
  @ApiModelProperty(value = "")


  public String getSalario() {
    return salario;
  }

  public void setSalario(String salario) {
    this.salario = salario;
  }

  public IndiceTO indice(String indice) {
    this.indice = indice;
    return this;
  }

  /**
   * Get indice
   * @return indice
  **/
  @ApiModelProperty(value = "")


  public String getIndice() {
    return indice;
  }

  public void setIndice(String indice) {
    this.indice = indice;
  }

  public IndiceTO salarioCorrig(String salarioCorrig) {
    this.salarioCorrig = salarioCorrig;
    return this;
  }

  /**
   * Get salarioCorrig
   * @return salarioCorrig
  **/
  @ApiModelProperty(value = "")


  public String getSalarioCorrig() {
    return salarioCorrig;
  }

  public void setSalarioCorrig(String salarioCorrig) {
    this.salarioCorrig = salarioCorrig;
  }

  public IndiceTO obs(String obs) {
    this.obs = obs;
    return this;
  }

  /**
   * Get obs
   * @return obs
  **/
  @ApiModelProperty(value = "")


  public String getObs() {
    return obs;
  }

  public void setObs(String obs) {
    this.obs = obs;
  }

  public IndiceTO ehUltimoIndice(Boolean ehUltimoIndice) {
    this.ehUltimoIndice = ehUltimoIndice;
    return this;
  }

  public Boolean getEhUltimoIndice() {
	return ehUltimoIndice;
}

/**
   * Get ehUltimoIndice
   * @return ehUltimoIndice
  **/
  @ApiModelProperty(value = "")


  public Boolean isEhUltimoIndice() {
    return ehUltimoIndice;
  }

  public void setEhUltimoIndice(Boolean ehUltimoIndice) {
    this.ehUltimoIndice = ehUltimoIndice;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IndiceTO indiceTO = (IndiceTO) o;
    return Objects.equals(this.seq, indiceTO.seq) &&
        Objects.equals(this.data, indiceTO.data) &&
        Objects.equals(this.salario, indiceTO.salario) &&
        Objects.equals(this.indice, indiceTO.indice) &&
        Objects.equals(this.salarioCorrig, indiceTO.salarioCorrig) &&
        Objects.equals(this.obs, indiceTO.obs) &&
        Objects.equals(this.ehUltimoIndice, indiceTO.ehUltimoIndice);
  }

  @Override
  public int hashCode() {
    return Objects.hash(seq, data, salario, indice, salarioCorrig, obs, ehUltimoIndice);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IndiceTO {\n");
    
    sb.append("    seq: ").append(toIndentedString(seq)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    salario: ").append(toIndentedString(salario)).append("\n");
    sb.append("    indice: ").append(toIndentedString(indice)).append("\n");
    sb.append("    salarioCorrig: ").append(toIndentedString(salarioCorrig)).append("\n");
    sb.append("    obs: ").append(toIndentedString(obs)).append("\n");
    sb.append("    ehUltimoIndice: ").append(toIndentedString(ehUltimoIndice)).append("\n");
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

