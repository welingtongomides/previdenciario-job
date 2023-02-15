package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * EnderecoDiligenciaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class EnderecoDiligenciaDTO   {
  @JsonProperty("data")
  private OffsetDateTime data = null;

  @JsonProperty("diligenciaPositiva")
  private Boolean diligenciaPositiva = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("idEndereco")
  private Long idEndereco = null;

  @JsonProperty("nomeResponsavel")
  private String nomeResponsavel = null;

  @JsonProperty("processo")
  private String processo = null;

  @JsonProperty("siglaTribunal")
  private String siglaTribunal = null;

  public EnderecoDiligenciaDTO data(OffsetDateTime data) {
    this.data = data;
    return this;
  }

  /**
   * Data da diligência
   * @return data
  **/
  @ApiModelProperty(required = true, value = "Data da diligência")
  @NotNull

  @Valid

  public OffsetDateTime getData() {
    return data;
  }

  public void setData(OffsetDateTime data) {
    this.data = data;
  }

  public EnderecoDiligenciaDTO diligenciaPositiva(Boolean diligenciaPositiva) {
    this.diligenciaPositiva = diligenciaPositiva;
    return this;
  }

  /**
   * Se a diligência foi positiva ou não
   * @return diligenciaPositiva
  **/
  @ApiModelProperty(required = true, value = "Se a diligência foi positiva ou não")
  @NotNull


  public Boolean isDiligenciaPositiva() {
    return diligenciaPositiva;
  }

  public void setDiligenciaPositiva(Boolean diligenciaPositiva) {
    this.diligenciaPositiva = diligenciaPositiva;
  }

  public EnderecoDiligenciaDTO id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Id
   * @return id
  **/
  @ApiModelProperty(value = "Id")


  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public EnderecoDiligenciaDTO idEndereco(Long idEndereco) {
    this.idEndereco = idEndereco;
    return this;
  }

  /**
   * Id do endereço desta diligência
   * @return idEndereco
  **/
  @ApiModelProperty(required = true, value = "Id do endereço desta diligência")
  @NotNull


  public Long getIdEndereco() {
    return idEndereco;
  }

  public void setIdEndereco(Long idEndereco) {
    this.idEndereco = idEndereco;
  }

  public EnderecoDiligenciaDTO nomeResponsavel(String nomeResponsavel) {
    this.nomeResponsavel = nomeResponsavel;
    return this;
  }

  /**
   * Nome da pessoa/órgão responsável pela diligência, geralmente um Oficial de Justiça ou os Correios
   * @return nomeResponsavel
  **/
  @ApiModelProperty(required = true, value = "Nome da pessoa/órgão responsável pela diligência, geralmente um Oficial de Justiça ou os Correios")
  @NotNull


  public String getNomeResponsavel() {
    return nomeResponsavel;
  }

  public void setNomeResponsavel(String nomeResponsavel) {
    this.nomeResponsavel = nomeResponsavel;
  }

  public EnderecoDiligenciaDTO processo(String processo) {
    this.processo = processo;
    return this;
  }

  /**
   * Número do processo onde a diligência ocorreu no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais
   * @return processo
  **/
  @ApiModelProperty(required = true, value = "Número do processo onde a diligência ocorreu no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais")
  @NotNull


  public String getProcesso() {
    return processo;
  }

  public void setProcesso(String processo) {
    this.processo = processo;
  }

  public EnderecoDiligenciaDTO siglaTribunal(String siglaTribunal) {
    this.siglaTribunal = siglaTribunal;
    return this;
  }

  /**
   * Sigla do Tribunal 
   * @return siglaTribunal
  **/
  @ApiModelProperty(required = true, value = "Sigla do Tribunal ")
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
    EnderecoDiligenciaDTO enderecoDiligenciaDTO = (EnderecoDiligenciaDTO) o;
    return Objects.equals(this.data, enderecoDiligenciaDTO.data) &&
        Objects.equals(this.diligenciaPositiva, enderecoDiligenciaDTO.diligenciaPositiva) &&
        Objects.equals(this.id, enderecoDiligenciaDTO.id) &&
        Objects.equals(this.idEndereco, enderecoDiligenciaDTO.idEndereco) &&
        Objects.equals(this.nomeResponsavel, enderecoDiligenciaDTO.nomeResponsavel) &&
        Objects.equals(this.processo, enderecoDiligenciaDTO.processo) &&
        Objects.equals(this.siglaTribunal, enderecoDiligenciaDTO.siglaTribunal);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, diligenciaPositiva, id, idEndereco, nomeResponsavel, processo, siglaTribunal);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnderecoDiligenciaDTO {\n");
    
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    diligenciaPositiva: ").append(toIndentedString(diligenciaPositiva)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    idEndereco: ").append(toIndentedString(idEndereco)).append("\n");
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

