package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ResumoTO
 */
@Validated
 


public class ResumoTO   {
  @JsonProperty("tempoContribuicao")
  private String tempoContribuicao = null;

  @JsonProperty("valorSalarioAtividade")
  private String valorSalarioAtividade = null;

  @JsonProperty("quantidadeSalAtiv")
  private String quantidadeSalAtiv = null;

  @JsonProperty("salarioDeBeneficio")
  private String salarioDeBeneficio = null;

  @JsonProperty("formulaSalarioDeBeneficio")
  private String formulaSalarioDeBeneficio = null;

  @JsonProperty("imagemFormulaSalarioBeneficio")
  private Boolean imagemFormulaSalarioBeneficio = null;

  @JsonProperty("somaSalarioDeBeneficio")
  private String somaSalarioDeBeneficio = null;

  @JsonProperty("rendaMensalInicial")
  private String rendaMensalInicial = null;

  @JsonProperty("exibeRendaMensalInicial")
  private Boolean exibeRendaMensalInicial = null;

  @JsonProperty("coeficiente")
  private String coeficiente = null;

  @JsonProperty("tipoResumo")
  private String tipoResumo = null;

  @JsonProperty("fator")
  private String fator = null;

  @JsonProperty("conVlSBAtiv")
  private String conVlSBAtiv = null;

  @JsonProperty("complementoFormulaSalarioDeBeneficio")
  private String complementoFormulaSalarioDeBeneficio = null;

  @JsonProperty("expectativaVida")
  private String expectativaVida = null;

  @JsonProperty("idade")
  private String idade = null;

  @JsonProperty("mediaFinalContribuicao")
  private String mediaFinalContribuicao = null;

  @JsonProperty("diaAdicionalContrib")
  private String diaAdicionalContrib = null;

  @JsonProperty("mesAdicionalContrib")
  private String mesAdicionalContrib = null;

  @JsonProperty("anoAdicionalContrib")
  private String anoAdicionalContrib = null;

  @JsonProperty("calculoFatorPrevidenciario")
  private String calculoFatorPrevidenciario = null;

  @JsonProperty("aliquota")
  private String aliquota = null;

  @JsonProperty("numeroMesesAposPublicacaoLei")
  private String numeroMesesAposPublicacaoLei = null;

  @JsonProperty("somatorioSalariosCorrigidos")
  private String somatorioSalariosCorrigidos = null;

  @JsonProperty("fatorMultiplicacaoNumerador")
  private String fatorMultiplicacaoNumerador = null;

  @JsonProperty("fatorMultiplicacaoDenominador")
  private String fatorMultiplicacaoDenominador = null;

  @JsonProperty("fatorMultiplicacaoSalarioBeneficios")
  private String fatorMultiplicacaoSalarioBeneficios = null;

  @JsonProperty("numeroDependentes")
  private String numeroDependentes = null;

  @JsonProperty("exibirDetalheObservacao")
  private Boolean exibirDetalheObservacao = null;

  @JsonProperty("rendaMensalInicialSemCoeficiente")
  private String rendaMensalInicialSemCoeficiente = null;

  public ResumoTO tempoContribuicao(String tempoContribuicao) {
    this.tempoContribuicao = tempoContribuicao;
    return this;
  }

  /**
   * Get tempoContribuicao
   * @return tempoContribuicao
  **/
  @ApiModelProperty(value = "")


  public String getTempoContribuicao() {
    return tempoContribuicao;
  }

  public void setTempoContribuicao(String tempoContribuicao) {
    this.tempoContribuicao = tempoContribuicao;
  }

  public ResumoTO valorSalarioAtividade(String valorSalarioAtividade) {
    this.valorSalarioAtividade = valorSalarioAtividade;
    return this;
  }

  /**
   * Get valorSalarioAtividade
   * @return valorSalarioAtividade
  **/
  @ApiModelProperty(value = "")


  public String getValorSalarioAtividade() {
    return valorSalarioAtividade;
  }

