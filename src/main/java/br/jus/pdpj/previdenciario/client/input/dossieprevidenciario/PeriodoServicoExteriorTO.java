package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoServicoExteriorTO
 */
@Validated
 


public class PeriodoServicoExteriorTO   {
  @JsonProperty("paisAcordante")
  private String paisAcordante = null;

  @JsonProperty("filiacaoObrigatoria")
  private Boolean filiacaoObrigatoria = null;

  @JsonProperty("descricaoFiliacaoObrigatoria")
  private String descricaoFiliacaoObrigatoria = null;

  @JsonProperty("origemVinculo")
  private String origemVinculo = null;

  public PeriodoServicoExteriorTO paisAcordante(String paisAcordante) {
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

  public PeriodoServicoExteriorTO filiacaoObrigatoria(Boolean filiacaoObrigatoria) {
    this.filiacaoObrigatoria = filiacaoObrigatoria;
    return this;
  }

  /**
   * Get filiacaoObrigatoria
   * @return filiacaoObrigatoria
  **/
  @ApiModelProperty(value = "")


  public Boolean isFiliacaoObrigatoria() {
    return filiacaoObrigatoria;
  }

  public void setFiliacaoObrigatoria(Boolean filiacaoObrigatoria) {
    this.filiacaoObrigatoria = filiacaoObrigatoria;
  }

  public PeriodoServicoExteriorTO descricaoFiliacaoObrigatoria(String descricaoFiliacaoObrigatoria) {
    this.descricaoFiliacaoObrigatoria = descricaoFiliacaoObrigatoria;
    return this;
  }

  /**
   * Get descricaoFiliacaoObrigatoria
   * @return descricaoFiliacaoObrigatoria
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoFiliacaoObrigatoria() {
    return descricaoFiliacaoObrigatoria;
  }

  public void setDescricaoFiliacaoObrigatoria(String descricaoFiliacaoObrigatoria) {
    this.descricaoFiliacaoObrigatoria = descricaoFiliacaoObrigatoria;
  }

  public PeriodoServicoExteriorTO origemVinculo(String origemVinculo) {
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
    PeriodoServicoExteriorTO periodoServicoExteriorTO = (PeriodoServicoExteriorTO) o;
    return Objects.equals(this.paisAcordante, periodoServicoExteriorTO.paisAcordante) &&
        Objects.equals(this.filiacaoObrigatoria, periodoServicoExteriorTO.filiacaoObrigatoria) &&
        Objects.equals(this.descricaoFiliacaoObrigatoria, periodoServicoExteriorTO.descricaoFiliacaoObrigatoria) &&
        Objects.equals(this.origemVinculo, periodoServicoExteriorTO.origemVinculo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(paisAcordante, filiacaoObrigatoria, descricaoFiliacaoObrigatoria, origemVinculo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoServicoExteriorTO {\n");
    
    sb.append("    paisAcordante: ").append(toIndentedString(paisAcordante)).append("\n");
    sb.append("    filiacaoObrigatoria: ").append(toIndentedString(filiacaoObrigatoria)).append("\n");
    sb.append("    descricaoFiliacaoObrigatoria: ").append(toIndentedString(descricaoFiliacaoObrigatoria)).append("\n");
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

