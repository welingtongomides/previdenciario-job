package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ProcuradoriaTO
 */
@Validated
 


public class ProcuradoriaTO   {
  @JsonProperty("idProcuradoria")
  private String idProcuradoria = null;

  @JsonProperty("csCategoria")
  private Integer csCategoria = null;

  @JsonProperty("nmProcuradoria")
  private String nmProcuradoria = null;

  @JsonProperty("municipio")
  private MunicipioTO municipio = null;

  @JsonProperty("nmLogradouro")
  private String nmLogradouro = null;

  @JsonProperty("teComplLogradouro")
  private String teComplLogradouro = null;

  @JsonProperty("nmBairro")
  private String nmBairro = null;

  @JsonProperty("nuCEP")
  private Integer nuCEP = null;

  @JsonProperty("nuDDD")
  private Integer nuDDD = null;

  @JsonProperty("nuTelefone")
  private String nuTelefone = null;

  @JsonProperty("nuFAX")
  private String nuFAX = null;

  @JsonProperty("inOficial")
  private Boolean inOficial = null;

  @JsonProperty("inLivro")
  private Boolean inLivro = null;

  @JsonProperty("procuradoriaLivro")
  private ProcuradoriaTO procuradoriaLivro = null;

  @JsonProperty("procuradoriaEndereco")
  private ProcuradoriaTO procuradoriaEndereco = null;

  @JsonProperty("procuradoriaGD")
  private ProcuradoriaTO procuradoriaGD = null;

  @JsonProperty("dtInicVali")
  private String dtInicVali = null;

  public ProcuradoriaTO idProcuradoria(String idProcuradoria) {
    this.idProcuradoria = idProcuradoria;
    return this;
  }

  /**
   * Get idProcuradoria
   * @return idProcuradoria
  **/
  @ApiModelProperty(value = "")


  public String getIdProcuradoria() {
    return idProcuradoria;
  }

  public void setIdProcuradoria(String idProcuradoria) {
    this.idProcuradoria = idProcuradoria;
  }

  public ProcuradoriaTO csCategoria(Integer csCategoria) {
    this.csCategoria = csCategoria;
    return this;
  }

  /**
   * Get csCategoria
   * @return csCategoria
  **/
  @ApiModelProperty(value = "")


  public Integer getCsCategoria() {
    return csCategoria;
  }

  public void setCsCategoria(Integer csCategoria) {
    this.csCategoria = csCategoria;
  }

  public ProcuradoriaTO nmProcuradoria(String nmProcuradoria) {
    this.nmProcuradoria = nmProcuradoria;
    return this;
  }

  /**
   * Get nmProcuradoria
   * @return nmProcuradoria
  **/
  @ApiModelProperty(value = "")


  public String getNmProcuradoria() {
    return nmProcuradoria;
  }

  public void setNmProcuradoria(String nmProcuradoria) {
    this.nmProcuradoria = nmProcuradoria;
  }

