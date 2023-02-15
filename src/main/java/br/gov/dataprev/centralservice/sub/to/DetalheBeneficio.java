package br.gov.dataprev.centralservice.sub.to;

import java.io.Serializable;
import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "detalheBeneficio")
@XmlAccessorType(XmlAccessType.FIELD)
public class DetalheBeneficio implements Serializable, Comparable<DetalheBeneficio> {
	private static final long serialVersionUID = 1L;

	private Short indiceBeneficio;
	private String numero;
	private String especie;
	private Short codigoEspecie;
	private String situacao;
	private Date dataInicio;
	private Date dataCessacao;
	private Double valorRendaReajustadaMesAtual;
	private Double valorMensalidadeReajustadaPaga;
	private Boolean indicaDCA;
	private Double valorSalarioBeneficio;
	private String descricaoDoDiagnostico;
	private Date dataInicioPagamento;
	private Date dataInicioIncapacidade;
	private Date dataInicioDoenca;
	private Short codigoMotivoCessacao;
	private Short codigoMotivoSuspensao;
	private Short codigoTipoDespacho;
	private String descricaoTipoDespacho;
	private Short codigoMotivoDespacho;
	private String descricaoMotivoDespacho;
	private Short codigoFormaFiliacao;
	private String descricaoFormaFiliacao;
	private Integer idRamoAtividade;
	private String descricaoRamoAtividade;
	private Short codigoTipoSegurado;
	private String descricaoTipoSegurado;
	private Integer codigoTipoMeioPagamento;
	private String descricaoTipoMeioPagamento;
	private String numeroContaCorrente;
	private Boolean inAcordoInternacional;
	private Double valorAposentadoriaBase;
	private Double valorRendaMensalInicial;
	private Boolean inRMIInformadaPeloPosto;
	private Double valorMaisVantajosoPorAcidenteTrabalho;
	private Double valorAposentadoriaReajustadaMesAtual;
	private Date dataCompetenciaCalculo;
	private Short taxaAcrescimoRMI;
	private Short nuGruposContribuintes;
	private Date dataDespachoBeneficio;
	private Date dataAcidenteDesligamento;
	private Date dataEntradaRequerimento;
	private Date dataRegularizacaoDocumentacao;
	private Date dataObitoReclusao;
	private Short nuSequencialTitular;
	private Date dataProcessoIndeferido;
	private Integer codigoMotivoIndeferimento;
	private String descricaoMotivoIndeferimento;
	private Integer codigoMotivoIndeferimento2;
	private String descricaoMotivoIndeferimento2;
	private Short codigoDesistencia;
	private String descricaoDesistencia;
	private Integer nuOLConcessao;
	private Integer nuOLManutencao;
	private Long nuNit;
	private Short nuNitDV;
	// private String nomeTitular;
	// private String nomeMaeTitular;
	// private Short codigoTipoSexo;
	// private String descricaoTipoSexo;
	// private Date dataNascimento;
	// private Integer nuCpf;
	// private Short nuCpfDV;
	// private Integer nuCTPS;
	// private Short nuCTPSSerie;
	// private String ufCTPS;
	// private String nuRG;
	// private Short codigoEmissorRG;
	// private String ufRG;
	// private Long nuTituloEleitor;
	// private Short nuTituloEleitorDV;
	// private String nuLivro;
	// private String nuFolha;
	// private String nuTermo;
	// private Integer codigoMunicipioNascimento;
	// private Short codigoNacionalidade;
	// private String endereco;
	// private String bairro;
	// private Integer cep;
	// private String municipio;
	// private String ufMunicipio;
	// private Short nuDDD;
	// private Integer nuTelefone;
	// private Short nuRamal;
	// private Short codigoSituacaoEndereco;
	// private String descricaoSituacaoEndereco;
	// private String email;
	private Date dataUltimaAlteracao;
	// private Boolean inPermiteEnvioCorrespondencia;
	private Short codigoTipoRepresentanteLegal;
	private String descricaoTipoRepresentanteLegal;
	private String nomeRepresentante;
	private String nomeMaeRepresentante;
	private Date dataTermoGuarda;
	private Long nuNitRepresentante;
	private Short nuNitDVRepresentante;
	private Date dataNascimentoRepresentante;
	// private String codigoTipoPesquisa;
	// private String descricaoTipoPesquisa;
	private Short inBeneficioPendente;
	private Date dataInicioBeneficioAnterior;

