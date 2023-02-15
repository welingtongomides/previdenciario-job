package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoMarcaCtcTO
 */
@Validated
 


public class PeriodoMarcaCtcTO   {
	
  @JsonProperty("protocolo")
  private Long protocolo = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataEmissao")
  private Date dataEmissao = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicio")
  private Date dataInicio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataFim")
  private Date dataFim = null;

  public PeriodoMarcaCtcTO protocolo(Long protocolo) {
    this.protocolo = protocolo;
    return this;
  }

  /**
   * Get protocolo
   * @return protocolo
  **/
  @ApiModelProperty(value = "")


  public Long getProtocolo() {
    return protocolo;
  }

  public void setProtocolo(Long protocolo) {
    this.protocolo = protocolo;
  }

  public PeriodoMarcaCtcTO dataEmissao(Date dataEmissao) {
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

  public PeriodoMarcaCtcTO dataInicio(Date dataInicio) {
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

  public PeriodoMarcaCtcTO dataFim(Date dataFim) {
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
    PeriodoMarcaCtcTO periodoMarcaCtcTO = (PeriodoMarcaCtcTO) o;
    return Objects.equals(this.protocolo, periodoMarcaCtcTO.protocolo) &&
        Objects.equals(this.dataEmissao, periodoMarcaCtcTO.dataEmissao) &&
        Objects.equals(this.dataInicio, periodoMarcaCtcTO.dataInicio) &&
        Objects.equals(this.dataFim, periodoMarcaCtcTO.dataFim);
  }

  @Override
  public int hashCode() {
    return Objects.hash(protocolo, dataEmissao, dataInicio, dataFim);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoMarcaCtcTO {\n");
    
    sb.append("    protocolo: ").append(toIndentedString(protocolo)).append("\n");
    sb.append("    dataEmissao: ").append(toIndentedString(dataEmissao)).append("\n");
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

