package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MicroRegiaoTO
 */
@Validated
 


public class MicroRegiaoTO   {
  @JsonProperty("idMicroRegPrev")
  private Integer idMicroRegPrev = null;

  @JsonProperty("municipio")
  private MunicipioTO municipio = null;

  @JsonProperty("aapMenosBeneficio")
  private AAPTO aapMenosBeneficio = null;

  @JsonProperty("csTipoMicroReg")
  private String csTipoMicroReg = null;

  @JsonProperty("aps")
  private APSTO aps = null;

  @JsonProperty("apsExtra")
  private APSTO apsExtra = null;

  @JsonProperty("inAcessRestrito")
  private Boolean inAcessRestrito = null;

  @JsonProperty("dtInicVali")
  private String dtInicVali = null;

  @JsonProperty("aapPreferencial")
  private AAPTO aapPreferencial = null;

  public MicroRegiaoTO idMicroRegPrev(Integer idMicroRegPrev) {
    this.idMicroRegPrev = idMicroRegPrev;
    return this;
  }

  /**
   * Get idMicroRegPrev
   * @return idMicroRegPrev
  **/
  @ApiModelProperty(value = "")


  public Integer getIdMicroRegPrev() {
    return idMicroRegPrev;
  }

  public void setIdMicroRegPrev(Integer idMicroRegPrev) {
    this.idMicroRegPrev = idMicroRegPrev;
  }

  public MicroRegiaoTO municipio(MunicipioTO municipio) {
    this.municipio = municipio;
    return this;
  }

  /**
   * Get municipio
   * @return municipio
  **/
  @ApiModelProperty(value = "")

  @Valid

  public MunicipioTO getMunicipio() {
    return municipio;
  }

  public void setMunicipio(MunicipioTO municipio) {
    this.municipio = municipio;
  }

  public MicroRegiaoTO aapMenosBeneficio(AAPTO aapMenosBeneficio) {
    this.aapMenosBeneficio = aapMenosBeneficio;
    return this;
  }

  /**
   * Get aapMenosBeneficio
   * @return aapMenosBeneficio
  **/
  @ApiModelProperty(value = "")

  @Valid

  public AAPTO getAapMenosBeneficio() {
    return aapMenosBeneficio;
  }

  public void setAapMenosBeneficio(AAPTO aapMenosBeneficio) {
    this.aapMenosBeneficio = aapMenosBeneficio;
  }

  public MicroRegiaoTO csTipoMicroReg(String csTipoMicroReg) {
    this.csTipoMicroReg = csTipoMicroReg;
    return this;
  }

  /**
   * Get csTipoMicroReg
   * @return csTipoMicroReg
  **/
  @ApiModelProperty(value = "")


  public String getCsTipoMicroReg() {
    return csTipoMicroReg;
  }

  public void setCsTipoMicroReg(String csTipoMicroReg) {
    this.csTipoMicroReg = csTipoMicroReg;
  }

  public MicroRegiaoTO aps(APSTO aps) {
    this.aps = aps;
    return this;
  }

  /**
   * Get aps
   * @return aps
  **/
  @ApiModelProperty(value = "")

  @Valid

  public APSTO getAps() {
    return aps;
  }

  public void setAps(APSTO aps) {
    this.aps = aps;
  }

  public MicroRegiaoTO apsExtra(APSTO apsExtra) {
    this.apsExtra = apsExtra;
    return this;
  }

  /**
   * Get apsExtra
   * @return apsExtra
  **/
  @ApiModelProperty(value = "")

  @Valid

  public APSTO getApsExtra() {
    return apsExtra;
  }

  public void setApsExtra(APSTO apsExtra) {
    this.apsExtra = apsExtra;
  }

  public MicroRegiaoTO inAcessRestrito(Boolean inAcessRestrito) {
    this.inAcessRestrito = inAcessRestrito;
    return this;
  }

  /**
   * Get inAcessRestrito
   * @return inAcessRestrito
  **/
  @ApiModelProperty(value = "")


  public Boolean isInAcessRestrito() {
    return inAcessRestrito;
  }

  public void setInAcessRestrito(Boolean inAcessRestrito) {
    this.inAcessRestrito = inAcessRestrito;
  }

  public MicroRegiaoTO dtInicVali(String dtInicVali) {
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

  public MicroRegiaoTO aapPreferencial(AAPTO aapPreferencial) {
    this.aapPreferencial = aapPreferencial;
    return this;
  }

  /**
   * Get aapPreferencial
   * @return aapPreferencial
  **/
  @ApiModelProperty(value = "")

  @Valid

  public AAPTO getAapPreferencial() {
    return aapPreferencial;
  }

  public void setAapPreferencial(AAPTO aapPreferencial) {
    this.aapPreferencial = aapPreferencial;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MicroRegiaoTO microRegiaoTO = (MicroRegiaoTO) o;
    return Objects.equals(this.idMicroRegPrev, microRegiaoTO.idMicroRegPrev) &&
        Objects.equals(this.municipio, microRegiaoTO.municipio) &&
        Objects.equals(this.aapMenosBeneficio, microRegiaoTO.aapMenosBeneficio) &&
        Objects.equals(this.csTipoMicroReg, microRegiaoTO.csTipoMicroReg) &&
        Objects.equals(this.aps, microRegiaoTO.aps) &&
        Objects.equals(this.apsExtra, microRegiaoTO.apsExtra) &&
        Objects.equals(this.inAcessRestrito, microRegiaoTO.inAcessRestrito) &&
        Objects.equals(this.dtInicVali, microRegiaoTO.dtInicVali) &&
        Objects.equals(this.aapPreferencial, microRegiaoTO.aapPreferencial);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idMicroRegPrev, municipio, aapMenosBeneficio, csTipoMicroReg, aps, apsExtra, inAcessRestrito, dtInicVali, aapPreferencial);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MicroRegiaoTO {\n");
    
    sb.append("    idMicroRegPrev: ").append(toIndentedString(idMicroRegPrev)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    aapMenosBeneficio: ").append(toIndentedString(aapMenosBeneficio)).append("\n");
    sb.append("    csTipoMicroReg: ").append(toIndentedString(csTipoMicroReg)).append("\n");
    sb.append("    aps: ").append(toIndentedString(aps)).append("\n");
    sb.append("    apsExtra: ").append(toIndentedString(apsExtra)).append("\n");
    sb.append("    inAcessRestrito: ").append(toIndentedString(inAcessRestrito)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
    sb.append("    aapPreferencial: ").append(toIndentedString(aapPreferencial)).append("\n");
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