  public void setValorSalarioAtividade(String valorSalarioAtividade) {
    this.valorSalarioAtividade = valorSalarioAtividade;
  }

  public ResumoTO quantidadeSalAtiv(String quantidadeSalAtiv) {
    this.quantidadeSalAtiv = quantidadeSalAtiv;
    return this;
  }

  /**
   * Get quantidadeSalAtiv
   * @return quantidadeSalAtiv
  **/
  @ApiModelProperty(value = "")


  public String getQuantidadeSalAtiv() {
    return quantidadeSalAtiv;
  }

  public void setQuantidadeSalAtiv(String quantidadeSalAtiv) {
    this.quantidadeSalAtiv = quantidadeSalAtiv;
  }

  public ResumoTO salarioDeBeneficio(String salarioDeBeneficio) {
    this.salarioDeBeneficio = salarioDeBeneficio;
    return this;
  }

  /**
   * Get salarioDeBeneficio
   * @return salarioDeBeneficio
  **/
  @ApiModelProperty(value = "")


  public String getSalarioDeBeneficio() {
    return salarioDeBeneficio;
  }

  public void setSalarioDeBeneficio(String salarioDeBeneficio) {
    this.salarioDeBeneficio = salarioDeBeneficio;
  }

  public ResumoTO formulaSalarioDeBeneficio(String formulaSalarioDeBeneficio) {
    this.formulaSalarioDeBeneficio = formulaSalarioDeBeneficio;
    return this;
  }

  /**
   * Get formulaSalarioDeBeneficio
   * @return formulaSalarioDeBeneficio
  **/
  @ApiModelProperty(value = "")


  public String getFormulaSalarioDeBeneficio() {
    return formulaSalarioDeBeneficio;
  }

  public void setFormulaSalarioDeBeneficio(String formulaSalarioDeBeneficio) {
    this.formulaSalarioDeBeneficio = formulaSalarioDeBeneficio;
  }

  public ResumoTO imagemFormulaSalarioBeneficio(Boolean imagemFormulaSalarioBeneficio) {
    this.imagemFormulaSalarioBeneficio = imagemFormulaSalarioBeneficio;
    return this;
  }

  /**
   * Get imagemFormulaSalarioBeneficio
   * @return imagemFormulaSalarioBeneficio
  **/
  @ApiModelProperty(value = "")


  public Boolean isImagemFormulaSalarioBeneficio() {
    return imagemFormulaSalarioBeneficio;
  }

  public void setImagemFormulaSalarioBeneficio(Boolean imagemFormulaSalarioBeneficio) {
    this.imagemFormulaSalarioBeneficio = imagemFormulaSalarioBeneficio;
  }

  public ResumoTO somaSalarioDeBeneficio(String somaSalarioDeBeneficio) {
    this.somaSalarioDeBeneficio = somaSalarioDeBeneficio;
    return this;
  }

  /**
   * Get somaSalarioDeBeneficio
   * @return somaSalarioDeBeneficio
  **/
  @ApiModelProperty(value = "")


  public String getSomaSalarioDeBeneficio() {
    return somaSalarioDeBeneficio;
  }

  public void setSomaSalarioDeBeneficio(String somaSalarioDeBeneficio) {
    this.somaSalarioDeBeneficio = somaSalarioDeBeneficio;
  }

  public ResumoTO rendaMensalInicial(String rendaMensalInicial) {
    this.rendaMensalInicial = rendaMensalInicial;
    return this;
  }

  /**
   * Get rendaMensalInicial
   * @return rendaMensalInicial
  **/
  @ApiModelProperty(value = "")


  public String getRendaMensalInicial() {
    return rendaMensalInicial;
  }

  public void setRendaMensalInicial(String rendaMensalInicial) {
    this.rendaMensalInicial = rendaMensalInicial;
  }

  public ResumoTO exibeRendaMensalInicial(Boolean exibeRendaMensalInicial) {
    this.exibeRendaMensalInicial = exibeRendaMensalInicial;
    return this;
  }

