package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * AssuntoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class AssuntoDTO   {
  @JsonProperty("codigo")
  private Long codigo = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("siglaTribunal")
  private String siglaTribunal = null;

  public AssuntoDTO codigo(Long codigo) {
    this.codigo = codigo;
    return this;
  }

  /**
   * Código nacional ou local do assunto
   * @return codigo
  **/
  @ApiModelProperty(required = true, value = "Código nacional ou local do assunto")
  @NotNull


  public Long getCodigo() {
    return codigo;
  }

  public void setCodigo(Long codigo) {
    this.codigo = codigo;
  }

  public AssuntoDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome do assunto
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "Nome do assunto")
  @NotNull


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public AssuntoDTO siglaTribunal(String siglaTribunal) {
    this.siglaTribunal = siglaTribunal;
    return this;
  }

  /**
   * Sigla do tribunal do código. Se for nacional, 'CNJ'
   * @return siglaTribunal
  **/
  @ApiModelProperty(required = true, value = "Sigla do tribunal do código. Se for nacional, 'CNJ'")
  @NotNull


  public String getSiglaTribunal() {
    return siglaTribunal;
  }

  public void setSiglaTribunal(String siglaTribunal) {
    this.siglaTribunal = siglaTribunal;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AssuntoDTO assuntoDTO = (AssuntoDTO) o;
    return Objects.equals(this.codigo, assuntoDTO.codigo) &&
        Objects.equals(this.nome, assuntoDTO.nome) &&
        Objects.equals(this.siglaTribunal, assuntoDTO.siglaTribunal);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codigo, nome, siglaTribunal);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AssuntoDTO {\n");
    
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    siglaTribunal: ").append(toIndentedString(siglaTribunal)).append("\n");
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

