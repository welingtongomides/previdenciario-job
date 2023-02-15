package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * CartorioTO
 */
@Validated
 


public class CartorioTO   {
  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("municipio")
  private String municipio = null;

  @JsonProperty("uf")
  private String uf = null;

  public CartorioTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Get nome
   * @return nome
  **/
  @ApiModelProperty(value = "")


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public CartorioTO municipio(String municipio) {
    this.municipio = municipio;
    return this;
  }

  /**
   * Get municipio
   * @return municipio
  **/
  @ApiModelProperty(value = "")


  public String getMunicipio() {
    return municipio;
  }

  public void setMunicipio(String municipio) {
    this.municipio = municipio;
  }

  public CartorioTO uf(String uf) {
    this.uf = uf;
    return this;
  }

  /**
   * Get uf
   * @return uf
  **/
  @ApiModelProperty(value = "")


  public String getUf() {
    return uf;
  }

  public void setUf(String uf) {
    this.uf = uf;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CartorioTO cartorioTO = (CartorioTO) o;
    return Objects.equals(this.nome, cartorioTO.nome) &&
        Objects.equals(this.municipio, cartorioTO.municipio) &&
        Objects.equals(this.uf, cartorioTO.uf);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nome, municipio, uf);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CartorioTO {\n");
    
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    uf: ").append(toIndentedString(uf)).append("\n");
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

