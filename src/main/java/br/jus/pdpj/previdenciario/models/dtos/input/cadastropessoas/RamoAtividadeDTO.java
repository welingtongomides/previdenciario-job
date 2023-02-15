package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RamoAtividadeDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class RamoAtividadeDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("cnae")
  private String cnae = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("ramoAtividadePai")
  private RamoAtividadeDTO ramoAtividadePai = null;

  public RamoAtividadeDTO ativo(Boolean ativo) {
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

  public RamoAtividadeDTO cnae(String cnae) {
    this.cnae = cnae;
    return this;
  }

  /**
   * Número do CNAE
   * @return cnae
  **/
  @ApiModelProperty(value = "Número do CNAE")


  public String getCnae() {
    return cnae;
  }

  public void setCnae(String cnae) {
    this.cnae = cnae;
  }

  public RamoAtividadeDTO id(Long id) {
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

  public RamoAtividadeDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Descrição do ramo
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "Descrição do ramo")
  @NotNull


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public RamoAtividadeDTO ramoAtividadePai(RamoAtividadeDTO ramoAtividadePai) {
    this.ramoAtividadePai = ramoAtividadePai;
    return this;
  }

  /**
   * Ramo de atividade pai, se houver
   * @return ramoAtividadePai
  **/
  @ApiModelProperty(value = "Ramo de atividade pai, se houver")

  @Valid

  public RamoAtividadeDTO getRamoAtividadePai() {
    return ramoAtividadePai;
  }

  public void setRamoAtividadePai(RamoAtividadeDTO ramoAtividadePai) {
    this.ramoAtividadePai = ramoAtividadePai;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RamoAtividadeDTO ramoAtividadeDTO = (RamoAtividadeDTO) o;
    return Objects.equals(this.ativo, ramoAtividadeDTO.ativo) &&
        Objects.equals(this.cnae, ramoAtividadeDTO.cnae) &&
        Objects.equals(this.id, ramoAtividadeDTO.id) &&
        Objects.equals(this.nome, ramoAtividadeDTO.nome) &&
        Objects.equals(this.ramoAtividadePai, ramoAtividadeDTO.ramoAtividadePai);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, cnae, id, nome, ramoAtividadePai);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RamoAtividadeDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    cnae: ").append(toIndentedString(cnae)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    ramoAtividadePai: ").append(toIndentedString(ramoAtividadePai)).append("\n");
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

