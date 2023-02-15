package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RubricaCreditoTO
 */
@Validated
public class RubricaCreditoTO   {
	
  @JsonProperty("idCredito")
  private Long idCredito = null;

  @JsonProperty("dtCompetenciaCredito")
  private Long dtCompetenciaCredito = null;

  @JsonProperty("codigoRubrica")
  private Long codigoRubrica = null;

  @JsonProperty("numSequencialRubrica")
  private Long numSequencialRubrica = null;

  @JsonProperty("valorRubrica")
  private BigDecimal valorRubrica = null;

  @JsonProperty("creditoTO")
  private CreditoTO creditoTO = null;

  @JsonProperty("rubricaTO")
  private RubricaTO rubricaTO = null;

  public RubricaCreditoTO idCredito(Long idCredito) {
    this.idCredito = idCredito;
    return this;
  }

  /**
   * Get idCredito
   * @return idCredito
  **/
  @ApiModelProperty(value = "")


  public Long getIdCredito() {
    return idCredito;
  }

  public void setIdCredito(Long idCredito) {
    this.idCredito = idCredito;
  }

  public RubricaCreditoTO dtCompetenciaCredito(Long dtCompetenciaCredito) {
    this.dtCompetenciaCredito = dtCompetenciaCredito;
    return this;
  }

  /**
   * Get dtCompetenciaCredito
   * @return dtCompetenciaCredito
  **/
  @ApiModelProperty(value = "")


  public Long getDtCompetenciaCredito() {
    return dtCompetenciaCredito;
  }

  public void setDtCompetenciaCredito(Long dtCompetenciaCredito) {
    this.dtCompetenciaCredito = dtCompetenciaCredito;
  }

  public RubricaCreditoTO codigoRubrica(Long codigoRubrica) {
    this.codigoRubrica = codigoRubrica;
    return this;
  }

  /**
   * Get codigoRubrica
   * @return codigoRubrica
  **/
  @ApiModelProperty(value = "")


  public Long getCodigoRubrica() {
    return codigoRubrica;
  }

  public void setCodigoRubrica(Long codigoRubrica) {
    this.codigoRubrica = codigoRubrica;
  }

  public RubricaCreditoTO numSequencialRubrica(Long numSequencialRubrica) {
    this.numSequencialRubrica = numSequencialRubrica;
    return this;
  }

  /**
   * Get numSequencialRubrica
   * @return numSequencialRubrica
  **/
  @ApiModelProperty(value = "")


  public Long getNumSequencialRubrica() {
    return numSequencialRubrica;
  }

  public void setNumSequencialRubrica(Long numSequencialRubrica) {
    this.numSequencialRubrica = numSequencialRubrica;
  }

  public RubricaCreditoTO valorRubrica(BigDecimal valorRubrica) {
    this.valorRubrica = valorRubrica;
    return this;
  }

  /**
   * Get valorRubrica
   * @return valorRubrica
  **/
  @ApiModelProperty(value = "")

  public BigDecimal getValorRubrica() {
    return valorRubrica;
  }

  public void setValorRubrica(BigDecimal valorRubrica) {
    this.valorRubrica = valorRubrica;
  }

  public RubricaCreditoTO creditoTO(CreditoTO creditoTO) {
    this.creditoTO = creditoTO;
    return this;
  }

  /**
   * Get creditoTO
   * @return creditoTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public CreditoTO getCreditoTO() {
    return creditoTO;
  }

  public void setCreditoTO(CreditoTO creditoTO) {
    this.creditoTO = creditoTO;
  }

  public RubricaCreditoTO rubricaTO(RubricaTO rubricaTO) {
    this.rubricaTO = rubricaTO;
    return this;
  }

  /**
   * Get rubricaTO
   * @return rubricaTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public RubricaTO getRubricaTO() {
    return rubricaTO;
  }

  public void setRubricaTO(RubricaTO rubricaTO) {
    this.rubricaTO = rubricaTO;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RubricaCreditoTO rubricaCreditoTO = (RubricaCreditoTO) o;
    return Objects.equals(this.idCredito, rubricaCreditoTO.idCredito) &&
        Objects.equals(this.dtCompetenciaCredito, rubricaCreditoTO.dtCompetenciaCredito) &&
        Objects.equals(this.codigoRubrica, rubricaCreditoTO.codigoRubrica) &&
        Objects.equals(this.numSequencialRubrica, rubricaCreditoTO.numSequencialRubrica) &&
        Objects.equals(this.valorRubrica, rubricaCreditoTO.valorRubrica) &&
        Objects.equals(this.creditoTO, rubricaCreditoTO.creditoTO) &&
        Objects.equals(this.rubricaTO, rubricaCreditoTO.rubricaTO);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idCredito, dtCompetenciaCredito, codigoRubrica, numSequencialRubrica, valorRubrica, creditoTO, rubricaTO);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RubricaCreditoTO {\n");
    
    sb.append("    idCredito: ").append(toIndentedString(idCredito)).append("\n");
    sb.append("    dtCompetenciaCredito: ").append(toIndentedString(dtCompetenciaCredito)).append("\n");
    sb.append("    codigoRubrica: ").append(toIndentedString(codigoRubrica)).append("\n");
    sb.append("    numSequencialRubrica: ").append(toIndentedString(numSequencialRubrica)).append("\n");
    sb.append("    valorRubrica: ").append(toIndentedString(valorRubrica)).append("\n");
    sb.append("    creditoTO: ").append(toIndentedString(creditoTO)).append("\n");
    sb.append("    rubricaTO: ").append(toIndentedString(rubricaTO)).append("\n");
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

