package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InclusaoAlteracaoRedeSocialDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class InclusaoAlteracaoRedeSocialDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("conta")
  private String conta = null;

  @JsonProperty("idTipoRedeSocial")
  private Long idTipoRedeSocial = null;

  public InclusaoAlteracaoRedeSocialDTO ativo(Boolean ativo) {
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

  public InclusaoAlteracaoRedeSocialDTO conta(String conta) {
    this.conta = conta;
    return this;
  }

  /**
   * Identificação da conta na rede social
   * @return conta
  **/
  @ApiModelProperty(example = "nome-do-usuario", value = "Identificação da conta na rede social")


  public String getConta() {
    return conta;
  }

  public void setConta(String conta) {
    this.conta = conta;
  }

  public InclusaoAlteracaoRedeSocialDTO idTipoRedeSocial(Long idTipoRedeSocial) {
    this.idTipoRedeSocial = idTipoRedeSocial;
    return this;
  }

  /**
   * Id do tipo da rede social
   * @return idTipoRedeSocial
  **/
  @ApiModelProperty(example = "1", value = "Id do tipo da rede social")


  public Long getIdTipoRedeSocial() {
    return idTipoRedeSocial;
  }

  public void setIdTipoRedeSocial(Long idTipoRedeSocial) {
    this.idTipoRedeSocial = idTipoRedeSocial;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InclusaoAlteracaoRedeSocialDTO inclusaoAlteracaoRedeSocialDTO = (InclusaoAlteracaoRedeSocialDTO) o;
    return Objects.equals(this.ativo, inclusaoAlteracaoRedeSocialDTO.ativo) &&
        Objects.equals(this.conta, inclusaoAlteracaoRedeSocialDTO.conta) &&
        Objects.equals(this.idTipoRedeSocial, inclusaoAlteracaoRedeSocialDTO.idTipoRedeSocial);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, conta, idTipoRedeSocial);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InclusaoAlteracaoRedeSocialDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    conta: ").append(toIndentedString(conta)).append("\n");
    sb.append("    idTipoRedeSocial: ").append(toIndentedString(idTipoRedeSocial)).append("\n");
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

