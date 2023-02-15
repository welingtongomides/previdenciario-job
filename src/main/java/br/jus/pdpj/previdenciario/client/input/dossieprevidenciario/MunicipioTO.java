package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MunicipioTO
 */
@Validated
 


public class MunicipioTO   {
  @JsonProperty("idMunicipioPrev")
  private Integer idMunicipioPrev = null;

  @JsonProperty("nuMunicipioIBGE")
  private Integer nuMunicipioIBGE = null;

  @JsonProperty("nuMunicipioSERPRO")
  private Integer nuMunicipioSERPRO = null;

  @JsonProperty("nmMunicipio")
  private String nmMunicipio = null;

  @JsonProperty("nuCEP")
  private Integer nuCEP = null;

  @JsonProperty("idMunicipioECT")
  private Integer idMunicipioECT = null;

  @JsonProperty("uf")
  private UnidadeFederacaoTO uf = null;

  @JsonProperty("inNmMunicipioIgual")
  private Boolean inNmMunicipioIgual = null;

  @JsonProperty("inMap")
  private Boolean inMap = null;

  @JsonProperty("dtInicVali")
  private String dtInicVali = null;

  @JsonProperty("dtFimVali")
  private Integer dtFimVali = null;

  @JsonProperty("nmRegiaoMetropolitana")
  private String nmRegiaoMetropolitana = null;

  @JsonProperty("nuDDD")
  private String nuDDD = null;

  @JsonProperty("qtPopulacao")
  private Integer qtPopulacao = null;

  public MunicipioTO idMunicipioPrev(Integer idMunicipioPrev) {
    this.idMunicipioPrev = idMunicipioPrev;
    return this;
  }

  /**
   * Get idMunicipioPrev
   * @return idMunicipioPrev
  **/
  @ApiModelProperty(value = "")


  public Integer getIdMunicipioPrev() {
    return idMunicipioPrev;
  }

  public void setIdMunicipioPrev(Integer idMunicipioPrev) {
    this.idMunicipioPrev = idMunicipioPrev;
  }

  public MunicipioTO nuMunicipioIBGE(Integer nuMunicipioIBGE) {
    this.nuMunicipioIBGE = nuMunicipioIBGE;
    return this;
  }

  /**
   * Get nuMunicipioIBGE
   * @return nuMunicipioIBGE
  **/
  @ApiModelProperty(value = "")


  public Integer getNuMunicipioIBGE() {
    return nuMunicipioIBGE;
  }

  public void setNuMunicipioIBGE(Integer nuMunicipioIBGE) {
    this.nuMunicipioIBGE = nuMunicipioIBGE;
  }

  public MunicipioTO nuMunicipioSERPRO(Integer nuMunicipioSERPRO) {
    this.nuMunicipioSERPRO = nuMunicipioSERPRO;
    return this;
  }

  /**
   * Get nuMunicipioSERPRO
   * @return nuMunicipioSERPRO
  **/
  @ApiModelProperty(value = "")


  public Integer getNuMunicipioSERPRO() {
    return nuMunicipioSERPRO;
  }

  public void setNuMunicipioSERPRO(Integer nuMunicipioSERPRO) {
    this.nuMunicipioSERPRO = nuMunicipioSERPRO;
  }

  public MunicipioTO nmMunicipio(String nmMunicipio) {
    this.nmMunicipio = nmMunicipio;
    return this;
  }

  /**
   * Get nmMunicipio
   * @return nmMunicipio
  **/
  @ApiModelProperty(value = "")


  public String getNmMunicipio() {
    return nmMunicipio;
  }

  public void setNmMunicipio(String nmMunicipio) {
    this.nmMunicipio = nmMunicipio;
  }

  public MunicipioTO nuCEP(Integer nuCEP) {
    this.nuCEP = nuCEP;
    return this;
  }

  /**
   * Get nuCEP
   * @return nuCEP
  **/
  @ApiModelProperty(value = "")


  public Integer getNuCEP() {
    return nuCEP;
  }

  public void setNuCEP(Integer nuCEP) {
    this.nuCEP = nuCEP;
  }

  public MunicipioTO idMunicipioECT(Integer idMunicipioECT) {
    this.idMunicipioECT = idMunicipioECT;
    return this;
  }

  /**
   * Get idMunicipioECT
   * @return idMunicipioECT
  **/
  @ApiModelProperty(value = "")


  public Integer getIdMunicipioECT() {
    return idMunicipioECT;
  }

  public void setIdMunicipioECT(Integer idMunicipioECT) {
    this.idMunicipioECT = idMunicipioECT;
  }

  public MunicipioTO uf(UnidadeFederacaoTO uf) {
    this.uf = uf;
    return this;
  }

  /**
   * Get uf
   * @return uf
  **/
  @ApiModelProperty(value = "")

  @Valid

  public UnidadeFederacaoTO getUf() {
    return uf;
  }

  public void setUf(UnidadeFederacaoTO uf) {
    this.uf = uf;
  }

  public MunicipioTO inNmMunicipioIgual(Boolean inNmMunicipioIgual) {
    this.inNmMunicipioIgual = inNmMunicipioIgual;
    return this;
  }

  /**
   * Get inNmMunicipioIgual
   * @return inNmMunicipioIgual
  **/
  @ApiModelProperty(value = "")


  public Boolean isInNmMunicipioIgual() {
    return inNmMunicipioIgual;
  }

