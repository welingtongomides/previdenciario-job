package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RegimePrevidenciarioTO
 */
@Validated
 


public class RegimePrevidenciarioTO   {
  @JsonProperty("csRegimePrevidenciario")
  private CsRegimePrevidenciario csRegimePrevidenciario = null;

  @JsonProperty("descricao")
  private String descricao = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicio")
  private Date dataInicio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataFim")
  private Date dataFim = null;

  public RegimePrevidenciarioTO csRegimePrevidenciario(CsRegimePrevidenciario csRegimePrevidenciario) {
    this.csRegimePrevidenciario = csRegimePrevidenciario;
    return this;
  }

  /**
   * Get csRegimePrevidenciario
   * @return csRegimePrevidenciario
  **/
  @ApiModelProperty(value = "")

  @Valid

  public CsRegimePrevidenciario getCsRegimePrevidenciario() {
    return csRegimePrevidenciario;
  }

  public void setCsRegimePrevidenciario(CsRegimePrevidenciario csRegimePrevidenciario) {
    this.csRegimePrevidenciario = csRegimePrevidenciario;
  }

  public RegimePrevidenciarioTO descricao(String descricao) {
    this.descricao = descricao;
    return this;
  }

  /**
   * Get descricao
   * @return descricao
  **/
  @ApiModelProperty(value = "")


  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public RegimePrevidenciarioTO dataInicio(Date dataInicio) {
    this.dataInicio = dataInicio;
    return this;
  }

  /**
   * Get dataInicio
   * @return dataInicio
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataInicio() {
    return dataInicio;
  }

  public void setDataInicio(Date dataInicio) {
    this.dataInicio = dataInicio;
  }

  public RegimePrevidenciarioTO dataFim(Date dataFim) {
    this.dataFim = dataFim;
    return this;
  }

  /**
   * Get dataFim
   * @return dataFim
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataFim() {
    return dataFim;
  }

  public void setDataFim(Date dataFim) {
    this.dataFim = dataFim;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RegimePrevidenciarioTO regimePrevidenciarioTO = (RegimePrevidenciarioTO) o;
    return Objects.equals(this.csRegimePrevidenciario, regimePrevidenciarioTO.csRegimePrevidenciario) &&
        Objects.equals(this.descricao, regimePrevidenciarioTO.descricao) &&
        Objects.equals(this.dataInicio, regimePrevidenciarioTO.dataInicio) &&
        Objects.equals(this.dataFim, regimePrevidenciarioTO.dataFim);
  }

  @Override
  public int hashCode() {
    return Objects.hash(csRegimePrevidenciario, descricao, dataInicio, dataFim);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RegimePrevidenciarioTO {\n");
    
    sb.append("    csRegimePrevidenciario: ").append(toIndentedString(csRegimePrevidenciario)).append("\n");
    sb.append("    descricao: ").append(toIndentedString(descricao)).append("\n");
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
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

