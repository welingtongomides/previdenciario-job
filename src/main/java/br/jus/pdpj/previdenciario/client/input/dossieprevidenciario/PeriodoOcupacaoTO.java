package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoOcupacaoTO
 */
@Validated
 


public class PeriodoOcupacaoTO   {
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

  @JsonProperty("naturezaOcupacao")
  private String naturezaOcupacao = null;

  @JsonProperty("csNaturezaOcupacao")
  private CsNaturezaOcupacao csNaturezaOcupacao = null;

  @JsonProperty("ocupacao")
  private String ocupacao = null;

  @JsonProperty("categoriaESocial")
  private String categoriaESocial = null;

  public PeriodoOcupacaoTO descricao(String descricao) {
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

  public PeriodoOcupacaoTO dataInicio(Date dataInicio) {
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

  public PeriodoOcupacaoTO dataFim(Date dataFim) {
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

  public PeriodoOcupacaoTO naturezaOcupacao(String naturezaOcupacao) {
    this.naturezaOcupacao = naturezaOcupacao;
    return this;
  }

  /**
   * Get naturezaOcupacao
   * @return naturezaOcupacao
  **/
  @ApiModelProperty(value = "")


  public String getNaturezaOcupacao() {
    return naturezaOcupacao;
  }

  public void setNaturezaOcupacao(String naturezaOcupacao) {
    this.naturezaOcupacao = naturezaOcupacao;
  }

  public PeriodoOcupacaoTO csNaturezaOcupacao(CsNaturezaOcupacao csNaturezaOcupacao) {
    this.csNaturezaOcupacao = csNaturezaOcupacao;
    return this;
  }

  /**
   * Get csNaturezaOcupacao
   * @return csNaturezaOcupacao
  **/
  @ApiModelProperty(value = "")

  @Valid

  public CsNaturezaOcupacao getCsNaturezaOcupacao() {
    return csNaturezaOcupacao;
  }

  public void setCsNaturezaOcupacao(CsNaturezaOcupacao csNaturezaOcupacao) {
    this.csNaturezaOcupacao = csNaturezaOcupacao;
  }

  public PeriodoOcupacaoTO ocupacao(String ocupacao) {
    this.ocupacao = ocupacao;
    return this;
  }

  /**
   * Get ocupacao
   * @return ocupacao
  **/
  @ApiModelProperty(value = "")


  public String getOcupacao() {
    return ocupacao;
  }

  public void setOcupacao(String ocupacao) {
    this.ocupacao = ocupacao;
  }

  public PeriodoOcupacaoTO categoriaESocial(String categoriaESocial) {
    this.categoriaESocial = categoriaESocial;
    return this;
  }

  /**
   * Get categoriaESocial
   * @return categoriaESocial
  **/
  @ApiModelProperty(value = "")


  public String getCategoriaESocial() {
    return categoriaESocial;
  }

  public void setCategoriaESocial(String categoriaESocial) {
    this.categoriaESocial = categoriaESocial;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PeriodoOcupacaoTO periodoOcupacaoTO = (PeriodoOcupacaoTO) o;
    return Objects.equals(this.descricao, periodoOcupacaoTO.descricao) &&
        Objects.equals(this.dataInicio, periodoOcupacaoTO.dataInicio) &&
        Objects.equals(this.dataFim, periodoOcupacaoTO.dataFim) &&
        Objects.equals(this.naturezaOcupacao, periodoOcupacaoTO.naturezaOcupacao) &&
        Objects.equals(this.csNaturezaOcupacao, periodoOcupacaoTO.csNaturezaOcupacao) &&
        Objects.equals(this.ocupacao, periodoOcupacaoTO.ocupacao) &&
        Objects.equals(this.categoriaESocial, periodoOcupacaoTO.categoriaESocial);
  }

  @Override
  public int hashCode() {
    return Objects.hash(descricao, dataInicio, dataFim, naturezaOcupacao, csNaturezaOcupacao, ocupacao, categoriaESocial);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoOcupacaoTO {\n");
    
    sb.append("    descricao: ").append(toIndentedString(descricao)).append("\n");
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
    sb.append("    naturezaOcupacao: ").append(toIndentedString(naturezaOcupacao)).append("\n");
    sb.append("    csNaturezaOcupacao: ").append(toIndentedString(csNaturezaOcupacao)).append("\n");
    sb.append("    ocupacao: ").append(toIndentedString(ocupacao)).append("\n");
    sb.append("    categoriaESocial: ").append(toIndentedString(categoriaESocial)).append("\n");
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

