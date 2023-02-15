package br.jus.pdpj.previdenciario.models.dtos.input.enderecos;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * TipoLogradouroDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-30T14:34:22.984Z")


public class TipoLogradouroDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  public TipoLogradouroDTO ativo(Boolean ativo) {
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

  public TipoLogradouroDTO id(Long id) {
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

  public TipoLogradouroDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome do tipo de logradouro
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "Nome do tipo de logradouro")
  @NotNull


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TipoLogradouroDTO tipoLogradouroDTO = (TipoLogradouroDTO) o;
    return Objects.equals(this.ativo, tipoLogradouroDTO.ativo) &&
        Objects.equals(this.id, tipoLogradouroDTO.id) &&
        Objects.equals(this.nome, tipoLogradouroDTO.nome);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, id, nome);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TipoLogradouroDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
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

