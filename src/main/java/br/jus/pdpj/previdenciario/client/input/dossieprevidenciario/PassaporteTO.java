package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PassaporteTO
 */
@Validated
 


public class PassaporteTO   {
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

  @JsonProperty("csTipoDocumentoCivil")
  private Integer csTipoDocumentoCivil = null;

  @JsonProperty("passaporteAsString")
  private String passaporteAsString = null;

  public PassaporteTO id(Long id) {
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

  public PassaporteTO numero(String numero) {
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

  public PassaporteTO serie(String serie) {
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

  public PassaporteTO dataEmissao(Date dataEmissao) {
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

  public PassaporteTO csTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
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

  public PassaporteTO passaporteAsString(String passaporteAsString) {
    this.passaporteAsString = passaporteAsString;
    return this;
  }

  /**
   * Get passaporteAsString
   * @return passaporteAsString
  **/
  @ApiModelProperty(value = "")


  public String getPassaporteAsString() {
    return passaporteAsString;
  }

  public void setPassaporteAsString(String passaporteAsString) {
    this.passaporteAsString = passaporteAsString;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PassaporteTO passaporteTO = (PassaporteTO) o;
    return Objects.equals(this.id, passaporteTO.id) &&
        Objects.equals(this.numero, passaporteTO.numero) &&
        Objects.equals(this.serie, passaporteTO.serie) &&
        Objects.equals(this.dataEmissao, passaporteTO.dataEmissao) &&
        Objects.equals(this.csTipoDocumentoCivil, passaporteTO.csTipoDocumentoCivil) &&
        Objects.equals(this.passaporteAsString, passaporteTO.passaporteAsString);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, numero, serie, dataEmissao, csTipoDocumentoCivil, passaporteAsString);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PassaporteTO {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
    sb.append("    serie: ").append(toIndentedString(serie)).append("\n");
    sb.append("    dataEmissao: ").append(toIndentedString(dataEmissao)).append("\n");
    sb.append("    csTipoDocumentoCivil: ").append(toIndentedString(csTipoDocumentoCivil)).append("\n");
    sb.append("    passaporteAsString: ").append(toIndentedString(passaporteAsString)).append("\n");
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

