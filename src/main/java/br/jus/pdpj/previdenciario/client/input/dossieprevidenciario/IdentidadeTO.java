package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * IdentidadeTO
 */
@Validated

public class IdentidadeTO   {
  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("numero")
  private String numero = null;

  @JsonProperty("serie")
  private String serie = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataEmissao")
  private Date dataEmissao = null;

  @JsonProperty("uf")
  private String uf = null;

  @JsonProperty("idUFPrev")
  private String idUFPrev = null;

  @JsonProperty("csOrgaoEmissorIdentidade")
  private Integer csOrgaoEmissorIdentidade = null;

  @JsonProperty("orgaoEmissorIdentidade")
  private String orgaoEmissorIdentidade = null;

  @JsonProperty("csTipoDocumentoCivil")
  private Integer csTipoDocumentoCivil = null;

  public IdentidadeTO id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
  **/
  @ApiModelProperty(value = "")


  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public IdentidadeTO numero(String numero) {
    this.numero = numero;
    return this;
  }

  /**
   * Get numero
   * @return numero
  **/
  @ApiModelProperty(value = "")


  public String getNumero() {
    return numero;
  }

  public void setNumero(String numero) {
    this.numero = numero;
  }

  public IdentidadeTO serie(String serie) {
    this.serie = serie;
    return this;
  }

  /**
   * Get serie
   * @return serie
  **/
  @ApiModelProperty(value = "")


  public String getSerie() {
    return serie;
  }

  public void setSerie(String serie) {
    this.serie = serie;
  }

  public IdentidadeTO dataEmissao(Date dataEmissao) {
    this.dataEmissao = dataEmissao;
    return this;
  }

  /**
   * Get dataEmissao
   * @return dataEmissao
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataEmissao() {
    return dataEmissao;
  }

  public void setDataEmissao(Date dataEmissao) {
    this.dataEmissao = dataEmissao;
  }

  public IdentidadeTO uf(String uf) {
    this.uf = uf;
    return this;
  }

  /**
   * Get uf
   * @return uf
  **/
  @ApiModelProperty(value = "")


  public String getUf() {
    return uf;
  }

  public void setUf(String uf) {
    this.uf = uf;
  }

  public IdentidadeTO idUFPrev(String idUFPrev) {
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

  public IdentidadeTO csOrgaoEmissorIdentidade(Integer csOrgaoEmissorIdentidade) {
    this.csOrgaoEmissorIdentidade = csOrgaoEmissorIdentidade;
    return this;
  }

  /**
   * Get csOrgaoEmissorIdentidade
   * @return csOrgaoEmissorIdentidade
  **/
  @ApiModelProperty(value = "")


  public Integer getCsOrgaoEmissorIdentidade() {
    return csOrgaoEmissorIdentidade;
  }

  public void setCsOrgaoEmissorIdentidade(Integer csOrgaoEmissorIdentidade) {
    this.csOrgaoEmissorIdentidade = csOrgaoEmissorIdentidade;
  }

  public IdentidadeTO orgaoEmissorIdentidade(String orgaoEmissorIdentidade) {
    this.orgaoEmissorIdentidade = orgaoEmissorIdentidade;
    return this;
  }

  /**
   * Get orgaoEmissorIdentidade
   * @return orgaoEmissorIdentidade
  **/
  @ApiModelProperty(value = "")


  public String getOrgaoEmissorIdentidade() {
    return orgaoEmissorIdentidade;
  }

  public void setOrgaoEmissorIdentidade(String orgaoEmissorIdentidade) {
    this.orgaoEmissorIdentidade = orgaoEmissorIdentidade;
  }

  public IdentidadeTO csTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
    this.csTipoDocumentoCivil = csTipoDocumentoCivil;
    return this;
  }

  /**
   * Get csTipoDocumentoCivil
   * @return csTipoDocumentoCivil
  **/
  @ApiModelProperty(value = "")


  public Integer getCsTipoDocumentoCivil() {
    return csTipoDocumentoCivil;
  }

  public void setCsTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
    this.csTipoDocumentoCivil = csTipoDocumentoCivil;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IdentidadeTO identidadeTO = (IdentidadeTO) o;
    return Objects.equals(this.id, identidadeTO.id) &&
        Objects.equals(this.numero, identidadeTO.numero) &&
        Objects.equals(this.serie, identidadeTO.serie) &&
        Objects.equals(this.dataEmissao, identidadeTO.dataEmissao) &&
        Objects.equals(this.uf, identidadeTO.uf) &&
        Objects.equals(this.idUFPrev, identidadeTO.idUFPrev) &&
        Objects.equals(this.csOrgaoEmissorIdentidade, identidadeTO.csOrgaoEmissorIdentidade) &&
        Objects.equals(this.orgaoEmissorIdentidade, identidadeTO.orgaoEmissorIdentidade) &&
        Objects.equals(this.csTipoDocumentoCivil, identidadeTO.csTipoDocumentoCivil);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, numero, serie, dataEmissao, uf, idUFPrev, csOrgaoEmissorIdentidade, orgaoEmissorIdentidade, csTipoDocumentoCivil);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IdentidadeTO {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
    sb.append("    serie: ").append(toIndentedString(serie)).append("\n");
    sb.append("    dataEmissao: ").append(toIndentedString(dataEmissao)).append("\n");
    sb.append("    uf: ").append(toIndentedString(uf)).append("\n");
    sb.append("    idUFPrev: ").append(toIndentedString(idUFPrev)).append("\n");
    sb.append("    csOrgaoEmissorIdentidade: ").append(toIndentedString(csOrgaoEmissorIdentidade)).append("\n");
    sb.append("    orgaoEmissorIdentidade: ").append(toIndentedString(orgaoEmissorIdentidade)).append("\n");
    sb.append("    csTipoDocumentoCivil: ").append(toIndentedString(csTipoDocumentoCivil)).append("\n");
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