	// private Short csSistemaOrig;

	public DetalheBeneficio() {
		// Intencionalmente deixado em branco
	}

	@Override
	public int compareTo(DetalheBeneficio detalheBeneficio) {
		return this.getIndiceBeneficio().compareTo(detalheBeneficio.getIndiceBeneficio());
	}

	public Short getIndiceBeneficio() {
		return indiceBeneficio;
	}

	public void setIndiceBeneficio(Short indiceBeneficio) {
		this.indiceBeneficio = indiceBeneficio;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public Short getCodigoEspecie() {
		return codigoEspecie;
	}

	public void setCodigoEspecie(Short codigoEspecie) {
		this.codigoEspecie = codigoEspecie;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataCessacao() {
		return dataCessacao;
	}

	public void setDataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
	}

	public Double getValorRendaReajustadaMesAtual() {
		return valorRendaReajustadaMesAtual;
	}

	public void setValorRendaReajustadaMesAtual(Double valorRendaReajustadaMesAtual) {
		this.valorRendaReajustadaMesAtual = valorRendaReajustadaMesAtual;
	}

	public Double getValorMensalidadeReajustadaPaga() {
		return valorMensalidadeReajustadaPaga;
	}

	public void setValorMensalidadeReajustadaPaga(Double valorMensalidadeReajustadaPaga) {
		this.valorMensalidadeReajustadaPaga = valorMensalidadeReajustadaPaga;
	}

	public Boolean getIndicaDCA() {
		return indicaDCA;
	}

	public void setIndicaDCA(Boolean indicaDCA) {
		this.indicaDCA = indicaDCA;
	}

	public Double getValorSalarioBeneficio() {
		return valorSalarioBeneficio;
	}

	public void setValorSalarioBeneficio(Double valorSalarioBeneficio) {
		this.valorSalarioBeneficio = valorSalarioBeneficio;
	}

	public String getDescricaoDoDiagnostico() {
		return descricaoDoDiagnostico;
	}

	public void setDescricaoDoDiagnostico(String descricaoDoDiagnostico) {
		this.descricaoDoDiagnostico = descricaoDoDiagnostico;
	}

	public Date getDataInicioPagamento() {
		return dataInicioPagamento;
	}

	public void setDataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
	}

	public Date getDataInicioIncapacidade() {
		return dataInicioIncapacidade;
	}

	public void setDataInicioIncapacidade(Date dataInicioIncapacidade) {
		this.dataInicioIncapacidade = dataInicioIncapacidade;
	}

	public Date getDataInicioDoenca() {
		return dataInicioDoenca;
	}

	public void setDataInicioDoenca(Date dataInicioDoenca) {
		this.dataInicioDoenca = dataInicioDoenca;
	}

	public Short getCodigoMotivoCessacao() {
		return codigoMotivoCessacao;
	}

	public void setCodigoMotivoCessacao(Short codigoMotivoCessacao) {
		this.codigoMotivoCessacao = codigoMotivoCessacao;
	}

	public Short getCodigoMotivoSuspensao() {
		return codigoMotivoSuspensao;
	}

	public void setCodigoMotivoSuspensao(Short codigoMotivoSuspensao) {
		this.codigoMotivoSuspensao = codigoMotivoSuspensao;
	}

	public Short getCodigoTipoDespacho() {
		return codigoTipoDespacho;
	}

	public void setCodigoTipoDespacho(Short codigoTipoDespacho) {
		this.codigoTipoDespacho = codigoTipoDespacho;
	}

	public String getDescricaoTipoDespacho() {
		return descricaoTipoDespacho;
	}

	public void setDescricaoTipoDespacho(String descricaoTipoDespacho) {
		this.descricaoTipoDespacho = descricaoTipoDespacho;
	}

	public Short getCodigoMotivoDespacho() {
		return codigoMotivoDespacho;
	}

	public void setCodigoMotivoDespacho(Short codigoMotivoDespacho) {
		this.codigoMotivoDespacho = codigoMotivoDespacho;
	}

	public String getDescricaoMotivoDespacho() {
		return descricaoMotivoDespacho;
	}

	public void setDescricaoMotivoDespacho(String descricaoMotivoDespacho) {
		this.descricaoMotivoDespacho = descricaoMotivoDespacho;
	}

	public Short getCodigoFormaFiliacao() {
		return codigoFormaFiliacao;
	}

