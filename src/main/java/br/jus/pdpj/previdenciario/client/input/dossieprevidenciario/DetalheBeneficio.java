package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * DetalheBeneficio
 */
@Validated
 


public class DetalheBeneficio   {
	
  @JsonProperty("indiceBeneficio")
  private Integer indiceBeneficio = null;

  @JsonProperty("numero")
  private String numero = null;

  @JsonProperty("especie")
  private String especie = null;

  @JsonProperty("codigoEspecie")
  private Integer codigoEspecie = null;

  @JsonProperty("situacao")
  private String situacao = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicio")
  private Date dataInicio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataCessacao")
  private Date dataCessacao = null;

  @JsonProperty("valorRendaReajustadaMesAtual")
  private Double valorRendaReajustadaMesAtual = null;

  @JsonProperty("valorMensalidadeReajustadaPaga")
  private Double valorMensalidadeReajustadaPaga = null;

  @JsonProperty("indicaDCA")
  private Boolean indicaDCA = null;

  @JsonProperty("valorSalarioBeneficio")
  private Double valorSalarioBeneficio = null;

  @JsonProperty("descricaoDoDiagnostico")
  private String descricaoDoDiagnostico = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicioPagamento")
  private Date dataInicioPagamento = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicioIncapacidade")
  private Date dataInicioIncapacidade = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicioDoenca")
  private Date dataInicioDoenca = null;

  @JsonProperty("codigoMotivoCessacao")
  private Integer codigoMotivoCessacao = null;

  @JsonProperty("codigoMotivoSuspensao")
  private Integer codigoMotivoSuspensao = null;

  @JsonProperty("codigoTipoDespacho")
  private Integer codigoTipoDespacho = null;

  @JsonProperty("descricaoTipoDespacho")
  private String descricaoTipoDespacho = null;

  @JsonProperty("codigoMotivoDespacho")
  private Integer codigoMotivoDespacho = null;

  @JsonProperty("descricaoMotivoDespacho")
  private String descricaoMotivoDespacho = null;

  @JsonProperty("codigoFormaFiliacao")
  private Integer codigoFormaFiliacao = null;

  @JsonProperty("descricaoFormaFiliacao")
  private String descricaoFormaFiliacao = null;

  @JsonProperty("idRamoAtividade")
  private Integer idRamoAtividade = null;

  @JsonProperty("descricaoRamoAtividade")
  private String descricaoRamoAtividade = null;

  @JsonProperty("codigoTipoSegurado")
  private Integer codigoTipoSegurado = null;

  @JsonProperty("descricaoTipoSegurado")
  private String descricaoTipoSegurado = null;

  @JsonProperty("codigoTipoMeioPagamento")
  private Integer codigoTipoMeioPagamento = null;

  @JsonProperty("descricaoTipoMeioPagamento")
  private String descricaoTipoMeioPagamento = null;

  @JsonProperty("numeroContaCorrente")
  private String numeroContaCorrente = null;

  @JsonProperty("inAcordoInternacional")
  private Boolean inAcordoInternacional = null;

  @JsonProperty("valorAposentadoriaBase")
  private Double valorAposentadoriaBase = null;

  @JsonProperty("valorRendaMensalInicial")
  private Double valorRendaMensalInicial = null;

  @JsonProperty("inRMIInformadaPeloPosto")
  private Boolean inRMIInformadaPeloPosto = null;

  @JsonProperty("valorMaisVantajosoPorAcidenteTrabalho")
  private Double valorMaisVantajosoPorAcidenteTrabalho = null;

  @JsonProperty("valorAposentadoriaReajustadaMesAtual")
  private Double valorAposentadoriaReajustadaMesAtual = null;
  
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataCompetenciaCalculo")
  private Date dataCompetenciaCalculo = null;

  @JsonProperty("taxaAcrescimoRMI")
  private Integer taxaAcrescimoRMI = null;

  @JsonProperty("nuGruposContribuintes")
  private Integer nuGruposContribuintes = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataDespachoBeneficio")
  private Date dataDespachoBeneficio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataAcidenteDesligamento")
  private Date dataAcidenteDesligamento = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataEntradaRequerimento")
  private Date dataEntradaRequerimento = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataRegularizacaoDocumentacao")
  private Date dataRegularizacaoDocumentacao = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataObitoReclusao")
  private Date dataObitoReclusao = null;

  @JsonProperty("nuSequencialTitular")
  private Integer nuSequencialTitular = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataProcessoIndeferido")
  private Date dataProcessoIndeferido = null;

  @JsonProperty("codigoMotivoIndeferimento")
  private Integer codigoMotivoIndeferimento = null;

  @JsonProperty("descricaoMotivoIndeferimento")
  private String descricaoMotivoIndeferimento = null;

  @JsonProperty("codigoMotivoIndeferimento2")
  private Integer codigoMotivoIndeferimento2 = null;

  @JsonProperty("descricaoMotivoIndeferimento2")
  private String descricaoMotivoIndeferimento2 = null;

  @JsonProperty("codigoDesistencia")
  private Integer codigoDesistencia = null;

  @JsonProperty("descricaoDesistencia")
  private String descricaoDesistencia = null;

  @JsonProperty("nuOLConcessao")
  private Integer nuOLConcessao = null;

  @JsonProperty("nuOLManutencao")
  private Integer nuOLManutencao = null;

  @JsonProperty("nuNit")
  private Long nuNit = null;

  @JsonProperty("nuNitDV")
  private Integer nuNitDV = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataUltimaAlteracao")
  private Date dataUltimaAlteracao = null;

  @JsonProperty("codigoTipoRepresentanteLegal")
  private Integer codigoTipoRepresentanteLegal = null;

  @JsonProperty("descricaoTipoRepresentanteLegal")
  private String descricaoTipoRepresentanteLegal = null;

  @JsonProperty("nomeRepresentante")
  private String nomeRepresentante = null;

  @JsonProperty("nomeMaeRepresentante")
  private String nomeMaeRepresentante = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataTermoGuarda")
  private Date dataTermoGuarda = null;

  @JsonProperty("nuNitRepresentante")
  private Long nuNitRepresentante = null;

  @JsonProperty("nuNitDVRepresentante")
  private Integer nuNitDVRepresentante = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataNascimentoRepresentante")
  private Date dataNascimentoRepresentante = null;

  @JsonProperty("inBeneficioPendente")
  private Integer inBeneficioPendente = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicioBeneficioAnterior")
  private Date dataInicioBeneficioAnterior = null;

  public DetalheBeneficio indiceBeneficio(Integer indiceBeneficio) {
    this.indiceBeneficio = indiceBeneficio;
    return this;
  }

  /**
   * Get indiceBeneficio
   * @return indiceBeneficio
  **/
  @ApiModelProperty(value = "")


  public Integer getIndiceBeneficio() {
    return indiceBeneficio;
  }

  public void setIndiceBeneficio(Integer indiceBeneficio) {
    this.indiceBeneficio = indiceBeneficio;
  }

  public DetalheBeneficio numero(String numero) {
    this.numero = numero;
    return this;
  }

  /**
   * Get numero
   * @return numero
  **/
  @ApiModelProperty(value = "")


  public String getNumero() {
    return numero;
  }

  public void setNumero(String numero) {
    this.numero = numero;
  }

  public DetalheBeneficio especie(String especie) {
    this.especie = especie;
    return this;
  }