  /**
   * Get exibeRendaMensalInicial
   * @return exibeRendaMensalInicial
  **/
  @ApiModelProperty(value = "")


  public Boolean isExibeRendaMensalInicial() {
    return exibeRendaMensalInicial;
  }

  public void setExibeRendaMensalInicial(Boolean exibeRendaMensalInicial) {
    this.exibeRendaMensalInicial = exibeRendaMensalInicial;
  }

  public ResumoTO coeficiente(String coeficiente) {
    this.coeficiente = coeficiente;
    return this;
  }

  /**
   * Get coeficiente
   * @return coeficiente
  **/
  @ApiModelProperty(value = "")


  public String getCoeficiente() {
    return coeficiente;
  }

  public void setCoeficiente(String coeficiente) {
    this.coeficiente = coeficiente;
  }

  public ResumoTO tipoResumo(String tipoResumo) {
    this.tipoResumo = tipoResumo;
    return this;
  }

  /**
   * Get tipoResumo
   * @return tipoResumo
  **/
  @ApiModelProperty(value = "")


  public String getTipoResumo() {
    return tipoResumo;
  }

  public void setTipoResumo(String tipoResumo) {
    this.tipoResumo = tipoResumo;
  }

  public ResumoTO fator(String fator) {
    this.fator = fator;
    return this;
  }

  /**
   * Get fator
   * @return fator
  **/
  @ApiModelProperty(value = "")


  public String getFator() {
    return fator;
  }

  public void setFator(String fator) {
    this.fator = fator;
  }

  public ResumoTO conVlSBAtiv(String conVlSBAtiv) {
    this.conVlSBAtiv = conVlSBAtiv;
    return this;
  }

  /**
   * Get conVlSBAtiv
   * @return conVlSBAtiv
  **/
  @ApiModelProperty(value = "")


  public String getConVlSBAtiv() {
    return conVlSBAtiv;
  }

  public void setConVlSBAtiv(String conVlSBAtiv) {
    this.conVlSBAtiv = conVlSBAtiv;
  }

  public ResumoTO complementoFormulaSalarioDeBeneficio(String complementoFormulaSalarioDeBeneficio) {
    this.complementoFormulaSalarioDeBeneficio = complementoFormulaSalarioDeBeneficio;
    return this;
  }

  /**
   * Get complementoFormulaSalarioDeBeneficio
   * @return complementoFormulaSalarioDeBeneficio
  **/
  @ApiModelProperty(value = "")


  public String getComplementoFormulaSalarioDeBeneficio() {
    return complementoFormulaSalarioDeBeneficio;
  }

  public void setComplementoFormulaSalarioDeBeneficio(String complementoFormulaSalarioDeBeneficio) {
    this.complementoFormulaSalarioDeBeneficio = complementoFormulaSalarioDeBeneficio;
  }

  public ResumoTO expectativaVida(String expectativaVida) {
    this.expectativaVida = expectativaVida;
    return this;
  }

  /**
   * Get expectativaVida
   * @return expectativaVida
  **/
  @ApiModelProperty(value = "")


  public String getExpectativaVida() {
    return expectativaVida;
  }

  public void setExpectativaVida(String expectativaVida) {
    this.expectativaVida = expectativaVida;
  }

  public ResumoTO idade(String idade) {
    this.idade = idade;
    return this;
  }

  /**
   * Get idade
   * @return idade
  **/
  @ApiModelProperty(value = "")


  public String getIdade() {
    return idade;
  }

  public void setIdade(String idade) {
    this.idade = idade;
  }

  public ResumoTO mediaFinalContribuicao(String mediaFinalContribuicao) {
    this.mediaFinalContribuicao = mediaFinalContribuicao;
    return this;
  }

  /**
   * Get mediaFinalContribuicao
   * @return mediaFinalContribuicao
  **/
  @ApiModelProperty(value = "")


  public String getMediaFinalContribuicao() {
    return mediaFinalContribuicao;
  }

