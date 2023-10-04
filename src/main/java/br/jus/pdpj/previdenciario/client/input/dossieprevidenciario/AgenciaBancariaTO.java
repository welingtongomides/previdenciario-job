package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * AgenciaBancariaTO
 */
@Validated
 


public class AgenciaBancariaTO   {
	
  @JsonProperty("aap")
  private AAPTO aap = null;

  @JsonProperty("nuAgencia")
  private Integer nuAgencia = null;

  @JsonProperty("nuAgenciaDV")
  private String nuAgenciaDV = null;

  @JsonProperty("nuCAR")
  private Integer nuCAR = null;

  @JsonProperty("nmAgencia")
  private String nmAgencia = null;

  @JsonProperty("nmAgenciaAbrev")
  private String nmAgenciaAbrev = null;

  @JsonProperty("centralizadoraEstadual")
  private AgenciaBancariaTO centralizadoraEstadual = null;

  @JsonProperty("instituicaoBancaria")
  private InstituicaoBancariaTO instituicaoBancaria = null;

  @JsonProperty("nuCNPJ")
  private String nuCNPJ = null;

  @JsonProperty("teEndereco")
  private String teEndereco = null;

  @JsonProperty("nmBairro")
  private String nmBairro = null;

  @JsonProperty("nuCEP")
  private Integer nuCEP = null;

  @JsonProperty("municipio")
  private MunicipioTO municipio = null;

  @JsonProperty("csNivelAutom")
  private String csNivelAutom = null;

  @JsonProperty("inPgtoCartaoMagn")
  private Boolean inPgtoCartaoMagn = null;

  @JsonProperty("inPgtoCCMagn")
  private Boolean inPgtoCCMagn = null;

  @JsonProperty("inPgtoCCListagem")
  private Boolean inPgtoCCListagem = null;

  @JsonProperty("inPgtoOrdemBanc")
  private Boolean inPgtoOrdemBanc = null;

  @JsonProperty("inPgtoAlternativoBenef")
  private Boolean inPgtoAlternativoBenef = null;

  @JsonProperty("inCentralizadora")
  private Boolean inCentralizadora = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtInicVali")
  private Date dtInicVali = null;

  public AgenciaBancariaTO aap(AAPTO aap) {
    this.aap = aap;
    return this;
  }

  /**
   * Get aap
   * @return aap
  **/
  @ApiModelProperty(value = "")

  @Valid

  public AAPTO getAap() {
    return aap;
  }

  public void setAap(AAPTO aap) {
    this.aap = aap;
  }

  public AgenciaBancariaTO nuAgencia(Integer nuAgencia) {
    this.nuAgencia = nuAgencia;
    return this;
  }

  /**
   * Get nuAgencia
   * @return nuAgencia
  **/
  @ApiModelProperty(value = "")


  public Integer getNuAgencia() {
    return nuAgencia;
  }

  public void setNuAgencia(Integer nuAgencia) {
    this.nuAgencia = nuAgencia;
  }

  public AgenciaBancariaTO nuAgenciaDV(String nuAgenciaDV) {
    this.nuAgenciaDV = nuAgenciaDV;
    return this;
  }

  /**
   * Get nuAgenciaDV
   * @return nuAgenciaDV
  **/
  @ApiModelProperty(value = "")


  public String getNuAgenciaDV() {
    return nuAgenciaDV;
  }

  public void setNuAgenciaDV(String nuAgenciaDV) {
    this.nuAgenciaDV = nuAgenciaDV;
  }

  public AgenciaBancariaTO nuCAR(Integer nuCAR) {
    this.nuCAR = nuCAR;
    return this;
  }

  /**
   * Get nuCAR
   * @return nuCAR
  **/
  @ApiModelProperty(value = "")


  public Integer getNuCAR() {
    return nuCAR;
  }

  public void setNuCAR(Integer nuCAR) {
    this.nuCAR = nuCAR;
  }

  public AgenciaBancariaTO nmAgencia(String nmAgencia) {
    this.nmAgencia = nmAgencia;
    return this;
  }

  /**
   * Get nmAgencia
   * @return nmAgencia
  **/
  @ApiModelProperty(value = "")