  public void setInNmMunicipioIgual(Boolean inNmMunicipioIgual) {
    this.inNmMunicipioIgual = inNmMunicipioIgual;
  }

  public MunicipioTO inMap(Boolean inMap) {
    this.inMap = inMap;
    return this;
  }

  /**
   * Get inMap
   * @return inMap
  **/
  @ApiModelProperty(value = "")


  public Boolean isInMap() {
    return inMap;
  }

  public void setInMap(Boolean inMap) {
    this.inMap = inMap;
  }

  public MunicipioTO dtInicVali(String dtInicVali) {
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

  public MunicipioTO dtFimVali(Integer dtFimVali) {
    this.dtFimVali = dtFimVali;
    return this;
  }

  /**
   * Get dtFimVali
   * @return dtFimVali
  **/
  @ApiModelProperty(value = "")


  public Integer getDtFimVali() {
    return dtFimVali;
  }

  public void setDtFimVali(Integer dtFimVali) {
    this.dtFimVali = dtFimVali;
  }

  public MunicipioTO nmRegiaoMetropolitana(String nmRegiaoMetropolitana) {
    this.nmRegiaoMetropolitana = nmRegiaoMetropolitana;
    return this;
  }

  /**
   * Get nmRegiaoMetropolitana
   * @return nmRegiaoMetropolitana
  **/
  @ApiModelProperty(value = "")


  public String getNmRegiaoMetropolitana() {
    return nmRegiaoMetropolitana;
  }

  public void setNmRegiaoMetropolitana(String nmRegiaoMetropolitana) {
    this.nmRegiaoMetropolitana = nmRegiaoMetropolitana;
  }

  public MunicipioTO nuDDD(String nuDDD) {
    this.nuDDD = nuDDD;
    return this;
  }

  /**
   * Get nuDDD
   * @return nuDDD
  **/
  @ApiModelProperty(value = "")


  public String getNuDDD() {
    return nuDDD;
  }

  public void setNuDDD(String nuDDD) {
    this.nuDDD = nuDDD;
  }

  public MunicipioTO qtPopulacao(Integer qtPopulacao) {
    this.qtPopulacao = qtPopulacao;
    return this;
  }

  /**
   * Get qtPopulacao
   * @return qtPopulacao
  **/
  @ApiModelProperty(value = "")


  public Integer getQtPopulacao() {
    return qtPopulacao;
  }

  public void setQtPopulacao(Integer qtPopulacao) {
    this.qtPopulacao = qtPopulacao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MunicipioTO municipioTO = (MunicipioTO) o;
    return Objects.equals(this.idMunicipioPrev, municipioTO.idMunicipioPrev) &&
        Objects.equals(this.nuMunicipioIBGE, municipioTO.nuMunicipioIBGE) &&
        Objects.equals(this.nuMunicipioSERPRO, municipioTO.nuMunicipioSERPRO) &&
        Objects.equals(this.nmMunicipio, municipioTO.nmMunicipio) &&
        Objects.equals(this.nuCEP, municipioTO.nuCEP) &&
        Objects.equals(this.idMunicipioECT, municipioTO.idMunicipioECT) &&
        Objects.equals(this.uf, municipioTO.uf) &&
        Objects.equals(this.inNmMunicipioIgual, municipioTO.inNmMunicipioIgual) &&
        Objects.equals(this.inMap, municipioTO.inMap) &&
        Objects.equals(this.dtInicVali, municipioTO.dtInicVali) &&
        Objects.equals(this.dtFimVali, municipioTO.dtFimVali) &&
        Objects.equals(this.nmRegiaoMetropolitana, municipioTO.nmRegiaoMetropolitana) &&
        Objects.equals(this.nuDDD, municipioTO.nuDDD) &&
        Objects.equals(this.qtPopulacao, municipioTO.qtPopulacao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idMunicipioPrev, nuMunicipioIBGE, nuMunicipioSERPRO, nmMunicipio, nuCEP, idMunicipioECT, uf, inNmMunicipioIgual, inMap, dtInicVali, dtFimVali, nmRegiaoMetropolitana, nuDDD, qtPopulacao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MunicipioTO {\n");
    
    sb.append("    idMunicipioPrev: ").append(toIndentedString(idMunicipioPrev)).append("\n");
    sb.append("    nuMunicipioIBGE: ").append(toIndentedString(nuMunicipioIBGE)).append("\n");
    sb.append("    nuMunicipioSERPRO: ").append(toIndentedString(nuMunicipioSERPRO)).append("\n");
    sb.append("    nmMunicipio: ").append(toIndentedString(nmMunicipio)).append("\n");
    sb.append("    nuCEP: ").append(toIndentedString(nuCEP)).append("\n");
    sb.append("    idMunicipioECT: ").append(toIndentedString(idMunicipioECT)).append("\n");
    sb.append("    uf: ").append(toIndentedString(uf)).append("\n");
    sb.append("    inNmMunicipioIgual: ").append(toIndentedString(inNmMunicipioIgual)).append("\n");
    sb.append("    inMap: ").append(toIndentedString(inMap)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
    sb.append("    dtFimVali: ").append(toIndentedString(dtFimVali)).append("\n");
    sb.append("    nmRegiaoMetropolitana: ").append(toIndentedString(nmRegiaoMetropolitana)).append("\n");
    sb.append("    nuDDD: ").append(toIndentedString(nuDDD)).append("\n");
    sb.append("    qtPopulacao: ").append(toIndentedString(qtPopulacao)).append("\n");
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

