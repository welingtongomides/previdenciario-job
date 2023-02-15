package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RegimeJuridicoTO
 */
@Validated
 


public class RegimeJuridicoTO   {
  @JsonProperty("descricao")
  private String descricao = null;

  @JsonProperty("tipo")
  private String tipo = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicio")
  private Date dataInicio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataFim")
  private Date dataFim = null;

  public RegimeJuridicoTO descricao(String descricao) {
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

  public RegimeJuridicoTO tipo(String tipo) {
    this.tipo = tipo;
    return this;
  }

  /**
   * Get tipo
   * @return tipo
  **/
  @ApiModelProperty(value = "")


  public String getTipo() {
    return tipo;
  }

  public void setTipo(String tipo) {
    this.tipo = tipo;
  }

  public RegimeJuridicoTO dataInicio(Date dataInicio) {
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

  public RegimeJuridicoTO dataFim(Date dataFim) {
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
    RegimeJuridicoTO regimeJuridicoTO = (RegimeJuridicoTO) o;
    return Objects.equals(this.descricao, regimeJuridicoTO.descricao) &&
        Objects.equals(this.tipo, regimeJuridicoTO.tipo) &&
        Objects.equals(this.dataInicio, regimeJuridicoTO.dataInicio) &&
        Objects.equals(this.dataFim, regimeJuridicoTO.dataFim);
  }

  @Override
  public int hashCode() {
    return Objects.hash(descricao, tipo, dataInicio, dataFim);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RegimeJuridicoTO {\n");
    
    sb.append("    descricao: ").append(toIndentedString(descricao)).append("\n");
    sb.append("    tipo: ").append(toIndentedString(tipo)).append("\n");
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

