package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * AAPTO
 */
@Validated
public class AAPTO   {
	
  @JsonProperty("idAAP")
  private Integer idAAP = null;

  @JsonProperty("csCategoria")
  private String csCategoria = null;

  @JsonProperty("aps")
  private APSTO aps = null;

  @JsonProperty("microRegiao")
  private MicroRegiaoTO microRegiao = null;

  @JsonProperty("instituicaoBancaria")
  private InstituicaoBancariaTO instituicaoBancaria = null;

  @JsonProperty("nuCAR")
  private Integer nuCAR = null;

  @JsonProperty("csSituacao")
  private String csSituacao = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dtTransferencia")
  private Date dtTransferencia = null;

  @JsonProperty("municipio")
  private MunicipioTO municipio = null;

  @JsonProperty("sgUF")
  private String sgUF = null;

  @JsonProperty("qtBeneficio")
  private Integer qtBeneficio = null;

  @JsonProperty("nmAAP")
  private String nmAAP = null;

  @JsonProperty("teEndereco")
  private String teEndereco = null;

  @JsonProperty("nmBairro")
  private String nmBairro = null;

  @JsonProperty("nuCEP")
  private Integer nuCEP = null;

  @JsonProperty("inArrecAutorizada")
  private Boolean inArrecAutorizada = null;

  @JsonProperty("inPagtoAutorizado")
  private Boolean inPagtoAutorizado = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dtExclusao")
  private Date dtExclusao = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dtAbertura")
  private Date dtAbertura = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dtFechamento")
  private Date dtFechamento = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dtInicVali")
  private Date dtInicVali = null;

  @JsonProperty("dtFimVali")
  private Integer dtFimVali = null;

  public AAPTO idAAP(Integer idAAP) {
    this.idAAP = idAAP;
    return this;
  }

  /**
   * Get idAAP
   * @return idAAP
  **/
  @ApiModelProperty(value =  "")
  public Integer getIdAAP() {
    return idAAP;
  }

  public void setIdAAP(Integer idAAP) {
    this.idAAP = idAAP;
  }

  public AAPTO csCategoria(String csCategoria) {
    this.csCategoria = csCategoria;
    return this;
  }

  /**
   * Get csCategoria
   * @return csCategoria
  **/
  @ApiModelProperty(value =  "")


  public String getCsCategoria() {
    return csCategoria;
  }

  public void setCsCategoria(String csCategoria) {
    this.csCategoria = csCategoria;
  }

  public AAPTO aps(APSTO aps) {
    this.aps = aps;
    return this;
  }

  /**
   * Get aps
   * @return aps
  **/
  @ApiModelProperty(value =  "")

  @Valid

  public APSTO getAps() {
    return aps;
  }

  public void setAps(APSTO aps) {
    this.aps = aps;
  }

  public AAPTO microRegiao(MicroRegiaoTO microRegiao) {
    this.microRegiao = microRegiao;
    return this;
  }

  /**
   * Get microRegiao
   * @return microRegiao
  **/
  @ApiModelProperty(value =  "")

  @Valid

  public MicroRegiaoTO getMicroRegiao() {
    return microRegiao;
  }

  public void setMicroRegiao(MicroRegiaoTO microRegiao) {
    this.microRegiao = microRegiao;
  }

  public AAPTO instituicaoBancaria(InstituicaoBancariaTO instituicaoBancaria) {
    this.instituicaoBancaria = instituicaoBancaria;
    return this;
  }

  /**
   * Get instituicaoBancaria
   * @return instituicaoBancaria
  **/
  @ApiModelProperty(value =  "")

  @Valid

  public InstituicaoBancariaTO getInstituicaoBancaria() {
    return instituicaoBancaria;
  }

  public void setInstituicaoBancaria(InstituicaoBancariaTO instituicaoBancaria) {
    this.instituicaoBancaria = instituicaoBancaria;
  }

  public AAPTO nuCAR(Integer nuCAR) {
    this.nuCAR = nuCAR;
    return this;
  }

  /**
   * Get nuCAR
   * @return nuCAR
  **/
  @ApiModelProperty(value =  "")


  public Integer getNuCAR() {
    return nuCAR;
  }

  public void setNuCAR(Integer nuCAR) {
    this.nuCAR = nuCAR;
  }

  public AAPTO csSituacao(String csSituacao) {
    this.csSituacao = csSituacao;
    return this;
  }

  /**
   * Get csSituacao
   * @return csSituacao
  **/
  @ApiModelProperty(value =  "")


  public String getCsSituacao() {
    return csSituacao;
  }

  public void setCsSituacao(String csSituacao) {
    this.csSituacao = csSituacao;
  }

  public AAPTO dtTransferencia(Date dtTransferencia) {
    this.dtTransferencia = dtTransferencia;
    return this;
  }

  /**
   * Get dtTransferencia
   * @return dtTransferencia
  **/
  @ApiModelProperty(value =  "")


  public Date getDtTransferencia() {
    return dtTransferencia;
  }

  public void setDtTransferencia(Date dtTransferencia) {
    this.dtTransferencia = dtTransferencia;
  }

