package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * EmpregadorTO
 */
@Validated
 


public class EmpregadorTO   {
	
  @JsonProperty("codigoEmpregador")
  private Long codigoEmpregador = null;

  @JsonProperty("tipoEmpregador")
  private String tipoEmpregador = null;

  @JsonProperty("nomeEmpregador")
  private String nomeEmpregador = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicioAtividades")
  private Date dataInicioAtividades = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataEncerramentoAtividades")
  private Date dataEncerramentoAtividades = null;

  @JsonProperty("situacaoEmpresa")
  private String situacaoEmpresa = null;

  @JsonProperty("cnae")
  private String cnae = null;

  @JsonProperty("mei")
  private Boolean mei = null;

  @JsonProperty("codigoEmpregadorFormatado")
  private String codigoEmpregadorFormatado = null;

  @JsonProperty("empregadorCPF")
  private Boolean empregadorCPF = null;

  @JsonProperty("empregadorCNPJ")
  private Boolean empregadorCNPJ = null;

  @JsonProperty("empregadorCEI")
  private Boolean empregadorCEI = null;

  @JsonProperty("empregadorIndeterminado")
  private Boolean empregadorIndeterminado = null;

  @JsonProperty("empregadorIgnorado")
  private Boolean empregadorIgnorado = null;

  @JsonProperty("empregadorCAEPF")
  private Boolean empregadorCAEPF = null;

  @JsonProperty("empregadorCNO")
  private Boolean empregadorCNO = null;

  @JsonProperty("empregadorCNPJRaiz")
  private Boolean empregadorCNPJRaiz = null;

  public EmpregadorTO codigoEmpregador(Long codigoEmpregador) {
    this.codigoEmpregador = codigoEmpregador;
    return this;
  }

  /**
   * Get codigoEmpregador
   * @return codigoEmpregador
  **/
  @ApiModelProperty(value = "")


  public Long getCodigoEmpregador() {
    return codigoEmpregador;
  }

  public void setCodigoEmpregador(Long codigoEmpregador) {
    this.codigoEmpregador = codigoEmpregador;
  }

  public EmpregadorTO tipoEmpregador(String tipoEmpregador) {
    this.tipoEmpregador = tipoEmpregador;
    return this;
  }

  /**
   * Get tipoEmpregador
   * @return tipoEmpregador
  **/
  @ApiModelProperty(value = "")


  public String getTipoEmpregador() {
    return tipoEmpregador;
  }

  public void setTipoEmpregador(String tipoEmpregador) {
    this.tipoEmpregador = tipoEmpregador;
  }

  public EmpregadorTO nomeEmpregador(String nomeEmpregador) {
    this.nomeEmpregador = nomeEmpregador;
    return this;
  }

  /**
   * Get nomeEmpregador
   * @return nomeEmpregador
  **/
  @ApiModelProperty(value = "")


  public String getNomeEmpregador() {
    return nomeEmpregador;
  }

  public void setNomeEmpregador(String nomeEmpregador) {
    this.nomeEmpregador = nomeEmpregador;
  }

  public EmpregadorTO dataInicioAtividades(Date dataInicioAtividades) {
    this.dataInicioAtividades = dataInicioAtividades;
    return this;
  }

  /**
   * Get dataInicioAtividades
   * @return dataInicioAtividades
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataInicioAtividades() {
    return dataInicioAtividades;
  }

  public void setDataInicioAtividades(Date dataInicioAtividades) {
    this.dataInicioAtividades = dataInicioAtividades;
  }

  public EmpregadorTO dataEncerramentoAtividades(Date dataEncerramentoAtividades) {
    this.dataEncerramentoAtividades = dataEncerramentoAtividades;
    return this;
  }

  /**
   * Get dataEncerramentoAtividades
   * @return dataEncerramentoAtividades
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataEncerramentoAtividades() {
    return dataEncerramentoAtividades;
  }

  public void setDataEncerramentoAtividades(Date dataEncerramentoAtividades) {
    this.dataEncerramentoAtividades = dataEncerramentoAtividades;
  }

  public EmpregadorTO situacaoEmpresa(String situacaoEmpresa) {
    this.situacaoEmpresa = situacaoEmpresa;
    return this;
  }

  /**
   * Get situacaoEmpresa
   * @return situacaoEmpresa
  **/
  @ApiModelProperty(value = "")


  public String getSituacaoEmpresa() {
    return situacaoEmpresa;
  }

  public void setSituacaoEmpresa(String situacaoEmpresa) {
    this.situacaoEmpresa = situacaoEmpresa;
  }

