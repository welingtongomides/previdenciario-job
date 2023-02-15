package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * AfastamentoTO
 */
@Validated
 


public class AfastamentoTO   {
  @JsonProperty("fonteInformacao")
  private String fonteInformacao = null;

  @JsonProperty("numeroDocumento")
  private Long numeroDocumento = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicio")
  private Date dataInicio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataFim")
  private Date dataFim = null;

  @JsonProperty("idTipoMovimentacao")
  private Integer idTipoMovimentacao = null;

  @JsonProperty("motivoAfastamento")
  private String motivoAfastamento = null;

  @JsonProperty("tipoMovimento")
  private String tipoMovimento = null;

  public AfastamentoTO fonteInformacao(String fonteInformacao) {
    this.fonteInformacao = fonteInformacao;
    return this;
  }

  /**
   * Get fonteInformacao
   * @return fonteInformacao
  **/
  @ApiModelProperty(value = "")


  public String getFonteInformacao() {
    return fonteInformacao;
  }

  public void setFonteInformacao(String fonteInformacao) {
    this.fonteInformacao = fonteInformacao;
  }

  public AfastamentoTO numeroDocumento(Long numeroDocumento) {
    this.numeroDocumento = numeroDocumento;
    return this;
  }

  /**
   * Get numeroDocumento
   * @return numeroDocumento
  **/
  @ApiModelProperty(value = "")


  public Long getNumeroDocumento() {
    return numeroDocumento;
  }

  public void setNumeroDocumento(Long numeroDocumento) {
    this.numeroDocumento = numeroDocumento;
  }

  public AfastamentoTO dataInicio(Date dataInicio) {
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

  public AfastamentoTO dataFim(Date dataFim) {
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

  public AfastamentoTO idTipoMovimentacao(Integer idTipoMovimentacao) {
    this.idTipoMovimentacao = idTipoMovimentacao;
    return this;
  }

  /**
   * Get idTipoMovimentacao
   * @return idTipoMovimentacao
  **/
  @ApiModelProperty(value = "")


  public Integer getIdTipoMovimentacao() {
    return idTipoMovimentacao;
  }

  public void setIdTipoMovimentacao(Integer idTipoMovimentacao) {
    this.idTipoMovimentacao = idTipoMovimentacao;
  }

  public AfastamentoTO motivoAfastamento(String motivoAfastamento) {
    this.motivoAfastamento = motivoAfastamento;
    return this;
  }

  /**
   * Get motivoAfastamento
   * @return motivoAfastamento
  **/
  @ApiModelProperty(value = "")


  public String getMotivoAfastamento() {
    return motivoAfastamento;
  }

  public void setMotivoAfastamento(String motivoAfastamento) {
    this.motivoAfastamento = motivoAfastamento;
  }

  public AfastamentoTO tipoMovimento(String tipoMovimento) {
    this.tipoMovimento = tipoMovimento;
    return this;
  }

  /**
   * Get tipoMovimento
   * @return tipoMovimento
  **/
  @ApiModelProperty(value = "")


  public String getTipoMovimento() {
    return tipoMovimento;
  }

  public void setTipoMovimento(String tipoMovimento) {
    this.tipoMovimento = tipoMovimento;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AfastamentoTO afastamentoTO = (AfastamentoTO) o;
    return Objects.equals(this.fonteInformacao, afastamentoTO.fonteInformacao) &&
        Objects.equals(this.numeroDocumento, afastamentoTO.numeroDocumento) &&
        Objects.equals(this.dataInicio, afastamentoTO.dataInicio) &&
        Objects.equals(this.dataFim, afastamentoTO.dataFim) &&
        Objects.equals(this.idTipoMovimentacao, afastamentoTO.idTipoMovimentacao) &&
        Objects.equals(this.motivoAfastamento, afastamentoTO.motivoAfastamento) &&
        Objects.equals(this.tipoMovimento, afastamentoTO.tipoMovimento);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fonteInformacao, numeroDocumento, dataInicio, dataFim, idTipoMovimentacao, motivoAfastamento, tipoMovimento);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AfastamentoTO {\n");
    
    sb.append("    fonteInformacao: ").append(toIndentedString(fonteInformacao)).append("\n");
    sb.append("    numeroDocumento: ").append(toIndentedString(numeroDocumento)).append("\n");
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
    sb.append("    idTipoMovimentacao: ").append(toIndentedString(idTipoMovimentacao)).append("\n");
    sb.append("    motivoAfastamento: ").append(toIndentedString(motivoAfastamento)).append("\n");
    sb.append("    tipoMovimento: ").append(toIndentedString(tipoMovimento)).append("\n");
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

