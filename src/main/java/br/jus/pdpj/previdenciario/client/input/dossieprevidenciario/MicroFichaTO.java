package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MicroFichaTO
 */
@Validated
 


public class MicroFichaTO   {
  @JsonProperty("nit")
  private Long nit = null;

  @JsonProperty("teCompetEmissao")
  private String teCompetEmissao = null;

  @JsonProperty("teCompetContribuicao")
  private String teCompetContribuicao = null;

  public MicroFichaTO nit(Long nit) {
    this.nit = nit;
    return this;
  }

  /**
   * Get nit
   * @return nit
  **/
  @ApiModelProperty(value = "")


  public Long getNit() {
    return nit;
  }

  public void setNit(Long nit) {
    this.nit = nit;
  }

  public MicroFichaTO teCompetEmissao(String teCompetEmissao) {
    this.teCompetEmissao = teCompetEmissao;
    return this;
  }

  /**
   * Get teCompetEmissao
   * @return teCompetEmissao
  **/
  @ApiModelProperty(value = "")


  public String getTeCompetEmissao() {
    return teCompetEmissao;
  }

  public void setTeCompetEmissao(String teCompetEmissao) {
    this.teCompetEmissao = teCompetEmissao;
  }

  public MicroFichaTO teCompetContribuicao(String teCompetContribuicao) {
    this.teCompetContribuicao = teCompetContribuicao;
    return this;
  }

  /**
   * Get teCompetContribuicao
   * @return teCompetContribuicao
  **/
  @ApiModelProperty(value = "")


  public String getTeCompetContribuicao() {
    return teCompetContribuicao;
  }

  public void setTeCompetContribuicao(String teCompetContribuicao) {
    this.teCompetContribuicao = teCompetContribuicao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MicroFichaTO microFichaTO = (MicroFichaTO) o;
    return Objects.equals(this.nit, microFichaTO.nit) &&
        Objects.equals(this.teCompetEmissao, microFichaTO.teCompetEmissao) &&
        Objects.equals(this.teCompetContribuicao, microFichaTO.teCompetContribuicao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nit, teCompetEmissao, teCompetContribuicao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MicroFichaTO {\n");
    
    sb.append("    nit: ").append(toIndentedString(nit)).append("\n");
    sb.append("    teCompetEmissao: ").append(toIndentedString(teCompetEmissao)).append("\n");
    sb.append("    teCompetContribuicao: ").append(toIndentedString(teCompetContribuicao)).append("\n");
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

