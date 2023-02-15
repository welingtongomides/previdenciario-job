package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoBeneficioExteriorTO
 */
@Validated
 


public class PeriodoBeneficioExteriorTO   {
  @JsonProperty("tipoBeneficio")
  private String tipoBeneficio = null;

  @JsonProperty("paisAcordante")
  private String paisAcordante = null;

  @JsonProperty("origemVinculo")
  private String origemVinculo = null;

  public PeriodoBeneficioExteriorTO tipoBeneficio(String tipoBeneficio) {
    this.tipoBeneficio = tipoBeneficio;
    return this;
  }

  /**
   * Get tipoBeneficio
   * @return tipoBeneficio
  **/
  @ApiModelProperty(value = "")


  public String getTipoBeneficio() {
    return tipoBeneficio;
  }

  public void setTipoBeneficio(String tipoBeneficio) {
    this.tipoBeneficio = tipoBeneficio;
  }

  public PeriodoBeneficioExteriorTO paisAcordante(String paisAcordante) {
    this.paisAcordante = paisAcordante;
    return this;
  }

  /**
   * Get paisAcordante
   * @return paisAcordante
  **/
  @ApiModelProperty(value = "")


  public String getPaisAcordante() {
    return paisAcordante;
  }

  public void setPaisAcordante(String paisAcordante) {
    this.paisAcordante = paisAcordante;
  }

  public PeriodoBeneficioExteriorTO origemVinculo(String origemVinculo) {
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
    PeriodoBeneficioExteriorTO periodoBeneficioExteriorTO = (PeriodoBeneficioExteriorTO) o;
    return Objects.equals(this.tipoBeneficio, periodoBeneficioExteriorTO.tipoBeneficio) &&
        Objects.equals(this.paisAcordante, periodoBeneficioExteriorTO.paisAcordante) &&
        Objects.equals(this.origemVinculo, periodoBeneficioExteriorTO.origemVinculo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tipoBeneficio, paisAcordante, origemVinculo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoBeneficioExteriorTO {\n");
    
    sb.append("    tipoBeneficio: ").append(toIndentedString(tipoBeneficio)).append("\n");
    sb.append("    paisAcordante: ").append(toIndentedString(paisAcordante)).append("\n");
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