  public String getNmAgencia() {
    return nmAgencia;
  }

  public void setNmAgencia(String nmAgencia) {
    this.nmAgencia = nmAgencia;
  }

  public AgenciaBancariaTO nmAgenciaAbrev(String nmAgenciaAbrev) {
    this.nmAgenciaAbrev = nmAgenciaAbrev;
    return this;
  }

  /**
   * Get nmAgenciaAbrev
   * @return nmAgenciaAbrev
  **/
  @ApiModelProperty(value = "")


  public String getNmAgenciaAbrev() {
    return nmAgenciaAbrev;
  }

  public void setNmAgenciaAbrev(String nmAgenciaAbrev) {
    this.nmAgenciaAbrev = nmAgenciaAbrev;
  }

  public AgenciaBancariaTO centralizadoraEstadual(AgenciaBancariaTO centralizadoraEstadual) {
    this.centralizadoraEstadual = centralizadoraEstadual;
    return this;
  }

  /**
   * Get centralizadoraEstadual
   * @return centralizadoraEstadual
  **/
  @ApiModelProperty(value = "")

  @Valid

  public AgenciaBancariaTO getCentralizadoraEstadual() {
    return centralizadoraEstadual;
  }

  public void setCentralizadoraEstadual(AgenciaBancariaTO centralizadoraEstadual) {
    this.centralizadoraEstadual = centralizadoraEstadual;
  }

  public AgenciaBancariaTO instituicaoBancaria(InstituicaoBancariaTO instituicaoBancaria) {
    this.instituicaoBancaria = instituicaoBancaria;
    return this;
  }

  /**
   * Get instituicaoBancaria
   * @return instituicaoBancaria
  **/
  @ApiModelProperty(value = "")

  @Valid

  public InstituicaoBancariaTO getInstituicaoBancaria() {
    return instituicaoBancaria;
  }

  public void setInstituicaoBancaria(InstituicaoBancariaTO instituicaoBancaria) {
    this.instituicaoBancaria = instituicaoBancaria;
  }

  public AgenciaBancariaTO nuCNPJ(String nuCNPJ) {
    this.nuCNPJ = nuCNPJ;
    return this;
  }

  /**
   * Get nuCNPJ
   * @return nuCNPJ
  **/
  @ApiModelProperty(value = "")


  public String getNuCNPJ() {
    return nuCNPJ;
  }

  public void setNuCNPJ(String nuCNPJ) {
    this.nuCNPJ = nuCNPJ;
  }

  public AgenciaBancariaTO teEndereco(String teEndereco) {
    this.teEndereco = teEndereco;
    return this;
  }

  /**
   * Get teEndereco
   * @return teEndereco
  **/
  @ApiModelProperty(value = "")


  public String getTeEndereco() {
    return teEndereco;
  }

  public void setTeEndereco(String teEndereco) {
    this.teEndereco = teEndereco;
  }

