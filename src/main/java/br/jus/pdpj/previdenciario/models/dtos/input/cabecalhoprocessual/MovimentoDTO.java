package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MovimentoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class MovimentoDTO   {
  @JsonProperty("codigo")
  private Long codigo = null;

  @JsonProperty("dataHora")
  private OffsetDateTime dataHora = null;

  @JsonProperty("nome")
  private String nome = null;

  public MovimentoDTO codigo(Long codigo) {
    this.codigo = codigo;
    return this;
  }

  /**
   * Código nacional do movimento
   * @return codigo
  **/
  @ApiModelProperty(required = true, value = "Código nacional do movimento")
  @NotNull


  public Long getCodigo() {
    return codigo;
  }

  public void setCodigo(Long codigo) {
    this.codigo = codigo;
  }

  public MovimentoDTO dataHora(OffsetDateTime dataHora) {
    this.dataHora = dataHora;
    return this;
  }

  /**
   * Data de lançamento do movimento
   * @return dataHora
  **/
  @ApiModelProperty(required = true, value = "Data de lançamento do movimento")
  @NotNull

  @Valid

  public OffsetDateTime getDataHora() {
    return dataHora;
  }

  public void setDataHora(OffsetDateTime dataHora) {
    this.dataHora = dataHora;
  }

  public MovimentoDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Texto do movimento lançado
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "Texto do movimento lançado")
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
    MovimentoDTO movimentoDTO = (MovimentoDTO) o;
    return Objects.equals(this.codigo, movimentoDTO.codigo) &&
        Objects.equals(this.dataHora, movimentoDTO.dataHora) &&
        Objects.equals(this.nome, movimentoDTO.nome);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codigo, dataHora, nome);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MovimentoDTO {\n");
    
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    dataHora: ").append(toIndentedString(dataHora)).append("\n");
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