  /**
   * Get especie
   * @return especie
  **/
  @ApiModelProperty(value = "")


  public String getEspecie() {
    return especie;
  }

  public void setEspecie(String especie) {
    this.especie = especie;
  }

  public DetalheBeneficio codigoEspecie(Integer codigoEspecie) {
    this.codigoEspecie = codigoEspecie;
    return this;
  }

  /**
   * Get codigoEspecie
   * @return codigoEspecie
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoEspecie() {
    return codigoEspecie;
  }

  public void setCodigoEspecie(Integer codigoEspecie) {
    this.codigoEspecie = codigoEspecie;
  }

  public DetalheBeneficio situacao(String situacao) {
    this.situacao = situacao;
    return this;
  }

  /**
   * Get situacao
   * @return situacao
  **/
  @ApiModelProperty(value = "")


  public String getSituacao() {
    return situacao;
  }

  public void setSituacao(String situacao) {
    this.situacao = situacao;
  }

  public DetalheBeneficio dataInicio(Date dataInicio) {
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

  public DetalheBeneficio dataCessacao(Date dataCessacao) {
    this.dataCessacao = dataCessacao;
    return this;
  }

  /**
   * Get dataCessacao
   * @return dataCessacao
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataCessacao() {
    return dataCessacao;
  }

  public void setDataCessacao(Date dataCessacao) {
    this.dataCessacao = dataCessacao;
  }

  public DetalheBeneficio valorRendaReajustadaMesAtual(Double valorRendaReajustadaMesAtual) {
    this.valorRendaReajustadaMesAtual = valorRendaReajustadaMesAtual;
    return this;
  }

  /**
   * Get valorRendaReajustadaMesAtual
   * @return valorRendaReajustadaMesAtual
  **/
  @ApiModelProperty(value = "")


  public Double getValorRendaReajustadaMesAtual() {
    return valorRendaReajustadaMesAtual;
  }

  public void setValorRendaReajustadaMesAtual(Double valorRendaReajustadaMesAtual) {
    this.valorRendaReajustadaMesAtual = valorRendaReajustadaMesAtual;
  }

  public DetalheBeneficio valorMensalidadeReajustadaPaga(Double valorMensalidadeReajustadaPaga) {
    this.valorMensalidadeReajustadaPaga = valorMensalidadeReajustadaPaga;
    return this;
  }

  /**
   * Get valorMensalidadeReajustadaPaga
   * @return valorMensalidadeReajustadaPaga
  **/
  @ApiModelProperty(value = "")


  public Double getValorMensalidadeReajustadaPaga() {
    return valorMensalidadeReajustadaPaga;
  }

  public void setValorMensalidadeReajustadaPaga(Double valorMensalidadeReajustadaPaga) {
    this.valorMensalidadeReajustadaPaga = valorMensalidadeReajustadaPaga;
  }

  public DetalheBeneficio indicaDCA(Boolean indicaDCA) {
    this.indicaDCA = indicaDCA;
    return this;
  }

  /**
   * Get indicaDCA
   * @return indicaDCA
  **/
  @ApiModelProperty(value = "")


  public Boolean isIndicaDCA() {
    return indicaDCA;
  }

  public Boolean getIndicaDCA() {
	return indicaDCA;
}

public void setIndicaDCA(Boolean indicaDCA) {
    this.indicaDCA = indicaDCA;
  }

  public DetalheBeneficio valorSalarioBeneficio(Double valorSalarioBeneficio) {
    this.valorSalarioBeneficio = valorSalarioBeneficio;
    return this;
  }

  /**
   * Get valorSalarioBeneficio
   * @return valorSalarioBeneficio
  **/
  @ApiModelProperty(value = "")


  public Double getValorSalarioBeneficio() {
    return valorSalarioBeneficio;
  }

  public void setValorSalarioBeneficio(Double valorSalarioBeneficio) {
    this.valorSalarioBeneficio = valorSalarioBeneficio;
  }

  public DetalheBeneficio descricaoDoDiagnostico(String descricaoDoDiagnostico) {
    this.descricaoDoDiagnostico = descricaoDoDiagnostico;
    return this;
  }

  /**
   * Get descricaoDoDiagnostico
   * @return descricaoDoDiagnostico
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoDoDiagnostico() {
    return descricaoDoDiagnostico;
  }

  public void setDescricaoDoDiagnostico(String descricaoDoDiagnostico) {
    this.descricaoDoDiagnostico = descricaoDoDiagnostico;
  }

  public DetalheBeneficio dataInicioPagamento(Date dataInicioPagamento) {
    this.dataInicioPagamento = dataInicioPagamento;
    return this;
  }

  /**
   * Get dataInicioPagamento
   * @return dataInicioPagamento
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataInicioPagamento() {
    return dataInicioPagamento;
  }

  public void setDataInicioPagamento(Date dataInicioPagamento) {
    this.dataInicioPagamento = dataInicioPagamento;
  }

  public DetalheBeneficio dataInicioIncapacidade(Date dataInicioIncapacidade) {
    this.dataInicioIncapacidade = dataInicioIncapacidade;
    return this;
  }

  /**
   * Get dataInicioIncapacidade
   * @return dataInicioIncapacidade
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataInicioIncapacidade() {
    return dataInicioIncapacidade;
  }

  public void setDataInicioIncapacidade(Date dataInicioIncapacidade) {
    this.dataInicioIncapacidade = dataInicioIncapacidade;
  }

  public DetalheBeneficio dataInicioDoenca(Date dataInicioDoenca) {
    this.dataInicioDoenca = dataInicioDoenca;
    return this;
  }

  /**
   * Get dataInicioDoenca
   * @return dataInicioDoenca
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataInicioDoenca() {
    return dataInicioDoenca;
  }

  public void setDataInicioDoenca(Date dataInicioDoenca) {
    this.dataInicioDoenca = dataInicioDoenca;
  }

  public DetalheBeneficio codigoMotivoCessacao(Integer codigoMotivoCessacao) {
    this.codigoMotivoCessacao = codigoMotivoCessacao;
    return this;
  }

  /**
   * Get codigoMotivoCessacao
   * @return codigoMotivoCessacao
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoMotivoCessacao() {
    return codigoMotivoCessacao;
  }

  public void setCodigoMotivoCessacao(Integer codigoMotivoCessacao) {
    this.codigoMotivoCessacao = codigoMotivoCessacao;
  }

  public DetalheBeneficio codigoMotivoSuspensao(Integer codigoMotivoSuspensao) {
    this.codigoMotivoSuspensao = codigoMotivoSuspensao;
    return this;
  }

  /**
   * Get codigoMotivoSuspensao
   * @return codigoMotivoSuspensao
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoMotivoSuspensao() {
    return codigoMotivoSuspensao;
  }

  public void setCodigoMotivoSuspensao(Integer codigoMotivoSuspensao) {
    this.codigoMotivoSuspensao = codigoMotivoSuspensao;
  }

  public DetalheBeneficio codigoTipoDespacho(Integer codigoTipoDespacho) {
    this.codigoTipoDespacho = codigoTipoDespacho;
    return this;
  }

  /**
   * Get codigoTipoDespacho
   * @return codigoTipoDespacho
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoTipoDespacho() {
    return codigoTipoDespacho;
  }

  public void setCodigoTipoDespacho(Integer codigoTipoDespacho) {
    this.codigoTipoDespacho = codigoTipoDespacho;
  }

  public DetalheBeneficio descricaoTipoDespacho(String descricaoTipoDespacho) {
    this.descricaoTipoDespacho = descricaoTipoDespacho;
    return this;
  }

  /**
   * Get descricaoTipoDespacho
   * @return descricaoTipoDespacho
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoTipoDespacho() {
    return descricaoTipoDespacho;
  }

  public void setDescricaoTipoDespacho(String descricaoTipoDespacho) {
    this.descricaoTipoDespacho = descricaoTipoDespacho;
  }

  public DetalheBeneficio codigoMotivoDespacho(Integer codigoMotivoDespacho) {
    this.codigoMotivoDespacho = codigoMotivoDespacho;
    return this;
  }

  /**
   * Get codigoMotivoDespacho
   * @return codigoMotivoDespacho
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoMotivoDespacho() {
    return codigoMotivoDespacho;
  }

  public void setCodigoMotivoDespacho(Integer codigoMotivoDespacho) {
    this.codigoMotivoDespacho = codigoMotivoDespacho;
  }

  public DetalheBeneficio descricaoMotivoDespacho(String descricaoMotivoDespacho) {
    this.descricaoMotivoDespacho = descricaoMotivoDespacho;
    return this;
  }

  /**
   * Get descricaoMotivoDespacho
   * @return descricaoMotivoDespacho
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoMotivoDespacho() {
    return descricaoMotivoDespacho;
  }

  public void setDescricaoMotivoDespacho(String descricaoMotivoDespacho) {
    this.descricaoMotivoDespacho = descricaoMotivoDespacho;
  }

  public DetalheBeneficio codigoFormaFiliacao(Integer codigoFormaFiliacao) {
    this.codigoFormaFiliacao = codigoFormaFiliacao;
    return this;
  }

  /**
   * Get codigoFormaFiliacao
   * @return codigoFormaFiliacao
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoFormaFiliacao() {
    return codigoFormaFiliacao;
  }

  public void setCodigoFormaFiliacao(Integer codigoFormaFiliacao) {
    this.codigoFormaFiliacao = codigoFormaFiliacao;
  }

  public DetalheBeneficio descricaoFormaFiliacao(String descricaoFormaFiliacao) {
    this.descricaoFormaFiliacao = descricaoFormaFiliacao;
    return this;
  }

  /**
   * Get descricaoFormaFiliacao
   * @return descricaoFormaFiliacao
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoFormaFiliacao() {
    return descricaoFormaFiliacao;
  }

  public void setDescricaoFormaFiliacao(String descricaoFormaFiliacao) {
    this.descricaoFormaFiliacao = descricaoFormaFiliacao;
  }

  public DetalheBeneficio idRamoAtividade(Integer idRamoAtividade) {
    this.idRamoAtividade = idRamoAtividade;
    return this;
  }

  /**
   * Get idRamoAtividade
   * @return idRamoAtividade
  **/
  @ApiModelProperty(value = "")


  public Integer getIdRamoAtividade() {
    return idRamoAtividade;
  }

  public void setIdRamoAtividade(Integer idRamoAtividade) {
    this.idRamoAtividade = idRamoAtividade;
  }

  public DetalheBeneficio descricaoRamoAtividade(String descricaoRamoAtividade) {
    this.descricaoRamoAtividade = descricaoRamoAtividade;
    return this;
  }

  /**
   * Get descricaoRamoAtividade
   * @return descricaoRamoAtividade
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoRamoAtividade() {
    return descricaoRamoAtividade;
  }

  public void setDescricaoRamoAtividade(String descricaoRamoAtividade) {
    this.descricaoRamoAtividade = descricaoRamoAtividade;
  }

  public DetalheBeneficio codigoTipoSegurado(Integer codigoTipoSegurado) {
    this.codigoTipoSegurado = codigoTipoSegurado;
    return this;
  }

  /**
   * Get codigoTipoSegurado
   * @return codigoTipoSegurado
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoTipoSegurado() {
    return codigoTipoSegurado;
  }

  public void setCodigoTipoSegurado(Integer codigoTipoSegurado) {
    this.codigoTipoSegurado = codigoTipoSegurado;
  }

  public DetalheBeneficio descricaoTipoSegurado(String descricaoTipoSegurado) {
    this.descricaoTipoSegurado = descricaoTipoSegurado;
    return this;
  }

  /**
   * Get descricaoTipoSegurado
   * @return descricaoTipoSegurado
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoTipoSegurado() {
    return descricaoTipoSegurado;
  }

  public void setDescricaoTipoSegurado(String descricaoTipoSegurado) {
    this.descricaoTipoSegurado = descricaoTipoSegurado;
  }

  public DetalheBeneficio codigoTipoMeioPagamento(Integer codigoTipoMeioPagamento) {
    this.codigoTipoMeioPagamento = codigoTipoMeioPagamento;
    return this;
  }

  /**
   * Get codigoTipoMeioPagamento
   * @return codigoTipoMeioPagamento
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoTipoMeioPagamento() {
    return codigoTipoMeioPagamento;
  }

  public void setCodigoTipoMeioPagamento(Integer codigoTipoMeioPagamento) {
    this.codigoTipoMeioPagamento = codigoTipoMeioPagamento;
  }

  public DetalheBeneficio descricaoTipoMeioPagamento(String descricaoTipoMeioPagamento) {
    this.descricaoTipoMeioPagamento = descricaoTipoMeioPagamento;
    return this;
  }

  /**
   * Get descricaoTipoMeioPagamento
   * @return descricaoTipoMeioPagamento
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoTipoMeioPagamento() {
    return descricaoTipoMeioPagamento;
  }

  public void setDescricaoTipoMeioPagamento(String descricaoTipoMeioPagamento) {
    this.descricaoTipoMeioPagamento = descricaoTipoMeioPagamento;
  }

  public DetalheBeneficio numeroContaCorrente(String numeroContaCorrente) {
    this.numeroContaCorrente = numeroContaCorrente;
    return this;
  }

  /**
   * Get numeroContaCorrente
   * @return numeroContaCorrente
  **/
  @ApiModelProperty(value = "")


  public String getNumeroContaCorrente() {
    return numeroContaCorrente;
  }

  public void setNumeroContaCorrente(String numeroContaCorrente) {
    this.numeroContaCorrente = numeroContaCorrente;
  }

  public DetalheBeneficio inAcordoInternacional(Boolean inAcordoInternacional) {
    this.inAcordoInternacional = inAcordoInternacional;
    return this;
  }

  /**
   * Get inAcordoInternacional
   * @return inAcordoInternacional
  **/
  @ApiModelProperty(value = "")


  public Boolean isInAcordoInternacional() {
    return inAcordoInternacional;
  }

  public void setInAcordoInternacional(Boolean inAcordoInternacional) {
    this.inAcordoInternacional = inAcordoInternacional;
  }

  public DetalheBeneficio valorAposentadoriaBase(Double valorAposentadoriaBase) {
    this.valorAposentadoriaBase = valorAposentadoriaBase;
    return this;
  }

  /**
   * Get valorAposentadoriaBase
   * @return valorAposentadoriaBase
  **/
  @ApiModelProperty(value = "")


  public Double getValorAposentadoriaBase() {
    return valorAposentadoriaBase;
  }

  public void setValorAposentadoriaBase(Double valorAposentadoriaBase) {
    this.valorAposentadoriaBase = valorAposentadoriaBase;
  }

  public DetalheBeneficio valorRendaMensalInicial(Double valorRendaMensalInicial) {
    this.valorRendaMensalInicial = valorRendaMensalInicial;
    return this;
  }

  /**
   * Get valorRendaMensalInicial
   * @return valorRendaMensalInicial
  **/
  @ApiModelProperty(value = "")


  public Double getValorRendaMensalInicial() {
    return valorRendaMensalInicial;
  }

  public void setValorRendaMensalInicial(Double valorRendaMensalInicial) {
    this.valorRendaMensalInicial = valorRendaMensalInicial;
  }

  public DetalheBeneficio inRMIInformadaPeloPosto(Boolean inRMIInformadaPeloPosto) {
    this.inRMIInformadaPeloPosto = inRMIInformadaPeloPosto;
    return this;
  }

  /**
   * Get inRMIInformadaPeloPosto
   * @return inRMIInformadaPeloPosto
  **/
  @ApiModelProperty(value = "")


  public Boolean isInRMIInformadaPeloPosto() {
    return inRMIInformadaPeloPosto;
  }

  public void setInRMIInformadaPeloPosto(Boolean inRMIInformadaPeloPosto) {
    this.inRMIInformadaPeloPosto = inRMIInformadaPeloPosto;
  }

  public DetalheBeneficio valorMaisVantajosoPorAcidenteTrabalho(Double valorMaisVantajosoPorAcidenteTrabalho) {
    this.valorMaisVantajosoPorAcidenteTrabalho = valorMaisVantajosoPorAcidenteTrabalho;
    return this;
  }

  /**
   * Get valorMaisVantajosoPorAcidenteTrabalho
   * @return valorMaisVantajosoPorAcidenteTrabalho
  **/
  @ApiModelProperty(value = "")


  public Double getValorMaisVantajosoPorAcidenteTrabalho() {
    return valorMaisVantajosoPorAcidenteTrabalho;
  }

  public void setValorMaisVantajosoPorAcidenteTrabalho(Double valorMaisVantajosoPorAcidenteTrabalho) {
    this.valorMaisVantajosoPorAcidenteTrabalho = valorMaisVantajosoPorAcidenteTrabalho;
  }

  public DetalheBeneficio valorAposentadoriaReajustadaMesAtual(Double valorAposentadoriaReajustadaMesAtual) {
    this.valorAposentadoriaReajustadaMesAtual = valorAposentadoriaReajustadaMesAtual;
    return this;
  }

  /**
   * Get valorAposentadoriaReajustadaMesAtual
   * @return valorAposentadoriaReajustadaMesAtual
  **/
  @ApiModelProperty(value = "")


  public Double getValorAposentadoriaReajustadaMesAtual() {
    return valorAposentadoriaReajustadaMesAtual;
  }

  public void setValorAposentadoriaReajustadaMesAtual(Double valorAposentadoriaReajustadaMesAtual) {
    this.valorAposentadoriaReajustadaMesAtual = valorAposentadoriaReajustadaMesAtual;
  }

  public DetalheBeneficio dataCompetenciaCalculo(Date dataCompetenciaCalculo) {
    this.dataCompetenciaCalculo = dataCompetenciaCalculo;
    return this;
  }

  /**
   * Get dataCompetenciaCalculo
   * @return dataCompetenciaCalculo
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataCompetenciaCalculo() {
    return dataCompetenciaCalculo;
  }

  public void setDataCompetenciaCalculo(Date dataCompetenciaCalculo) {
    this.dataCompetenciaCalculo = dataCompetenciaCalculo;
  }

  public DetalheBeneficio taxaAcrescimoRMI(Integer taxaAcrescimoRMI) {
    this.taxaAcrescimoRMI = taxaAcrescimoRMI;
    return this;
  }

  /**
   * Get taxaAcrescimoRMI
   * @return taxaAcrescimoRMI
  **/
  @ApiModelProperty(value = "")


  public Integer getTaxaAcrescimoRMI() {
    return taxaAcrescimoRMI;
  }

  public void setTaxaAcrescimoRMI(Integer taxaAcrescimoRMI) {
    this.taxaAcrescimoRMI = taxaAcrescimoRMI;
  }

  public DetalheBeneficio nuGruposContribuintes(Integer nuGruposContribuintes) {
    this.nuGruposContribuintes = nuGruposContribuintes;
    return this;
  }

  /**
   * Get nuGruposContribuintes
   * @return nuGruposContribuintes
  **/
  @ApiModelProperty(value = "")


  public Integer getNuGruposContribuintes() {
    return nuGruposContribuintes;
  }

  public void setNuGruposContribuintes(Integer nuGruposContribuintes) {
    this.nuGruposContribuintes = nuGruposContribuintes;
  }

  public DetalheBeneficio dataDespachoBeneficio(Date dataDespachoBeneficio) {
    this.dataDespachoBeneficio = dataDespachoBeneficio;
    return this;
  }

  /**
   * Get dataDespachoBeneficio
   * @return dataDespachoBeneficio
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataDespachoBeneficio() {
    return dataDespachoBeneficio;
  }

  public void setDataDespachoBeneficio(Date dataDespachoBeneficio) {
    this.dataDespachoBeneficio = dataDespachoBeneficio;
  }

  public DetalheBeneficio dataAcidenteDesligamento(Date dataAcidenteDesligamento) {
    this.dataAcidenteDesligamento = dataAcidenteDesligamento;
    return this;
  }

  /**
   * Get dataAcidenteDesligamento
   * @return dataAcidenteDesligamento
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataAcidenteDesligamento() {
    return dataAcidenteDesligamento;
  }

  public void setDataAcidenteDesligamento(Date dataAcidenteDesligamento) {
    this.dataAcidenteDesligamento = dataAcidenteDesligamento;
  }

  public DetalheBeneficio dataEntradaRequerimento(Date dataEntradaRequerimento) {
    this.dataEntradaRequerimento = dataEntradaRequerimento;
    return this;
  }

  /**
   * Get dataEntradaRequerimento
   * @return dataEntradaRequerimento
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataEntradaRequerimento() {
    return dataEntradaRequerimento;
  }

  public void setDataEntradaRequerimento(Date dataEntradaRequerimento) {
    this.dataEntradaRequerimento = dataEntradaRequerimento;
  }

  public DetalheBeneficio dataRegularizacaoDocumentacao(Date dataRegularizacaoDocumentacao) {
    this.dataRegularizacaoDocumentacao = dataRegularizacaoDocumentacao;
    return this;
  }

  /**
   * Get dataRegularizacaoDocumentacao
   * @return dataRegularizacaoDocumentacao
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataRegularizacaoDocumentacao() {
    return dataRegularizacaoDocumentacao;
  }

  public void setDataRegularizacaoDocumentacao(Date dataRegularizacaoDocumentacao) {
    this.dataRegularizacaoDocumentacao = dataRegularizacaoDocumentacao;
  }

  public DetalheBeneficio dataObitoReclusao(Date dataObitoReclusao) {
    this.dataObitoReclusao = dataObitoReclusao;
    return this;
  }

  /**
   * Get dataObitoReclusao
   * @return dataObitoReclusao
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataObitoReclusao() {
    return dataObitoReclusao;
  }

  public void setDataObitoReclusao(Date dataObitoReclusao) {
    this.dataObitoReclusao = dataObitoReclusao;
  }

  public DetalheBeneficio nuSequencialTitular(Integer nuSequencialTitular) {
    this.nuSequencialTitular = nuSequencialTitular;
    return this;
  }

  /**
   * Get nuSequencialTitular
   * @return nuSequencialTitular
  **/
  @ApiModelProperty(value = "")


  public Integer getNuSequencialTitular() {
    return nuSequencialTitular;
  }

  public void setNuSequencialTitular(Integer nuSequencialTitular) {
    this.nuSequencialTitular = nuSequencialTitular;
  }

  public DetalheBeneficio dataProcessoIndeferido(Date dataProcessoIndeferido) {
    this.dataProcessoIndeferido = dataProcessoIndeferido;
    return this;
  }

  /**
   * Get dataProcessoIndeferido
   * @return dataProcessoIndeferido
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataProcessoIndeferido() {
    return dataProcessoIndeferido;
  }

  public void setDataProcessoIndeferido(Date dataProcessoIndeferido) {
    this.dataProcessoIndeferido = dataProcessoIndeferido;
  }

  public DetalheBeneficio codigoMotivoIndeferimento(Integer codigoMotivoIndeferimento) {
    this.codigoMotivoIndeferimento = codigoMotivoIndeferimento;
    return this;
  }

  /**
   * Get codigoMotivoIndeferimento
   * @return codigoMotivoIndeferimento
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoMotivoIndeferimento() {
    return codigoMotivoIndeferimento;
  }

  public void setCodigoMotivoIndeferimento(Integer codigoMotivoIndeferimento) {
    this.codigoMotivoIndeferimento = codigoMotivoIndeferimento;
  }

  public DetalheBeneficio descricaoMotivoIndeferimento(String descricaoMotivoIndeferimento) {
    this.descricaoMotivoIndeferimento = descricaoMotivoIndeferimento;
    return this;
  }

  /**
   * Get descricaoMotivoIndeferimento
   * @return descricaoMotivoIndeferimento
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoMotivoIndeferimento() {
    return descricaoMotivoIndeferimento;
  }

  public void setDescricaoMotivoIndeferimento(String descricaoMotivoIndeferimento) {
    this.descricaoMotivoIndeferimento = descricaoMotivoIndeferimento;
  }

  public DetalheBeneficio codigoMotivoIndeferimento2(Integer codigoMotivoIndeferimento2) {
    this.codigoMotivoIndeferimento2 = codigoMotivoIndeferimento2;
    return this;
  }

  /**
   * Get codigoMotivoIndeferimento2
   * @return codigoMotivoIndeferimento2
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoMotivoIndeferimento2() {
    return codigoMotivoIndeferimento2;
  }

  public void setCodigoMotivoIndeferimento2(Integer codigoMotivoIndeferimento2) {
    this.codigoMotivoIndeferimento2 = codigoMotivoIndeferimento2;
  }

  public DetalheBeneficio descricaoMotivoIndeferimento2(String descricaoMotivoIndeferimento2) {
    this.descricaoMotivoIndeferimento2 = descricaoMotivoIndeferimento2;
    return this;
  }

  /**
   * Get descricaoMotivoIndeferimento2
   * @return descricaoMotivoIndeferimento2
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoMotivoIndeferimento2() {
    return descricaoMotivoIndeferimento2;
  }

  public void setDescricaoMotivoIndeferimento2(String descricaoMotivoIndeferimento2) {
    this.descricaoMotivoIndeferimento2 = descricaoMotivoIndeferimento2;
  }

  public DetalheBeneficio codigoDesistencia(Integer codigoDesistencia) {
    this.codigoDesistencia = codigoDesistencia;
    return this;
  }

  /**
   * Get codigoDesistencia
   * @return codigoDesistencia
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoDesistencia() {
    return codigoDesistencia;
  }

  public void setCodigoDesistencia(Integer codigoDesistencia) {
    this.codigoDesistencia = codigoDesistencia;
  }

  public DetalheBeneficio descricaoDesistencia(String descricaoDesistencia) {
    this.descricaoDesistencia = descricaoDesistencia;
    return this;
  }

  /**
   * Get descricaoDesistencia
   * @return descricaoDesistencia
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoDesistencia() {
    return descricaoDesistencia;
  }

  public void setDescricaoDesistencia(String descricaoDesistencia) {
    this.descricaoDesistencia = descricaoDesistencia;
  }

  public DetalheBeneficio nuOLConcessao(Integer nuOLConcessao) {
    this.nuOLConcessao = nuOLConcessao;
    return this;
  }

  /**
   * Get nuOLConcessao
   * @return nuOLConcessao
  **/
  @ApiModelProperty(value = "")


  public Integer getNuOLConcessao() {
    return nuOLConcessao;
  }

  public void setNuOLConcessao(Integer nuOLConcessao) {
    this.nuOLConcessao = nuOLConcessao;
  }

  public DetalheBeneficio nuOLManutencao(Integer nuOLManutencao) {
    this.nuOLManutencao = nuOLManutencao;
    return this;
  }

  /**
   * Get nuOLManutencao
   * @return nuOLManutencao
  **/
  @ApiModelProperty(value = "")


  public Integer getNuOLManutencao() {
    return nuOLManutencao;
  }

  public void setNuOLManutencao(Integer nuOLManutencao) {
    this.nuOLManutencao = nuOLManutencao;
  }

  public DetalheBeneficio nuNit(Long nuNit) {
    this.nuNit = nuNit;
    return this;
  }

  /**
   * Get nuNit
   * @return nuNit
  **/
  @ApiModelProperty(value = "")


  public Long getNuNit() {
    return nuNit;
  }

  public void setNuNit(Long nuNit) {
    this.nuNit = nuNit;
  }

  public DetalheBeneficio nuNitDV(Integer nuNitDV) {
    this.nuNitDV = nuNitDV;
    return this;
  }

  /**
   * Get nuNitDV
   * @return nuNitDV
  **/
  @ApiModelProperty(value = "")


  public Integer getNuNitDV() {
    return nuNitDV;
  }

  public void setNuNitDV(Integer nuNitDV) {
    this.nuNitDV = nuNitDV;
  }

  public DetalheBeneficio dataUltimaAlteracao(Date dataUltimaAlteracao) {
    this.dataUltimaAlteracao = dataUltimaAlteracao;
    return this;
  }

  /**
   * Get dataUltimaAlteracao
   * @return dataUltimaAlteracao
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataUltimaAlteracao() {
    return dataUltimaAlteracao;
  }

  public void setDataUltimaAlteracao(Date dataUltimaAlteracao) {
    this.dataUltimaAlteracao = dataUltimaAlteracao;
  }

  public DetalheBeneficio codigoTipoRepresentanteLegal(Integer codigoTipoRepresentanteLegal) {
    this.codigoTipoRepresentanteLegal = codigoTipoRepresentanteLegal;
    return this;
  }

  /**
   * Get codigoTipoRepresentanteLegal
   * @return codigoTipoRepresentanteLegal
  **/
  @ApiModelProperty(value = "")


  public Integer getCodigoTipoRepresentanteLegal() {
    return codigoTipoRepresentanteLegal;
  }

  public void setCodigoTipoRepresentanteLegal(Integer codigoTipoRepresentanteLegal) {
    this.codigoTipoRepresentanteLegal = codigoTipoRepresentanteLegal;
  }

  public DetalheBeneficio descricaoTipoRepresentanteLegal(String descricaoTipoRepresentanteLegal) {
    this.descricaoTipoRepresentanteLegal = descricaoTipoRepresentanteLegal;
    return this;
  }

  /**
   * Get descricaoTipoRepresentanteLegal
   * @return descricaoTipoRepresentanteLegal
  **/
  @ApiModelProperty(value = "")


  public String getDescricaoTipoRepresentanteLegal() {
    return descricaoTipoRepresentanteLegal;
  }

  public void setDescricaoTipoRepresentanteLegal(String descricaoTipoRepresentanteLegal) {
    this.descricaoTipoRepresentanteLegal = descricaoTipoRepresentanteLegal;
  }

  public DetalheBeneficio nomeRepresentante(String nomeRepresentante) {
    this.nomeRepresentante = nomeRepresentante;
    return this;
  }

  /**
   * Get nomeRepresentante
   * @return nomeRepresentante
  **/
  @ApiModelProperty(value = "")


  public String getNomeRepresentante() {
    return nomeRepresentante;
  }

  public void setNomeRepresentante(String nomeRepresentante) {
    this.nomeRepresentante = nomeRepresentante;
  }

  public DetalheBeneficio nomeMaeRepresentante(String nomeMaeRepresentante) {
    this.nomeMaeRepresentante = nomeMaeRepresentante;
    return this;
  }

  /**
   * Get nomeMaeRepresentante
   * @return nomeMaeRepresentante
  **/
  @ApiModelProperty(value = "")


  public String getNomeMaeRepresentante() {
    return nomeMaeRepresentante;
  }

  public void setNomeMaeRepresentante(String nomeMaeRepresentante) {
    this.nomeMaeRepresentante = nomeMaeRepresentante;
  }

  public DetalheBeneficio dataTermoGuarda(Date dataTermoGuarda) {
    this.dataTermoGuarda = dataTermoGuarda;
    return this;
  }

  /**
   * Get dataTermoGuarda
   * @return dataTermoGuarda
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataTermoGuarda() {
    return dataTermoGuarda;
  }

  public void setDataTermoGuarda(Date dataTermoGuarda) {
    this.dataTermoGuarda = dataTermoGuarda;
  }

  public DetalheBeneficio nuNitRepresentante(Long nuNitRepresentante) {
    this.nuNitRepresentante = nuNitRepresentante;
    return this;
  }

  /**
   * Get nuNitRepresentante
   * @return nuNitRepresentante
  **/
  @ApiModelProperty(value = "")


  public Long getNuNitRepresentante() {
    return nuNitRepresentante;
  }

  public void setNuNitRepresentante(Long nuNitRepresentante) {
    this.nuNitRepresentante = nuNitRepresentante;
  }

  public DetalheBeneficio nuNitDVRepresentante(Integer nuNitDVRepresentante) {
    this.nuNitDVRepresentante = nuNitDVRepresentante;
    return this;
  }

  /**
   * Get nuNitDVRepresentante
   * @return nuNitDVRepresentante
  **/
  @ApiModelProperty(value = "")


  public Integer getNuNitDVRepresentante() {
    return nuNitDVRepresentante;
  }

  public void setNuNitDVRepresentante(Integer nuNitDVRepresentante) {
    this.nuNitDVRepresentante = nuNitDVRepresentante;
  }

  public DetalheBeneficio dataNascimentoRepresentante(Date dataNascimentoRepresentante) {
    this.dataNascimentoRepresentante = dataNascimentoRepresentante;
    return this;
  }

  /**
   * Get dataNascimentoRepresentante
   * @return dataNascimentoRepresentante
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataNascimentoRepresentante() {
    return dataNascimentoRepresentante;
  }

  public void setDataNascimentoRepresentante(Date dataNascimentoRepresentante) {
    this.dataNascimentoRepresentante = dataNascimentoRepresentante;
  }

  public DetalheBeneficio inBeneficioPendente(Integer inBeneficioPendente) {
    this.inBeneficioPendente = inBeneficioPendente;
    return this;
  }

  /**
   * Get inBeneficioPendente
   * @return inBeneficioPendente
  **/
  @ApiModelProperty(value = "")


  public Integer getInBeneficioPendente() {
    return inBeneficioPendente;
  }

  public void setInBeneficioPendente(Integer inBeneficioPendente) {
    this.inBeneficioPendente = inBeneficioPendente;
  }

  public DetalheBeneficio dataInicioBeneficioAnterior(Date dataInicioBeneficioAnterior) {
    this.dataInicioBeneficioAnterior = dataInicioBeneficioAnterior;
    return this;
  }

  /**
   * Get dataInicioBeneficioAnterior
   * @return dataInicioBeneficioAnterior
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataInicioBeneficioAnterior() {
    return dataInicioBeneficioAnterior;
  }

  public void setDataInicioBeneficioAnterior(Date dataInicioBeneficioAnterior) {
    this.dataInicioBeneficioAnterior = dataInicioBeneficioAnterior;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DetalheBeneficio detalheBeneficio = (DetalheBeneficio) o;
    return Objects.equals(this.indiceBeneficio, detalheBeneficio.indiceBeneficio) &&
        Objects.equals(this.numero, detalheBeneficio.numero) &&
        Objects.equals(this.especie, detalheBeneficio.especie) &&
        Objects.equals(this.codigoEspecie, detalheBeneficio.codigoEspecie) &&
        Objects.equals(this.situacao, detalheBeneficio.situacao) &&
        Objects.equals(this.dataInicio, detalheBeneficio.dataInicio) &&
        Objects.equals(this.dataCessacao, detalheBeneficio.dataCessacao) &&
        Objects.equals(this.valorRendaReajustadaMesAtual, detalheBeneficio.valorRendaReajustadaMesAtual) &&
        Objects.equals(this.valorMensalidadeReajustadaPaga, detalheBeneficio.valorMensalidadeReajustadaPaga) &&
        Objects.equals(this.indicaDCA, detalheBeneficio.indicaDCA) &&
        Objects.equals(this.valorSalarioBeneficio, detalheBeneficio.valorSalarioBeneficio) &&
        Objects.equals(this.descricaoDoDiagnostico, detalheBeneficio.descricaoDoDiagnostico) &&
        Objects.equals(this.dataInicioPagamento, detalheBeneficio.dataInicioPagamento) &&
        Objects.equals(this.dataInicioIncapacidade, detalheBeneficio.dataInicioIncapacidade) &&
        Objects.equals(this.dataInicioDoenca, detalheBeneficio.dataInicioDoenca) &&
        Objects.equals(this.codigoMotivoCessacao, detalheBeneficio.codigoMotivoCessacao) &&
        Objects.equals(this.codigoMotivoSuspensao, detalheBeneficio.codigoMotivoSuspensao) &&
        Objects.equals(this.codigoTipoDespacho, detalheBeneficio.codigoTipoDespacho) &&
        Objects.equals(this.descricaoTipoDespacho, detalheBeneficio.descricaoTipoDespacho) &&
        Objects.equals(this.codigoMotivoDespacho, detalheBeneficio.codigoMotivoDespacho) &&
        Objects.equals(this.descricaoMotivoDespacho, detalheBeneficio.descricaoMotivoDespacho) &&
        Objects.equals(this.codigoFormaFiliacao, detalheBeneficio.codigoFormaFiliacao) &&
        Objects.equals(this.descricaoFormaFiliacao, detalheBeneficio.descricaoFormaFiliacao) &&
        Objects.equals(this.idRamoAtividade, detalheBeneficio.idRamoAtividade) &&
        Objects.equals(this.descricaoRamoAtividade, detalheBeneficio.descricaoRamoAtividade) &&
        Objects.equals(this.codigoTipoSegurado, detalheBeneficio.codigoTipoSegurado) &&
        Objects.equals(this.descricaoTipoSegurado, detalheBeneficio.descricaoTipoSegurado) &&
        Objects.equals(this.codigoTipoMeioPagamento, detalheBeneficio.codigoTipoMeioPagamento) &&
        Objects.equals(this.descricaoTipoMeioPagamento, detalheBeneficio.descricaoTipoMeioPagamento) &&
        Objects.equals(this.numeroContaCorrente, detalheBeneficio.numeroContaCorrente) &&
        Objects.equals(this.inAcordoInternacional, detalheBeneficio.inAcordoInternacional) &&
        Objects.equals(this.valorAposentadoriaBase, detalheBeneficio.valorAposentadoriaBase) &&
        Objects.equals(this.valorRendaMensalInicial, detalheBeneficio.valorRendaMensalInicial) &&
        Objects.equals(this.inRMIInformadaPeloPosto, detalheBeneficio.inRMIInformadaPeloPosto) &&
        Objects.equals(this.valorMaisVantajosoPorAcidenteTrabalho, detalheBeneficio.valorMaisVantajosoPorAcidenteTrabalho) &&
        Objects.equals(this.valorAposentadoriaReajustadaMesAtual, detalheBeneficio.valorAposentadoriaReajustadaMesAtual) &&
        Objects.equals(this.dataCompetenciaCalculo, detalheBeneficio.dataCompetenciaCalculo) &&
        Objects.equals(this.taxaAcrescimoRMI, detalheBeneficio.taxaAcrescimoRMI) &&
        Objects.equals(this.nuGruposContribuintes, detalheBeneficio.nuGruposContribuintes) &&
        Objects.equals(this.dataDespachoBeneficio, detalheBeneficio.dataDespachoBeneficio) &&
        Objects.equals(this.dataAcidenteDesligamento, detalheBeneficio.dataAcidenteDesligamento) &&
        Objects.equals(this.dataEntradaRequerimento, detalheBeneficio.dataEntradaRequerimento) &&
        Objects.equals(this.dataRegularizacaoDocumentacao, detalheBeneficio.dataRegularizacaoDocumentacao) &&
        Objects.equals(this.dataObitoReclusao, detalheBeneficio.dataObitoReclusao) &&
        Objects.equals(this.nuSequencialTitular, detalheBeneficio.nuSequencialTitular) &&
        Objects.equals(this.dataProcessoIndeferido, detalheBeneficio.dataProcessoIndeferido) &&
        Objects.equals(this.codigoMotivoIndeferimento, detalheBeneficio.codigoMotivoIndeferimento) &&
        Objects.equals(this.descricaoMotivoIndeferimento, detalheBeneficio.descricaoMotivoIndeferimento) &&
        Objects.equals(this.codigoMotivoIndeferimento2, detalheBeneficio.codigoMotivoIndeferimento2) &&
        Objects.equals(this.descricaoMotivoIndeferimento2, detalheBeneficio.descricaoMotivoIndeferimento2) &&
        Objects.equals(this.codigoDesistencia, detalheBeneficio.codigoDesistencia) &&
        Objects.equals(this.descricaoDesistencia, detalheBeneficio.descricaoDesistencia) &&
        Objects.equals(this.nuOLConcessao, detalheBeneficio.nuOLConcessao) &&
        Objects.equals(this.nuOLManutencao, detalheBeneficio.nuOLManutencao) &&
        Objects.equals(this.nuNit, detalheBeneficio.nuNit) &&
        Objects.equals(this.nuNitDV, detalheBeneficio.nuNitDV) &&
        Objects.equals(this.dataUltimaAlteracao, detalheBeneficio.dataUltimaAlteracao) &&
        Objects.equals(this.codigoTipoRepresentanteLegal, detalheBeneficio.codigoTipoRepresentanteLegal) &&
        Objects.equals(this.descricaoTipoRepresentanteLegal, detalheBeneficio.descricaoTipoRepresentanteLegal) &&
        Objects.equals(this.nomeRepresentante, detalheBeneficio.nomeRepresentante) &&
        Objects.equals(this.nomeMaeRepresentante, detalheBeneficio.nomeMaeRepresentante) &&
        Objects.equals(this.dataTermoGuarda, detalheBeneficio.dataTermoGuarda) &&
        Objects.equals(this.nuNitRepresentante, detalheBeneficio.nuNitRepresentante) &&
        Objects.equals(this.nuNitDVRepresentante, detalheBeneficio.nuNitDVRepresentante) &&
        Objects.equals(this.dataNascimentoRepresentante, detalheBeneficio.dataNascimentoRepresentante) &&
        Objects.equals(this.inBeneficioPendente, detalheBeneficio.inBeneficioPendente) &&
        Objects.equals(this.dataInicioBeneficioAnterior, detalheBeneficio.dataInicioBeneficioAnterior);
  }

  @Override
  public int hashCode() {
    return Objects.hash(indiceBeneficio, numero, especie, codigoEspecie, situacao, dataInicio, dataCessacao, valorRendaReajustadaMesAtual, valorMensalidadeReajustadaPaga, indicaDCA, valorSalarioBeneficio, descricaoDoDiagnostico, dataInicioPagamento, dataInicioIncapacidade, dataInicioDoenca, codigoMotivoCessacao, codigoMotivoSuspensao, codigoTipoDespacho, descricaoTipoDespacho, codigoMotivoDespacho, descricaoMotivoDespacho, codigoFormaFiliacao, descricaoFormaFiliacao, idRamoAtividade, descricaoRamoAtividade, codigoTipoSegurado, descricaoTipoSegurado, codigoTipoMeioPagamento, descricaoTipoMeioPagamento, numeroContaCorrente, inAcordoInternacional, valorAposentadoriaBase, valorRendaMensalInicial, inRMIInformadaPeloPosto, valorMaisVantajosoPorAcidenteTrabalho, valorAposentadoriaReajustadaMesAtual, dataCompetenciaCalculo, taxaAcrescimoRMI, nuGruposContribuintes, dataDespachoBeneficio, dataAcidenteDesligamento, dataEntradaRequerimento, dataRegularizacaoDocumentacao, dataObitoReclusao, nuSequencialTitular, dataProcessoIndeferido, codigoMotivoIndeferimento, descricaoMotivoIndeferimento, codigoMotivoIndeferimento2, descricaoMotivoIndeferimento2, codigoDesistencia, descricaoDesistencia, nuOLConcessao, nuOLManutencao, nuNit, nuNitDV, dataUltimaAlteracao, codigoTipoRepresentanteLegal, descricaoTipoRepresentanteLegal, nomeRepresentante, nomeMaeRepresentante, dataTermoGuarda, nuNitRepresentante, nuNitDVRepresentante, dataNascimentoRepresentante, inBeneficioPendente, dataInicioBeneficioAnterior);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DetalheBeneficio {\n");
    
    sb.append("    indiceBeneficio: ").append(toIndentedString(indiceBeneficio)).append("\n");
    sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
    sb.append("    especie: ").append(toIndentedString(especie)).append("\n");
    sb.append("    codigoEspecie: ").append(toIndentedString(codigoEspecie)).append("\n");
    sb.append("    situacao: ").append(toIndentedString(situacao)).append("\n");
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    dataCessacao: ").append(toIndentedString(dataCessacao)).append("\n");
    sb.append("    valorRendaReajustadaMesAtual: ").append(toIndentedString(valorRendaReajustadaMesAtual)).append("\n");
    sb.append("    valorMensalidadeReajustadaPaga: ").append(toIndentedString(valorMensalidadeReajustadaPaga)).append("\n");
    sb.append("    indicaDCA: ").append(toIndentedString(indicaDCA)).append("\n");
    sb.append("    valorSalarioBeneficio: ").append(toIndentedString(valorSalarioBeneficio)).append("\n");
    sb.append("    descricaoDoDiagnostico: ").append(toIndentedString(descricaoDoDiagnostico)).append("\n");
    sb.append("    dataInicioPagamento: ").append(toIndentedString(dataInicioPagamento)).append("\n");
    sb.append("    dataInicioIncapacidade: ").append(toIndentedString(dataInicioIncapacidade)).append("\n");
    sb.append("    dataInicioDoenca: ").append(toIndentedString(dataInicioDoenca)).append("\n");
    sb.append("    codigoMotivoCessacao: ").append(toIndentedString(codigoMotivoCessacao)).append("\n");
    sb.append("    codigoMotivoSuspensao: ").append(toIndentedString(codigoMotivoSuspensao)).append("\n");
    sb.append("    codigoTipoDespacho: ").append(toIndentedString(codigoTipoDespacho)).append("\n");
    sb.append("    descricaoTipoDespacho: ").append(toIndentedString(descricaoTipoDespacho)).append("\n");
    sb.append("    codigoMotivoDespacho: ").append(toIndentedString(codigoMotivoDespacho)).append("\n");
    sb.append("    descricaoMotivoDespacho: ").append(toIndentedString(descricaoMotivoDespacho)).append("\n");
    sb.append("    codigoFormaFiliacao: ").append(toIndentedString(codigoFormaFiliacao)).append("\n");
    sb.append("    descricaoFormaFiliacao: ").append(toIndentedString(descricaoFormaFiliacao)).append("\n");
    sb.append("    idRamoAtividade: ").append(toIndentedString(idRamoAtividade)).append("\n");
    sb.append("    descricaoRamoAtividade: ").append(toIndentedString(descricaoRamoAtividade)).append("\n");
    sb.append("    codigoTipoSegurado: ").append(toIndentedString(codigoTipoSegurado)).append("\n");
    sb.append("    descricaoTipoSegurado: ").append(toIndentedString(descricaoTipoSegurado)).append("\n");
    sb.append("    codigoTipoMeioPagamento: ").append(toIndentedString(codigoTipoMeioPagamento)).append("\n");
    sb.append("    descricaoTipoMeioPagamento: ").append(toIndentedString(descricaoTipoMeioPagamento)).append("\n");
    sb.append("    numeroContaCorrente: ").append(toIndentedString(numeroContaCorrente)).append("\n");
    sb.append("    inAcordoInternacional: ").append(toIndentedString(inAcordoInternacional)).append("\n");
    sb.append("    valorAposentadoriaBase: ").append(toIndentedString(valorAposentadoriaBase)).append("\n");
    sb.append("    valorRendaMensalInicial: ").append(toIndentedString(valorRendaMensalInicial)).append("\n");
    sb.append("    inRMIInformadaPeloPosto: ").append(toIndentedString(inRMIInformadaPeloPosto)).append("\n");
    sb.append("    valorMaisVantajosoPorAcidenteTrabalho: ").append(toIndentedString(valorMaisVantajosoPorAcidenteTrabalho)).append("\n");
    sb.append("    valorAposentadoriaReajustadaMesAtual: ").append(toIndentedString(valorAposentadoriaReajustadaMesAtual)).append("\n");
    sb.append("    dataCompetenciaCalculo: ").append(toIndentedString(dataCompetenciaCalculo)).append("\n");
    sb.append("    taxaAcrescimoRMI: ").append(toIndentedString(taxaAcrescimoRMI)).append("\n");
    sb.append("    nuGruposContribuintes: ").append(toIndentedString(nuGruposContribuintes)).append("\n");
    sb.append("    dataDespachoBeneficio: ").append(toIndentedString(dataDespachoBeneficio)).append("\n");
    sb.append("    dataAcidenteDesligamento: ").append(toIndentedString(dataAcidenteDesligamento)).append("\n");
    sb.append("    dataEntradaRequerimento: ").append(toIndentedString(dataEntradaRequerimento)).append("\n");
    sb.append("    dataRegularizacaoDocumentacao: ").append(toIndentedString(dataRegularizacaoDocumentacao)).append("\n");
    sb.append("    dataObitoReclusao: ").append(toIndentedString(dataObitoReclusao)).append("\n");
    sb.append("    nuSequencialTitular: ").append(toIndentedString(nuSequencialTitular)).append("\n");
    sb.append("    dataProcessoIndeferido: ").append(toIndentedString(dataProcessoIndeferido)).append("\n");
    sb.append("    codigoMotivoIndeferimento: ").append(toIndentedString(codigoMotivoIndeferimento)).append("\n");
    sb.append("    descricaoMotivoIndeferimento: ").append(toIndentedString(descricaoMotivoIndeferimento)).append("\n");
    sb.append("    codigoMotivoIndeferimento2: ").append(toIndentedString(codigoMotivoIndeferimento2)).append("\n");
    sb.append("    descricaoMotivoIndeferimento2: ").append(toIndentedString(descricaoMotivoIndeferimento2)).append("\n");
    sb.append("    codigoDesistencia: ").append(toIndentedString(codigoDesistencia)).append("\n");
    sb.append("    descricaoDesistencia: ").append(toIndentedString(descricaoDesistencia)).append("\n");
    sb.append("    nuOLConcessao: ").append(toIndentedString(nuOLConcessao)).append("\n");
    sb.append("    nuOLManutencao: ").append(toIndentedString(nuOLManutencao)).append("\n");
    sb.append("    nuNit: ").append(toIndentedString(nuNit)).append("\n");
    sb.append("    nuNitDV: ").append(toIndentedString(nuNitDV)).append("\n");
    sb.append("    dataUltimaAlteracao: ").append(toIndentedString(dataUltimaAlteracao)).append("\n");
    sb.append("    codigoTipoRepresentanteLegal: ").append(toIndentedString(codigoTipoRepresentanteLegal)).append("\n");
    sb.append("    descricaoTipoRepresentanteLegal: ").append(toIndentedString(descricaoTipoRepresentanteLegal)).append("\n");
    sb.append("    nomeRepresentante: ").append(toIndentedString(nomeRepresentante)).append("\n");
    sb.append("    nomeMaeRepresentante: ").append(toIndentedString(nomeMaeRepresentante)).append("\n");
    sb.append("    dataTermoGuarda: ").append(toIndentedString(dataTermoGuarda)).append("\n");
    sb.append("    nuNitRepresentante: ").append(toIndentedString(nuNitRepresentante)).append("\n");
    sb.append("    nuNitDVRepresentante: ").append(toIndentedString(nuNitDVRepresentante)).append("\n");
    sb.append("    dataNascimentoRepresentante: ").append(toIndentedString(dataNascimentoRepresentante)).append("\n");
    sb.append("    inBeneficioPendente: ").append(toIndentedString(inBeneficioPendente)).append("\n");
    sb.append("    dataInicioBeneficioAnterior: ").append(toIndentedString(dataInicioBeneficioAnterior)).append("\n");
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

