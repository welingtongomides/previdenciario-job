package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InstituicaoBancariaTO
 */
@Validated
 


public class InstituicaoBancariaTO   {
  @JsonProperty("idBancoCentral")
  private Integer idBancoCentral = null;

  @JsonProperty("nmBancoAbrev")
  private String nmBancoAbrev = null;

  @JsonProperty("nuTelefoneSede")
  private String nuTelefoneSede = null;

  @JsonProperty("csTipoInstituicao")
  private String csTipoInstituicao = null;

  @JsonProperty("nmInstituicaoAAP")
  private String nmInstituicaoAAP = null;

  @JsonProperty("teEndereco")
  private String teEndereco = null;

  @JsonProperty("nomeBairro")
  private String nomeBairro = null;

  @JsonProperty("nuCEP")
  private Integer nuCEP = null;

  @JsonProperty("municipio")
  private MunicipioTO municipio = null;

  @JsonProperty("centralizadoraNacional")
  private AgenciaBancariaTO centralizadoraNacional = null;

  @JsonProperty("nuCGCRadical")
  private Integer nuCGCRadical = null;

  @JsonProperty("nuFilialSede")
  private Integer nuFilialSede = null;

  @JsonProperty("nuCGCDV")
  private String nuCGCDV = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtInicVali")
  private Date dtInicVali = null;

  @JsonProperty("nuDDDTelContatoBanco")
  private String nuDDDTelContatoBanco = null;

  @JsonProperty("nuTelContatoBanco")
  private Integer nuTelContatoBanco = null;

  @JsonProperty("nuRamalContatoBanco")
  private Integer nuRamalContatoBanco = null;

  @JsonProperty("idEmailContatoBanco")
  private String idEmailContatoBanco = null;

  @JsonProperty("nuFaxContatoBanco")
  private Integer nuFaxContatoBanco = null;

  @JsonProperty("nmContatoBanco")
  private String nmContatoBanco = null;

  @JsonProperty("teObservacoesContatoBanco")
  private String teObservacoesContatoBanco = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtInicioContrato")
  private Date dtInicioContrato = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtFimContrato")
  private Date dtFimContrato = null;

  @JsonProperty("nuCBCDeposito")
  private Integer nuCBCDeposito = null;

  @JsonProperty("nuBancoDeposito")
  private Integer nuBancoDeposito = null;

  @JsonProperty("nuAgenciaDeposito")
  private Integer nuAgenciaDeposito = null;

  @JsonProperty("nuAgenciaDepositoDV")
  private String nuAgenciaDepositoDV = null;

  @JsonProperty("nuCTADeposito")
  private Integer nuCTADeposito = null;

  @JsonProperty("nuCTADepositoDV")
  private String nuCTADepositoDV = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtInicioConvenio")
  private Date dtInicioConvenio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtFimConvenio")
  private Date dtFimConvenio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtTesteConvenio")
  private Date dtTesteConvenio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtImplantacaoConvenio")
  private Date dtImplantacaoConvenio = null;

  @JsonProperty("nuDDDTelContatoConvenio")
  private String nuDDDTelContatoConvenio = null;

  @JsonProperty("nuTelContatoConvenio")
  private Integer nuTelContatoConvenio = null;

  @JsonProperty("nuRamalContatoConvenio")
  private Integer nuRamalContatoConvenio = null;

  @JsonProperty("idEmailContatoConvenio")
  private String idEmailContatoConvenio = null;

  @JsonProperty("nuFaxContatoConvenio")
  private Integer nuFaxContatoConvenio = null;

  @JsonProperty("nmContatoConvenio")
  private String nmContatoConvenio = null;

  @JsonProperty("teObservacoesContatoConvenio")
  private String teObservacoesContatoConvenio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  @JsonProperty("dtPublicaoDOU")
  private Date dtPublicaoDOU = null;

  @JsonProperty("nuDOU")
  private Integer nuDOU = null;

  @JsonProperty("nuPublicacaoBoletim")
  private String nuPublicacaoBoletim = null;

  @JsonProperty("inConvenio")
  private Boolean inConvenio = null;

  @JsonProperty("inContrato")
  private Boolean inContrato = null;

  @JsonProperty("dtFimVali")
  private Integer dtFimVali = null;

  @JsonProperty("bancoIncorporador")
  private InstituicaoBancariaTO bancoIncorporador = null;

  @JsonProperty("participantePregao")
  private Boolean participantePregao = null;

  public InstituicaoBancariaTO idBancoCentral(Integer idBancoCentral) {
    this.idBancoCentral = idBancoCentral;
    return this;
  }

  /**
   * Get idBancoCentral
   * @return idBancoCentral
  **/
  @ApiModelProperty(value = "")


  public Integer getIdBancoCentral() {
    return idBancoCentral;
  }

  public void setIdBancoCentral(Integer idBancoCentral) {
    this.idBancoCentral = idBancoCentral;
  }

  public InstituicaoBancariaTO nmBancoAbrev(String nmBancoAbrev) {
    this.nmBancoAbrev = nmBancoAbrev;
    return this;
  }

