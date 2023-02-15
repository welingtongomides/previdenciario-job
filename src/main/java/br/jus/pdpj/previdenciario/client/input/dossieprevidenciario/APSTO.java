package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * APSTO
 */
@Validated
 


public class APSTO   {
	
  @JsonProperty("idUnidadeOrganica")
  private String idUnidadeOrganica = null;

  @JsonProperty("csCategoria")
  private String csCategoria = null;

  @JsonProperty("nmUnidadeOrganica")
  private String nmUnidadeOrganica = null;

  @JsonProperty("sgUnidadeOrganica")
  private String sgUnidadeOrganica = null;

  @JsonProperty("teEndereco")
  private String teEndereco = null;

  @JsonProperty("teEnderecoComplemento")
  private String teEnderecoComplemento = null;

  @JsonProperty("nmBairro")
  private String nmBairro = null;

  @JsonProperty("nuCEP")
  private Integer nuCEP = null;

  @JsonProperty("municipio")
  private MunicipioTO municipio = null;

  @JsonProperty("sgUF")
  private String sgUF = null;

  @JsonProperty("nuDDD")
  private String nuDDD = null;

  @JsonProperty("nuTelefone")
  private String nuTelefone = null;

  @JsonProperty("nuRamal")
  private String nuRamal = null;

  @JsonProperty("nuFax")
  private String nuFax = null;

  @JsonProperty("idEmail")
  private String idEmail = null;

  @JsonProperty("nuMatriculaTitular")
  private Integer nuMatriculaTitular = null;

  @JsonProperty("nmTitular")
  private String nmTitular = null;

  @JsonProperty("nuMatriculaSubstituto")
  private Integer nuMatriculaSubstituto = null;

  @JsonProperty("nmSubstituto")
  private String nmSubstituto = null;

  @JsonProperty("csPorte")
  private String csPorte = null;

  @JsonProperty("idUOAnterior")
  private String idUOAnterior = null;

  @JsonProperty("idUG")
  private Integer idUG = null;

  @JsonProperty("nuCNPJ")
  private String nuCNPJ = null;

  @JsonProperty("inUnidadeAtiva")
  private Boolean inUnidadeAtiva = null;

  @JsonProperty("csSituacao")
  private String csSituacao = null;

  @JsonProperty("hrInicFuncionamento")
  private Integer hrInicFuncionamento = null;

  @JsonProperty("hrFimFuncionamento")
  private Integer hrFimFuncionamento = null;

  @JsonProperty("idSIAPE")
  private String idSIAPE = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtInicVali")
  private Date dtInicVali = null;

  @JsonProperty("procuradoria")
  private ProcuradoriaTO procuradoria = null;

  @JsonProperty("aap")
  private AAPTO aap = null;

  @JsonProperty("hrFimAtendimento")
  private Integer hrFimAtendimento = null;

  @JsonProperty("hrFimMenorAtendimento")
  private Integer hrFimMenorAtendimento = null;

  @JsonProperty("hrInicAtendimento")
  private Integer hrInicAtendimento = null;

  @JsonProperty("hrInicMenorAtendimento")
  private Integer hrInicMenorAtendimento = null;

  @JsonProperty("uOSuperior")
  private UnidadeOrganicaINSSTO uOSuperior = null;

  public APSTO idUnidadeOrganica(String idUnidadeOrganica) {
    this.idUnidadeOrganica = idUnidadeOrganica;
    return this;
  }

  /**
   * Get idUnidadeOrganica
   * @return idUnidadeOrganica
  **/
  @ApiModelProperty(value = "")


  public String getIdUnidadeOrganica() {
    return idUnidadeOrganica;
  }

  public void setIdUnidadeOrganica(String idUnidadeOrganica) {
    this.idUnidadeOrganica = idUnidadeOrganica;
  }

  public APSTO csCategoria(String csCategoria) {
    this.csCategoria = csCategoria;
    return this;
  }

