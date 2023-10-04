package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InvalidacaoTO
 */
@Validated
 


public class InvalidacaoTO   {
  @JsonProperty("idCredito")
  private Long idCredito = null;

  @JsonProperty("dtCompetenciaCredito")
  private Long dtCompetenciaCredito = null;

  @JsonProperty("criterioInvalidacao")
  private Long criterioInvalidacao = null;

  @JsonProperty("origemInvalidacao")
  private Long origemInvalidacao = null;

  @JsonProperty("dtInicioPeriodo")
  private String dtInicioPeriodo = null;

  @JsonProperty("dtFimPeriodo")
  private String dtFimPeriodo = null;

  @JsonProperty("dtSolicitacao")
  private String dtSolicitacao = null;

  @JsonProperty("motivoInvalidacao")
  private Boolean motivoInvalidacao = null;

  public InvalidacaoTO idCredito(Long idCredito) {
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

  public InvalidacaoTO dtCompetenciaCredito(Long dtCompetenciaCredito) {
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

  public InvalidacaoTO criterioInvalidacao(Long criterioInvalidacao) {
    this.criterioInvalidacao = criterioInvalidacao;
    return this;
  }

  /**
   * Get criterioInvalidacao
   * @return criterioInvalidacao
  **/
  @ApiModelProperty(value = "")


  public Long getCriterioInvalidacao() {
    return criterioInvalidacao;
  }

  public void setCriterioInvalidacao(Long criterioInvalidacao) {
    this.criterioInvalidacao = criterioInvalidacao;
  }

  public InvalidacaoTO origemInvalidacao(Long origemInvalidacao) {
    this.origemInvalidacao = origemInvalidacao;
    return this;
  }

  /**
   * Get origemInvalidacao
   * @return origemInvalidacao
  **/
  @ApiModelProperty(value = "")


  public Long getOrigemInvalidacao() {
    return origemInvalidacao;
  }

  public void setOrigemInvalidacao(Long origemInvalidacao) {
    this.origemInvalidacao = origemInvalidacao;
  }

  public InvalidacaoTO dtInicioPeriodo(String dtInicioPeriodo) {
    this.dtInicioPeriodo = dtInicioPeriodo;
    return this;
  }

  /**
   * Get dtInicioPeriodo
   * @return dtInicioPeriodo
  **/
  @ApiModelProperty(value = "")


  public String getDtInicioPeriodo() {
    return dtInicioPeriodo;
  }

  public void setDtInicioPeriodo(String dtInicioPeriodo) {
    this.dtInicioPeriodo = dtInicioPeriodo;
  }

  public InvalidacaoTO dtFimPeriodo(String dtFimPeriodo) {
    this.dtFimPeriodo = dtFimPeriodo;
    return this;
  }

  /**
   * Get dtFimPeriodo
   * @return dtFimPeriodo
  **/
  @ApiModelProperty(value = "")


  public String getDtFimPeriodo() {
    return dtFimPeriodo;
  }

  public void setDtFimPeriodo(String dtFimPeriodo) {
    this.dtFimPeriodo = dtFimPeriodo;
  }

  public InvalidacaoTO dtSolicitacao(String dtSolicitacao) {
    this.dtSolicitacao = dtSolicitacao;
    return this;
  }

  /**
   * Get dtSolicitacao
   * @return dtSolicitacao
  **/
  @ApiModelProperty(value = "")


  public String getDtSolicitacao() {
    return dtSolicitacao;
  }

  public void setDtSolicitacao(String dtSolicitacao) {
    this.dtSolicitacao = dtSolicitacao;
  }

  public InvalidacaoTO motivoInvalidacao(Boolean motivoInvalidacao) {
    this.motivoInvalidacao = motivoInvalidacao;
    return this;
  }

  /**
   * Get motivoInvalidacao
   * @return motivoInvalidacao
  **/
  @ApiModelProperty(value = "")


  public Boolean isMotivoInvalidacao() {
    return motivoInvalidacao;
  }

  public void setMotivoInvalidacao(Boolean motivoInvalidacao) {
    this.motivoInvalidacao = motivoInvalidacao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InvalidacaoTO invalidacaoTO = (InvalidacaoTO) o;
    return Objects.equals(this.idCredito, invalidacaoTO.idCredito) &&
        Objects.equals(this.dtCompetenciaCredito, invalidacaoTO.dtCompetenciaCredito) &&
        Objects.equals(this.criterioInvalidacao, invalidacaoTO.criterioInvalidacao) &&
        Objects.equals(this.origemInvalidacao, invalidacaoTO.origemInvalidacao) &&
        Objects.equals(this.dtInicioPeriodo, invalidacaoTO.dtInicioPeriodo) &&
        Objects.equals(this.dtFimPeriodo, invalidacaoTO.dtFimPeriodo) &&
        Objects.equals(this.dtSolicitacao, invalidacaoTO.dtSolicitacao) &&
        Objects.equals(this.motivoInvalidacao, invalidacaoTO.motivoInvalidacao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idCredito, dtCompetenciaCredito, criterioInvalidacao, origemInvalidacao, dtInicioPeriodo, dtFimPeriodo, dtSolicitacao, motivoInvalidacao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InvalidacaoTO {\n");
    
    sb.append("    idCredito: ").append(toIndentedString(idCredito)).append("\n");
    sb.append("    dtCompetenciaCredito: ").append(toIndentedString(dtCompetenciaCredito)).append("\n");
    sb.append("    criterioInvalidacao: ").append(toIndentedString(criterioInvalidacao)).append("\n");
    sb.append("    origemInvalidacao: ").append(toIndentedString(origemInvalidacao)).append("\n");
    sb.append("    dtInicioPeriodo: ").append(toIndentedString(dtInicioPeriodo)).append("\n");
    sb.append("    dtFimPeriodo: ").append(toIndentedString(dtFimPeriodo)).append("\n");
    sb.append("    dtSolicitacao: ").append(toIndentedString(dtSolicitacao)).append("\n");
    sb.append("    motivoInvalidacao: ").append(toIndentedString(motivoInvalidacao)).append("\n");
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

