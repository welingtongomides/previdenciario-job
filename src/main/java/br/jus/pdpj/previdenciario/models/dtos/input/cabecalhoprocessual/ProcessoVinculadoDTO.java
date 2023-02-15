package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ProcessoVinculadoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class ProcessoVinculadoDTO   {
  @JsonProperty("numeroProcesso")
  private String numeroProcesso = null;

  public ProcessoVinculadoDTO numeroProcesso(String numeroProcesso) {
    this.numeroProcesso = numeroProcesso;
    return this;
  }

  /**
   * Get numeroProcesso
   * @return numeroProcesso
  **/
  @ApiModelProperty(value = "")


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
    ProcessoVinculadoDTO processoVinculadoDTO = (ProcessoVinculadoDTO) o;
    return Objects.equals(this.numeroProcesso, processoVinculadoDTO.numeroProcesso);
  }

  @Override
  public int hashCode() {
    return Objects.hash(numeroProcesso);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProcessoVinculadoDTO {\n");
    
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

