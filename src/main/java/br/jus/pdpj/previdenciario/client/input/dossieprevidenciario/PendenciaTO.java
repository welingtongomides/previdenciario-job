package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PendenciaTO
 */
@Validated
 


public class PendenciaTO   {
  @JsonProperty("codigo")
  private Integer codigo = null;

  @JsonProperty("sigla")
  private String sigla = null;

  @JsonProperty("descricao")
  private String descricao = null;

  public PendenciaTO codigo(Integer codigo) {
    this.codigo = codigo;
    return this;
  }

  /**
   * Get codigo
   * @return codigo
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigo() {
    return codigo;
  }

  public void setCodigo(Integer codigo) {
    this.codigo = codigo;
  }

  public PendenciaTO sigla(String sigla) {
    this.sigla = sigla;
    return this;
  }

  /**
   * Get sigla
   * @return sigla
  **/
  @ApiModelProperty(value = "")


  public String getSigla() {
    return sigla;
  }

  public void setSigla(String sigla) {
    this.sigla = sigla;
  }

  public PendenciaTO descricao(String descricao) {
    this.descricao = descricao;
    return this;
  }

  /**
   * Get descricao
   * @return descricao
  **/
  @ApiModelProperty(value = "")


  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PendenciaTO pendenciaTO = (PendenciaTO) o;
    return Objects.equals(this.codigo, pendenciaTO.codigo) &&
        Objects.equals(this.sigla, pendenciaTO.sigla) &&
        Objects.equals(this.descricao, pendenciaTO.descricao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codigo, sigla, descricao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PendenciaTO {\n");
    
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    sigla: ").append(toIndentedString(sigla)).append("\n");
    sb.append("    descricao: ").append(toIndentedString(descricao)).append("\n");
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

