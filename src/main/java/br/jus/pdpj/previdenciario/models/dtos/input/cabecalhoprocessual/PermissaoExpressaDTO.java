package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PermissaoExpressaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class PermissaoExpressaDTO   {
  @JsonProperty("cpf")
  private String cpf = null;

  @JsonProperty("numeroProcesso")
  private String numeroProcesso = null;

  public PermissaoExpressaDTO cpf(String cpf) {
    this.cpf = cpf;
    return this;
  }

  /**
   * CPF do Usuário para Permissão Expressa
   * @return cpf
  **/
  @ApiModelProperty(required = true, value = "CPF do Usuário para Permissão Expressa")
  @NotNull


  public String getCpf() {
    return cpf;
  }

  public void setCpf(String cpf) {
    this.cpf = cpf;
  }

  public PermissaoExpressaDTO numeroProcesso(String numeroProcesso) {
    this.numeroProcesso = numeroProcesso;
    return this;
  }

  /**
   * Numero do Processo para Permissão Expressa
   * @return numeroProcesso
  **/
  @ApiModelProperty(required = true, value = "Numero do Processo para Permissão Expressa")
  @NotNull


  public String getNumeroProcesso() {
    return numeroProcesso;
  }

  public void setNumeroProcesso(String numeroProcesso) {
    this.numeroProcesso = numeroProcesso;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PermissaoExpressaDTO permissaoExpressaDTO = (PermissaoExpressaDTO) o;
    return Objects.equals(this.cpf, permissaoExpressaDTO.cpf) &&
        Objects.equals(this.numeroProcesso, permissaoExpressaDTO.numeroProcesso);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cpf, numeroProcesso);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PermissaoExpressaDTO {\n");
    
    sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
    sb.append("    numeroProcesso: ").append(toIndentedString(numeroProcesso)).append("\n");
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

