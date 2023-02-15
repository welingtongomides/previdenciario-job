package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * IdentificacaoEtnicoRacialDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class IdentificacaoEtnicoRacialDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  public IdentificacaoEtnicoRacialDTO ativo(Boolean ativo) {
    this.ativo = ativo;
    return this;
  }

  /**
   * Se ativou ou não
   * @return ativo
  **/
  @ApiModelProperty(value = "Se ativou ou não")


  public Boolean isAtivo() {
    return ativo;
  }

  public void setAtivo(Boolean ativo) {
    this.ativo = ativo;
  }

  public IdentificacaoEtnicoRacialDTO id(Long id) {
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

  public IdentificacaoEtnicoRacialDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome da identificacao étnico racial
   * @return nome
  **/
  @ApiModelProperty(value = "Nome da identificacao étnico racial")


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
    IdentificacaoEtnicoRacialDTO identificacaoEtnicoRacialDTO = (IdentificacaoEtnicoRacialDTO) o;
    return Objects.equals(this.ativo, identificacaoEtnicoRacialDTO.ativo) &&
        Objects.equals(this.id, identificacaoEtnicoRacialDTO.id) &&
        Objects.equals(this.nome, identificacaoEtnicoRacialDTO.nome);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, id, nome);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IdentificacaoEtnicoRacialDTO {\n");
    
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

