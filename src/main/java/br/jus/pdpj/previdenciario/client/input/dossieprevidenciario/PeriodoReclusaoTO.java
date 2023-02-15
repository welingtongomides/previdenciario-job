package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoReclusaoTO
 */
@Validated
 


public class PeriodoReclusaoTO   {
  @JsonProperty("regime")
  private String regime = null;

  @JsonProperty("origemVinculo")
  private String origemVinculo = null;

  public PeriodoReclusaoTO regime(String regime) {
    this.regime = regime;
    return this;
  }

  /**
   * Get regime
   * @return regime
  **/
  @ApiModelProperty(value = "")


  public String getRegime() {
    return regime;
  }

  public void setRegime(String regime) {
    this.regime = regime;
  }

  public PeriodoReclusaoTO origemVinculo(String origemVinculo) {
    this.origemVinculo = origemVinculo;
    return this;
  }

  /**
   * Get origemVinculo
   * @return origemVinculo
  **/
  @ApiModelProperty(value = "")


  public String getOrigemVinculo() {
    return origemVinculo;
  }

  public void setOrigemVinculo(String origemVinculo) {
    this.origemVinculo = origemVinculo;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PeriodoReclusaoTO periodoReclusaoTO = (PeriodoReclusaoTO) o;
    return Objects.equals(this.regime, periodoReclusaoTO.regime) &&
        Objects.equals(this.origemVinculo, periodoReclusaoTO.origemVinculo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(regime, origemVinculo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoReclusaoTO {\n");
    
    sb.append("    regime: ").append(toIndentedString(regime)).append("\n");
    sb.append("    origemVinculo: ").append(toIndentedString(origemVinculo)).append("\n");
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