  public ProcuradoriaTO municipio(MunicipioTO municipio) {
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

  public ProcuradoriaTO nmLogradouro(String nmLogradouro) {
    this.nmLogradouro = nmLogradouro;
    return this;
  }

  /**
   * Get nmLogradouro
   * @return nmLogradouro
  **/
  @ApiModelProperty(value = "")


  public String getNmLogradouro() {
    return nmLogradouro;
  }

  public void setNmLogradouro(String nmLogradouro) {
    this.nmLogradouro = nmLogradouro;
  }

  public ProcuradoriaTO teComplLogradouro(String teComplLogradouro) {
    this.teComplLogradouro = teComplLogradouro;
    return this;
  }

  /**
   * Get teComplLogradouro
   * @return teComplLogradouro
  **/
  @ApiModelProperty(value = "")


  public String getTeComplLogradouro() {
    return teComplLogradouro;
  }

  public void setTeComplLogradouro(String teComplLogradouro) {
    this.teComplLogradouro = teComplLogradouro;
  }

  public ProcuradoriaTO nmBairro(String nmBairro) {
    this.nmBairro = nmBairro;
    return this;
  }

  /**
   * Get nmBairro
   * @return nmBairro
  **/
  @ApiModelProperty(value = "")


  public String getNmBairro() {
    return nmBairro;
  }

  public void setNmBairro(String nmBairro) {
    this.nmBairro = nmBairro;
  }

  public ProcuradoriaTO nuCEP(Integer nuCEP) {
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

  public ProcuradoriaTO nuDDD(Integer nuDDD) {
    this.nuDDD = nuDDD;
    return this;
  }

  /**
   * Get nuDDD
   * @return nuDDD
  **/
  @ApiModelProperty(value = "")


  public Integer getNuDDD() {
    return nuDDD;
  }

  public void setNuDDD(Integer nuDDD) {
    this.nuDDD = nuDDD;
  }

  public ProcuradoriaTO nuTelefone(String nuTelefone) {
    this.nuTelefone = nuTelefone;
    return this;
  }

  /**
   * Get nuTelefone
   * @return nuTelefone
  **/
  @ApiModelProperty(value = "")


  public String getNuTelefone() {
    return nuTelefone;
  }

  public void setNuTelefone(String nuTelefone) {
    this.nuTelefone = nuTelefone;
  }

  public ProcuradoriaTO nuFAX(String nuFAX) {
    this.nuFAX = nuFAX;
    return this;
  }

  /**
   * Get nuFAX
   * @return nuFAX
  **/
  @ApiModelProperty(value = "")


  public String getNuFAX() {
    return nuFAX;
  }

  public void setNuFAX(String nuFAX) {
    this.nuFAX = nuFAX;
  }

  public ProcuradoriaTO inOficial(Boolean inOficial) {
    this.inOficial = inOficial;
    return this;
  }

  /**
   * Get inOficial
   * @return inOficial
  **/
  @ApiModelProperty(value = "")


  public Boolean isInOficial() {
    return inOficial;
  }

  public void setInOficial(Boolean inOficial) {
    this.inOficial = inOficial;
  }

  public ProcuradoriaTO inLivro(Boolean inLivro) {
    this.inLivro = inLivro;
    return this;
  }

  /**
   * Get inLivro
   * @return inLivro
  **/
  @ApiModelProperty(value = "")


  public Boolean isInLivro() {
    return inLivro;
  }

  public void setInLivro(Boolean inLivro) {
    this.inLivro = inLivro;
  }

  public ProcuradoriaTO procuradoriaLivro(ProcuradoriaTO procuradoriaLivro) {
    this.procuradoriaLivro = procuradoriaLivro;
    return this;
  }

  /**
   * Get procuradoriaLivro
   * @return procuradoriaLivro
  **/
  @ApiModelProperty(value = "")

  @Valid

  public ProcuradoriaTO getProcuradoriaLivro() {
    return procuradoriaLivro;
  }

  public void setProcuradoriaLivro(ProcuradoriaTO procuradoriaLivro) {
    this.procuradoriaLivro = procuradoriaLivro;
  }

  public ProcuradoriaTO procuradoriaEndereco(ProcuradoriaTO procuradoriaEndereco) {
    this.procuradoriaEndereco = procuradoriaEndereco;
    return this;
  }

  /**
   * Get procuradoriaEndereco
   * @return procuradoriaEndereco
  **/
  @ApiModelProperty(value = "")

  @Valid

  public ProcuradoriaTO getProcuradoriaEndereco() {
    return procuradoriaEndereco;
  }

  public void setProcuradoriaEndereco(ProcuradoriaTO procuradoriaEndereco) {
    this.procuradoriaEndereco = procuradoriaEndereco;
  }

  public ProcuradoriaTO procuradoriaGD(ProcuradoriaTO procuradoriaGD) {
    this.procuradoriaGD = procuradoriaGD;
    return this;
  }

  /**
   * Get procuradoriaGD
   * @return procuradoriaGD
  **/
  @ApiModelProperty(value = "")

  @Valid

  public ProcuradoriaTO getProcuradoriaGD() {
    return procuradoriaGD;
  }

  public void setProcuradoriaGD(ProcuradoriaTO procuradoriaGD) {
    this.procuradoriaGD = procuradoriaGD;
  }

  public ProcuradoriaTO dtInicVali(String dtInicVali) {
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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProcuradoriaTO procuradoriaTO = (ProcuradoriaTO) o;
    return Objects.equals(this.idProcuradoria, procuradoriaTO.idProcuradoria) &&
        Objects.equals(this.csCategoria, procuradoriaTO.csCategoria) &&
        Objects.equals(this.nmProcuradoria, procuradoriaTO.nmProcuradoria) &&
        Objects.equals(this.municipio, procuradoriaTO.municipio) &&
        Objects.equals(this.nmLogradouro, procuradoriaTO.nmLogradouro) &&
        Objects.equals(this.teComplLogradouro, procuradoriaTO.teComplLogradouro) &&
        Objects.equals(this.nmBairro, procuradoriaTO.nmBairro) &&
        Objects.equals(this.nuCEP, procuradoriaTO.nuCEP) &&
        Objects.equals(this.nuDDD, procuradoriaTO.nuDDD) &&
        Objects.equals(this.nuTelefone, procuradoriaTO.nuTelefone) &&
        Objects.equals(this.nuFAX, procuradoriaTO.nuFAX) &&
        Objects.equals(this.inOficial, procuradoriaTO.inOficial) &&
        Objects.equals(this.inLivro, procuradoriaTO.inLivro) &&
        Objects.equals(this.procuradoriaLivro, procuradoriaTO.procuradoriaLivro) &&
        Objects.equals(this.procuradoriaEndereco, procuradoriaTO.procuradoriaEndereco) &&
        Objects.equals(this.procuradoriaGD, procuradoriaTO.procuradoriaGD) &&
        Objects.equals(this.dtInicVali, procuradoriaTO.dtInicVali);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idProcuradoria, csCategoria, nmProcuradoria, municipio, nmLogradouro, teComplLogradouro, nmBairro, nuCEP, nuDDD, nuTelefone, nuFAX, inOficial, inLivro, procuradoriaLivro, procuradoriaEndereco, procuradoriaGD, dtInicVali);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProcuradoriaTO {\n");
    
    sb.append("    idProcuradoria: ").append(toIndentedString(idProcuradoria)).append("\n");
    sb.append("    csCategoria: ").append(toIndentedString(csCategoria)).append("\n");
    sb.append("    nmProcuradoria: ").append(toIndentedString(nmProcuradoria)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    nmLogradouro: ").append(toIndentedString(nmLogradouro)).append("\n");
    sb.append("    teComplLogradouro: ").append(toIndentedString(teComplLogradouro)).append("\n");
    sb.append("    nmBairro: ").append(toIndentedString(nmBairro)).append("\n");
    sb.append("    nuCEP: ").append(toIndentedString(nuCEP)).append("\n");
    sb.append("    nuDDD: ").append(toIndentedString(nuDDD)).append("\n");
    sb.append("    nuTelefone: ").append(toIndentedString(nuTelefone)).append("\n");
    sb.append("    nuFAX: ").append(toIndentedString(nuFAX)).append("\n");
    sb.append("    inOficial: ").append(toIndentedString(inOficial)).append("\n");
    sb.append("    inLivro: ").append(toIndentedString(inLivro)).append("\n");
    sb.append("    procuradoriaLivro: ").append(toIndentedString(procuradoriaLivro)).append("\n");
    sb.append("    procuradoriaEndereco: ").append(toIndentedString(procuradoriaEndereco)).append("\n");
    sb.append("    procuradoriaGD: ").append(toIndentedString(procuradoriaGD)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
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

