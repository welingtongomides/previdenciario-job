package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * OcupacaoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class OcupacaoDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("codigoReceita")
  private String codigoReceita = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  public OcupacaoDTO ativo(Boolean ativo) {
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

  public OcupacaoDTO codigoReceita(String codigoReceita) {
    this.codigoReceita = codigoReceita;
    return this;
  }

  /**
   * Código da ocupação segundo as tabelas da Receita Federal
   * @return codigoReceita
  **/
  @ApiModelProperty(value = "Código da ocupação segundo as tabelas da Receita Federal")


  public String getCodigoReceita() {
    return codigoReceita;
  }

  public void setCodigoReceita(String codigoReceita) {
    this.codigoReceita = codigoReceita;
  }

  public OcupacaoDTO id(Long id) {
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

  public OcupacaoDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome da ocupação
   * @return nome
  **/
  @ApiModelProperty(value = "Nome da ocupação")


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
    OcupacaoDTO ocupacaoDTO = (OcupacaoDTO) o;
    return Objects.equals(this.ativo, ocupacaoDTO.ativo) &&
        Objects.equals(this.codigoReceita, ocupacaoDTO.codigoReceita) &&
        Objects.equals(this.id, ocupacaoDTO.id) &&
        Objects.equals(this.nome, ocupacaoDTO.nome);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, codigoReceita, id, nome);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OcupacaoDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    codigoReceita: ").append(toIndentedString(codigoReceita)).append("\n");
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