	public void setCodigoFormaFiliacao(Short codigoFormaFiliacao) {
		this.codigoFormaFiliacao = codigoFormaFiliacao;
	}

	public String getDescricaoFormaFiliacao() {
		return descricaoFormaFiliacao;
	}

	public void setDescricaoFormaFiliacao(String descricaoFormaFiliacao) {
		this.descricaoFormaFiliacao = descricaoFormaFiliacao;
	}

	public Integer getIdRamoAtividade() {
		return idRamoAtividade;
	}

	public void setIdRamoAtividade(Integer idRamoAtividade) {
		this.idRamoAtividade = idRamoAtividade;
	}

	public String getDescricaoRamoAtividade() {
		return descricaoRamoAtividade;
	}

	public void setDescricaoRamoAtividade(String descricaoRamoAtividade) {
		this.descricaoRamoAtividade = descricaoRamoAtividade;
	}

	public Short getCodigoTipoSegurado() {
		return codigoTipoSegurado;
	}

	public void setCodigoTipoSegurado(Short codigoTipoSegurado) {
		this.codigoTipoSegurado = codigoTipoSegurado;
	}

	public String getDescricaoTipoSegurado() {
		return descricaoTipoSegurado;
	}

	public void setDescricaoTipoSegurado(String descricaoTipoSegurado) {
		this.descricaoTipoSegurado = descricaoTipoSegurado;
	}

	public Integer getCodigoTipoMeioPagamento() {
		return codigoTipoMeioPagamento;
	}

	public void setCodigoTipoMeioPagamento(Integer codigoTipoMeioPagamento) {
		this.codigoTipoMeioPagamento = codigoTipoMeioPagamento;
	}

	public String getDescricaoTipoMeioPagamento() {
		return descricaoTipoMeioPagamento;
	}

	public void setDescricaoTipoMeioPagamento(String descricaoTipoMeioPagamento) {
		this.descricaoTipoMeioPagamento = descricaoTipoMeioPagamento;
	}

	public String getNumeroContaCorrente() {
		return numeroContaCorrente;
	}

	public void setNumeroContaCorrente(String numeroContaCorrente) {
		this.numeroContaCorrente = numeroContaCorrente;
	}

	public Boolean getInAcordoInternacional() {
		return inAcordoInternacional;
	}

	public void setInAcordoInternacional(Boolean inAcordoInternacional) {
		this.inAcordoInternacional = inAcordoInternacional;
	}

	public Double getValorAposentadoriaBase() {
		return valorAposentadoriaBase;
	}

	public void setValorAposentadoriaBase(Double valorAposentadoriaBase) {
		this.valorAposentadoriaBase = valorAposentadoriaBase;
	}

	public Double getValorRendaMensalInicial() {
		return valorRendaMensalInicial;
	}

	public void setValorRendaMensalInicial(Double valorRendaMensalInicial) {
		this.valorRendaMensalInicial = valorRendaMensalInicial;
	}

	public Boolean getInRMIInformadaPeloPosto() {
		return inRMIInformadaPeloPosto;
	}

	public void setInRMIInformadaPeloPosto(Boolean inRMIInformadaPeloPosto) {
		this.inRMIInformadaPeloPosto = inRMIInformadaPeloPosto;
	}

	public Double getValorMaisVantajosoPorAcidenteTrabalho() {
		return valorMaisVantajosoPorAcidenteTrabalho;
	}

	public void setValorMaisVantajosoPorAcidenteTrabalho(Double valorMaisVantajosoPorAcidenteTrabalho) {
		this.valorMaisVantajosoPorAcidenteTrabalho = valorMaisVantajosoPorAcidenteTrabalho;
	}

	public Double getValorAposentadoriaReajustadaMesAtual() {
		return valorAposentadoriaReajustadaMesAtual;
	}

	public void setValorAposentadoriaReajustadaMesAtual(Double valorAposentadoriaReajustadaMesAtual) {
		this.valorAposentadoriaReajustadaMesAtual = valorAposentadoriaReajustadaMesAtual;
	}

	public Date getDataCompetenciaCalculo() {
		return dataCompetenciaCalculo;
	}

	public void setDataCompetenciaCalculo(Date dataCompetenciaCalculo) {
		this.dataCompetenciaCalculo = dataCompetenciaCalculo;
	}

	public Short getTaxaAcrescimoRMI() {
		return taxaAcrescimoRMI;
	}

