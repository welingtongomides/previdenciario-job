package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * OcorrenciaTO
 */
@Validated
 


public class OcorrenciaTO   {
  @JsonProperty("idOcorrencia")
  private Integer idOcorrencia = null;

  @JsonProperty("nomeOcorrencia")
  private String nomeOcorrencia = null;

  @JsonProperty("textoOcorrencia")
  private String textoOcorrencia = null;

  public OcorrenciaTO idOcorrencia(Integer idOcorrencia) {
    this.idOcorrencia = idOcorrencia;
    return this;
  }

  /**
   * Get idOcorrencia
   * @return idOcorrencia
  **/
  @ApiModelProperty(value = "")


  public Integer getIdOcorrencia() {
    return idOcorrencia;
  }

  public void setIdOcorrencia(Integer idOcorrencia) {
    this.idOcorrencia = idOcorrencia;
  }

  public OcorrenciaTO nomeOcorrencia(String nomeOcorrencia) {
    this.nomeOcorrencia = nomeOcorrencia;
    return this;
  }

  /**
   * Get nomeOcorrencia
   * @return nomeOcorrencia
  **/
  @ApiModelProperty(value = "")


  public String getNomeOcorrencia() {
    return nomeOcorrencia;
  }

  public void setNomeOcorrencia(String nomeOcorrencia) {
    this.nomeOcorrencia = nomeOcorrencia;
  }

  public OcorrenciaTO textoOcorrencia(String textoOcorrencia) {
    this.textoOcorrencia = textoOcorrencia;
    return this;
  }

  /**
   * Get textoOcorrencia
   * @return textoOcorrencia
  **/
  @ApiModelProperty(value = "")


  public String getTextoOcorrencia() {
    return textoOcorrencia;
  }

  public void setTextoOcorrencia(String textoOcorrencia) {
    this.textoOcorrencia = textoOcorrencia;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OcorrenciaTO ocorrenciaTO = (OcorrenciaTO) o;
    return Objects.equals(this.idOcorrencia, ocorrenciaTO.idOcorrencia) &&
        Objects.equals(this.nomeOcorrencia, ocorrenciaTO.nomeOcorrencia) &&
        Objects.equals(this.textoOcorrencia, ocorrenciaTO.textoOcorrencia);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idOcorrencia, nomeOcorrencia, textoOcorrencia);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OcorrenciaTO {\n");
    
    sb.append("    idOcorrencia: ").append(toIndentedString(idOcorrencia)).append("\n");
    sb.append("    nomeOcorrencia: ").append(toIndentedString(nomeOcorrencia)).append("\n");
    sb.append("    textoOcorrencia: ").append(toIndentedString(textoOcorrencia)).append("\n");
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

