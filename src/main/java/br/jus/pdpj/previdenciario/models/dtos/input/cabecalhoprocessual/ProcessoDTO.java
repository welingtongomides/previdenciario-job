package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ProcessoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class ProcessoDTO   {
  @JsonProperty("faseAtual")
  private FaseDTO faseAtual = null;

  @JsonProperty("fases")
  @Valid
  private List<FaseDTO> fases = new ArrayList<FaseDTO>();

  @JsonProperty("idPrioridade")
  private Long idPrioridade = null;

  @JsonProperty("justicaGratuita")
  private Boolean justicaGratuita = null;

  @JsonProperty("nivelSigilo")
  private Integer nivelSigilo = null;

  @JsonProperty("nomePrioridade")
  private String nomePrioridade = null;

  @JsonProperty("numeroProcesso")
  private String numeroProcesso = null;

  @JsonProperty("numeroProcessoAntigo")
  private String numeroProcessoAntigo = null;

  public ProcessoDTO faseAtual(FaseDTO faseAtual) {
    this.faseAtual = faseAtual;
    return this;
  }

  /**
   * Representa a fase atual do processo. Será sempre a fase processual mais recente cadastrada no campo Fases.
   * @return faseAtual
  **/
  @ApiModelProperty(readOnly = true, value = "Representa a fase atual do processo. Será sempre a fase processual mais recente cadastrada no campo Fases.")

  @Valid

  public FaseDTO getFaseAtual() {
    return faseAtual;
  }

  public void setFaseAtual(FaseDTO faseAtual) {
    this.faseAtual = faseAtual;
  }

  public ProcessoDTO fases(List<FaseDTO> fases) {
    this.fases = fases;
    return this;
  }

  public ProcessoDTO addFasesItem(FaseDTO fasesItem) {
    this.fases.add(fasesItem);
    return this;
  }

  /**
   * Get fases
   * @return fases
  **/
  @ApiModelProperty(required = true, value = "")
  @NotNull

  @Valid

  public List<FaseDTO> getFases() {
    return fases;
  }

  public void setFases(List<FaseDTO> fases) {
    this.fases = fases;
  }

  public ProcessoDTO idPrioridade(Long idPrioridade) {
    this.idPrioridade = idPrioridade;
    return this;
  }

  /**
   * Id do objeto Prioridade na tabela de domínio do serviço.
   * @return idPrioridade
  **/
  @ApiModelProperty(value = "Id do objeto Prioridade na tabela de domínio do serviço.")


  public Long getIdPrioridade() {
    return idPrioridade;
  }

  public void setIdPrioridade(Long idPrioridade) {
    this.idPrioridade = idPrioridade;
  }

  public ProcessoDTO justicaGratuita(Boolean justicaGratuita) {
    this.justicaGratuita = justicaGratuita;
    return this;
  }

  /**
   * Get justicaGratuita
   * @return justicaGratuita
  **/
  @ApiModelProperty(value = "")


  public Boolean isJusticaGratuita() {
    return justicaGratuita;
  }

  public void setJusticaGratuita(Boolean justicaGratuita) {
    this.justicaGratuita = justicaGratuita;
  }

  public ProcessoDTO nivelSigilo(Integer nivelSigilo) {
    this.nivelSigilo = nivelSigilo;
    return this;
  }

  /**
   * Get nivelSigilo
   * minimum: 1
   * maximum: 5
   * @return nivelSigilo
  **/
  @ApiModelProperty(value = "")

@Min(1) @Max(5) 
  public Integer getNivelSigilo() {
    return nivelSigilo;
  }

  public void setNivelSigilo(Integer nivelSigilo) {
    this.nivelSigilo = nivelSigilo;
  }

  public ProcessoDTO nomePrioridade(String nomePrioridade) {
    this.nomePrioridade = nomePrioridade;
    return this;
  }

  /**
   * Get nomePrioridade
   * @return nomePrioridade
  **/
  @ApiModelProperty(value = "")


  public String getNomePrioridade() {
    return nomePrioridade;
  }

  public void setNomePrioridade(String nomePrioridade) {
    this.nomePrioridade = nomePrioridade;
  }

  public ProcessoDTO numeroProcesso(String numeroProcesso) {
    this.numeroProcesso = numeroProcesso;
    return this;
  }

  /**
   * Número do processo no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais. Ou seja, admite formatado ou somente números.
   * @return numeroProcesso
  **/
  @ApiModelProperty(required = true, value = "Número do processo no formato de numeração única nacional (NNNNNNN-DD.AAAA.JTR.OOOO), com ou sem os caracteres especiais. Ou seja, admite formatado ou somente números.")
  @NotNull


  public String getNumeroProcesso() {
    return numeroProcesso;
  }

  public void setNumeroProcesso(String numeroProcesso) {
    this.numeroProcesso = numeroProcesso;
  }

  public ProcessoDTO numeroProcessoAntigo(String numeroProcessoAntigo) {
    this.numeroProcessoAntigo = numeroProcessoAntigo;
    return this;
  }

  /**
   * Número do processo antigo que será utilizado pela equipe do CODEX
   * @return numeroProcessoAntigo
  **/
  @ApiModelProperty(value = "Número do processo antigo que será utilizado pela equipe do CODEX")


  public String getNumeroProcessoAntigo() {
    return numeroProcessoAntigo;
  }

  public void setNumeroProcessoAntigo(String numeroProcessoAntigo) {
    this.numeroProcessoAntigo = numeroProcessoAntigo;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProcessoDTO processoDTO = (ProcessoDTO) o;
    return Objects.equals(this.faseAtual, processoDTO.faseAtual) &&
        Objects.equals(this.fases, processoDTO.fases) &&
        Objects.equals(this.idPrioridade, processoDTO.idPrioridade) &&
        Objects.equals(this.justicaGratuita, processoDTO.justicaGratuita) &&
        Objects.equals(this.nivelSigilo, processoDTO.nivelSigilo) &&
        Objects.equals(this.nomePrioridade, processoDTO.nomePrioridade) &&
        Objects.equals(this.numeroProcesso, processoDTO.numeroProcesso) &&
        Objects.equals(this.numeroProcessoAntigo, processoDTO.numeroProcessoAntigo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(faseAtual, fases, idPrioridade, justicaGratuita, nivelSigilo, nomePrioridade, numeroProcesso, numeroProcessoAntigo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProcessoDTO {\n");
    
    sb.append("    faseAtual: ").append(toIndentedString(faseAtual)).append("\n");
    sb.append("    fases: ").append(toIndentedString(fases)).append("\n");
    sb.append("    idPrioridade: ").append(toIndentedString(idPrioridade)).append("\n");
    sb.append("    justicaGratuita: ").append(toIndentedString(justicaGratuita)).append("\n");
    sb.append("    nivelSigilo: ").append(toIndentedString(nivelSigilo)).append("\n");
    sb.append("    nomePrioridade: ").append(toIndentedString(nomePrioridade)).append("\n");
    sb.append("    numeroProcesso: ").append(toIndentedString(numeroProcesso)).append("\n");
    sb.append("    numeroProcessoAntigo: ").append(toIndentedString(numeroProcessoAntigo)).append("\n");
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