  /**
   * Get csCategoria
   * @return csCategoria
  **/
  @ApiModelProperty(value = "")


  public String getCsCategoria() {
    return csCategoria;
  }

  public void setCsCategoria(String csCategoria) {
    this.csCategoria = csCategoria;
  }

  public APSTO nmUnidadeOrganica(String nmUnidadeOrganica) {
    this.nmUnidadeOrganica = nmUnidadeOrganica;
    return this;
  }

  /**
   * Get nmUnidadeOrganica
   * @return nmUnidadeOrganica
  **/
  @ApiModelProperty(value = "")


  public String getNmUnidadeOrganica() {
    return nmUnidadeOrganica;
  }

  public void setNmUnidadeOrganica(String nmUnidadeOrganica) {
    this.nmUnidadeOrganica = nmUnidadeOrganica;
  }

  public APSTO sgUnidadeOrganica(String sgUnidadeOrganica) {
    this.sgUnidadeOrganica = sgUnidadeOrganica;
    return this;
  }

  /**
   * Get sgUnidadeOrganica
   * @return sgUnidadeOrganica
  **/
  @ApiModelProperty(value = "")


  public String getSgUnidadeOrganica() {
    return sgUnidadeOrganica;
  }

  public void setSgUnidadeOrganica(String sgUnidadeOrganica) {
    this.sgUnidadeOrganica = sgUnidadeOrganica;
  }