  /**
   * Get nmBancoAbrev
   * @return nmBancoAbrev
  **/
  @ApiModelProperty(value = "")


  public String getNmBancoAbrev() {
    return nmBancoAbrev;
  }

  public void setNmBancoAbrev(String nmBancoAbrev) {
    this.nmBancoAbrev = nmBancoAbrev;
  }

  public InstituicaoBancariaTO nuTelefoneSede(String nuTelefoneSede) {
    this.nuTelefoneSede = nuTelefoneSede;
    return this;
  }

  /**
   * Get nuTelefoneSede
   * @return nuTelefoneSede
  **/
  @ApiModelProperty(value = "")


  public String getNuTelefoneSede() {
    return nuTelefoneSede;
  }

  public void setNuTelefoneSede(String nuTelefoneSede) {
    this.nuTelefoneSede = nuTelefoneSede;
  }

  public InstituicaoBancariaTO csTipoInstituicao(String csTipoInstituicao) {
    this.csTipoInstituicao = csTipoInstituicao;
    return this;
  }

  /**
   * Get csTipoInstituicao
   * @return csTipoInstituicao
  **/
  @ApiModelProperty(value = "")


  public String getCsTipoInstituicao() {
    return csTipoInstituicao;
  }

  public void setCsTipoInstituicao(String csTipoInstituicao) {
    this.csTipoInstituicao = csTipoInstituicao;
  }

  public InstituicaoBancariaTO nmInstituicaoAAP(String nmInstituicaoAAP) {
    this.nmInstituicaoAAP = nmInstituicaoAAP;
    return this;
  }

  /**
   * Get nmInstituicaoAAP
   * @return nmInstituicaoAAP
  **/
  @ApiModelProperty(value = "")


  public String getNmInstituicaoAAP() {
    return nmInstituicaoAAP;
  }

  public void setNmInstituicaoAAP(String nmInstituicaoAAP) {
    this.nmInstituicaoAAP = nmInstituicaoAAP;
  }

