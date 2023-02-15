package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * OrigemCreditoTO
 */
@Validated
 


public class OrigemCreditoTO   {
  @JsonProperty("tipoOrigemCredito")
  private Integer tipoOrigemCredito = null;

  @JsonProperty("nomeOrigemCredito")
  private String nomeOrigemCredito = null;

  @JsonProperty("textoOrigemCredito")
  private String textoOrigemCredito = null;

  public OrigemCreditoTO tipoOrigemCredito(Integer tipoOrigemCredito) {
    this.tipoOrigemCredito = tipoOrigemCredito;
    return this;
  }

  /**
   * Get tipoOrigemCredito
   * @return tipoOrigemCredito
  **/
  @ApiModelProperty(value = "")


  public Integer getTipoOrigemCredito() {
    return tipoOrigemCredito;
  }

  public void setTipoOrigemCredito(Integer tipoOrigemCredito) {
    this.tipoOrigemCredito = tipoOrigemCredito;
  }

  public OrigemCreditoTO nomeOrigemCredito(String nomeOrigemCredito) {
    this.nomeOrigemCredito = nomeOrigemCredito;
    return this;
  }

  /**
   * Get nomeOrigemCredito
   * @return nomeOrigemCredito
  **/
  @ApiModelProperty(value = "")


  public String getNomeOrigemCredito() {
    return nomeOrigemCredito;
  }

  public void setNomeOrigemCredito(String nomeOrigemCredito) {
    this.nomeOrigemCredito = nomeOrigemCredito;
  }

  public OrigemCreditoTO textoOrigemCredito(String textoOrigemCredito) {
    this.textoOrigemCredito = textoOrigemCredito;
    return this;
  }

  /**
   * Get textoOrigemCredito
   * @return textoOrigemCredito
  **/
  @ApiModelProperty(value = "")


  public String getTextoOrigemCredito() {
    return textoOrigemCredito;
  }

  public void setTextoOrigemCredito(String textoOrigemCredito) {
    this.textoOrigemCredito = textoOrigemCredito;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrigemCreditoTO origemCreditoTO = (OrigemCreditoTO) o;
    return Objects.equals(this.tipoOrigemCredito, origemCreditoTO.tipoOrigemCredito) &&
        Objects.equals(this.nomeOrigemCredito, origemCreditoTO.nomeOrigemCredito) &&
        Objects.equals(this.textoOrigemCredito, origemCreditoTO.textoOrigemCredito);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tipoOrigemCredito, nomeOrigemCredito, textoOrigemCredito);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrigemCreditoTO {\n");
    
    sb.append("    tipoOrigemCredito: ").append(toIndentedString(tipoOrigemCredito)).append("\n");
    sb.append("    nomeOrigemCredito: ").append(toIndentedString(nomeOrigemCredito)).append("\n");
    sb.append("    textoOrigemCredito: ").append(toIndentedString(textoOrigemCredito)).append("\n");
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

