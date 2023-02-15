package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RemuneracaoOcupacaoTO
 */
@Validated
 


public class RemuneracaoOcupacaoTO   {
  @JsonProperty("remuneracaoTO")
  private RemuneracaoTO remuneracaoTO = null;

  @JsonProperty("periodoOcupacaoTO")
  private PeriodoOcupacaoTO periodoOcupacaoTO = null;

  public RemuneracaoOcupacaoTO remuneracaoTO(RemuneracaoTO remuneracaoTO) {
    this.remuneracaoTO = remuneracaoTO;
    return this;
  }

  /**
   * Get remuneracaoTO
   * @return remuneracaoTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public RemuneracaoTO getRemuneracaoTO() {
    return remuneracaoTO;
  }

  public void setRemuneracaoTO(RemuneracaoTO remuneracaoTO) {
    this.remuneracaoTO = remuneracaoTO;
  }

  public RemuneracaoOcupacaoTO periodoOcupacaoTO(PeriodoOcupacaoTO periodoOcupacaoTO) {
    this.periodoOcupacaoTO = periodoOcupacaoTO;
    return this;
  }

  /**
   * Get periodoOcupacaoTO
   * @return periodoOcupacaoTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public PeriodoOcupacaoTO getPeriodoOcupacaoTO() {
    return periodoOcupacaoTO;
  }

  public void setPeriodoOcupacaoTO(PeriodoOcupacaoTO periodoOcupacaoTO) {
    this.periodoOcupacaoTO = periodoOcupacaoTO;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RemuneracaoOcupacaoTO remuneracaoOcupacaoTO = (RemuneracaoOcupacaoTO) o;
    return Objects.equals(this.remuneracaoTO, remuneracaoOcupacaoTO.remuneracaoTO) &&
        Objects.equals(this.periodoOcupacaoTO, remuneracaoOcupacaoTO.periodoOcupacaoTO);
  }

  @Override
  public int hashCode() {
    return Objects.hash(remuneracaoTO, periodoOcupacaoTO);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RemuneracaoOcupacaoTO {\n");
    
    sb.append("    remuneracaoTO: ").append(toIndentedString(remuneracaoTO)).append("\n");
    sb.append("    periodoOcupacaoTO: ").append(toIndentedString(periodoOcupacaoTO)).append("\n");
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