  public AAPTO municipio(MunicipioTO municipio) {
    this.municipio = municipio;
    return this;
  }

  /**
   * Get municipio
   * @return municipio
  **/
  @ApiModelProperty(value =  "")

  @Valid

  public MunicipioTO getMunicipio() {
    return municipio;
  }

  public void setMunicipio(MunicipioTO municipio) {
    this.municipio = municipio;
  }

  public AAPTO sgUF(String sgUF) {
    this.sgUF = sgUF;
    return this;
  }

  /**
   * Get sgUF
   * @return sgUF
  **/
  @ApiModelProperty(value =  "")


  public String getSgUF() {
    return sgUF;
  }

  public void setSgUF(String sgUF) {
    this.sgUF = sgUF;
  }

  public AAPTO qtBeneficio(Integer qtBeneficio) {
    this.qtBeneficio = qtBeneficio;
    return this;
  }

  /**
   * Get qtBeneficio
   * @return qtBeneficio
  **/
  @ApiModelProperty(value =  "")


  public Integer getQtBeneficio() {
    return qtBeneficio;
  }

  public void setQtBeneficio(Integer qtBeneficio) {
    this.qtBeneficio = qtBeneficio;
  }

  public AAPTO nmAAP(String nmAAP) {
    this.nmAAP = nmAAP;
    return this;
  }

  /**
   * Get nmAAP
   * @return nmAAP
  **/
  @ApiModelProperty(value =  "")


  public String getNmAAP() {
    return nmAAP;
  }

  public void setNmAAP(String nmAAP) {
    this.nmAAP = nmAAP;
  }

  public AAPTO teEndereco(String teEndereco) {
    this.teEndereco = teEndereco;
    return this;
  }

  /**
   * Get teEndereco
   * @return teEndereco
  **/
  @ApiModelProperty(value =  "")


  public String getTeEndereco() {
    return teEndereco;
  }

  public void setTeEndereco(String teEndereco) {
    this.teEndereco = teEndereco;
  }

  public AAPTO nmBairro(String nmBairro) {
    this.nmBairro = nmBairro;
    return this;
  }

  /**
   * Get nmBairro
   * @return nmBairro
  **/
  @ApiModelProperty(value =  "")


  public String getNmBairro() {
    return nmBairro;
  }

  public void setNmBairro(String nmBairro) {
    this.nmBairro = nmBairro;
  }

  public AAPTO nuCEP(Integer nuCEP) {
    this.nuCEP = nuCEP;
    return this;
  }

  /**
   * Get nuCEP
   * @return nuCEP
  **/
  @ApiModelProperty(value =  "")


  public Integer getNuCEP() {
    return nuCEP;
  }

  public void setNuCEP(Integer nuCEP) {
    this.nuCEP = nuCEP;
  }

  public AAPTO inArrecAutorizada(Boolean inArrecAutorizada) {
    this.inArrecAutorizada = inArrecAutorizada;
    return this;
  }

  /**
   * Get inArrecAutorizada
   * @return inArrecAutorizada
  **/
  @ApiModelProperty(value =  "")


  public Boolean isInArrecAutorizada() {
    return inArrecAutorizada;
  }

  public void setInArrecAutorizada(Boolean inArrecAutorizada) {
    this.inArrecAutorizada = inArrecAutorizada;
  }

  public AAPTO inPagtoAutorizado(Boolean inPagtoAutorizado) {
    this.inPagtoAutorizado = inPagtoAutorizado;
    return this;
  }

  /**
   * Get inPagtoAutorizado
   * @return inPagtoAutorizado
  **/
  @ApiModelProperty(value =  "")


  public Boolean isInPagtoAutorizado() {
    return inPagtoAutorizado;
  }

  public void setInPagtoAutorizado(Boolean inPagtoAutorizado) {
    this.inPagtoAutorizado = inPagtoAutorizado;
  }

  public AAPTO dtExclusao(Date dtExclusao) {
    this.dtExclusao = dtExclusao;
    return this;
  }

  /**
   * Get dtExclusao
   * @return dtExclusao
  **/
  @ApiModelProperty(value =  "")


  public Date getDtExclusao() {
    return dtExclusao;
  }

  public void setDtExclusao(Date dtExclusao) {
    this.dtExclusao = dtExclusao;
  }

  public AAPTO dtAbertura(Date dtAbertura) {
    this.dtAbertura = dtAbertura;
    return this;
  }

  /**
   * Get dtAbertura
   * @return dtAbertura
  **/
  @ApiModelProperty(value =  "")


  public Date getDtAbertura() {
    return dtAbertura;
  }

  public void setDtAbertura(Date dtAbertura) {
    this.dtAbertura = dtAbertura;
  }

  public AAPTO dtFechamento(Date dtFechamento) {
    this.dtFechamento = dtFechamento;
    return this;
  }

  /**
   * Get dtFechamento
   * @return dtFechamento
  **/
  @ApiModelProperty(value =  "")


  public Date getDtFechamento() {
    return dtFechamento;
  }