  public APSTO teEndereco(String teEndereco) {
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

  public APSTO teEnderecoComplemento(String teEnderecoComplemento) {
    this.teEnderecoComplemento = teEnderecoComplemento;
    return this;
  }

  /**
   * Get teEnderecoComplemento
   * @return teEnderecoComplemento
  **/
  @ApiModelProperty(value = "")


  public String getTeEnderecoComplemento() {
    return teEnderecoComplemento;
  }

  public void setTeEnderecoComplemento(String teEnderecoComplemento) {
    this.teEnderecoComplemento = teEnderecoComplemento;
  }

  public APSTO nmBairro(String nmBairro) {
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

  public APSTO nuCEP(Integer nuCEP) {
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

  public APSTO municipio(MunicipioTO municipio) {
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

  public APSTO sgUF(String sgUF) {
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

  public APSTO nuDDD(String nuDDD) {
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

  public APSTO nuTelefone(String nuTelefone) {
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

  public APSTO nuRamal(String nuRamal) {
    this.nuRamal = nuRamal;
    return this;
  }

  /**
   * Get nuRamal
   * @return nuRamal
  **/
  @ApiModelProperty(value = "")


  public String getNuRamal() {
    return nuRamal;
  }

  public void setNuRamal(String nuRamal) {
    this.nuRamal = nuRamal;
  }

  public APSTO nuFax(String nuFax) {
    this.nuFax = nuFax;
    return this;
  }

  /**
   * Get nuFax
   * @return nuFax
  **/
  @ApiModelProperty(value = "")


  public String getNuFax() {
    return nuFax;
  }

  public void setNuFax(String nuFax) {
    this.nuFax = nuFax;
  }

  public APSTO idEmail(String idEmail) {
    this.idEmail = idEmail;
    return this;
  }

  /**
   * Get idEmail
   * @return idEmail
  **/
  @ApiModelProperty(value = "")


  public String getIdEmail() {
    return idEmail;
  }

  public void setIdEmail(String idEmail) {
    this.idEmail = idEmail;
  }

  public APSTO nuMatriculaTitular(Integer nuMatriculaTitular) {
    this.nuMatriculaTitular = nuMatriculaTitular;
    return this;
  }

  /**
   * Get nuMatriculaTitular
   * @return nuMatriculaTitular
  **/
  @ApiModelProperty(value = "")


  public Integer getNuMatriculaTitular() {
    return nuMatriculaTitular;
  }

  public void setNuMatriculaTitular(Integer nuMatriculaTitular) {
    this.nuMatriculaTitular = nuMatriculaTitular;
  }

  public APSTO nmTitular(String nmTitular) {
    this.nmTitular = nmTitular;
    return this;
  }

  /**
   * Get nmTitular
   * @return nmTitular
  **/
  @ApiModelProperty(value = "")


  public String getNmTitular() {
    return nmTitular;
  }

  public void setNmTitular(String nmTitular) {
    this.nmTitular = nmTitular;
  }

  public APSTO nuMatriculaSubstituto(Integer nuMatriculaSubstituto) {
    this.nuMatriculaSubstituto = nuMatriculaSubstituto;
    return this;
  }

  /**
   * Get nuMatriculaSubstituto
   * @return nuMatriculaSubstituto
  **/
  @ApiModelProperty(value = "")


  public Integer getNuMatriculaSubstituto() {
    return nuMatriculaSubstituto;
  }

  public void setNuMatriculaSubstituto(Integer nuMatriculaSubstituto) {
    this.nuMatriculaSubstituto = nuMatriculaSubstituto;
  }

  public APSTO nmSubstituto(String nmSubstituto) {
    this.nmSubstituto = nmSubstituto;
    return this;
  }

  /**
   * Get nmSubstituto
   * @return nmSubstituto
  **/
  @ApiModelProperty(value = "")


  public String getNmSubstituto() {
    return nmSubstituto;
  }

  public void setNmSubstituto(String nmSubstituto) {
    this.nmSubstituto = nmSubstituto;
  }

  public APSTO csPorte(String csPorte) {
    this.csPorte = csPorte;
    return this;
  }

  /**
   * Get csPorte
   * @return csPorte
  **/
  @ApiModelProperty(value = "")


  public String getCsPorte() {
    return csPorte;
  }

  public void setCsPorte(String csPorte) {
    this.csPorte = csPorte;
  }

  public APSTO idUOAnterior(String idUOAnterior) {
    this.idUOAnterior = idUOAnterior;
    return this;
  }

  /**
   * Get idUOAnterior
   * @return idUOAnterior
  **/
  @ApiModelProperty(value = "")


  public String getIdUOAnterior() {
    return idUOAnterior;
  }

  public void setIdUOAnterior(String idUOAnterior) {
    this.idUOAnterior = idUOAnterior;
  }

  public APSTO idUG(Integer idUG) {
    this.idUG = idUG;
    return this;
  }

  /**
   * Get idUG
   * @return idUG
  **/
  @ApiModelProperty(value = "")


  public Integer getIdUG() {
    return idUG;
  }

  public void setIdUG(Integer idUG) {
    this.idUG = idUG;
  }

  public APSTO nuCNPJ(String nuCNPJ) {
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

  public APSTO inUnidadeAtiva(Boolean inUnidadeAtiva) {
    this.inUnidadeAtiva = inUnidadeAtiva;
    return this;
  }

  /**
   * Get inUnidadeAtiva
   * @return inUnidadeAtiva
  **/
  @ApiModelProperty(value = "")


  public Boolean isInUnidadeAtiva() {
    return inUnidadeAtiva;
  }

  public void setInUnidadeAtiva(Boolean inUnidadeAtiva) {
    this.inUnidadeAtiva = inUnidadeAtiva;
  }

  public APSTO csSituacao(String csSituacao) {
    this.csSituacao = csSituacao;
    return this;
  }

  /**
   * Get csSituacao
   * @return csSituacao
  **/
  @ApiModelProperty(value = "")


  public String getCsSituacao() {
    return csSituacao;
  }

  public void setCsSituacao(String csSituacao) {
    this.csSituacao = csSituacao;
  }

  public APSTO hrInicFuncionamento(Integer hrInicFuncionamento) {
    this.hrInicFuncionamento = hrInicFuncionamento;
    return this;
  }

  /**
   * Get hrInicFuncionamento
   * @return hrInicFuncionamento
  **/
  @ApiModelProperty(value = "")


  public Integer getHrInicFuncionamento() {
    return hrInicFuncionamento;
  }

  public void setHrInicFuncionamento(Integer hrInicFuncionamento) {
    this.hrInicFuncionamento = hrInicFuncionamento;
  }

  public APSTO hrFimFuncionamento(Integer hrFimFuncionamento) {
    this.hrFimFuncionamento = hrFimFuncionamento;
    return this;
  }

  /**
   * Get hrFimFuncionamento
   * @return hrFimFuncionamento
  **/
  @ApiModelProperty(value = "")


  public Integer getHrFimFuncionamento() {
    return hrFimFuncionamento;
  }

  public void setHrFimFuncionamento(Integer hrFimFuncionamento) {
    this.hrFimFuncionamento = hrFimFuncionamento;
  }

  public APSTO idSIAPE(String idSIAPE) {
    this.idSIAPE = idSIAPE;
    return this;
  }

  /**
   * Get idSIAPE
   * @return idSIAPE
  **/
  @ApiModelProperty(value = "")


  public String getIdSIAPE() {
    return idSIAPE;
  }

  public void setIdSIAPE(String idSIAPE) {
    this.idSIAPE = idSIAPE;
  }

  public APSTO dtInicVali(Date dtInicVali) {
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

  public APSTO procuradoria(ProcuradoriaTO procuradoria) {
    this.procuradoria = procuradoria;
    return this;
  }

  /**
   * Get procuradoria
   * @return procuradoria
  **/
  @ApiModelProperty(value = "")

  @Valid

  public ProcuradoriaTO getProcuradoria() {
    return procuradoria;
  }

  public void setProcuradoria(ProcuradoriaTO procuradoria) {
    this.procuradoria = procuradoria;
  }

  public APSTO aap(AAPTO aap) {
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

  public APSTO hrFimAtendimento(Integer hrFimAtendimento) {
    this.hrFimAtendimento = hrFimAtendimento;
    return this;
  }

  /**
   * Get hrFimAtendimento
   * @return hrFimAtendimento
  **/
  @ApiModelProperty(value = "")


  public Integer getHrFimAtendimento() {
    return hrFimAtendimento;
  }

  public void setHrFimAtendimento(Integer hrFimAtendimento) {
    this.hrFimAtendimento = hrFimAtendimento;
  }

  public APSTO hrFimMenorAtendimento(Integer hrFimMenorAtendimento) {
    this.hrFimMenorAtendimento = hrFimMenorAtendimento;
    return this;
  }

  /**
   * Get hrFimMenorAtendimento
   * @return hrFimMenorAtendimento
  **/
  @ApiModelProperty(value = "")


  public Integer getHrFimMenorAtendimento() {
    return hrFimMenorAtendimento;
  }

  public void setHrFimMenorAtendimento(Integer hrFimMenorAtendimento) {
    this.hrFimMenorAtendimento = hrFimMenorAtendimento;
  }

  public APSTO hrInicAtendimento(Integer hrInicAtendimento) {
    this.hrInicAtendimento = hrInicAtendimento;
    return this;
  }

  /**
   * Get hrInicAtendimento
   * @return hrInicAtendimento
  **/
  @ApiModelProperty(value = "")


  public Integer getHrInicAtendimento() {
    return hrInicAtendimento;
  }

  public void setHrInicAtendimento(Integer hrInicAtendimento) {
    this.hrInicAtendimento = hrInicAtendimento;
  }

  public APSTO hrInicMenorAtendimento(Integer hrInicMenorAtendimento) {
    this.hrInicMenorAtendimento = hrInicMenorAtendimento;
    return this;
  }

  /**
   * Get hrInicMenorAtendimento
   * @return hrInicMenorAtendimento
  **/
  @ApiModelProperty(value = "")


  public Integer getHrInicMenorAtendimento() {
    return hrInicMenorAtendimento;
  }

  public void setHrInicMenorAtendimento(Integer hrInicMenorAtendimento) {
    this.hrInicMenorAtendimento = hrInicMenorAtendimento;
  }

  public APSTO uOSuperior(UnidadeOrganicaINSSTO uOSuperior) {
    this.uOSuperior = uOSuperior;
    return this;
  }

  /**
   * Get uOSuperior
   * @return uOSuperior
  **/
  @ApiModelProperty(value = "")

  @Valid

  public UnidadeOrganicaINSSTO getUOSuperior() {
    return uOSuperior;
  }

  public void setUOSuperior(UnidadeOrganicaINSSTO uOSuperior) {
    this.uOSuperior = uOSuperior;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    APSTO APSTO = (APSTO) o;
    return Objects.equals(this.idUnidadeOrganica, APSTO.idUnidadeOrganica) &&
        Objects.equals(this.csCategoria, APSTO.csCategoria) &&
        Objects.equals(this.nmUnidadeOrganica, APSTO.nmUnidadeOrganica) &&
        Objects.equals(this.sgUnidadeOrganica, APSTO.sgUnidadeOrganica) &&
        Objects.equals(this.teEndereco, APSTO.teEndereco) &&
        Objects.equals(this.teEnderecoComplemento, APSTO.teEnderecoComplemento) &&
        Objects.equals(this.nmBairro, APSTO.nmBairro) &&
        Objects.equals(this.nuCEP, APSTO.nuCEP) &&
        Objects.equals(this.municipio, APSTO.municipio) &&
        Objects.equals(this.sgUF, APSTO.sgUF) &&
        Objects.equals(this.nuDDD, APSTO.nuDDD) &&
        Objects.equals(this.nuTelefone, APSTO.nuTelefone) &&
        Objects.equals(this.nuRamal, APSTO.nuRamal) &&
        Objects.equals(this.nuFax, APSTO.nuFax) &&
        Objects.equals(this.idEmail, APSTO.idEmail) &&
        Objects.equals(this.nuMatriculaTitular, APSTO.nuMatriculaTitular) &&
        Objects.equals(this.nmTitular, APSTO.nmTitular) &&
        Objects.equals(this.nuMatriculaSubstituto, APSTO.nuMatriculaSubstituto) &&
        Objects.equals(this.nmSubstituto, APSTO.nmSubstituto) &&
        Objects.equals(this.csPorte, APSTO.csPorte) &&
        Objects.equals(this.idUOAnterior, APSTO.idUOAnterior) &&
        Objects.equals(this.idUG, APSTO.idUG) &&
        Objects.equals(this.nuCNPJ, APSTO.nuCNPJ) &&
        Objects.equals(this.inUnidadeAtiva, APSTO.inUnidadeAtiva) &&
        Objects.equals(this.csSituacao, APSTO.csSituacao) &&
        Objects.equals(this.hrInicFuncionamento, APSTO.hrInicFuncionamento) &&
        Objects.equals(this.hrFimFuncionamento, APSTO.hrFimFuncionamento) &&
        Objects.equals(this.idSIAPE, APSTO.idSIAPE) &&
        Objects.equals(this.dtInicVali, APSTO.dtInicVali) &&
        Objects.equals(this.procuradoria, APSTO.procuradoria) &&
        Objects.equals(this.aap, APSTO.aap) &&
        Objects.equals(this.hrFimAtendimento, APSTO.hrFimAtendimento) &&
        Objects.equals(this.hrFimMenorAtendimento, APSTO.hrFimMenorAtendimento) &&
        Objects.equals(this.hrInicAtendimento, APSTO.hrInicAtendimento) &&
        Objects.equals(this.hrInicMenorAtendimento, APSTO.hrInicMenorAtendimento) &&
        Objects.equals(this.uOSuperior, APSTO.uOSuperior);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idUnidadeOrganica, csCategoria, nmUnidadeOrganica, sgUnidadeOrganica, teEndereco, teEnderecoComplemento, nmBairro, nuCEP, municipio, sgUF, nuDDD, nuTelefone, nuRamal, nuFax, idEmail, nuMatriculaTitular, nmTitular, nuMatriculaSubstituto, nmSubstituto, csPorte, idUOAnterior, idUG, nuCNPJ, inUnidadeAtiva, csSituacao, hrInicFuncionamento, hrFimFuncionamento, idSIAPE, dtInicVali, procuradoria, aap, hrFimAtendimento, hrFimMenorAtendimento, hrInicAtendimento, hrInicMenorAtendimento, uOSuperior);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class APSTO {\n");
    
    sb.append("    idUnidadeOrganica: ").append(toIndentedString(idUnidadeOrganica)).append("\n");
    sb.append("    csCategoria: ").append(toIndentedString(csCategoria)).append("\n");
    sb.append("    nmUnidadeOrganica: ").append(toIndentedString(nmUnidadeOrganica)).append("\n");
    sb.append("    sgUnidadeOrganica: ").append(toIndentedString(sgUnidadeOrganica)).append("\n");
    sb.append("    teEndereco: ").append(toIndentedString(teEndereco)).append("\n");
    sb.append("    teEnderecoComplemento: ").append(toIndentedString(teEnderecoComplemento)).append("\n");
    sb.append("    nmBairro: ").append(toIndentedString(nmBairro)).append("\n");
    sb.append("    nuCEP: ").append(toIndentedString(nuCEP)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    sgUF: ").append(toIndentedString(sgUF)).append("\n");
    sb.append("    nuDDD: ").append(toIndentedString(nuDDD)).append("\n");
    sb.append("    nuTelefone: ").append(toIndentedString(nuTelefone)).append("\n");
    sb.append("    nuRamal: ").append(toIndentedString(nuRamal)).append("\n");
    sb.append("    nuFax: ").append(toIndentedString(nuFax)).append("\n");
    sb.append("    idEmail: ").append(toIndentedString(idEmail)).append("\n");
    sb.append("    nuMatriculaTitular: ").append(toIndentedString(nuMatriculaTitular)).append("\n");
    sb.append("    nmTitular: ").append(toIndentedString(nmTitular)).append("\n");
    sb.append("    nuMatriculaSubstituto: ").append(toIndentedString(nuMatriculaSubstituto)).append("\n");
    sb.append("    nmSubstituto: ").append(toIndentedString(nmSubstituto)).append("\n");
    sb.append("    csPorte: ").append(toIndentedString(csPorte)).append("\n");
    sb.append("    idUOAnterior: ").append(toIndentedString(idUOAnterior)).append("\n");
    sb.append("    idUG: ").append(toIndentedString(idUG)).append("\n");
    sb.append("    nuCNPJ: ").append(toIndentedString(nuCNPJ)).append("\n");
    sb.append("    inUnidadeAtiva: ").append(toIndentedString(inUnidadeAtiva)).append("\n");
    sb.append("    csSituacao: ").append(toIndentedString(csSituacao)).append("\n");
    sb.append("    hrInicFuncionamento: ").append(toIndentedString(hrInicFuncionamento)).append("\n");
    sb.append("    hrFimFuncionamento: ").append(toIndentedString(hrFimFuncionamento)).append("\n");
    sb.append("    idSIAPE: ").append(toIndentedString(idSIAPE)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
    sb.append("    procuradoria: ").append(toIndentedString(procuradoria)).append("\n");
    sb.append("    aap: ").append(toIndentedString(aap)).append("\n");
    sb.append("    hrFimAtendimento: ").append(toIndentedString(hrFimAtendimento)).append("\n");
    sb.append("    hrFimMenorAtendimento: ").append(toIndentedString(hrFimMenorAtendimento)).append("\n");
    sb.append("    hrInicAtendimento: ").append(toIndentedString(hrInicAtendimento)).append("\n");
    sb.append("    hrInicMenorAtendimento: ").append(toIndentedString(hrInicMenorAtendimento)).append("\n");
    sb.append("    uOSuperior: ").append(toIndentedString(uOSuperior)).append("\n");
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