  public void setMediaFinalContribuicao(String mediaFinalContribuicao) {
    this.mediaFinalContribuicao = mediaFinalContribuicao;
  }

  public ResumoTO diaAdicionalContrib(String diaAdicionalContrib) {
    this.diaAdicionalContrib = diaAdicionalContrib;
    return this;
  }

  /**
   * Get diaAdicionalContrib
   * @return diaAdicionalContrib
  **/
  @ApiModelProperty(value = "")


  public String getDiaAdicionalContrib() {
    return diaAdicionalContrib;
  }

  public void setDiaAdicionalContrib(String diaAdicionalContrib) {
    this.diaAdicionalContrib = diaAdicionalContrib;
  }

  public ResumoTO mesAdicionalContrib(String mesAdicionalContrib) {
    this.mesAdicionalContrib = mesAdicionalContrib;
    return this;
  }

  /**
   * Get mesAdicionalContrib
   * @return mesAdicionalContrib
  **/
  @ApiModelProperty(value = "")


  public String getMesAdicionalContrib() {
    return mesAdicionalContrib;
  }

  public void setMesAdicionalContrib(String mesAdicionalContrib) {
    this.mesAdicionalContrib = mesAdicionalContrib;
  }

  public ResumoTO anoAdicionalContrib(String anoAdicionalContrib) {
    this.anoAdicionalContrib = anoAdicionalContrib;
    return this;
  }

  /**
   * Get anoAdicionalContrib
   * @return anoAdicionalContrib
  **/
  @ApiModelProperty(value = "")


  public String getAnoAdicionalContrib() {
    return anoAdicionalContrib;
  }

  public void setAnoAdicionalContrib(String anoAdicionalContrib) {
    this.anoAdicionalContrib = anoAdicionalContrib;
  }

  public ResumoTO calculoFatorPrevidenciario(String calculoFatorPrevidenciario) {
    this.calculoFatorPrevidenciario = calculoFatorPrevidenciario;
    return this;
  }

  /**
   * Get calculoFatorPrevidenciario
   * @return calculoFatorPrevidenciario
  **/
  @ApiModelProperty(value = "")


  public String getCalculoFatorPrevidenciario() {
    return calculoFatorPrevidenciario;
  }

  public void setCalculoFatorPrevidenciario(String calculoFatorPrevidenciario) {
    this.calculoFatorPrevidenciario = calculoFatorPrevidenciario;
  }

  public ResumoTO aliquota(String aliquota) {
    this.aliquota = aliquota;
    return this;
  }

  /**
   * Get aliquota
   * @return aliquota
  **/
  @ApiModelProperty(value = "")


  public String getAliquota() {
    return aliquota;
  }

  public void setAliquota(String aliquota) {
    this.aliquota = aliquota;
  }

  public ResumoTO numeroMesesAposPublicacaoLei(String numeroMesesAposPublicacaoLei) {
    this.numeroMesesAposPublicacaoLei = numeroMesesAposPublicacaoLei;
    return this;
  }

  /**
   * Get numeroMesesAposPublicacaoLei
   * @return numeroMesesAposPublicacaoLei
  **/
  @ApiModelProperty(value = "")


  public String getNumeroMesesAposPublicacaoLei() {
    return numeroMesesAposPublicacaoLei;
  }

  public void setNumeroMesesAposPublicacaoLei(String numeroMesesAposPublicacaoLei) {
    this.numeroMesesAposPublicacaoLei = numeroMesesAposPublicacaoLei;
  }

  public ResumoTO somatorioSalariosCorrigidos(String somatorioSalariosCorrigidos) {
    this.somatorioSalariosCorrigidos = somatorioSalariosCorrigidos;
    return this;
  }

  /**
   * Get somatorioSalariosCorrigidos
   * @return somatorioSalariosCorrigidos
  **/
  @ApiModelProperty(value = "")


  public String getSomatorioSalariosCorrigidos() {
    return somatorioSalariosCorrigidos;
  }

  public void setSomatorioSalariosCorrigidos(String somatorioSalariosCorrigidos) {
    this.somatorioSalariosCorrigidos = somatorioSalariosCorrigidos;
  }