  public void setDtFechamento(Date dtFechamento) {
    this.dtFechamento = dtFechamento;
  }

  public AAPTO dtInicVali(Date dtInicVali) {
    this.dtInicVali = dtInicVali;
    return this;
  }

  /**
   * Get dtInicVali
   * @return dtInicVali
  **/
  @ApiModelProperty(value =  "")


  public Date getDtInicVali() {
    return dtInicVali;
  }

  public void setDtInicVali(Date dtInicVali) {
    this.dtInicVali = dtInicVali;
  }

  public AAPTO dtFimVali(Integer dtFimVali) {
    this.dtFimVali = dtFimVali;
    return this;
  }

  /**
   * Get dtFimVali
   * @return dtFimVali
  **/
  @ApiModelProperty(value =  "")


  public Integer getDtFimVali() {
    return dtFimVali;
  }

  public void setDtFimVali(Integer dtFimVali) {
    this.dtFimVali = dtFimVali;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AAPTO AAPTO = (AAPTO) o;
    return Objects.equals(this.idAAP, AAPTO.idAAP) &&
        Objects.equals(this.csCategoria, AAPTO.csCategoria) &&
        Objects.equals(this.aps, AAPTO.aps) &&
        Objects.equals(this.microRegiao, AAPTO.microRegiao) &&
        Objects.equals(this.instituicaoBancaria, AAPTO.instituicaoBancaria) &&
        Objects.equals(this.nuCAR, AAPTO.nuCAR) &&
        Objects.equals(this.csSituacao, AAPTO.csSituacao) &&
        Objects.equals(this.dtTransferencia, AAPTO.dtTransferencia) &&
        Objects.equals(this.municipio, AAPTO.municipio) &&
        Objects.equals(this.sgUF, AAPTO.sgUF) &&
        Objects.equals(this.qtBeneficio, AAPTO.qtBeneficio) &&
        Objects.equals(this.nmAAP, AAPTO.nmAAP) &&
        Objects.equals(this.teEndereco, AAPTO.teEndereco) &&
        Objects.equals(this.nmBairro, AAPTO.nmBairro) &&
        Objects.equals(this.nuCEP, AAPTO.nuCEP) &&
        Objects.equals(this.inArrecAutorizada, AAPTO.inArrecAutorizada) &&
        Objects.equals(this.inPagtoAutorizado, AAPTO.inPagtoAutorizado) &&
        Objects.equals(this.dtExclusao, AAPTO.dtExclusao) &&
        Objects.equals(this.dtAbertura, AAPTO.dtAbertura) &&
        Objects.equals(this.dtFechamento, AAPTO.dtFechamento) &&
        Objects.equals(this.dtInicVali, AAPTO.dtInicVali) &&
        Objects.equals(this.dtFimVali, AAPTO.dtFimVali);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idAAP, csCategoria, aps, microRegiao, instituicaoBancaria, nuCAR, csSituacao, dtTransferencia, municipio, sgUF, qtBeneficio, nmAAP, teEndereco, nmBairro, nuCEP, inArrecAutorizada, inPagtoAutorizado, dtExclusao, dtAbertura, dtFechamento, dtInicVali, dtFimVali);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AAPTO {\n");
    
    sb.append("    idAAP: ").append(toIndentedString(idAAP)).append("\n");
    sb.append("    csCategoria: ").append(toIndentedString(csCategoria)).append("\n");
    sb.append("    aps: ").append(toIndentedString(aps)).append("\n");
    sb.append("    microRegiao: ").append(toIndentedString(microRegiao)).append("\n");
    sb.append("    instituicaoBancaria: ").append(toIndentedString(instituicaoBancaria)).append("\n");
    sb.append("    nuCAR: ").append(toIndentedString(nuCAR)).append("\n");
    sb.append("    csSituacao: ").append(toIndentedString(csSituacao)).append("\n");
    sb.append("    dtTransferencia: ").append(toIndentedString(dtTransferencia)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    sgUF: ").append(toIndentedString(sgUF)).append("\n");
    sb.append("    qtBeneficio: ").append(toIndentedString(qtBeneficio)).append("\n");
    sb.append("    nmAAP: ").append(toIndentedString(nmAAP)).append("\n");
    sb.append("    teEndereco: ").append(toIndentedString(teEndereco)).append("\n");
    sb.append("    nmBairro: ").append(toIndentedString(nmBairro)).append("\n");
    sb.append("    nuCEP: ").append(toIndentedString(nuCEP)).append("\n");
    sb.append("    inArrecAutorizada: ").append(toIndentedString(inArrecAutorizada)).append("\n");
    sb.append("    inPagtoAutorizado: ").append(toIndentedString(inPagtoAutorizado)).append("\n");
    sb.append("    dtExclusao: ").append(toIndentedString(dtExclusao)).append("\n");
    sb.append("    dtAbertura: ").append(toIndentedString(dtAbertura)).append("\n");
    sb.append("    dtFechamento: ").append(toIndentedString(dtFechamento)).append("\n");
    sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
    sb.append("    dtFimVali: ").append(toIndentedString(dtFimVali)).append("\n");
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

