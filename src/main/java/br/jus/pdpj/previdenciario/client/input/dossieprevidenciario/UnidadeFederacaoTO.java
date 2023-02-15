package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * UnidadeFederacaoTO
 */
@Validated
 


public class UnidadeFederacaoTO   {
  @JsonProperty("idUFPrev")
  private String idUFPrev = null;

  @JsonProperty("nuUFIBGE")
  private String nuUFIBGE = null;

  @JsonProperty("nmUF")
  private String nmUF = null;

  @JsonProperty("sgUF")
  private String sgUF = null;

  @JsonProperty("csTipoUF")
  private String csTipoUF = null;

  @JsonProperty("capital")
  private MunicipioTO capital = null;

  @JsonProperty("dtInicVali")
  private String dtInicVali = null;

  @JsonProperty("dtFimVali")
  private String dtFimVali = null;

  @JsonProperty("csRegiaoGeograficaIBGE")
  private String csRegiaoGeograficaIBGE = null;

  @JsonProperty("csRegiaoGeograficaINSS")
  private String csRegiaoGeograficaINSS = null;

  public UnidadeFederacaoTO idUFPrev(String idUFPrev) {
    this.idUFPrev = idUFPrev;
    return this;
  }

  /**
   * Get idUFPrev
   * @return idUFPrev
  **/
  @ApiModelProperty(value = "")


  public String getIdUFPrev() {
    return idUFPrev;
  }

  public void setIdUFPrev(String idUFPrev) {
    this.idUFPrev = idUFPrev;
  }

  public UnidadeFederacaoTO nuUFIBGE(String nuUFIBGE) {
    this.nuUFIBGE = nuUFIBGE;
    return this;
  }

  /**
   * Get nuUFIBGE
   * @return nuUFIBGE
  **/
  @ApiModelProperty(value = "")


  public String getNuUFIBGE() {
    return nuUFIBGE;
  }

  public void setNuUFIBGE(String nuUFIBGE) {
    this.nuUFIBGE = nuUFIBGE;
  }

  public UnidadeFederacaoTO nmUF(String nmUF) {
    this.nmUF = nmUF;
    return this;
  }

  /**
   * Get nmUF
   * @return nmUF
  **/
  @ApiModelProperty(value = "")


  public String getNmUF() {
    return nmUF;
  }

  public void setNmUF(String nmUF) {
    this.nmUF = nmUF;
  }

  public UnidadeFederacaoTO sgUF(String sgUF) {
    this.sgUF = sgUF;
    return this;
  }

  /**
   * Get sgUF
   * @return sgUF
  **/
  @ApiModelProperty(value = "")


  public String getSgUF() {
    return sgUF;
  }

  public void setSgUF(String sgUF) {
    this.sgUF = sgUF;
  }

  public UnidadeFederacaoTO csTipoUF(String csTipoUF) {
    this.csTipoUF = csTipoUF;
    return this;
  }

  /**
   * Get csTipoUF
   * @return csTipoUF
  **/
  @ApiModelProperty(value = "")


  public String getCsTipoUF() {
    return csTipoUF;
  }

  public void setCsTipoUF(String csTipoUF) {
    this.csTipoUF = csTipoUF;
  }

  public UnidadeFederacaoTO capital(MunicipioTO capital) {
    this.capital = capital;
    return this;
  }

  /**
   * Get capital
   * @return capital
  **/
  @ApiModelProperty(value = "")

  @Valid

  public MunicipioTO getCapital() {
    return capital;
  }

  public void setCapital(MunicipioTO capital) {
    this.capital = capital;
  }

  public UnidadeFederacaoTO dtInicVali(String dtInicVali) {
    this.dtInicVali = dtInicVali;
    return this;
  }

  /**
   * Get dtInicVali
   * @return dtInicVali
  **/
  @ApiModelProperty(value = "")


  public String getDtInicVali() {
    return dtInicVali;
  }

  public void setDtInicVali(String dtInicVali) {
    this.dtInicVali = dtInicVali;
  }

