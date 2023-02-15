package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PaisDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class PaisDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("codigo")
  private String codigo = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("sigla")
  private String sigla = null;

  public PaisDTO ativo(Boolean ativo) {
    this.ativo = ativo;
    return this;
  }

  /**
   * Se ativo ou não
   * @return ativo
  **/
  @ApiModelProperty(value = "Se ativo ou não")


  public Boolean isAtivo() {
    return ativo;
  }

  public void setAtivo(Boolean ativo) {
    this.ativo = ativo;
  }

  public PaisDTO codigo(String codigo) {
    this.codigo = codigo;
    return this;
  }

  /**
   * Código
   * @return codigo
  **/
  @ApiModelProperty(value = "Código")


  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

  public PaisDTO id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Id
   * @return id
  **/
  @ApiModelProperty(value = "Id")


  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public PaisDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome
   * @return nome
  **/
  @ApiModelProperty(value = "Nome")


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public PaisDTO sigla(String sigla) {
    this.sigla = sigla;
    return this;
  }

  /**
   * Sigla internacional do país
   * @return sigla
  **/
  @ApiModelProperty(required = true, value = "Sigla internacional do país")
  @NotNull


  public String getSigla() {
    return sigla;
  }

  public void setSigla(String sigla) {
    this.sigla = sigla;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaisDTO paisDTO = (PaisDTO) o;
    return Objects.equals(this.ativo, paisDTO.ativo) &&
        Objects.equals(this.codigo, paisDTO.codigo) &&
        Objects.equals(this.id, paisDTO.id) &&
        Objects.equals(this.nome, paisDTO.nome) &&
        Objects.equals(this.sigla, paisDTO.sigla);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, codigo, id, nome, sigla);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaisDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    sigla: ").append(toIndentedString(sigla)).append("\n");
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

