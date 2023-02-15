package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InclusaoEnderecoDiligenciaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class InclusaoEnderecoDiligenciaDTO   {
  @JsonProperty("data")
  private OffsetDateTime data = null;

  @JsonProperty("diligenciaPositiva")
  private Boolean diligenciaPositiva = null;

  @JsonProperty("nomeResponsavel")
  private String nomeResponsavel = null;

  @JsonProperty("processo")
  private String processo = null;

  @JsonProperty("siglaTribunal")
  private String siglaTribunal = null;

  public InclusaoEnderecoDiligenciaDTO data(OffsetDateTime data) {
    this.data = data;
    return this;
  }

  /**
   * Data da diligência
   * @return data
  **/
  @ApiModelProperty(example = "01/12/2020", required = true, value = "Data da diligência")
  @NotNull

  @Valid

  public OffsetDateTime getData() {
    return data;
  }

  public void setData(OffsetDateTime data) {
    this.data = data;
  }

  public InclusaoEnderecoDiligenciaDTO diligenciaPositiva(Boolean diligenciaPositiva) {
    this.diligenciaPositiva = diligenciaPositiva;
    return this;
  }

  /**
   * Se a diligência foi positiva ou não
   * @return diligenciaPositiva
  **/
  @ApiModelProperty(example = "true", required = true, value = "Se a diligência foi positiva ou não")
  @NotNull


  public Boolean isDiligenciaPositiva() {
    return diligenciaPositiva;
  }

  public void setDiligenciaPositiva(Boolean diligenciaPositiva) {
    this.diligenciaPositiva = diligenciaPositiva;
  }

  public InclusaoEnderecoDiligenciaDTO nomeResponsavel(String nomeResponsavel) {
    this.nomeResponsavel = nomeResponsavel;
    return this;
  }

  /**
   * Nome da pessoa/órgão responsável pela diligência, geralmente um Oficial de Justiça ou os Correios
   * @return nomeResponsavel
  **/
  @ApiModelProperty(example = "Oficial de Justiça", required = true, value = "Nome da pessoa/órgão responsável pela diligência, geralmente um Oficial de Justiça ou os Correios")
  @NotNull


  public String getNomeResponsavel() {
    return nomeResponsavel;
  }

  public void setNomeResponsavel(String nomeResponsavel) {
    this.nomeResponsavel = nomeResponsavel;
  }

  public InclusaoEnderecoDiligenciaDTO processo(String processo) {
    this.processo = processo;
    return this;
  }

  /**
   * Número do processo onde a diligência ocorreu no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais
   * @return processo
  **/
  @ApiModelProperty(example = "0004630-31.2020.2.00.0000", required = true, value = "Número do processo onde a diligência ocorreu no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais")
  @NotNull


  public String getProcesso() {
    return processo;
  }

  public void setProcesso(String processo) {
    this.processo = processo;
  }

  public InclusaoEnderecoDiligenciaDTO siglaTribunal(String siglaTribunal) {
    this.siglaTribunal = siglaTribunal;
    return this;
  }

  /**
   * Sigla do Tribunal 
   * @return siglaTribunal
  **/
  @ApiModelProperty(example = "TJRN", required = true, value = "Sigla do Tribunal ")
  @NotNull


  public String getSiglaTribunal() {
    return siglaTribunal;
  }

  public void setSiglaTribunal(String siglaTribunal) {
    this.siglaTribunal = siglaTribunal;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InclusaoEnderecoDiligenciaDTO inclusaoEnderecoDiligenciaDTO = (InclusaoEnderecoDiligenciaDTO) o;
    return Objects.equals(this.data, inclusaoEnderecoDiligenciaDTO.data) &&
        Objects.equals(this.diligenciaPositiva, inclusaoEnderecoDiligenciaDTO.diligenciaPositiva) &&
        Objects.equals(this.nomeResponsavel, inclusaoEnderecoDiligenciaDTO.nomeResponsavel) &&
        Objects.equals(this.processo, inclusaoEnderecoDiligenciaDTO.processo) &&
        Objects.equals(this.siglaTribunal, inclusaoEnderecoDiligenciaDTO.siglaTribunal);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, diligenciaPositiva, nomeResponsavel, processo, siglaTribunal);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InclusaoEnderecoDiligenciaDTO {\n");
    
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    diligenciaPositiva: ").append(toIndentedString(diligenciaPositiva)).append("\n");
    sb.append("    nomeResponsavel: ").append(toIndentedString(nomeResponsavel)).append("\n");
    sb.append("    processo: ").append(toIndentedString(processo)).append("\n");
    sb.append("    siglaTribunal: ").append(toIndentedString(siglaTribunal)).append("\n");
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

