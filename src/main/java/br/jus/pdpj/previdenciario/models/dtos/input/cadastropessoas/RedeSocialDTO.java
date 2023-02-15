package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RedeSocialDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class RedeSocialDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("conta")
  private String conta = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("tipoRedeSocial")
  private TipoRedeSocialDTO tipoRedeSocial = null;

  public RedeSocialDTO ativo(Boolean ativo) {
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

  public RedeSocialDTO conta(String conta) {
    this.conta = conta;
    return this;
  }

  /**
   * Identificação da conta
   * @return conta
  **/
  @ApiModelProperty(value = "Identificação da conta")


  public String getConta() {
    return conta;
  }

  public void setConta(String conta) {
    this.conta = conta;
  }

  public RedeSocialDTO id(Long id) {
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

  public RedeSocialDTO tipoRedeSocial(TipoRedeSocialDTO tipoRedeSocial) {
    this.tipoRedeSocial = tipoRedeSocial;
    return this;
  }

  /**
   * Tipo de rede social
   * @return tipoRedeSocial
  **/
  @ApiModelProperty(value = "Tipo de rede social")

  @Valid

  public TipoRedeSocialDTO getTipoRedeSocial() {
    return tipoRedeSocial;
  }

  public void setTipoRedeSocial(TipoRedeSocialDTO tipoRedeSocial) {
    this.tipoRedeSocial = tipoRedeSocial;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RedeSocialDTO redeSocialDTO = (RedeSocialDTO) o;
    return Objects.equals(this.ativo, redeSocialDTO.ativo) &&
        Objects.equals(this.conta, redeSocialDTO.conta) &&
        Objects.equals(this.id, redeSocialDTO.id) &&
        Objects.equals(this.tipoRedeSocial, redeSocialDTO.tipoRedeSocial);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, conta, id, tipoRedeSocial);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RedeSocialDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    conta: ").append(toIndentedString(conta)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    tipoRedeSocial: ").append(toIndentedString(tipoRedeSocial)).append("\n");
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