  public AgenciaBancariaTO nmBairro(String nmBairro) {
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

  public AgenciaBancariaTO nuCEP(Integer nuCEP) {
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

  public AgenciaBancariaTO municipio(MunicipioTO municipio) {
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

  public AgenciaBancariaTO csNivelAutom(String csNivelAutom) {
    this.csNivelAutom = csNivelAutom;
    return this;
  }

  /**
   * Get csNivelAutom
   * @return csNivelAutom
  **/
  @ApiModelProperty(value = "")


  public String getCsNivelAutom() {
    return csNivelAutom;
  }

  public void setCsNivelAutom(String csNivelAutom) {
    this.csNivelAutom = csNivelAutom;
  }

  public AgenciaBancariaTO inPgtoCartaoMagn(Boolean inPgtoCartaoMagn) {
    this.inPgtoCartaoMagn = inPgtoCartaoMagn;
    return this;
  }

  /**
   * Get inPgtoCartaoMagn
   * @return inPgtoCartaoMagn
  **/
  @ApiModelProperty(value = "")


  public Boolean isInPgtoCartaoMagn() {
    return inPgtoCartaoMagn;
  }

  public void setInPgtoCartaoMagn(Boolean inPgtoCartaoMagn) {
    this.inPgtoCartaoMagn = inPgtoCartaoMagn;
  }

  public AgenciaBancariaTO inPgtoCCMagn(Boolean inPgtoCCMagn) {
    this.inPgtoCCMagn = inPgtoCCMagn;
    return this;
  }

  /**
   * Get inPgtoCCMagn
   * @return inPgtoCCMagn
  **/
  @ApiModelProperty(value = "")


  public Boolean isInPgtoCCMagn() {
    return inPgtoCCMagn;
  }

  public void setInPgtoCCMagn(Boolean inPgtoCCMagn) {
    this.inPgtoCCMagn = inPgtoCCMagn;
  }

  public AgenciaBancariaTO inPgtoCCListagem(Boolean inPgtoCCListagem) {
    this.inPgtoCCListagem = inPgtoCCListagem;
    return this;
  }

  /**
   * Get inPgtoCCListagem
   * @return inPgtoCCListagem
  **/
  @ApiModelProperty(value = "")


  public Boolean isInPgtoCCListagem() {
    return inPgtoCCListagem;
  }

  public void setInPgtoCCListagem(Boolean inPgtoCCListagem) {
    this.inPgtoCCListagem = inPgtoCCListagem;
  }

  public AgenciaBancariaTO inPgtoOrdemBanc(Boolean inPgtoOrdemBanc) {
    this.inPgtoOrdemBanc = inPgtoOrdemBanc;
    return this;
  }

  /**
   * Get inPgtoOrdemBanc
   * @return inPgtoOrdemBanc
  **/
  @ApiModelProperty(value = "")


  public Boolean isInPgtoOrdemBanc() {
    return inPgtoOrdemBanc;
  }

  public void setInPgtoOrdemBanc(Boolean inPgtoOrdemBanc) {
    this.inPgtoOrdemBanc = inPgtoOrdemBanc;
  }

  public AgenciaBancariaTO inPgtoAlternativoBenef(Boolean inPgtoAlternativoBenef) {
    this.inPgtoAlternativoBenef = inPgtoAlternativoBenef;
    return this;
  }

  /**
   * Get inPgtoAlternativoBenef
   * @return inPgtoAlternativoBenef
  **/
  @ApiModelProperty(value = "")


  public Boolean isInPgtoAlternativoBenef() {
    return inPgtoAlternativoBenef;
  }

  public void setInPgtoAlternativoBenef(Boolean inPgtoAlternativoBenef) {
    this.inPgtoAlternativoBenef = inPgtoAlternativoBenef;
  }

  public AgenciaBancariaTO inCentralizadora(Boolean inCentralizadora) {
    this.inCentralizadora = inCentralizadora;
    return this;
  }

  /**
   * Get inCentralizadora
   * @return inCentralizadora
  **/
  @ApiModelProperty(value = "")


  public Boolean isInCentralizadora() {
    return inCentralizadora;
  }

  public void setInCentralizadora(Boolean inCentralizadora) {
    this.inCentralizadora = inCentralizadora;
  }

  public AgenciaBancariaTO dtInicVali(Date dtInicVali) {
    this.dtInicVali = dtInicVali;
    return this;
  }

  /**
   * Get dtInicVali
   * @return dtInicVali
  **/
  @ApiModelProperty(value = "")


  public Date getDtInicVali() {
    return dtInicVali;
  }

  public void setDtInicVali(Date dtInicVali) {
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
    AgenciaBancariaTO agenciaBancariaTO = (AgenciaBancariaTO) o;
    return Objects.equals(this.aap, agenciaBancariaTO.aap) &&
        Objects.equals(this.nuAgencia, agenciaBancariaTO.nuAgencia) &&
        Objects.equals(this.nuAgenciaDV, agenciaBancariaTO.nuAgenciaDV) &&
        Objects.equals(this.nuCAR, agenciaBancariaTO.nuCAR) &&
        Objects.equals(this.nmAgencia, agenciaBancariaTO.nmAgencia) &&
        Objects.equals(this.nmAgenciaAbrev, agenciaBancariaTO.nmAgenciaAbrev) &&
        Objects.equals(this.centralizadoraEstadual, agenciaBancariaTO.centralizadoraEstadual) &&
        Objects.equals(this.instituicaoBancaria, agenciaBancariaTO.instituicaoBancaria) &&
        Objects.equals(this.nuCNPJ, agenciaBancariaTO.nuCNPJ) &&
        Objects.equals(this.teEndereco, agenciaBancariaTO.teEndereco) &&
        Objects.equals(this.nmBairro, agenciaBancariaTO.nmBairro) &&
        Objects.equals(this.nuCEP, agenciaBancariaTO.nuCEP) &&
        Objects.equals(this.municipio, agenciaBancariaTO.municipio) &&
        Objects.equals(this.csNivelAutom, agenciaBancariaTO.csNivelAutom) &&
        Objects.equals(this.inPgtoCartaoMagn, agenciaBancariaTO.inPgtoCartaoMagn) &&
        Objects.equals(this.inPgtoCCMagn, agenciaBancariaTO.inPgtoCCMagn) &&
        Objects.equals(this.inPgtoCCListagem, agenciaBancariaTO.inPgtoCCListagem) &&
        Objects.equals(this.inPgtoOrdemBanc, agenciaBancariaTO.inPgtoOrdemBanc) &&
        Objects.equals(this.inPgtoAlternativoBenef, agenciaBancariaTO.inPgtoAlternativoBenef) &&
        Objects.equals(this.inCentralizadora, agenciaBancariaTO.inCentralizadora) &&
        Objects.equals(this.dtInicVali, agenciaBancariaTO.dtInicVali);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aap, nuAgencia, nuAgenciaDV, nuCAR, nmAgencia, nmAgenciaAbrev, centralizadoraEstadual, instituicaoBancaria, nuCNPJ, teEndereco, nmBairro, nuCEP, municipio, csNivelAutom, inPgtoCartaoMagn, inPgtoCCMagn, inPgtoCCListagem, inPgtoOrdemBanc, inPgtoAlternativoBenef, inCentralizadora, dtInicVali);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AgenciaBancariaTO {\n");
    
    sb.append("    aap: ").append(toIndentedString(aap)).append("\n");
    sb.append("    nuAgencia: ").append(toIndentedString(nuAgencia)).append("\n");
    sb.append("    nuAgenciaDV: ").append(toIndentedString(nuAgenciaDV)).append("\n");
    sb.append("    nuCAR: ").append(toIndentedString(nuCAR)).append("\n");
    sb.append("    nmAgencia: ").append(toIndentedString(nmAgencia)).append("\n");
    sb.append("    nmAgenciaAbrev: ").append(toIndentedString(nmAgenciaAbrev)).append("\n");
    sb.append("    centralizadoraEstadual: ").append(toIndentedString(centralizadoraEstadual)).append("\n");
    sb.append("    instituicaoBancaria: ").append(toIndentedString(instituicaoBancaria)).append("\n");
    sb.append("    nuCNPJ: ").append(toIndentedString(nuCNPJ)).append("\n");
    sb.append("    teEndereco: ").append(toIndentedString(teEndereco)).append("\n");
    sb.append("    nmBairro: ").append(toIndentedString(nmBairro)).append("\n");
    sb.append("    nuCEP: ").append(toIndentedString(nuCEP)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    csNivelAutom: ").append(toIndentedString(csNivelAutom)).append("\n");
    sb.append("    inPgtoCartaoMagn: ").append(toIndentedString(inPgtoCartaoMagn)).append("\n");
    sb.append("    inPgtoCCMagn: ").append(toIndentedString(inPgtoCCMagn)).append("\n");
    sb.append("    inPgtoCCListagem: ").append(toIndentedString(inPgtoCCListagem)).append("\n");
    sb.append("    inPgtoOrdemBanc: ").append(toIndentedString(inPgtoOrdemBanc)).append("\n");
    sb.append("    inPgtoAlternativoBenef: ").append(toIndentedString(inPgtoAlternativoBenef)).append("\n");
    sb.append("    inCentralizadora: ").append(toIndentedString(inCentralizadora)).append("\n");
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

