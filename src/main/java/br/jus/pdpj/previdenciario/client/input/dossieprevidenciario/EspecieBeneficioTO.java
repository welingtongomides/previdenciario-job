package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * EspecieBeneficioTO
 */
@Validated
 


public class EspecieBeneficioTO   {
  @JsonProperty("codigo")
  private Integer codigo = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("elementoContabil")
  private Integer elementoContabil = null;

  @JsonProperty("centroCusto")
  private Integer centroCusto = null;

  @JsonProperty("prestacaoUnica")
  private Boolean prestacaoUnica = null;

  @JsonProperty("dataInicioValidade")
  private String dataInicioValidade = null;

  @JsonProperty("tipo")
  private Integer tipo = null;

  @JsonProperty("mantidoSibe")
  private Boolean mantidoSibe = null;

  @JsonProperty("ativa")
  private Boolean ativa = null;

  @JsonProperty("tratamentosTO")
  @Valid
  private List<TratamentoTO> tratamentosTO = null;

  @JsonProperty("elegivelEmpConsignado")
  private Boolean elegivelEmpConsignado = null;

  @JsonProperty("auxilioDoenca")
  private Boolean auxilioDoenca = null;

  @JsonProperty("extinta")
  private Boolean extinta = null;

  @JsonProperty("naturezaIsenta")
  private Boolean naturezaIsenta = null;

  public EspecieBeneficioTO codigo(Integer codigo) {
    this.codigo = codigo;
    return this;
  }

  /**
   * Get codigo
   * @return codigo
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigo() {
    return codigo;
  }

  public void setCodigo(Integer codigo) {
    this.codigo = codigo;
  }

  public EspecieBeneficioTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Get nome
   * @return nome
  **/
  @ApiModelProperty(value = "")


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public EspecieBeneficioTO elementoContabil(Integer elementoContabil) {
    this.elementoContabil = elementoContabil;
    return this;
  }

  /**
   * Get elementoContabil
   * @return elementoContabil
  **/
  @ApiModelProperty(value = "")


  public Integer getElementoContabil() {
    return elementoContabil;
  }

  public void setElementoContabil(Integer elementoContabil) {
    this.elementoContabil = elementoContabil;
  }

  public EspecieBeneficioTO centroCusto(Integer centroCusto) {
    this.centroCusto = centroCusto;
    return this;
  }

  /**
   * Get centroCusto
   * @return centroCusto
  **/
  @ApiModelProperty(value = "")


  public Integer getCentroCusto() {
    return centroCusto;
  }

  public void setCentroCusto(Integer centroCusto) {
    this.centroCusto = centroCusto;
  }

  public EspecieBeneficioTO prestacaoUnica(Boolean prestacaoUnica) {
    this.prestacaoUnica = prestacaoUnica;
    return this;
  }

  /**
   * Get prestacaoUnica
   * @return prestacaoUnica
  **/
  @ApiModelProperty(value = "")


  public Boolean isPrestacaoUnica() {
    return prestacaoUnica;
  }

  public void setPrestacaoUnica(Boolean prestacaoUnica) {
    this.prestacaoUnica = prestacaoUnica;
  }

  public EspecieBeneficioTO dataInicioValidade(String dataInicioValidade) {
    this.dataInicioValidade = dataInicioValidade;
    return this;
  }

  /**
   * Get dataInicioValidade
   * @return dataInicioValidade
  **/
  @ApiModelProperty(value = "")


  public String getDataInicioValidade() {
    return dataInicioValidade;
  }

  public void setDataInicioValidade(String dataInicioValidade) {
    this.dataInicioValidade = dataInicioValidade;
  }

  public EspecieBeneficioTO tipo(Integer tipo) {
    this.tipo = tipo;
    return this;
  }

  /**
   * Get tipo
   * @return tipo
  **/
  @ApiModelProperty(value = "")


  public Integer getTipo() {
    return tipo;
  }

  public void setTipo(Integer tipo) {
    this.tipo = tipo;
  }

  public EspecieBeneficioTO mantidoSibe(Boolean mantidoSibe) {
    this.mantidoSibe = mantidoSibe;
    return this;
  }

  /**
   * Get mantidoSibe
   * @return mantidoSibe
  **/
  @ApiModelProperty(value = "")


  public Boolean isMantidoSibe() {
    return mantidoSibe;
  }

  public void setMantidoSibe(Boolean mantidoSibe) {
    this.mantidoSibe = mantidoSibe;
  }

  public EspecieBeneficioTO ativa(Boolean ativa) {
    this.ativa = ativa;
    return this;
  }

  /**
   * Get ativa
   * @return ativa
  **/
  @ApiModelProperty(value = "")


  public Boolean isAtiva() {
    return ativa;
  }

  public void setAtiva(Boolean ativa) {
    this.ativa = ativa;
  }

  public EspecieBeneficioTO tratamentosTO(List<TratamentoTO> tratamentosTO) {
    this.tratamentosTO = tratamentosTO;
    return this;
  }

  public EspecieBeneficioTO addTratamentosTOItem(TratamentoTO tratamentosTOItem) {
    if (this.tratamentosTO == null) {
      this.tratamentosTO = new ArrayList<TratamentoTO>();
    }
    this.tratamentosTO.add(tratamentosTOItem);
    return this;
  }