	public void setTaxaAcrescimoRMI(Short taxaAcrescimoRMI) {
		this.taxaAcrescimoRMI = taxaAcrescimoRMI;
	}

	public Short getNuGruposContribuintes() {
		return nuGruposContribuintes;
	}

	public void setNuGruposContribuintes(Short nuGruposContribuintes) {
		this.nuGruposContribuintes = nuGruposContribuintes;
	}

	public Date getDataDespachoBeneficio() {
		return dataDespachoBeneficio;
	}

	public void setDataDespachoBeneficio(Date dataDespachoBeneficio) {
		this.dataDespachoBeneficio = dataDespachoBeneficio;
	}

	public Date getDataAcidenteDesligamento() {
		return dataAcidenteDesligamento;
	}

	public void setDataAcidenteDesligamento(Date dataAcidenteDesligamento) {
		this.dataAcidenteDesligamento = dataAcidenteDesligamento;
	}

	public Date getDataEntradaRequerimento() {
		return dataEntradaRequerimento;
	}

	public void setDataEntradaRequerimento(Date dataEntradaRequerimento) {
		this.dataEntradaRequerimento = dataEntradaRequerimento;
	}

	public Date getDataRegularizacaoDocumentacao() {
		return dataRegularizacaoDocumentacao;
	}

	public void setDataRegularizacaoDocumentacao(Date dataRegularizacaoDocumentacao) {
		this.dataRegularizacaoDocumentacao = dataRegularizacaoDocumentacao;
	}

	public Date getDataObitoReclusao() {
		return dataObitoReclusao;
	}

	public void setDataObitoReclusao(Date dataObitoReclusao) {
		this.dataObitoReclusao = dataObitoReclusao;
	}

	public Short getNuSequencialTitular() {
		return nuSequencialTitular;
	}

	public void setNuSequencialTitular(Short nuSequencialTitular) {
		this.nuSequencialTitular = nuSequencialTitular;
	}

	public Date getDataProcessoIndeferido() {
		return dataProcessoIndeferido;
	}

	public void setDataProcessoIndeferido(Date dataProcessoIndeferido) {
		this.dataProcessoIndeferido = dataProcessoIndeferido;
	}

	public Integer getCodigoMotivoIndeferimento() {
		return codigoMotivoIndeferimento;
	}

	public void setCodigoMotivoIndeferimento(Integer codigoMotivoIndeferimento) {
		this.codigoMotivoIndeferimento = codigoMotivoIndeferimento;
	}

	public String getDescricaoMotivoIndeferimento() {
		return descricaoMotivoIndeferimento;
	}

	public void setDescricaoMotivoIndeferimento(String descricaoMotivoIndeferimento) {
		this.descricaoMotivoIndeferimento = descricaoMotivoIndeferimento;
	}

	public Integer getCodigoMotivoIndeferimento2() {
		return codigoMotivoIndeferimento2;
	}

	public void setCodigoMotivoIndeferimento2(Integer codigoMotivoIndeferimento2) {
		this.codigoMotivoIndeferimento2 = codigoMotivoIndeferimento2;
	}

	public String getDescricaoMotivoIndeferimento2() {
		return descricaoMotivoIndeferimento2;
	}

	public void setDescricaoMotivoIndeferimento2(String descricaoMotivoIndeferimento2) {
		this.descricaoMotivoIndeferimento2 = descricaoMotivoIndeferimento2;
	}

	public Short getCodigoDesistencia() {
		return codigoDesistencia;
	}

	public void setCodigoDesistencia(Short codigoDesistencia) {
		this.codigoDesistencia = codigoDesistencia;
	}

	public String getDescricaoDesistencia() {
		return descricaoDesistencia;
	}

	public void setDescricaoDesistencia(String descricaoDesistencia) {
		this.descricaoDesistencia = descricaoDesistencia;
	}

	public Integer getNuOLConcessao() {
		return nuOLConcessao;
	}

	public void setNuOLConcessao(Integer nuOLConcessao) {
		this.nuOLConcessao = nuOLConcessao;
	}

	public Integer getNuOLManutencao() {
		return nuOLManutencao;
	}

	public void setNuOLManutencao(Integer nuOLManutencao) {
		this.nuOLManutencao = nuOLManutencao;
	}

	public Long getNuNit() {
		return nuNit;
	}

	public void setNuNit(Long nuNit) {
		this.nuNit = nuNit;
	}

	public Short getNuNitDV() {
		return nuNitDV;
	}

