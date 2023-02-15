package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MunicipioDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class MunicipioDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("codigoIbge")
  private String codigoIbge = null;

  @JsonProperty("estado")
  private EstadoDTO estado = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  public MunicipioDTO ativo(Boolean ativo) {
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

  public MunicipioDTO codigoIbge(String codigoIbge) {
    this.codigoIbge = codigoIbge;
    return this;
  }

  /**
   * Código do IBGE
   * @return codigoIbge
  **/
  @ApiModelProperty(value = "Código do IBGE")


  public String getCodigoIbge() {
    return codigoIbge;
  }

  public void setCodigoIbge(String codigoIbge) {
    this.codigoIbge = codigoIbge;
  }

  public MunicipioDTO estado(EstadoDTO estado) {
    this.estado = estado;
    return this;
  }

  /**
   * Estado do município
   * @return estado
  **/
  @ApiModelProperty(required = true, value = "Estado do município")
  @NotNull

  @Valid

  public EstadoDTO getEstado() {
    return estado;
  }

  public void setEstado(EstadoDTO estado) {
    this.estado = estado;
  }

  public MunicipioDTO id(Long id) {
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

  public MunicipioDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome do município
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "Nome do município")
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
    MunicipioDTO municipioDTO = (MunicipioDTO) o;
    return Objects.equals(this.ativo, municipioDTO.ativo) &&
        Objects.equals(this.codigoIbge, municipioDTO.codigoIbge) &&
        Objects.equals(this.estado, municipioDTO.estado) &&
        Objects.equals(this.id, municipioDTO.id) &&
        Objects.equals(this.nome, municipioDTO.nome);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, codigoIbge, estado, id, nome);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MunicipioDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    codigoIbge: ").append(toIndentedString(codigoIbge)).append("\n");
    sb.append("    estado: ").append(toIndentedString(estado)).append("\n");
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