  /**
   * Get tratamentosTO
   * @return tratamentosTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public List<TratamentoTO> getTratamentosTO() {
    return tratamentosTO;
  }

  public void setTratamentosTO(List<TratamentoTO> tratamentosTO) {
    this.tratamentosTO = tratamentosTO;
  }

  public EspecieBeneficioTO elegivelEmpConsignado(Boolean elegivelEmpConsignado) {
    this.elegivelEmpConsignado = elegivelEmpConsignado;
    return this;
  }

  /**
   * Get elegivelEmpConsignado
   * @return elegivelEmpConsignado
  **/
  @ApiModelProperty(value = "")


  public Boolean isElegivelEmpConsignado() {
    return elegivelEmpConsignado;
  }

  public void setElegivelEmpConsignado(Boolean elegivelEmpConsignado) {
    this.elegivelEmpConsignado = elegivelEmpConsignado;
  }

  public EspecieBeneficioTO auxilioDoenca(Boolean auxilioDoenca) {
    this.auxilioDoenca = auxilioDoenca;
    return this;
  }

  /**
   * Get auxilioDoenca
   * @return auxilioDoenca
  **/
  @ApiModelProperty(value = "")


  public Boolean isAuxilioDoenca() {
    return auxilioDoenca;
  }

  public void setAuxilioDoenca(Boolean auxilioDoenca) {
    this.auxilioDoenca = auxilioDoenca;
  }

  public EspecieBeneficioTO extinta(Boolean extinta) {
    this.extinta = extinta;
    return this;
  }

  /**
   * Get extinta
   * @return extinta
  **/
  @ApiModelProperty(value = "")


  public Boolean isExtinta() {
    return extinta;
  }

  public void setExtinta(Boolean extinta) {
    this.extinta = extinta;
  }

  public EspecieBeneficioTO naturezaIsenta(Boolean naturezaIsenta) {
    this.naturezaIsenta = naturezaIsenta;
    return this;
  }

  /**
   * Get naturezaIsenta
   * @return naturezaIsenta
  **/
  @ApiModelProperty(value = "")


  public Boolean isNaturezaIsenta() {
    return naturezaIsenta;
  }

  public void setNaturezaIsenta(Boolean naturezaIsenta) {
    this.naturezaIsenta = naturezaIsenta;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EspecieBeneficioTO especieBeneficioTO = (EspecieBeneficioTO) o;
    return Objects.equals(this.codigo, especieBeneficioTO.codigo) &&
        Objects.equals(this.nome, especieBeneficioTO.nome) &&
        Objects.equals(this.elementoContabil, especieBeneficioTO.elementoContabil) &&
        Objects.equals(this.centroCusto, especieBeneficioTO.centroCusto) &&
        Objects.equals(this.prestacaoUnica, especieBeneficioTO.prestacaoUnica) &&
        Objects.equals(this.dataInicioValidade, especieBeneficioTO.dataInicioValidade) &&
        Objects.equals(this.tipo, especieBeneficioTO.tipo) &&
        Objects.equals(this.mantidoSibe, especieBeneficioTO.mantidoSibe) &&
        Objects.equals(this.ativa, especieBeneficioTO.ativa) &&
        Objects.equals(this.tratamentosTO, especieBeneficioTO.tratamentosTO) &&
        Objects.equals(this.elegivelEmpConsignado, especieBeneficioTO.elegivelEmpConsignado) &&
        Objects.equals(this.auxilioDoenca, especieBeneficioTO.auxilioDoenca) &&
        Objects.equals(this.extinta, especieBeneficioTO.extinta) &&
        Objects.equals(this.naturezaIsenta, especieBeneficioTO.naturezaIsenta);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codigo, nome, elementoContabil, centroCusto, prestacaoUnica, dataInicioValidade, tipo, mantidoSibe, ativa, tratamentosTO, elegivelEmpConsignado, auxilioDoenca, extinta, naturezaIsenta);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EspecieBeneficioTO {\n");
    
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    elementoContabil: ").append(toIndentedString(elementoContabil)).append("\n");
    sb.append("    centroCusto: ").append(toIndentedString(centroCusto)).append("\n");
    sb.append("    prestacaoUnica: ").append(toIndentedString(prestacaoUnica)).append("\n");
    sb.append("    dataInicioValidade: ").append(toIndentedString(dataInicioValidade)).append("\n");
    sb.append("    tipo: ").append(toIndentedString(tipo)).append("\n");
    sb.append("    mantidoSibe: ").append(toIndentedString(mantidoSibe)).append("\n");
    sb.append("    ativa: ").append(toIndentedString(ativa)).append("\n");
    sb.append("    tratamentosTO: ").append(toIndentedString(tratamentosTO)).append("\n");
    sb.append("    elegivelEmpConsignado: ").append(toIndentedString(elegivelEmpConsignado)).append("\n");
    sb.append("    auxilioDoenca: ").append(toIndentedString(auxilioDoenca)).append("\n");
    sb.append("    extinta: ").append(toIndentedString(extinta)).append("\n");
    sb.append("    naturezaIsenta: ").append(toIndentedString(naturezaIsenta)).append("\n");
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

