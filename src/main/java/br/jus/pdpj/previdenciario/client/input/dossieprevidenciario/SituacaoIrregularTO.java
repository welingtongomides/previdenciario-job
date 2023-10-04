package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * SituacaoIrregularTO
 */
@Validated
 


public class SituacaoIrregularTO   {
	
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")	
  @JsonProperty("dataExpediente")
  private Date dataExpediente = null;

  @JsonProperty("numeroExpediente")
  private String numeroExpediente = null;

  @JsonProperty("tipoExpediente")
  private String tipoExpediente = null;

  @JsonProperty("orgaoDemandante")
  private String orgaoDemandante = null;

  public SituacaoIrregularTO dataExpediente(Date dataExpediente) {
    this.dataExpediente = dataExpediente;
    return this;
  }

  /**
   * Get dataExpediente
   * @return dataExpediente
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataExpediente() {
    return dataExpediente;
  }

  public void setDataExpediente(Date dataExpediente) {
    this.dataExpediente = dataExpediente;
  }

  public SituacaoIrregularTO numeroExpediente(String numeroExpediente) {
    this.numeroExpediente = numeroExpediente;
    return this;
  }

  /**
   * Get numeroExpediente
   * @return numeroExpediente
  **/
  @ApiModelProperty(value = "")


  public String getNumeroExpediente() {
    return numeroExpediente;
  }

  public void setNumeroExpediente(String numeroExpediente) {
    this.numeroExpediente = numeroExpediente;
  }

  public SituacaoIrregularTO tipoExpediente(String tipoExpediente) {
    this.tipoExpediente = tipoExpediente;
    return this;
  }

  /**
   * Get tipoExpediente
   * @return tipoExpediente
  **/
  @ApiModelProperty(value = "")


  public String getTipoExpediente() {
    return tipoExpediente;
  }

  public void setTipoExpediente(String tipoExpediente) {
    this.tipoExpediente = tipoExpediente;
  }

  public SituacaoIrregularTO orgaoDemandante(String orgaoDemandante) {
    this.orgaoDemandante = orgaoDemandante;
    return this;
  }

  /**
   * Get orgaoDemandante
   * @return orgaoDemandante
  **/
  @ApiModelProperty(value = "")


  public String getOrgaoDemandante() {
    return orgaoDemandante;
  }

  public void setOrgaoDemandante(String orgaoDemandante) {
    this.orgaoDemandante = orgaoDemandante;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SituacaoIrregularTO situacaoIrregularTO = (SituacaoIrregularTO) o;
    return Objects.equals(this.dataExpediente, situacaoIrregularTO.dataExpediente) &&
        Objects.equals(this.numeroExpediente, situacaoIrregularTO.numeroExpediente) &&
        Objects.equals(this.tipoExpediente, situacaoIrregularTO.tipoExpediente) &&
        Objects.equals(this.orgaoDemandante, situacaoIrregularTO.orgaoDemandante);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataExpediente, numeroExpediente, tipoExpediente, orgaoDemandante);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SituacaoIrregularTO {\n");
    
    sb.append("    dataExpediente: ").append(toIndentedString(dataExpediente)).append("\n");
    sb.append("    numeroExpediente: ").append(toIndentedString(numeroExpediente)).append("\n");
    sb.append("    tipoExpediente: ").append(toIndentedString(tipoExpediente)).append("\n");
    sb.append("    orgaoDemandante: ").append(toIndentedString(orgaoDemandante)).append("\n");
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