  public ResumoTO fatorMultiplicacaoNumerador(String fatorMultiplicacaoNumerador) {
    this.fatorMultiplicacaoNumerador = fatorMultiplicacaoNumerador;
    return this;
  }

  /**
   * Get fatorMultiplicacaoNumerador
   * @return fatorMultiplicacaoNumerador
  **/
  @ApiModelProperty(value = "")


  public String getFatorMultiplicacaoNumerador() {
    return fatorMultiplicacaoNumerador;
  }

  public void setFatorMultiplicacaoNumerador(String fatorMultiplicacaoNumerador) {
    this.fatorMultiplicacaoNumerador = fatorMultiplicacaoNumerador;
  }

  public ResumoTO fatorMultiplicacaoDenominador(String fatorMultiplicacaoDenominador) {
    this.fatorMultiplicacaoDenominador = fatorMultiplicacaoDenominador;
    return this;
  }

  /**
   * Get fatorMultiplicacaoDenominador
   * @return fatorMultiplicacaoDenominador
  **/
  @ApiModelProperty(value = "")


  public String getFatorMultiplicacaoDenominador() {
    return fatorMultiplicacaoDenominador;
  }

  public void setFatorMultiplicacaoDenominador(String fatorMultiplicacaoDenominador) {
    this.fatorMultiplicacaoDenominador = fatorMultiplicacaoDenominador;
  }

  public ResumoTO fatorMultiplicacaoSalarioBeneficios(String fatorMultiplicacaoSalarioBeneficios) {
    this.fatorMultiplicacaoSalarioBeneficios = fatorMultiplicacaoSalarioBeneficios;
    return this;
  }

  /**
   * Get fatorMultiplicacaoSalarioBeneficios
   * @return fatorMultiplicacaoSalarioBeneficios
  **/
  @ApiModelProperty(value = "")


  public String getFatorMultiplicacaoSalarioBeneficios() {
    return fatorMultiplicacaoSalarioBeneficios;
  }

  public void setFatorMultiplicacaoSalarioBeneficios(String fatorMultiplicacaoSalarioBeneficios) {
    this.fatorMultiplicacaoSalarioBeneficios = fatorMultiplicacaoSalarioBeneficios;
  }

  public ResumoTO numeroDependentes(String numeroDependentes) {
    this.numeroDependentes = numeroDependentes;
    return this;
  }

  /**
   * Get numeroDependentes
   * @return numeroDependentes
  **/
  @ApiModelProperty(value = "")


  public String getNumeroDependentes() {
    return numeroDependentes;
  }

  public void setNumeroDependentes(String numeroDependentes) {
    this.numeroDependentes = numeroDependentes;
  }

  public ResumoTO exibirDetalheObservacao(Boolean exibirDetalheObservacao) {
    this.exibirDetalheObservacao = exibirDetalheObservacao;
    return this;
  }

  /**
   * Get exibirDetalheObservacao
   * @return exibirDetalheObservacao
  **/
  @ApiModelProperty(value = "")


  public Boolean isExibirDetalheObservacao() {
    return exibirDetalheObservacao;
  }

  public void setExibirDetalheObservacao(Boolean exibirDetalheObservacao) {
    this.exibirDetalheObservacao = exibirDetalheObservacao;
  }

  public ResumoTO rendaMensalInicialSemCoeficiente(String rendaMensalInicialSemCoeficiente) {
    this.rendaMensalInicialSemCoeficiente = rendaMensalInicialSemCoeficiente;
    return this;
  }

  /**
   * Get rendaMensalInicialSemCoeficiente
   * @return rendaMensalInicialSemCoeficiente
  **/
  @ApiModelProperty(value = "")


  public String getRendaMensalInicialSemCoeficiente() {
    return rendaMensalInicialSemCoeficiente;
  }