  public EmpregadorTO cnae(String cnae) {
    this.cnae = cnae;
    return this;
  }

  /**
   * Get cnae
   * @return cnae
  **/
  @ApiModelProperty(value = "")


  public String getCnae() {
    return cnae;
  }

  public void setCnae(String cnae) {
    this.cnae = cnae;
  }

  public EmpregadorTO mei(Boolean mei) {
    this.mei = mei;
    return this;
  }

  /**
   * Get mei
   * @return mei
  **/
  @ApiModelProperty(value = "")


  public Boolean isMei() {
    return mei;
  }

  public void setMei(Boolean mei) {
    this.mei = mei;
  }

  public EmpregadorTO codigoEmpregadorFormatado(String codigoEmpregadorFormatado) {
    this.codigoEmpregadorFormatado = codigoEmpregadorFormatado;
    return this;
  }

  /**
   * Get codigoEmpregadorFormatado
   * @return codigoEmpregadorFormatado
  **/
  @ApiModelProperty(value = "")


  public String getCodigoEmpregadorFormatado() {
    return codigoEmpregadorFormatado;
  }

  public void setCodigoEmpregadorFormatado(String codigoEmpregadorFormatado) {
    this.codigoEmpregadorFormatado = codigoEmpregadorFormatado;
  }

  public EmpregadorTO empregadorCPF(Boolean empregadorCPF) {
    this.empregadorCPF = empregadorCPF;
    return this;
  }