  public InstituicaoBancariaTO teEndereco(String teEndereco) {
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

  public InstituicaoBancariaTO nomeBairro(String nomeBairro) {
    this.nomeBairro = nomeBairro;
    return this;
  }

  /**
   * Get nomeBairro
   * @return nomeBairro
  **/
  @ApiModelProperty(value = "")


  public String getNomeBairro() {
    return nomeBairro;
  }

  public void setNomeBairro(String nomeBairro) {
    this.nomeBairro = nomeBairro;
  }

  public InstituicaoBancariaTO nuCEP(Integer nuCEP) {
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

  public InstituicaoBancariaTO municipio(MunicipioTO municipio) {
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

  public InstituicaoBancariaTO centralizadoraNacional(AgenciaBancariaTO centralizadoraNacional) {
    this.centralizadoraNacional = centralizadoraNacional;
    return this;
  }

  /**
   * Get centralizadoraNacional
   * @return centralizadoraNacional
  **/
  @ApiModelProperty(value = "")

  @Valid

  public AgenciaBancariaTO getCentralizadoraNacional() {
    return centralizadoraNacional;
  }

  public void setCentralizadoraNacional(AgenciaBancariaTO centralizadoraNacional) {
    this.centralizadoraNacional = centralizadoraNacional;
  }

  public InstituicaoBancariaTO nuCGCRadical(Integer nuCGCRadical) {
    this.nuCGCRadical = nuCGCRadical;
    return this;
  }

  /**
   * Get nuCGCRadical
   * @return nuCGCRadical
  **/
  @ApiModelProperty(value = "")


  public Integer getNuCGCRadical() {
    return nuCGCRadical;
  }

  public void setNuCGCRadical(Integer nuCGCRadical) {
    this.nuCGCRadical = nuCGCRadical;
  }

  public InstituicaoBancariaTO nuFilialSede(Integer nuFilialSede) {
    this.nuFilialSede = nuFilialSede;
    return this;
  }

  /**
   * Get nuFilialSede
   * @return nuFilialSede
  **/
  @ApiModelProperty(value = "")


  public Integer getNuFilialSede() {
    return nuFilialSede;
  }

  public void setNuFilialSede(Integer nuFilialSede) {
    this.nuFilialSede = nuFilialSede;
  }

  public InstituicaoBancariaTO nuCGCDV(String nuCGCDV) {
    this.nuCGCDV = nuCGCDV;
    return this;
  }

  /**
   * Get nuCGCDV
   * @return nuCGCDV
  **/
  @ApiModelProperty(value = "")


  public String getNuCGCDV() {
    return nuCGCDV;
  }

  public void setNuCGCDV(String nuCGCDV) {
    this.nuCGCDV = nuCGCDV;
  }

  public InstituicaoBancariaTO dtInicVali(Date dtInicVali) {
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

  public InstituicaoBancariaTO nuDDDTelContatoBanco(String nuDDDTelContatoBanco) {
    this.nuDDDTelContatoBanco = nuDDDTelContatoBanco;
    return this;
  }

  /**
   * Get nuDDDTelContatoBanco
   * @return nuDDDTelContatoBanco
  **/
  @ApiModelProperty(value = "")


  public String getNuDDDTelContatoBanco() {
    return nuDDDTelContatoBanco;
  }

  public void setNuDDDTelContatoBanco(String nuDDDTelContatoBanco) {
    this.nuDDDTelContatoBanco = nuDDDTelContatoBanco;
  }

  public InstituicaoBancariaTO nuTelContatoBanco(Integer nuTelContatoBanco) {
    this.nuTelContatoBanco = nuTelContatoBanco;
    return this;
  }

  /**
   * Get nuTelContatoBanco
   * @return nuTelContatoBanco
  **/
  @ApiModelProperty(value = "")


  public Integer getNuTelContatoBanco() {
    return nuTelContatoBanco;
  }

  public void setNuTelContatoBanco(Integer nuTelContatoBanco) {
    this.nuTelContatoBanco = nuTelContatoBanco;
  }

  public InstituicaoBancariaTO nuRamalContatoBanco(Integer nuRamalContatoBanco) {
    this.nuRamalContatoBanco = nuRamalContatoBanco;
    return this;
  }

  /**
   * Get nuRamalContatoBanco
   * @return nuRamalContatoBanco
  **/
  @ApiModelProperty(value = "")


  public Integer getNuRamalContatoBanco() {
    return nuRamalContatoBanco;
  }

  public void setNuRamalContatoBanco(Integer nuRamalContatoBanco) {
    this.nuRamalContatoBanco = nuRamalContatoBanco;
  }

  public InstituicaoBancariaTO idEmailContatoBanco(String idEmailContatoBanco) {
    this.idEmailContatoBanco = idEmailContatoBanco;
    return this;
  }

  /**
   * Get idEmailContatoBanco
   * @return idEmailContatoBanco
  **/
  @ApiModelProperty(value = "")


  public String getIdEmailContatoBanco() {
    return idEmailContatoBanco;
  }

  public void setIdEmailContatoBanco(String idEmailContatoBanco) {
    this.idEmailContatoBanco = idEmailContatoBanco;
  }

  public InstituicaoBancariaTO nuFaxContatoBanco(Integer nuFaxContatoBanco) {
    this.nuFaxContatoBanco = nuFaxContatoBanco;
    return this;
  }

  /**
   * Get nuFaxContatoBanco
   * @return nuFaxContatoBanco
  **/
  @ApiModelProperty(value = "")


  public Integer getNuFaxContatoBanco() {
    return nuFaxContatoBanco;
  }

  public void setNuFaxContatoBanco(Integer nuFaxContatoBanco) {
    this.nuFaxContatoBanco = nuFaxContatoBanco;
  }

  public InstituicaoBancariaTO nmContatoBanco(String nmContatoBanco) {
    this.nmContatoBanco = nmContatoBanco;
    return this;
  }

  /**
   * Get nmContatoBanco
   * @return nmContatoBanco
  **/
  @ApiModelProperty(value = "")


  public String getNmContatoBanco() {
    return nmContatoBanco;
  }

  public void setNmContatoBanco(String nmContatoBanco) {
    this.nmContatoBanco = nmContatoBanco;
  }

  public InstituicaoBancariaTO teObservacoesContatoBanco(String teObservacoesContatoBanco) {
    this.teObservacoesContatoBanco = teObservacoesContatoBanco;
    return this;
  }

  /**
   * Get teObservacoesContatoBanco
   * @return teObservacoesContatoBanco
  **/
  @ApiModelProperty(value = "")


  public String getTeObservacoesContatoBanco() {
    return teObservacoesContatoBanco;
  }

  public void setTeObservacoesContatoBanco(String teObservacoesContatoBanco) {
    this.teObservacoesContatoBanco = teObservacoesContatoBanco;
  }

  public InstituicaoBancariaTO dtInicioContrato(Date dtInicioContrato) {
    this.dtInicioContrato = dtInicioContrato;
    return this;
  }

  /**
   * Get dtInicioContrato
   * @return dtInicioContrato
  **/
  @ApiModelProperty(value = "")


  public Date getDtInicioContrato() {
    return dtInicioContrato;
  }

  public void setDtInicioContrato(Date dtInicioContrato) {
    this.dtInicioContrato = dtInicioContrato;
  }

  public InstituicaoBancariaTO dtFimContrato(Date dtFimContrato) {
    this.dtFimContrato = dtFimContrato;
    return this;
  }

  /**
   * Get dtFimContrato
   * @return dtFimContrato
  **/
  @ApiModelProperty(value = "")


  public Date getDtFimContrato() {
    return dtFimContrato;
  }

  public void setDtFimContrato(Date dtFimContrato) {
    this.dtFimContrato = dtFimContrato;
  }

  public InstituicaoBancariaTO nuCBCDeposito(Integer nuCBCDeposito) {
    this.nuCBCDeposito = nuCBCDeposito;
    return this;
  }

  /**
   * Get nuCBCDeposito
   * @return nuCBCDeposito
  **/
  @ApiModelProperty(value = "")


  public Integer getNuCBCDeposito() {
    return nuCBCDeposito;
  }

  public void setNuCBCDeposito(Integer nuCBCDeposito) {
    this.nuCBCDeposito = nuCBCDeposito;
  }

  public InstituicaoBancariaTO nuBancoDeposito(Integer nuBancoDeposito) {
    this.nuBancoDeposito = nuBancoDeposito;
    return this;
  }

  /**
   * Get nuBancoDeposito
   * @return nuBancoDeposito
  **/
  @ApiModelProperty(value = "")


  public Integer getNuBancoDeposito() {
    return nuBancoDeposito;
  }

  public void setNuBancoDeposito(Integer nuBancoDeposito) {
    this.nuBancoDeposito = nuBancoDeposito;
  }

  public InstituicaoBancariaTO nuAgenciaDeposito(Integer nuAgenciaDeposito) {
    this.nuAgenciaDeposito = nuAgenciaDeposito;
    return this;
  }

  /**
   * Get nuAgenciaDeposito
   * @return nuAgenciaDeposito
  **/
  @ApiModelProperty(value = "")


  public Integer getNuAgenciaDeposito() {
    return nuAgenciaDeposito;
  }

  public void setNuAgenciaDeposito(Integer nuAgenciaDeposito) {
    this.nuAgenciaDeposito = nuAgenciaDeposito;
  }

  public InstituicaoBancariaTO nuAgenciaDepositoDV(String nuAgenciaDepositoDV) {
    this.nuAgenciaDepositoDV = nuAgenciaDepositoDV;
    return this;
  }

  /**
   * Get nuAgenciaDepositoDV
   * @return nuAgenciaDepositoDV
  **/
  @ApiModelProperty(value = "")


  public String getNuAgenciaDepositoDV() {
    return nuAgenciaDepositoDV;
  }

  public void setNuAgenciaDepositoDV(String nuAgenciaDepositoDV) {
    this.nuAgenciaDepositoDV = nuAgenciaDepositoDV;
  }

  public InstituicaoBancariaTO nuCTADeposito(Integer nuCTADeposito) {
    this.nuCTADeposito = nuCTADeposito;
    return this;
  }

  /**
   * Get nuCTADeposito
   * @return nuCTADeposito
  **/
  @ApiModelProperty(value = "")


  public Integer getNuCTADeposito() {
    return nuCTADeposito;
  }

  public void setNuCTADeposito(Integer nuCTADeposito) {
    this.nuCTADeposito = nuCTADeposito;
  }

  public InstituicaoBancariaTO nuCTADepositoDV(String nuCTADepositoDV) {
    this.nuCTADepositoDV = nuCTADepositoDV;
    return this;
  }

  /**
   * Get nuCTADepositoDV
   * @return nuCTADepositoDV
  **/
  @ApiModelProperty(value = "")


  public String getNuCTADepositoDV() {
    return nuCTADepositoDV;
  }

  public void setNuCTADepositoDV(String nuCTADepositoDV) {
    this.nuCTADepositoDV = nuCTADepositoDV;
  }

  public InstituicaoBancariaTO dtInicioConvenio(Date dtInicioConvenio) {
    this.dtInicioConvenio = dtInicioConvenio;
    return this;
  }

  /**
   * Get dtInicioConvenio
   * @return dtInicioConvenio
  **/
  @ApiModelProperty(value = "")


  public Date getDtInicioConvenio() {
    return dtInicioConvenio;
  }

  public void setDtInicioConvenio(Date dtInicioConvenio) {
    this.dtInicioConvenio = dtInicioConvenio;
  }

  public InstituicaoBancariaTO dtFimConvenio(Date dtFimConvenio) {
    this.dtFimConvenio = dtFimConvenio;
    return this;
  }

  /**
   * Get dtFimConvenio
   * @return dtFimConvenio
  **/
  @ApiModelProperty(value = "")


  public Date getDtFimConvenio() {
    return dtFimConvenio;
  }

  public void setDtFimConvenio(Date dtFimConvenio) {
    this.dtFimConvenio = dtFimConvenio;
  }

  public InstituicaoBancariaTO dtTesteConvenio(Date dtTesteConvenio) {
    this.dtTesteConvenio = dtTesteConvenio;
    return this;
  }

  /**
   * Get dtTesteConvenio
   * @return dtTesteConvenio
  **/
  @ApiModelProperty(value = "")


  public Date getDtTesteConvenio() {
    return dtTesteConvenio;
  }

  public void setDtTesteConvenio(Date dtTesteConvenio) {
    this.dtTesteConvenio = dtTesteConvenio;
  }

  public InstituicaoBancariaTO dtImplantacaoConvenio(Date dtImplantacaoConvenio) {
    this.dtImplantacaoConvenio = dtImplantacaoConvenio;
    return this;
  }

  /**
   * Get dtImplantacaoConvenio
   * @return dtImplantacaoConvenio
  **/
  @ApiModelProperty(value = "")


  public Date getDtImplantacaoConvenio() {
    return dtImplantacaoConvenio;
  }

  public void setDtImplantacaoConvenio(Date dtImplantacaoConvenio) {
    this.dtImplantacaoConvenio = dtImplantacaoConvenio;
  }

  public InstituicaoBancariaTO nuDDDTelContatoConvenio(String nuDDDTelContatoConvenio) {
    this.nuDDDTelContatoConvenio = nuDDDTelContatoConvenio;
    return this;
  }

  /**
   * Get nuDDDTelContatoConvenio
   * @return nuDDDTelContatoConvenio
  **/
  @ApiModelProperty(value = "")


  public String getNuDDDTelContatoConvenio() {
    return nuDDDTelContatoConvenio;
  }

  public void setNuDDDTelContatoConvenio(String nuDDDTelContatoConvenio) {
    this.nuDDDTelContatoConvenio = nuDDDTelContatoConvenio;
  }

  public InstituicaoBancariaTO nuTelContatoConvenio(Integer nuTelContatoConvenio) {
    this.nuTelContatoConvenio = nuTelContatoConvenio;
    return this;
  }

  /**
   * Get nuTelContatoConvenio
   * @return nuTelContatoConvenio
  **/
  @ApiModelProperty(value = "")


  public Integer getNuTelContatoConvenio() {
    return nuTelContatoConvenio;
  }

  public void setNuTelContatoConvenio(Integer nuTelContatoConvenio) {
    this.nuTelContatoConvenio = nuTelContatoConvenio;
  }

  public InstituicaoBancariaTO nuRamalContatoConvenio(Integer nuRamalContatoConvenio) {
    this.nuRamalContatoConvenio = nuRamalContatoConvenio;
    return this;
  }

  /**
   * Get nuRamalContatoConvenio
   * @return nuRamalContatoConvenio
  **/
  @ApiModelProperty(value = "")


  public Integer getNuRamalContatoConvenio() {
    return nuRamalContatoConvenio;
  }

  public void setNuRamalContatoConvenio(Integer nuRamalContatoConvenio) {
    this.nuRamalContatoConvenio = nuRamalContatoConvenio;
  }

  public InstituicaoBancariaTO idEmailContatoConvenio(String idEmailContatoConvenio) {
    this.idEmailContatoConvenio = idEmailContatoConvenio;
    return this;
  }

  /**
   * Get idEmailContatoConvenio
   * @return idEmailContatoConvenio
  **/
  @ApiModelProperty(value = "")


  public String getIdEmailContatoConvenio() {
    return idEmailContatoConvenio;
  }

  public void setIdEmailContatoConvenio(String idEmailContatoConvenio) {
    this.idEmailContatoConvenio = idEmailContatoConvenio;
  }

  public InstituicaoBancariaTO nuFaxContatoConvenio(Integer nuFaxContatoConvenio) {
    this.nuFaxContatoConvenio = nuFaxContatoConvenio;
    return this;
  }

  /**
   * Get nuFaxContatoConvenio
   * @return nuFaxContatoConvenio
  **/
  @ApiModelProperty(value = "")


  public Integer getNuFaxContatoConvenio() {
    return nuFaxContatoConvenio;
  }

  public void setNuFaxContatoConvenio(Integer nuFaxContatoConvenio) {
    this.nuFaxContatoConvenio = nuFaxContatoConvenio;
  }

  public InstituicaoBancariaTO nmContatoConvenio(String nmContatoConvenio) {
    this.nmContatoConvenio = nmContatoConvenio;
    return this;
  }

  /**
   * Get nmContatoConvenio
   * @return nmContatoConvenio
  **/
  @ApiModelProperty(value = "")


  public String getNmContatoConvenio() {
    return nmContatoConvenio;
  }

  public void setNmContatoConvenio(String nmContatoConvenio) {
    this.nmContatoConvenio = nmContatoConvenio;
  }

  public InstituicaoBancariaTO teObservacoesContatoConvenio(String teObservacoesContatoConvenio) {
    this.teObservacoesContatoConvenio = teObservacoesContatoConvenio;
    return this;
  }

  /**
   * Get teObservacoesContatoConvenio
   * @return teObservacoesContatoConvenio
  **/
  @ApiModelProperty(value = "")


  public String getTeObservacoesContatoConvenio() {
    return teObservacoesContatoConvenio;
  }

  public void setTeObservacoesContatoConvenio(String teObservacoesContatoConvenio) {
    this.teObservacoesContatoConvenio = teObservacoesContatoConvenio;
  }

  public InstituicaoBancariaTO dtPublicaoDOU(Date dtPublicaoDOU) {
    this.dtPublicaoDOU = dtPublicaoDOU;
    return this;
  }

  /**
   * Get dtPublicaoDOU
   * @return dtPublicaoDOU
  **/
  @ApiModelProperty(value = "")


  public Date getDtPublicaoDOU() {
    return dtPublicaoDOU;
  }

  public void setDtPublicaoDOU(Date dtPublicaoDOU) {
    this.dtPublicaoDOU = dtPublicaoDOU;
  }

  public InstituicaoBancariaTO nuDOU(Integer nuDOU) {
    this.nuDOU = nuDOU;
    return this;
  }

  /**
   * Get nuDOU
   * @return nuDOU
  **/
  @ApiModelProperty(value = "")


  public Integer getNuDOU() {
    return nuDOU;
  }

  public void setNuDOU(Integer nuDOU) {
    this.nuDOU = nuDOU;
  }

  public InstituicaoBancariaTO nuPublicacaoBoletim(String nuPublicacaoBoletim) {
    this.nuPublicacaoBoletim = nuPublicacaoBoletim;
    return this;
  }

  /**
   * Get nuPublicacaoBoletim
   * @return nuPublicacaoBoletim
  **/
  @ApiModelProperty(value = "")


  public String getNuPublicacaoBoletim() {
    return nuPublicacaoBoletim;
  }

  public void setNuPublicacaoBoletim(String nuPublicacaoBoletim) {
    this.nuPublicacaoBoletim = nuPublicacaoBoletim;
  }

  public InstituicaoBancariaTO inConvenio(Boolean inConvenio) {
    this.inConvenio = inConvenio;
    return this;
  }

  /**
   * Get inConvenio
   * @return inConvenio
  **/
  @ApiModelProperty(value = "")


  public Boolean isInConvenio() {
    return inConvenio;
  }

  public void setInConvenio(Boolean inConvenio) {
    this.inConvenio = inConvenio;
  }

  public InstituicaoBancariaTO inContrato(Boolean inContrato) {
    this.inContrato = inContrato;
    return this;
  }

  /**
   * Get inContrato
   * @return inContrato
  **/
  @ApiModelProperty(value = "")


  public Boolean isInContrato() {
    return inContrato;
  }

  public void setInContrato(Boolean inContrato) {
    this.inContrato = inContrato;
  }

  public InstituicaoBancariaTO dtFimVali(Integer dtFimVali) {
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

  public InstituicaoBancariaTO bancoIncorporador(InstituicaoBancariaTO bancoIncorporador) {
    this.bancoIncorporador = bancoIncorporador;
    return this;
  }

  /**
   * Get bancoIncorporador
   * @return bancoIncorporador
  **/
  @ApiModelProperty(value = "")

  @Valid

  public InstituicaoBancariaTO getBancoIncorporador() {
    return bancoIncorporador;
  }

  public void setBancoIncorporador(InstituicaoBancariaTO bancoIncorporador) {
    this.bancoIncorporador = bancoIncorporador;
  }

  public InstituicaoBancariaTO participantePregao(Boolean participantePregao) {
    this.participantePregao = participantePregao;
    return this;
  }

  /**
   * Get participantePregao
   * @return participantePregao
  **/
  @ApiModelProperty(value = "")


  public Boolean isParticipantePregao() {
    return participantePregao;
  }

  public void setParticipantePregao(Boolean participantePregao) {
    this.participantePregao = participantePregao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InstituicaoBancariaTO instituicaoBancariaTO = (InstituicaoBancariaTO) o;
    return Objects.equals(this.idBancoCentral, instituicaoBancariaTO.idBancoCentral) &&
        Objects.equals(this.nmBancoAbrev, instituicaoBancariaTO.nmBancoAbrev) &&
        Objects.equals(this.nuTelefoneSede, instituicaoBancariaTO.nuTelefoneSede) &&
        Objects.equals(this.csTipoInstituicao, instituicaoBancariaTO.csTipoInstituicao) &&
        Objects.equals(this.nmInstituicaoAAP, instituicaoBancariaTO.nmInstituicaoAAP) &&
        Objects.equals(this.teEndereco, instituicaoBancariaTO.teEndereco) &&
        Objects.equals(this.nomeBairro, instituicaoBancariaTO.nomeBairro) &&
        Objects.equals(this.nuCEP, instituicaoBancariaTO.nuCEP) &&
        Objects.equals(this.municipio, instituicaoBancariaTO.municipio) &&
        Objects.equals(this.centralizadoraNacional, instituicaoBancariaTO.centralizadoraNacional) &&
        Objects.equals(this.nuCGCRadical, instituicaoBancariaTO.nuCGCRadical) &&
        Objects.equals(this.nuFilialSede, instituicaoBancariaTO.nuFilialSede) &&
        Objects.equals(this.nuCGCDV, instituicaoBancariaTO.nuCGCDV) &&
        Objects.equals(this.dtInicVali, instituicaoBancariaTO.dtInicVali) &&
        Objects.equals(this.nuDDDTelContatoBanco, instituicaoBancariaTO.nuDDDTelContatoBanco) &&
        Objects.equals(this.nuTelContatoBanco, instituicaoBancariaTO.nuTelContatoBanco) &&
        Objects.equals(this.nuRamalContatoBanco, instituicaoBancariaTO.nuRamalContatoBanco) &&
        Objects.equals(this.idEmailContatoBanco, instituicaoBancariaTO.idEmailContatoBanco) &&
        Objects.equals(this.nuFaxContatoBanco, instituicaoBancariaTO.nuFaxContatoBanco) &&
        Objects.equals(this.nmContatoBanco, instituicaoBancariaTO.nmContatoBanco) &&
        Objects.equals(this.teObservacoesContatoBanco, instituicaoBancariaTO.teObservacoesContatoBanco) &&
        Objects.equals(this.dtInicioContrato, instituicaoBancariaTO.dtInicioContrato) &&
        Objects.equals(this.dtFimContrato, instituicaoBancariaTO.dtFimContrato) &&
        Objects.equals(this.nuCBCDeposito, instituicaoBancariaTO.nuCBCDeposito) &&
        Objects.equals(this.nuBancoDeposito, instituicaoBancariaTO.nuBancoDeposito) &&
        Objects.equals(this.nuAgenciaDeposito, instituicaoBancariaTO.nuAgenciaDeposito) &&
        Objects.equals(this.nuAgenciaDepositoDV, instituicaoBancariaTO.nuAgenciaDepositoDV) &&
        Objects.equals(this.nuCTADeposito, instituicaoBancariaTO.nuCTADeposito) &&
        Objects.equals(this.nuCTADepositoDV, instituicaoBancariaTO.nuCTADepositoDV) &&
        Objects.equals(this.dtInicioConvenio, instituicaoBancariaTO.dtInicioConvenio) &&
        Objects.equals(this.dtFimConvenio, instituicaoBancariaTO.dtFimConvenio) &&
        Objects.equals(this.dtTesteConvenio, instituicaoBancariaTO.dtTesteConvenio) &&
        Objects.equals(this.dtImplantacaoConvenio, instituicaoBancariaTO.dtImplantacaoConvenio) &&
        Objects.equals(this.nuDDDTelContatoConvenio, instituicaoBancariaTO.nuDDDTelContatoConvenio) &&
        Objects.equals(this.nuTelContatoConvenio, instituicaoBancariaTO.nuTelContatoConvenio) &&
        Objects.equals(this.nuRamalContatoConvenio, instituicaoBancariaTO.nuRamalContatoConvenio) &&
        Objects.equals(this.idEmailContatoConvenio, instituicaoBancariaTO.idEmailContatoConvenio) &&
        Objects.equals(this.nuFaxContatoConvenio, instituicaoBancariaTO.nuFaxContatoConvenio) &&
        Objects.equals(this.nmContatoConvenio, instituicaoBancariaTO.nmContatoConvenio) &&
        Objects.equals(this.teObservacoesContatoConvenio, instituicaoBancariaTO.teObservacoesContatoConvenio) &&
        Objects.equals(this.dtPublicaoDOU, instituicaoBancariaTO.dtPublicaoDOU) &&
        Objects.equals(this.nuDOU, instituicaoBancariaTO.nuDOU) &&
        Objects.equals(this.nuPublicacaoBoletim, instituicaoBancariaTO.nuPublicacaoBoletim) &&
        Objects.equals(this.inConvenio, instituicaoBancariaTO.inConvenio) &&
        Objects.equals(this.inContrato, instituicaoBancariaTO.inContrato) &&
        Objects.equals(this.dtFimVali, instituicaoBancariaTO.dtFimVali) &&
        Objects.equals(this.bancoIncorporador, instituicaoBancariaTO.bancoIncorporador) &&
        Objects.equals(this.participantePregao, instituicaoBancariaTO.participantePregao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idBancoCentral, nmBancoAbrev, nuTelefoneSede, csTipoInstituicao, nmInstituicaoAAP, teEndereco, nomeBairro, nuCEP, municipio, centralizadoraNacional, nuCGCRadical, nuFilialSede, nuCGCDV, dtInicVali, nuDDDTelContatoBanco, nuTelContatoBanco, nuRamalContatoBanco, idEmailContatoBanco, nuFaxContatoBanco, nmContatoBanco, teObservacoesContatoBanco, dtInicioContrato, dtFimContrato, nuCBCDeposito, nuBancoDeposito, nuAgenciaDeposito, nuAgenciaDepositoDV, nuCTADeposito, nuCTADepositoDV, dtInicioConvenio, dtFimConvenio, dtTesteConvenio, dtImplantacaoConvenio, nuDDDTelContatoConvenio, nuTelContatoConvenio, nuRamalContatoConvenio, idEmailContatoConvenio, nuFaxContatoConvenio, nmContatoConvenio, teObservacoesContatoConvenio, dtPublicaoDOU, nuDOU, nuPublicacaoBoletim, inConvenio, inContrato, dtFimVali, bancoIncorporador, participantePregao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InstituicaoBancariaTO {\n");
    
    sb.append("    idBancoCentral: ").append(toIndentedString(idBancoCentral)).append("\n");
    sb.append("    nmBancoAbrev: ").append(toIndentedString(nmBancoAbrev)).append("\n");
    sb.append("    nuTelefoneSede: ").append(toIndentedString(nuTelefoneSede)).append("\n");
    sb.append("    csTipoInstituicao: ").append(toIndentedString(csTipoInstituicao)).append("\n");
    sb.append("    nmInstituicaoAAP: ").append(toIndentedString(nmInstituicaoAAP)).append("\n");
    sb.append("    teEndereco: ").append(toIndentedString(teEndereco)).append("\n");
    sb.append("    nomeBairro: ").append(toIndentedString(nomeBairro)).append("\n");
    sb.append("    nuCEP: ").append(toIndentedString(nuCEP)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    centralizadoraNacional: ").append(toIndentedString(centralizadoraNacional)).append("\n");
    sb.append("    nuCGCRadical: ").append(toIndentedString(nuCGCRadical)).append("\n");
    sb.append("    nuFilialSede: ").append(toIndentedString(nuFilialSede)).append("\n");
    sb.append("    nuCGCDV: ").append(toIndentedString(nuCGCDV)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
    sb.append("    nuDDDTelContatoBanco: ").append(toIndentedString(nuDDDTelContatoBanco)).append("\n");
    sb.append("    nuTelContatoBanco: ").append(toIndentedString(nuTelContatoBanco)).append("\n");
    sb.append("    nuRamalContatoBanco: ").append(toIndentedString(nuRamalContatoBanco)).append("\n");
    sb.append("    idEmailContatoBanco: ").append(toIndentedString(idEmailContatoBanco)).append("\n");
    sb.append("    nuFaxContatoBanco: ").append(toIndentedString(nuFaxContatoBanco)).append("\n");
    sb.append("    nmContatoBanco: ").append(toIndentedString(nmContatoBanco)).append("\n");
    sb.append("    teObservacoesContatoBanco: ").append(toIndentedString(teObservacoesContatoBanco)).append("\n");
    sb.append("    dtInicioContrato: ").append(toIndentedString(dtInicioContrato)).append("\n");
    sb.append("    dtFimContrato: ").append(toIndentedString(dtFimContrato)).append("\n");
    sb.append("    nuCBCDeposito: ").append(toIndentedString(nuCBCDeposito)).append("\n");
    sb.append("    nuBancoDeposito: ").append(toIndentedString(nuBancoDeposito)).append("\n");
    sb.append("    nuAgenciaDeposito: ").append(toIndentedString(nuAgenciaDeposito)).append("\n");
    sb.append("    nuAgenciaDepositoDV: ").append(toIndentedString(nuAgenciaDepositoDV)).append("\n");
    sb.append("    nuCTADeposito: ").append(toIndentedString(nuCTADeposito)).append("\n");
    sb.append("    nuCTADepositoDV: ").append(toIndentedString(nuCTADepositoDV)).append("\n");
    sb.append("    dtInicioConvenio: ").append(toIndentedString(dtInicioConvenio)).append("\n");
    sb.append("    dtFimConvenio: ").append(toIndentedString(dtFimConvenio)).append("\n");
    sb.append("    dtTesteConvenio: ").append(toIndentedString(dtTesteConvenio)).append("\n");
    sb.append("    dtImplantacaoConvenio: ").append(toIndentedString(dtImplantacaoConvenio)).append("\n");
    sb.append("    nuDDDTelContatoConvenio: ").append(toIndentedString(nuDDDTelContatoConvenio)).append("\n");
    sb.append("    nuTelContatoConvenio: ").append(toIndentedString(nuTelContatoConvenio)).append("\n");
    sb.append("    nuRamalContatoConvenio: ").append(toIndentedString(nuRamalContatoConvenio)).append("\n");
    sb.append("    idEmailContatoConvenio: ").append(toIndentedString(idEmailContatoConvenio)).append("\n");
    sb.append("    nuFaxContatoConvenio: ").append(toIndentedString(nuFaxContatoConvenio)).append("\n");
    sb.append("    nmContatoConvenio: ").append(toIndentedString(nmContatoConvenio)).append("\n");
    sb.append("    teObservacoesContatoConvenio: ").append(toIndentedString(teObservacoesContatoConvenio)).append("\n");
    sb.append("    dtPublicaoDOU: ").append(toIndentedString(dtPublicaoDOU)).append("\n");
    sb.append("    nuDOU: ").append(toIndentedString(nuDOU)).append("\n");
    sb.append("    nuPublicacaoBoletim: ").append(toIndentedString(nuPublicacaoBoletim)).append("\n");
    sb.append("    inConvenio: ").append(toIndentedString(inConvenio)).append("\n");
    sb.append("    inContrato: ").append(toIndentedString(inContrato)).append("\n");
    sb.append("    dtFimVali: ").append(toIndentedString(dtFimVali)).append("\n");
    sb.append("    bancoIncorporador: ").append(toIndentedString(bancoIncorporador)).append("\n");
    sb.append("    participantePregao: ").append(toIndentedString(participantePregao)).append("\n");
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