  public void setRendaMensalInicialSemCoeficiente(String rendaMensalInicialSemCoeficiente) {
    this.rendaMensalInicialSemCoeficiente = rendaMensalInicialSemCoeficiente;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ResumoTO resumoTO = (ResumoTO) o;
    return Objects.equals(this.tempoContribuicao, resumoTO.tempoContribuicao) &&
        Objects.equals(this.valorSalarioAtividade, resumoTO.valorSalarioAtividade) &&
        Objects.equals(this.quantidadeSalAtiv, resumoTO.quantidadeSalAtiv) &&
        Objects.equals(this.salarioDeBeneficio, resumoTO.salarioDeBeneficio) &&
        Objects.equals(this.formulaSalarioDeBeneficio, resumoTO.formulaSalarioDeBeneficio) &&
        Objects.equals(this.imagemFormulaSalarioBeneficio, resumoTO.imagemFormulaSalarioBeneficio) &&
        Objects.equals(this.somaSalarioDeBeneficio, resumoTO.somaSalarioDeBeneficio) &&
        Objects.equals(this.rendaMensalInicial, resumoTO.rendaMensalInicial) &&
        Objects.equals(this.exibeRendaMensalInicial, resumoTO.exibeRendaMensalInicial) &&
        Objects.equals(this.coeficiente, resumoTO.coeficiente) &&
        Objects.equals(this.tipoResumo, resumoTO.tipoResumo) &&
        Objects.equals(this.fator, resumoTO.fator) &&
        Objects.equals(this.conVlSBAtiv, resumoTO.conVlSBAtiv) &&
        Objects.equals(this.complementoFormulaSalarioDeBeneficio, resumoTO.complementoFormulaSalarioDeBeneficio) &&
        Objects.equals(this.expectativaVida, resumoTO.expectativaVida) &&
        Objects.equals(this.idade, resumoTO.idade) &&
        Objects.equals(this.mediaFinalContribuicao, resumoTO.mediaFinalContribuicao) &&
        Objects.equals(this.diaAdicionalContrib, resumoTO.diaAdicionalContrib) &&
        Objects.equals(this.mesAdicionalContrib, resumoTO.mesAdicionalContrib) &&
        Objects.equals(this.anoAdicionalContrib, resumoTO.anoAdicionalContrib) &&
        Objects.equals(this.calculoFatorPrevidenciario, resumoTO.calculoFatorPrevidenciario) &&
        Objects.equals(this.aliquota, resumoTO.aliquota) &&
        Objects.equals(this.numeroMesesAposPublicacaoLei, resumoTO.numeroMesesAposPublicacaoLei) &&
        Objects.equals(this.somatorioSalariosCorrigidos, resumoTO.somatorioSalariosCorrigidos) &&
        Objects.equals(this.fatorMultiplicacaoNumerador, resumoTO.fatorMultiplicacaoNumerador) &&
        Objects.equals(this.fatorMultiplicacaoDenominador, resumoTO.fatorMultiplicacaoDenominador) &&
        Objects.equals(this.fatorMultiplicacaoSalarioBeneficios, resumoTO.fatorMultiplicacaoSalarioBeneficios) &&
        Objects.equals(this.numeroDependentes, resumoTO.numeroDependentes) &&
        Objects.equals(this.exibirDetalheObservacao, resumoTO.exibirDetalheObservacao) &&
        Objects.equals(this.rendaMensalInicialSemCoeficiente, resumoTO.rendaMensalInicialSemCoeficiente);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tempoContribuicao, valorSalarioAtividade, quantidadeSalAtiv, salarioDeBeneficio, formulaSalarioDeBeneficio, imagemFormulaSalarioBeneficio, somaSalarioDeBeneficio, rendaMensalInicial, exibeRendaMensalInicial, coeficiente, tipoResumo, fator, conVlSBAtiv, complementoFormulaSalarioDeBeneficio, expectativaVida, idade, mediaFinalContribuicao, diaAdicionalContrib, mesAdicionalContrib, anoAdicionalContrib, calculoFatorPrevidenciario, aliquota, numeroMesesAposPublicacaoLei, somatorioSalariosCorrigidos, fatorMultiplicacaoNumerador, fatorMultiplicacaoDenominador, fatorMultiplicacaoSalarioBeneficios, numeroDependentes, exibirDetalheObservacao, rendaMensalInicialSemCoeficiente);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResumoTO {\n");
    
    sb.append("    tempoContribuicao: ").append(toIndentedString(tempoContribuicao)).append("\n");
    sb.append("    valorSalarioAtividade: ").append(toIndentedString(valorSalarioAtividade)).append("\n");
    sb.append("    quantidadeSalAtiv: ").append(toIndentedString(quantidadeSalAtiv)).append("\n");
    sb.append("    salarioDeBeneficio: ").append(toIndentedString(salarioDeBeneficio)).append("\n");
    sb.append("    formulaSalarioDeBeneficio: ").append(toIndentedString(formulaSalarioDeBeneficio)).append("\n");
    sb.append("    imagemFormulaSalarioBeneficio: ").append(toIndentedString(imagemFormulaSalarioBeneficio)).append("\n");
    sb.append("    somaSalarioDeBeneficio: ").append(toIndentedString(somaSalarioDeBeneficio)).append("\n");
    sb.append("    rendaMensalInicial: ").append(toIndentedString(rendaMensalInicial)).append("\n");
    sb.append("    exibeRendaMensalInicial: ").append(toIndentedString(exibeRendaMensalInicial)).append("\n");
    sb.append("    coeficiente: ").append(toIndentedString(coeficiente)).append("\n");
    sb.append("    tipoResumo: ").append(toIndentedString(tipoResumo)).append("\n");
    sb.append("    fator: ").append(toIndentedString(fator)).append("\n");
    sb.append("    conVlSBAtiv: ").append(toIndentedString(conVlSBAtiv)).append("\n");
    sb.append("    complementoFormulaSalarioDeBeneficio: ").append(toIndentedString(complementoFormulaSalarioDeBeneficio)).append("\n");
    sb.append("    expectativaVida: ").append(toIndentedString(expectativaVida)).append("\n");
    sb.append("    idade: ").append(toIndentedString(idade)).append("\n");
    sb.append("    mediaFinalContribuicao: ").append(toIndentedString(mediaFinalContribuicao)).append("\n");
    sb.append("    diaAdicionalContrib: ").append(toIndentedString(diaAdicionalContrib)).append("\n");
    sb.append("    mesAdicionalContrib: ").append(toIndentedString(mesAdicionalContrib)).append("\n");
    sb.append("    anoAdicionalContrib: ").append(toIndentedString(anoAdicionalContrib)).append("\n");
    sb.append("    calculoFatorPrevidenciario: ").append(toIndentedString(calculoFatorPrevidenciario)).append("\n");
    sb.append("    aliquota: ").append(toIndentedString(aliquota)).append("\n");
    sb.append("    numeroMesesAposPublicacaoLei: ").append(toIndentedString(numeroMesesAposPublicacaoLei)).append("\n");
    sb.append("    somatorioSalariosCorrigidos: ").append(toIndentedString(somatorioSalariosCorrigidos)).append("\n");
    sb.append("    fatorMultiplicacaoNumerador: ").append(toIndentedString(fatorMultiplicacaoNumerador)).append("\n");
    sb.append("    fatorMultiplicacaoDenominador: ").append(toIndentedString(fatorMultiplicacaoDenominador)).append("\n");
    sb.append("    fatorMultiplicacaoSalarioBeneficios: ").append(toIndentedString(fatorMultiplicacaoSalarioBeneficios)).append("\n");
    sb.append("    numeroDependentes: ").append(toIndentedString(numeroDependentes)).append("\n");
    sb.append("    exibirDetalheObservacao: ").append(toIndentedString(exibirDetalheObservacao)).append("\n");
    sb.append("    rendaMensalInicialSemCoeficiente: ").append(toIndentedString(rendaMensalInicialSemCoeficiente)).append("\n");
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