	public void setNuNitDV(Short nuNitDV) {
		this.nuNitDV = nuNitDV;
	}

	// @MetaDado(descricao = "Nome Titular")
	// public String getNomeTitular() {
	// return nomeTitular;
	// }
	//
	// public void setNomeTitular(String nomeTitular) {
	// this.nomeTitular = nomeTitular;
	// }
	//
	// @MetaDado(descricao = "Nome Mãe Titular")
	// public String getNomeMaeTitular() {
	// return nomeMaeTitular;
	// }
	//
	// public void setNomeMaeTitular(String nomeMaeTitular) {
	// this.nomeMaeTitular = nomeMaeTitular;
	// }
	//
	// @MetaDado(descricao = "Código Tipo Sexo")
	// public Short getCodigoTipoSexo() {
	// return codigoTipoSexo;
	// }
	//
	// public void setCodigoTipoSexo(Short codigoTipoSexo) {
	// this.codigoTipoSexo = codigoTipoSexo;
	// }
	//
	// @MetaDado(descricao = "Descrição Tipo Sexo")
	// public String getDescricaoTipoSexo() {
	// return descricaoTipoSexo;
	// }
	//
	// public void setDescricaoTipoSexo(String descricaoTipoSexo) {
	// this.descricaoTipoSexo = descricaoTipoSexo;
	// }
	//
	// @MetaDado(descricao = "Data Nascimento")
	// public Date getDataNascimento() {
	// return dataNascimento;
	// }
	//
	// public void setDataNascimento(Date dataNascimento) {
	// this.dataNascimento = dataNascimento;
	// }
	//
	// @MetaDado(descricao = "Número CPF")
	// public Integer getNuCpf() {
	// return nuCpf;
	// }
	//
	// public void setNuCpf(Integer nuCpf) {
	// this.nuCpf = nuCpf;
	// }
	//
	// @MetaDado(descricao = "DV CPF")
	// public Short getNuCpfDV() {
	// return nuCpfDV;
	// }
	//
	// public void setNuCpfDV(Short nuCpfDV) {
	// this.nuCpfDV = nuCpfDV;
	// }
	//
	// @MetaDado(descricao = "Número CTPS")
	// public Integer getNuCTPS() {
	// return nuCTPS;
	// }
	//
	// public void setNuCTPS(Integer nuCTPS) {
	// this.nuCTPS = nuCTPS;
	// }
	//
	// @MetaDado(descricao = "Número Série CTPS")
	// public Short getNuCTPSSerie() {
	// return nuCTPSSerie;
	// }
	//
	// public void setNuCTPSSerie(Short nuCTPSSerie) {
	// this.nuCTPSSerie = nuCTPSSerie;
	// }
	//
	// @MetaDado(descricao = "UF CTPS")
	// public String getUfCTPS() {
	// return ufCTPS;
	// }
	//
	// public void setUfCTPS(String ufCTPS) {
	// this.ufCTPS = ufCTPS;
	// }
	//
	// @MetaDado(descricao = "Número RG")
	// public String getNuRG() {
	// return nuRG;
	// }
	//
	// public void setNuRG(String nuRG) {
	// this.nuRG = nuRG;
	// }
	//
	// @MetaDado(descricao = "Código Emissor RG")
	// public Short getCodigoEmissorRG() {
	// return codigoEmissorRG;
	// }
	//
	// public void setCodigoEmissorRG(Short codigoEmissorRG) {
	// this.codigoEmissorRG = codigoEmissorRG;
	// }
	//
	// @MetaDado(descricao = "UF RG")
	// public String getUfRG() {
	// return ufRG;
	// }
	//
	// public void setUfRG(String ufRG) {
	// this.ufRG = ufRG;
	// }
	//
	// @MetaDado(descricao = "Número Título Eleitor")
	// public Long getNuTituloEleitor() {
	// return nuTituloEleitor;
	// }
	//
	// public void setNuTituloEleitor(Long nuTituloEleitor) {
	// this.nuTituloEleitor = nuTituloEleitor;
	// }
	//
	// @MetaDado(descricao = "DV Título Eleitor")
	// public Short getNuTituloEleitorDV() {
	// return nuTituloEleitorDV;
	// }
	//
	// public void setNuTituloEleitorDV(Short nuTituloEleitorDV) {
	// this.nuTituloEleitorDV = nuTituloEleitorDV;
	// }
	//
	// @MetaDado(descricao = "Número Livro")
	// public String getNuLivro() {
	// return nuLivro;
	// }
	//
	// public void setNuLivro(String nuLivro) {
	// this.nuLivro = nuLivro;
	// }
	//
	// @MetaDado(descricao = "Número Folha")
	// public String getNuFolha() {
	// return nuFolha;
	// }
	//
	// public void setNuFolha(String nuFolha) {
	// this.nuFolha = nuFolha;
	// }
	//
	// @MetaDado(descricao = "Número Termo")
	// public String getNuTermo() {
	// return nuTermo;
	// }
	//
	// public void setNuTermo(String nuTermo) {
	// this.nuTermo = nuTermo;
	// }
	//
	// @MetaDado(descricao = "Código Município Nascimento")
	// public Integer getCodigoMunicipioNascimento() {
	// return codigoMunicipioNascimento;
	// }
	//
	// public void setCodigoMunicipioNascimento(Integer codigoMunicipioNascimento) {
	// this.codigoMunicipioNascimento = codigoMunicipioNascimento;
	// }
	//
	// @MetaDado(descricao = "Código Nacionalidade")
	// public Short getCodigoNacionalidade() {
	// return codigoNacionalidade;
	// }
	//
	// public void setCodigoNacionalidade(Short codigoNacionalidade) {
	// this.codigoNacionalidade = codigoNacionalidade;
	// }
	//
	// @MetaDado(descricao = "Endereço")
	// public String getEndereco() {
	// return endereco;
	// }
	//
	// public void setEndereco(String endereco) {
	// this.endereco = endereco;
	// }
	//
	// @MetaDado(descricao = "Bairro")
	// public String getBairro() {
	// return bairro;
	// }
	//
	// public void setBairro(String bairro) {
	// this.bairro = bairro;
	// }
	//
	// @MetaDado(descricao = "CEP")
	// public Integer getCep() {
	// return cep;
	// }
	//
	// public void setCep(Integer cep) {
	// this.cep = cep;
	// }
	//
	// @MetaDado(descricao = "Município")
	// public String getMunicipio() {
	// return municipio;
	// }
	//
	// public void setMunicipio(String municipio) {
	// this.municipio = municipio;
	// }
	//
	// @MetaDado(descricao = "UF Município")
	// public String getUfMunicipio() {
	// return ufMunicipio;
	// }
	//
	// public void setUfMunicipio(String ufMunicipio) {
	// this.ufMunicipio = ufMunicipio;
	// }
	//
	// @MetaDado(descricao = "Número DDD")
	// public Short getNuDDD() {
	// return nuDDD;
	// }
	//
	// public void setNuDDD(Short nuDDD) {
	// this.nuDDD = nuDDD;
	// }
	//
	// @MetaDado(descricao = "Número Telefone")
	// public Integer getNuTelefone() {
	// return nuTelefone;
	// }
	//
	// public void setNuTelefone(Integer nuTelefone) {
	// this.nuTelefone = nuTelefone;
	// }
	//
	// @MetaDado(descricao = "Número Ramal")
	// public Short getNuRamal() {
	// return nuRamal;
	// }
	//
	// public void setNuRamal(Short nuRamal) {
	// this.nuRamal = nuRamal;
	// }
	//
	// @MetaDado(descricao = "Código Situação Endereço")
	// public Short getCodigoSituacaoEndereco() {
	// return codigoSituacaoEndereco;
	// }
	//
	// public void setCodigoSituacaoEndereco(Short codigoSituacaoEndereco) {
	// this.codigoSituacaoEndereco = codigoSituacaoEndereco;
	// }
	//
	// @MetaDado(descricao = "Descrição Situação Endereço")
	// public String getDescricaoSituacaoEndereco() {
	// return descricaoSituacaoEndereco;
	// }
	//
	// public void setDescricaoSituacaoEndereco(String descricaoSituacaoEndereco) {
	// this.descricaoSituacaoEndereco = descricaoSituacaoEndereco;
	// }
	//
	// @MetaDado(descricao = "Email")
	// public String getEmail() {
	// return email;
	// }
	//
	// public void setEmail(String email) {
	// this.email = email;
	// }