  public UnidadeFederacaoTO dtFimVali(String dtFimVali) {
    this.dtFimVali = dtFimVali;
    return this;
  }

  /**
   * Get dtFimVali
   * @return dtFimVali
  **/
  @ApiModelProperty(value = "")


  public String getDtFimVali() {
    return dtFimVali;
  }

  public void setDtFimVali(String dtFimVali) {
    this.dtFimVali = dtFimVali;
  }

  public UnidadeFederacaoTO csRegiaoGeograficaIBGE(String csRegiaoGeograficaIBGE) {
    this.csRegiaoGeograficaIBGE = csRegiaoGeograficaIBGE;
    return this;
  }

  /**
   * Get csRegiaoGeograficaIBGE
   * @return csRegiaoGeograficaIBGE
  **/
  @ApiModelProperty(value = "")


  public String getCsRegiaoGeograficaIBGE() {
    return csRegiaoGeograficaIBGE;
  }

  public void setCsRegiaoGeograficaIBGE(String csRegiaoGeograficaIBGE) {
    this.csRegiaoGeograficaIBGE = csRegiaoGeograficaIBGE;
  }

  public UnidadeFederacaoTO csRegiaoGeograficaINSS(String csRegiaoGeograficaINSS) {
    this.csRegiaoGeograficaINSS = csRegiaoGeograficaINSS;
    return this;
  }

  /**
   * Get csRegiaoGeograficaINSS
   * @return csRegiaoGeograficaINSS
  **/
  @ApiModelProperty(value = "")


  public String getCsRegiaoGeograficaINSS() {
    return csRegiaoGeograficaINSS;
  }

  public void setCsRegiaoGeograficaINSS(String csRegiaoGeograficaINSS) {
    this.csRegiaoGeograficaINSS = csRegiaoGeograficaINSS;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UnidadeFederacaoTO unidadeFederacaoTO = (UnidadeFederacaoTO) o;
    return Objects.equals(this.idUFPrev, unidadeFederacaoTO.idUFPrev) &&
        Objects.equals(this.nuUFIBGE, unidadeFederacaoTO.nuUFIBGE) &&
        Objects.equals(this.nmUF, unidadeFederacaoTO.nmUF) &&
        Objects.equals(this.sgUF, unidadeFederacaoTO.sgUF) &&
        Objects.equals(this.csTipoUF, unidadeFederacaoTO.csTipoUF) &&
        Objects.equals(this.capital, unidadeFederacaoTO.capital) &&
        Objects.equals(this.dtInicVali, unidadeFederacaoTO.dtInicVali) &&
        Objects.equals(this.dtFimVali, unidadeFederacaoTO.dtFimVali) &&
        Objects.equals(this.csRegiaoGeograficaIBGE, unidadeFederacaoTO.csRegiaoGeograficaIBGE) &&
        Objects.equals(this.csRegiaoGeograficaINSS, unidadeFederacaoTO.csRegiaoGeograficaINSS);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idUFPrev, nuUFIBGE, nmUF, sgUF, csTipoUF, capital, dtInicVali, dtFimVali, csRegiaoGeograficaIBGE, csRegiaoGeograficaINSS);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UnidadeFederacaoTO {\n");
    
    sb.append("    idUFPrev: ").append(toIndentedString(idUFPrev)).append("\n");
    sb.append("    nuUFIBGE: ").append(toIndentedString(nuUFIBGE)).append("\n");
    sb.append("    nmUF: ").append(toIndentedString(nmUF)).append("\n");
    sb.append("    sgUF: ").append(toIndentedString(sgUF)).append("\n");
    sb.append("    csTipoUF: ").append(toIndentedString(csTipoUF)).append("\n");
    sb.append("    capital: ").append(toIndentedString(capital)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
    sb.append("    dtFimVali: ").append(toIndentedString(dtFimVali)).append("\n");
    sb.append("    csRegiaoGeograficaIBGE: ").append(toIndentedString(csRegiaoGeograficaIBGE)).append("\n");
    sb.append("    csRegiaoGeograficaINSS: ").append(toIndentedString(csRegiaoGeograficaINSS)).append("\n");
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