  /**
   * Get empregadorCPF
   * @return empregadorCPF
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorCPF() {
    return empregadorCPF;
  }

  public void setEmpregadorCPF(Boolean empregadorCPF) {
    this.empregadorCPF = empregadorCPF;
  }

  public EmpregadorTO empregadorCNPJ(Boolean empregadorCNPJ) {
    this.empregadorCNPJ = empregadorCNPJ;
    return this;
  }

  /**
   * Get empregadorCNPJ
   * @return empregadorCNPJ
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorCNPJ() {
    return empregadorCNPJ;
  }

  public void setEmpregadorCNPJ(Boolean empregadorCNPJ) {
    this.empregadorCNPJ = empregadorCNPJ;
  }

  public EmpregadorTO empregadorCEI(Boolean empregadorCEI) {
    this.empregadorCEI = empregadorCEI;
    return this;
  }

  /**
   * Get empregadorCEI
   * @return empregadorCEI
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorCEI() {
    return empregadorCEI;
  }

  public void setEmpregadorCEI(Boolean empregadorCEI) {
    this.empregadorCEI = empregadorCEI;
  }

  public EmpregadorTO empregadorIndeterminado(Boolean empregadorIndeterminado) {
    this.empregadorIndeterminado = empregadorIndeterminado;
    return this;
  }

  /**
   * Get empregadorIndeterminado
   * @return empregadorIndeterminado
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorIndeterminado() {
    return empregadorIndeterminado;
  }

  public void setEmpregadorIndeterminado(Boolean empregadorIndeterminado) {
    this.empregadorIndeterminado = empregadorIndeterminado;
  }

  public EmpregadorTO empregadorIgnorado(Boolean empregadorIgnorado) {
    this.empregadorIgnorado = empregadorIgnorado;
    return this;
  }

  /**
   * Get empregadorIgnorado
   * @return empregadorIgnorado
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorIgnorado() {
    return empregadorIgnorado;
  }

  public void setEmpregadorIgnorado(Boolean empregadorIgnorado) {
    this.empregadorIgnorado = empregadorIgnorado;
  }

  public EmpregadorTO empregadorCAEPF(Boolean empregadorCAEPF) {
    this.empregadorCAEPF = empregadorCAEPF;
    return this;
  }

  /**
   * Get empregadorCAEPF
   * @return empregadorCAEPF
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorCAEPF() {
    return empregadorCAEPF;
  }

  public void setEmpregadorCAEPF(Boolean empregadorCAEPF) {
    this.empregadorCAEPF = empregadorCAEPF;
  }

  public EmpregadorTO empregadorCNO(Boolean empregadorCNO) {
    this.empregadorCNO = empregadorCNO;
    return this;
  }

  /**
   * Get empregadorCNO
   * @return empregadorCNO
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorCNO() {
    return empregadorCNO;
  }

  public void setEmpregadorCNO(Boolean empregadorCNO) {
    this.empregadorCNO = empregadorCNO;
  }

  public EmpregadorTO empregadorCNPJRaiz(Boolean empregadorCNPJRaiz) {
    this.empregadorCNPJRaiz = empregadorCNPJRaiz;
    return this;
  }

  /**
   * Get empregadorCNPJRaiz
   * @return empregadorCNPJRaiz
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpregadorCNPJRaiz() {
    return empregadorCNPJRaiz;
  }

  public void setEmpregadorCNPJRaiz(Boolean empregadorCNPJRaiz) {
    this.empregadorCNPJRaiz = empregadorCNPJRaiz;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EmpregadorTO empregadorTO = (EmpregadorTO) o;
    return Objects.equals(this.codigoEmpregador, empregadorTO.codigoEmpregador) &&
        Objects.equals(this.tipoEmpregador, empregadorTO.tipoEmpregador) &&
        Objects.equals(this.nomeEmpregador, empregadorTO.nomeEmpregador) &&
        Objects.equals(this.dataInicioAtividades, empregadorTO.dataInicioAtividades) &&
        Objects.equals(this.dataEncerramentoAtividades, empregadorTO.dataEncerramentoAtividades) &&
        Objects.equals(this.situacaoEmpresa, empregadorTO.situacaoEmpresa) &&
        Objects.equals(this.cnae, empregadorTO.cnae) &&
        Objects.equals(this.mei, empregadorTO.mei) &&
        Objects.equals(this.codigoEmpregadorFormatado, empregadorTO.codigoEmpregadorFormatado) &&
        Objects.equals(this.empregadorCPF, empregadorTO.empregadorCPF) &&
        Objects.equals(this.empregadorCNPJ, empregadorTO.empregadorCNPJ) &&
        Objects.equals(this.empregadorCEI, empregadorTO.empregadorCEI) &&
        Objects.equals(this.empregadorIndeterminado, empregadorTO.empregadorIndeterminado) &&
        Objects.equals(this.empregadorIgnorado, empregadorTO.empregadorIgnorado) &&
        Objects.equals(this.empregadorCAEPF, empregadorTO.empregadorCAEPF) &&
        Objects.equals(this.empregadorCNO, empregadorTO.empregadorCNO) &&
        Objects.equals(this.empregadorCNPJRaiz, empregadorTO.empregadorCNPJRaiz);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codigoEmpregador, tipoEmpregador, nomeEmpregador, dataInicioAtividades, dataEncerramentoAtividades, situacaoEmpresa, cnae, mei, codigoEmpregadorFormatado, empregadorCPF, empregadorCNPJ, empregadorCEI, empregadorIndeterminado, empregadorIgnorado, empregadorCAEPF, empregadorCNO, empregadorCNPJRaiz);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EmpregadorTO {\n");
    
    sb.append("    codigoEmpregador: ").append(toIndentedString(codigoEmpregador)).append("\n");
    sb.append("    tipoEmpregador: ").append(toIndentedString(tipoEmpregador)).append("\n");
    sb.append("    nomeEmpregador: ").append(toIndentedString(nomeEmpregador)).append("\n");
    sb.append("    dataInicioAtividades: ").append(toIndentedString(dataInicioAtividades)).append("\n");
    sb.append("    dataEncerramentoAtividades: ").append(toIndentedString(dataEncerramentoAtividades)).append("\n");
    sb.append("    situacaoEmpresa: ").append(toIndentedString(situacaoEmpresa)).append("\n");
    sb.append("    cnae: ").append(toIndentedString(cnae)).append("\n");
    sb.append("    mei: ").append(toIndentedString(mei)).append("\n");
    sb.append("    codigoEmpregadorFormatado: ").append(toIndentedString(codigoEmpregadorFormatado)).append("\n");
    sb.append("    empregadorCPF: ").append(toIndentedString(empregadorCPF)).append("\n");
    sb.append("    empregadorCNPJ: ").append(toIndentedString(empregadorCNPJ)).append("\n");
    sb.append("    empregadorCEI: ").append(toIndentedString(empregadorCEI)).append("\n");
    sb.append("    empregadorIndeterminado: ").append(toIndentedString(empregadorIndeterminado)).append("\n");
    sb.append("    empregadorIgnorado: ").append(toIndentedString(empregadorIgnorado)).append("\n");
    sb.append("    empregadorCAEPF: ").append(toIndentedString(empregadorCAEPF)).append("\n");
    sb.append("    empregadorCNO: ").append(toIndentedString(empregadorCNO)).append("\n");
    sb.append("    empregadorCNPJRaiz: ").append(toIndentedString(empregadorCNPJRaiz)).append("\n");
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