	public Date getDataUltimaAlteracao() {
		return dataUltimaAlteracao;
	}

	public void setDataUltimaAlteracao(Date dataUltimaAlteracao) {
		this.dataUltimaAlteracao = dataUltimaAlteracao;
	}

	// @MetaDado(descricao = "Permite Envio Correspondência")
	// public Boolean getInPermiteEnvioCorrespondencia() {
	// return inPermiteEnvioCorrespondencia;
	// }
	//
	// public void setInPermiteEnvioCorrespondencia(Boolean
	// inPermiteEnvioCorrespondencia) {
	// this.inPermiteEnvioCorrespondencia = inPermiteEnvioCorrespondencia;
	// }

	public Short getCodigoTipoRepresentanteLegal() {
		return codigoTipoRepresentanteLegal;
	}

	public void setCodigoTipoRepresentanteLegal(Short codigoTipoRepresentanteLegal) {
		this.codigoTipoRepresentanteLegal = codigoTipoRepresentanteLegal;
	}

	public String getDescricaoTipoRepresentanteLegal() {
		return descricaoTipoRepresentanteLegal;
	}

	public void setDescricaoTipoRepresentanteLegal(String descricaoTipoRepresentanteLegal) {
		this.descricaoTipoRepresentanteLegal = descricaoTipoRepresentanteLegal;
	}

