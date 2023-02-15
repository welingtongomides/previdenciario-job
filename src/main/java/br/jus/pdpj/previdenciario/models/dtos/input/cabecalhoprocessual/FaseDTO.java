package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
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
 * FaseDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class FaseDTO   {
  @JsonProperty("assuntos")
  @Valid
  private List<AssuntoDTO> assuntos = new ArrayList<AssuntoDTO>();

  @JsonProperty("codigoClasseProcessual")
  private Long codigoClasseProcessual = null;

  @JsonProperty("dataDistribuicao")
  private OffsetDateTime dataDistribuicao = null;

  @JsonProperty("idJuiz")
  private Integer idJuiz = null;

  @JsonProperty("idOrgaoJulgador")
  private Long idOrgaoJulgador = null;

  @JsonProperty("idOrgaoJulgadorCorporativo")
  private Long idOrgaoJulgadorCorporativo = null;

  @JsonProperty("movimentos")
  @Valid
  private List<MovimentoDTO> movimentos = new ArrayList<MovimentoDTO>();

  @JsonProperty("nomeClasseProcessual")
  private String nomeClasseProcessual = null;

  @JsonProperty("nomeGrau")
  private String nomeGrau = null;

  @JsonProperty("nomeJuiz")
  private String nomeJuiz = null;

  @JsonProperty("nomeOrgaoJulgador")
  private String nomeOrgaoJulgador = null;

  @JsonProperty("numeroGrau")
  private Integer numeroGrau = null;

  @JsonProperty("partes")
  @Valid
  private List<ParteDTO> partes = new ArrayList<ParteDTO>();

  @JsonProperty("processoVinculado")
  @Valid
  private List<ProcessoVinculadoDTO> processoVinculado = new ArrayList<ProcessoVinculadoDTO>();

  @JsonProperty("siglaGrau")
  private String siglaGrau = null;

  @JsonProperty("siglaTribunal")
  private String siglaTribunal = null;

  @JsonProperty("temIntervencaoMP")
  private Boolean temIntervencaoMP = null;

  @JsonProperty("valorCausa")
  private BigDecimal valorCausa = null;

  public FaseDTO assuntos(List<AssuntoDTO> assuntos) {
    this.assuntos = assuntos;
    return this;
  }

  public FaseDTO addAssuntosItem(AssuntoDTO assuntosItem) {
    this.assuntos.add(assuntosItem);
    return this;
  }

  /**
   * Get assuntos
   * @return assuntos
  **/
  @ApiModelProperty(required = true, value = "")
  @NotNull

  @Valid

  public List<AssuntoDTO> getAssuntos() {
    return assuntos;
  }

  public void setAssuntos(List<AssuntoDTO> assuntos) {
    this.assuntos = assuntos;
  }

  public FaseDTO codigoClasseProcessual(Long codigoClasseProcessual) {
    this.codigoClasseProcessual = codigoClasseProcessual;
    return this;
  }

  /**
   * Código da classe processual (nacional ou local)
   * @return codigoClasseProcessual
  **/
  @ApiModelProperty(required = true, value = "Código da classe processual (nacional ou local)")
  @NotNull


  public Long getCodigoClasseProcessual() {
    return codigoClasseProcessual;
  }

  public void setCodigoClasseProcessual(Long codigoClasseProcessual) {
    this.codigoClasseProcessual = codigoClasseProcessual;
  }

  public FaseDTO dataDistribuicao(OffsetDateTime dataDistribuicao) {
    this.dataDistribuicao = dataDistribuicao;
    return this;
  }

  /**
   * Get dataDistribuicao
   * @return dataDistribuicao
  **/
  @ApiModelProperty(required = true, value = "")
  @NotNull

  @Valid

  public OffsetDateTime getDataDistribuicao() {
    return dataDistribuicao;
  }

  public void setDataDistribuicao(OffsetDateTime dataDistribuicao) {
    this.dataDistribuicao = dataDistribuicao;
  }

  public FaseDTO idJuiz(Integer idJuiz) {
    this.idJuiz = idJuiz;
    return this;
  }

  /**
   * Get idJuiz
   * @return idJuiz
  **/
  @ApiModelProperty(value = "")


  public Integer getIdJuiz() {
    return idJuiz;
  }

  public void setIdJuiz(Integer idJuiz) {
    this.idJuiz = idJuiz;
  }

  public FaseDTO idOrgaoJulgador(Long idOrgaoJulgador) {
    this.idOrgaoJulgador = idOrgaoJulgador;
    return this;
  }

  /**
   * Id do órgão julgador neste serviço
   * @return idOrgaoJulgador
  **/
  @ApiModelProperty(readOnly = true, value = "Id do órgão julgador neste serviço")


  public Long getIdOrgaoJulgador() {
    return idOrgaoJulgador;
  }

  public void setIdOrgaoJulgador(Long idOrgaoJulgador) {
    this.idOrgaoJulgador = idOrgaoJulgador;
  }

  public FaseDTO idOrgaoJulgadorCorporativo(Long idOrgaoJulgadorCorporativo) {
    this.idOrgaoJulgadorCorporativo = idOrgaoJulgadorCorporativo;
    return this;
  }

  /**
   * O id do órgão julgador conforme cadastrado no CNJ Corporativo
   * @return idOrgaoJulgadorCorporativo
  **/
  @ApiModelProperty(value = "O id do órgão julgador conforme cadastrado no CNJ Corporativo")


  public Long getIdOrgaoJulgadorCorporativo() {
    return idOrgaoJulgadorCorporativo;
  }

  public void setIdOrgaoJulgadorCorporativo(Long idOrgaoJulgadorCorporativo) {
    this.idOrgaoJulgadorCorporativo = idOrgaoJulgadorCorporativo;
  }

  public FaseDTO movimentos(List<MovimentoDTO> movimentos) {
    this.movimentos = movimentos;
    return this;
  }

  public FaseDTO addMovimentosItem(MovimentoDTO movimentosItem) {
    this.movimentos.add(movimentosItem);
    return this;
  }

  /**
   * Get movimentos
   * @return movimentos
  **/
  @ApiModelProperty(required = true, value = "")
  @NotNull

  @Valid

  public List<MovimentoDTO> getMovimentos() {
    return movimentos;
  }

  public void setMovimentos(List<MovimentoDTO> movimentos) {
    this.movimentos = movimentos;
  }

  public FaseDTO nomeClasseProcessual(String nomeClasseProcessual) {
    this.nomeClasseProcessual = nomeClasseProcessual;
    return this;
  }

  /**
   * Get nomeClasseProcessual
   * @return nomeClasseProcessual
  **/
  @ApiModelProperty(readOnly = true, value = "")


  public String getNomeClasseProcessual() {
    return nomeClasseProcessual;
  }

  public void setNomeClasseProcessual(String nomeClasseProcessual) {
    this.nomeClasseProcessual = nomeClasseProcessual;
  }

  public FaseDTO nomeGrau(String nomeGrau) {
    this.nomeGrau = nomeGrau;
    return this;
  }

  /**
   * Get nomeGrau
   * @return nomeGrau
  **/
  @ApiModelProperty(value = "")


  public String getNomeGrau() {
    return nomeGrau;
  }

  public void setNomeGrau(String nomeGrau) {
    this.nomeGrau = nomeGrau;
  }

  public FaseDTO nomeJuiz(String nomeJuiz) {
    this.nomeJuiz = nomeJuiz;
    return this;
  }

  /**
   * Get nomeJuiz
   * @return nomeJuiz
  **/
  @ApiModelProperty(value = "")


  public String getNomeJuiz() {
    return nomeJuiz;
  }

  public void setNomeJuiz(String nomeJuiz) {
    this.nomeJuiz = nomeJuiz;
  }

  public FaseDTO nomeOrgaoJulgador(String nomeOrgaoJulgador) {
    this.nomeOrgaoJulgador = nomeOrgaoJulgador;
    return this;
  }

  /**
   * Se informado o id do CNJ Corporativo, o nome ali cadastrado
   * @return nomeOrgaoJulgador
  **/
  @ApiModelProperty(value = "Se informado o id do CNJ Corporativo, o nome ali cadastrado")


  public String getNomeOrgaoJulgador() {
    return nomeOrgaoJulgador;
  }

  public void setNomeOrgaoJulgador(String nomeOrgaoJulgador) {
    this.nomeOrgaoJulgador = nomeOrgaoJulgador;
  }

  public FaseDTO numeroGrau(Integer numeroGrau) {
    this.numeroGrau = numeroGrau;
    return this;
  }

  /**
   * Get numeroGrau
   * minimum: 1
   * maximum: 4
   * @return numeroGrau
  **/
  @ApiModelProperty(value = "")

@Min(1) @Max(4) 
  public Integer getNumeroGrau() {
    return numeroGrau;
  }

  public void setNumeroGrau(Integer numeroGrau) {
    this.numeroGrau = numeroGrau;
  }

  public FaseDTO partes(List<ParteDTO> partes) {
    this.partes = partes;
    return this;
  }

  public FaseDTO addPartesItem(ParteDTO partesItem) {
    this.partes.add(partesItem);
    return this;
  }

  /**
   * Get partes
   * @return partes
  **/
  @ApiModelProperty(required = true, value = "")
  @NotNull

  @Valid

  public List<ParteDTO> getPartes() {
    return partes;
  }

  public void setPartes(List<ParteDTO> partes) {
    this.partes = partes;
  }

  public FaseDTO processoVinculado(List<ProcessoVinculadoDTO> processoVinculado) {
    this.processoVinculado = processoVinculado;
    return this;
  }

  public FaseDTO addProcessoVinculadoItem(ProcessoVinculadoDTO processoVinculadoItem) {
    this.processoVinculado.add(processoVinculadoItem);
    return this;
  }

  /**
   * Get processoVinculado
   * @return processoVinculado
  **/
  @ApiModelProperty(required = true, value = "")
  @NotNull

  @Valid

  public List<ProcessoVinculadoDTO> getProcessoVinculado() {
    return processoVinculado;
  }

  public void setProcessoVinculado(List<ProcessoVinculadoDTO> processoVinculado) {
    this.processoVinculado = processoVinculado;
  }

  public FaseDTO siglaGrau(String siglaGrau) {
    this.siglaGrau = siglaGrau;
    return this;
  }

  /**
   * Admite os seguintes valores: G1, G2, JE, TR, SUP, TRU, TNU, TEU, CJF, CSJT. Vide definição XSD do DATAJUD
   * @return siglaGrau
  **/
  @ApiModelProperty(required = true, value = "Admite os seguintes valores: G1, G2, JE, TR, SUP, TRU, TNU, TEU, CJF, CSJT. Vide definição XSD do DATAJUD")
  @NotNull


  public String getSiglaGrau() {
    return siglaGrau;
  }

  public void setSiglaGrau(String siglaGrau) {
    this.siglaGrau = siglaGrau;
  }

  public FaseDTO siglaTribunal(String siglaTribunal) {
    this.siglaTribunal = siglaTribunal;
    return this;
  }

  /**
   * Get siglaTribunal
   * @return siglaTribunal
  **/
  @ApiModelProperty(example = "TJRN, STM, TRE-SP, TRF5, etc. Vide definição XSD do DATAJUD", required = true, value = "")
  @NotNull


  public String getSiglaTribunal() {
    return siglaTribunal;
  }

  public void setSiglaTribunal(String siglaTribunal) {
    this.siglaTribunal = siglaTribunal;
  }

  public FaseDTO temIntervencaoMP(Boolean temIntervencaoMP) {
    this.temIntervencaoMP = temIntervencaoMP;
    return this;
  }

  /**
   * Get temIntervencaoMP
   * @return temIntervencaoMP
  **/
  @ApiModelProperty(value = "")


  public Boolean isTemIntervencaoMP() {
    return temIntervencaoMP;
  }

  public void setTemIntervencaoMP(Boolean temIntervencaoMP) {
    this.temIntervencaoMP = temIntervencaoMP;
  }

  public FaseDTO valorCausa(BigDecimal valorCausa) {
    this.valorCausa = valorCausa;
    return this;
  }

  /**
   * Get valorCausa
   * @return valorCausa
  **/
  @ApiModelProperty(value = "")

  @Valid

  public BigDecimal getValorCausa() {
    return valorCausa;
  }

  public void setValorCausa(BigDecimal valorCausa) {
    this.valorCausa = valorCausa;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FaseDTO faseDTO = (FaseDTO) o;
    return Objects.equals(this.assuntos, faseDTO.assuntos) &&
        Objects.equals(this.codigoClasseProcessual, faseDTO.codigoClasseProcessual) &&
        Objects.equals(this.dataDistribuicao, faseDTO.dataDistribuicao) &&
        Objects.equals(this.idJuiz, faseDTO.idJuiz) &&
        Objects.equals(this.idOrgaoJulgador, faseDTO.idOrgaoJulgador) &&
        Objects.equals(this.idOrgaoJulgadorCorporativo, faseDTO.idOrgaoJulgadorCorporativo) &&
        Objects.equals(this.movimentos, faseDTO.movimentos) &&
        Objects.equals(this.nomeClasseProcessual, faseDTO.nomeClasseProcessual) &&
        Objects.equals(this.nomeGrau, faseDTO.nomeGrau) &&
        Objects.equals(this.nomeJuiz, faseDTO.nomeJuiz) &&
        Objects.equals(this.nomeOrgaoJulgador, faseDTO.nomeOrgaoJulgador) &&
        Objects.equals(this.numeroGrau, faseDTO.numeroGrau) &&
        Objects.equals(this.partes, faseDTO.partes) &&
        Objects.equals(this.processoVinculado, faseDTO.processoVinculado) &&
        Objects.equals(this.siglaGrau, faseDTO.siglaGrau) &&
        Objects.equals(this.siglaTribunal, faseDTO.siglaTribunal) &&
        Objects.equals(this.temIntervencaoMP, faseDTO.temIntervencaoMP) &&
        Objects.equals(this.valorCausa, faseDTO.valorCausa);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assuntos, codigoClasseProcessual, dataDistribuicao, idJuiz, idOrgaoJulgador, idOrgaoJulgadorCorporativo, movimentos, nomeClasseProcessual, nomeGrau, nomeJuiz, nomeOrgaoJulgador, numeroGrau, partes, processoVinculado, siglaGrau, siglaTribunal, temIntervencaoMP, valorCausa);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FaseDTO {\n");
    
    sb.append("    assuntos: ").append(toIndentedString(assuntos)).append("\n");
    sb.append("    codigoClasseProcessual: ").append(toIndentedString(codigoClasseProcessual)).append("\n");
    sb.append("    dataDistribuicao: ").append(toIndentedString(dataDistribuicao)).append("\n");
    sb.append("    idJuiz: ").append(toIndentedString(idJuiz)).append("\n");
    sb.append("    idOrgaoJulgador: ").append(toIndentedString(idOrgaoJulgador)).append("\n");
    sb.append("    idOrgaoJulgadorCorporativo: ").append(toIndentedString(idOrgaoJulgadorCorporativo)).append("\n");
    sb.append("    movimentos: ").append(toIndentedString(movimentos)).append("\n");
    sb.append("    nomeClasseProcessual: ").append(toIndentedString(nomeClasseProcessual)).append("\n");
    sb.append("    nomeGrau: ").append(toIndentedString(nomeGrau)).append("\n");
    sb.append("    nomeJuiz: ").append(toIndentedString(nomeJuiz)).append("\n");
    sb.append("    nomeOrgaoJulgador: ").append(toIndentedString(nomeOrgaoJulgador)).append("\n");
    sb.append("    numeroGrau: ").append(toIndentedString(numeroGrau)).append("\n");
    sb.append("    partes: ").append(toIndentedString(partes)).append("\n");
    sb.append("    processoVinculado: ").append(toIndentedString(processoVinculado)).append("\n");
    sb.append("    siglaGrau: ").append(toIndentedString(siglaGrau)).append("\n");
    sb.append("    siglaTribunal: ").append(toIndentedString(siglaTribunal)).append("\n");
    sb.append("    temIntervencaoMP: ").append(toIndentedString(temIntervencaoMP)).append("\n");
    sb.append("    valorCausa: ").append(toIndentedString(valorCausa)).append("\n");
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

