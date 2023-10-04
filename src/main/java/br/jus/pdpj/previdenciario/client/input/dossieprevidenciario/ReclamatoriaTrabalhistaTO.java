package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ReclamatoriaTrabalhistaTO
 */
@Validated
 


public class ReclamatoriaTrabalhistaTO   {

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("inicio")
  private OffsetDateTime inicio = null;
  
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("fim")
  private OffsetDateTime fim = null;

  @JsonProperty("vara")
  private Integer vara = null;

  @JsonProperty("processo")
  private Long processo = null;

  @JsonProperty("juizo")
  private Integer juizo = null;

  public ReclamatoriaTrabalhistaTO inicio(OffsetDateTime inicio) {
    this.inicio = inicio;
    return this;
  }

  /**
   * Get inicio
   * @return inicio
  **/
  @ApiModelProperty(value = "")

  @Valid

  public OffsetDateTime getInicio() {
    return inicio;
  }

  public void setInicio(OffsetDateTime inicio) {
    this.inicio = inicio;
  }

  public ReclamatoriaTrabalhistaTO fim(OffsetDateTime fim) {
    this.fim = fim;
    return this;
  }

  /**
   * Get fim
   * @return fim
  **/
  @ApiModelProperty(value = "")

  @Valid

  public OffsetDateTime getFim() {
    return fim;
  }

  public void setFim(OffsetDateTime fim) {
    this.fim = fim;
  }

  public ReclamatoriaTrabalhistaTO vara(Integer vara) {
    this.vara = vara;
    return this;
  }

  /**
   * Get vara
   * @return vara
  **/
  @ApiModelProperty(value = "")


  public Integer getVara() {
    return vara;
  }

  public void setVara(Integer vara) {
    this.vara = vara;
  }

  public ReclamatoriaTrabalhistaTO processo(Long processo) {
    this.processo = processo;
    return this;
  }

  /**
   * Get processo
   * @return processo
  **/
  @ApiModelProperty(value = "")


  public Long getProcesso() {
    return processo;
  }

  public void setProcesso(Long processo) {
    this.processo = processo;
  }

  public ReclamatoriaTrabalhistaTO juizo(Integer juizo) {
    this.juizo = juizo;
    return this;
  }

  /**
   * Get juizo
   * @return juizo
  **/
  @ApiModelProperty(value = "")


  public Integer getJuizo() {
    return juizo;
  }

  public void setJuizo(Integer juizo) {
    this.juizo = juizo;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ReclamatoriaTrabalhistaTO reclamatoriaTrabalhistaTO = (ReclamatoriaTrabalhistaTO) o;
    return Objects.equals(this.inicio, reclamatoriaTrabalhistaTO.inicio) &&
        Objects.equals(this.fim, reclamatoriaTrabalhistaTO.fim) &&
        Objects.equals(this.vara, reclamatoriaTrabalhistaTO.vara) &&
        Objects.equals(this.processo, reclamatoriaTrabalhistaTO.processo) &&
        Objects.equals(this.juizo, reclamatoriaTrabalhistaTO.juizo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(inicio, fim, vara, processo, juizo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ReclamatoriaTrabalhistaTO {\n");
    
    sb.append("    inicio: ").append(toIndentedString(inicio)).append("\n");
    sb.append("    fim: ").append(toIndentedString(fim)).append("\n");
    sb.append("    vara: ").append(toIndentedString(vara)).append("\n");
    sb.append("    processo: ").append(toIndentedString(processo)).append("\n");
    sb.append("    juizo: ").append(toIndentedString(juizo)).append("\n");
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