	public String getNomeRepresentante() {
		return nomeRepresentante;
	}

	public void setNomeRepresentante(String nomeRepresentante) {
		this.nomeRepresentante = nomeRepresentante;
	}

	public String getNomeMaeRepresentante() {
		return nomeMaeRepresentante;
	}

	public void setNomeMaeRepresentante(String nomeMaeRepresentante) {
		this.nomeMaeRepresentante = nomeMaeRepresentante;
	}

	public Date getDataTermoGuarda() {
		return dataTermoGuarda;
	}

	public void setDataTermoGuarda(Date dataTermoGuarda) {
		this.dataTermoGuarda = dataTermoGuarda;
	}

	public Long getNuNitRepresentante() {
		return nuNitRepresentante;
	}

	public void setNuNitRepresentante(Long nuNitRepresentante) {
		this.nuNitRepresentante = nuNitRepresentante;
	}

	public Short getNuNitDVRepresentante() {
		return nuNitDVRepresentante;
	}

	public void setNuNitDVRepresentante(Short nuNitDVRepresentante) {
		this.nuNitDVRepresentante = nuNitDVRepresentante;
	}

	public Date getDataNascimentoRepresentante() {
		return dataNascimentoRepresentante;
	}

	public void setDataNascimentoRepresentante(Date dataNascimentoRepresentante) {
		this.dataNascimentoRepresentante = dataNascimentoRepresentante;
	}

	// @MetaDado(descricao = "Código Tipo Pesquisa")
	// public String getCodigoTipoPesquisa() {
	// return codigoTipoPesquisa;
	// }
	//
	// public void setCodigoTipoPesquisa(String codigoTipoPesquisa) {
	// this.codigoTipoPesquisa = codigoTipoPesquisa;
	// }
	//
	// @MetaDado(descricao = "Descrição Tipo Pesquisa")
	// public String getDescricaoTipoPesquisa() {
	// return descricaoTipoPesquisa;
	// }
	//
	// public void setDescricaoTipoPesquisa(String descricaoTipoPesquisa) {
	// this.descricaoTipoPesquisa = descricaoTipoPesquisa;
	// }

	public Short getInBeneficioPendente() {
		return inBeneficioPendente;
	}

	public void setInBeneficioPendente(Short inBeneficioPendente) {
		this.inBeneficioPendente = inBeneficioPendente;
	}

	public Date getDataInicioBeneficioAnterior() {
		return dataInicioBeneficioAnterior;
	}

	public void setDataInicioBeneficioAnterior(Date dataInicioBeneficioAnterior) {
		this.dataInicioBeneficioAnterior = dataInicioBeneficioAnterior;
	}

	// @MetaDado(descricao = "Código Sistema Origem")
	// public Short getCsSistemaOrig() {
	// return csSistemaOrig;
	// }
	//
	// public void setCsSistemaOrig(Short csSistemaOrig) {
	// this.csSistemaOrig = csSistemaOrig;
	// }

	@Override
	public String toString() {
		return "DetalheBeneficio [numero=" + numero + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((numero == null) ? 0 : numero.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		DetalheBeneficio other = (DetalheBeneficio) obj;
		if (numero == null) {
			if (other.numero != null) {
				return false;
			}
		} else if (!numero.equals(other.numero)) {
			return false;
		}
		return true;
	}

}
