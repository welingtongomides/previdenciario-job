package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "resumoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class ResumoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	// COMUM
	private String tempoContribuicao;
	private String valorSalarioAtividade;
	private String quantidadeSalAtiv;
	private String salarioDeBeneficio;
	private String formulaSalarioDeBeneficio;
	private boolean imagemFormulaSalarioBeneficio;
	private String somaSalarioDeBeneficio;
	private String rendaMensalInicial;
	private boolean exibeRendaMensalInicial;
	private String coeficiente;
	private String tipoResumo;
	private String fator;

	// CAMPOS RESUMO 1
	private String conVlSBAtiv;
	private String complementoFormulaSalarioDeBeneficio;
	private String expectativaVida;
	private String idade;
	private String mediaFinalContribuicao;
	private String diaAdicionalContrib;
	private String mesAdicionalContrib;
	private String anoAdicionalContrib;
	private String calculoFatorPrevidenciario;
	private String aliquota;
	private String numeroMesesAposPublicacaoLei;

	// CAMPOS RESUMO 2
	private String somatorioSalariosCorrigidos;
	private String fatorMultiplicacaoNumerador;
	private String fatorMultiplicacaoDenominador;
	private String fatorMultiplicacaoSalarioBeneficios;
	private String numeroDependentes;
	private boolean exibirDetalheObservacao;
	private String rendaMensalInicialSemCoeficiente;

	public String getTempoContribuicao() {
		return tempoContribuicao;
	}

	public void setTempoContribuicao(String tempoContribuicao) {
		this.tempoContribuicao = tempoContribuicao;
	}

	public String getValorSalarioAtividade() {
		return valorSalarioAtividade;
	}

	public void setValorSalarioAtividade(String valorSalarioAtividade) {
		this.valorSalarioAtividade = valorSalarioAtividade;
	}

	public String getQuantidadeSalAtiv() {
		return quantidadeSalAtiv;
	}

	public void setQuantidadeSalAtiv(String quantidadeSalAtiv) {
		this.quantidadeSalAtiv = quantidadeSalAtiv;
	}

	public String getSalarioDeBeneficio() {
		return salarioDeBeneficio;
	}

	public void setSalarioDeBeneficio(String salarioDeBeneficio) {
		this.salarioDeBeneficio = salarioDeBeneficio;
	}

	public String getFormulaSalarioDeBeneficio() {
		return formulaSalarioDeBeneficio;
	}

	public void setFormulaSalarioDeBeneficio(String formulaSalarioDeBeneficio) {
		this.formulaSalarioDeBeneficio = formulaSalarioDeBeneficio;
	}

	public boolean isImagemFormulaSalarioBeneficio() {
		return imagemFormulaSalarioBeneficio;
	}

	public void setImagemFormulaSalarioBeneficio(boolean imagemFormulaSalarioBeneficio) {
		this.imagemFormulaSalarioBeneficio = imagemFormulaSalarioBeneficio;
	}

	public String getSomaSalarioDeBeneficio() {
		return somaSalarioDeBeneficio;
	}

	public void setSomaSalarioDeBeneficio(String somaSalarioDeBeneficio) {
		this.somaSalarioDeBeneficio = somaSalarioDeBeneficio;
	}

	public String getRendaMensalInicial() {
		return rendaMensalInicial;
	}

	public void setRendaMensalInicial(String rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
	}

	public boolean isExibeRendaMensalInicial() {
		return exibeRendaMensalInicial;
	}

	public void setExibeRendaMensalInicial(boolean exibeRendaMensalInicial) {
		this.exibeRendaMensalInicial = exibeRendaMensalInicial;
	}

	public String getCoeficiente() {
		return coeficiente;
	}

	public void setCoeficiente(String coeficiente) {
		this.coeficiente = coeficiente;
	}

	public String getTipoResumo() {
		return tipoResumo;
	}

	public void setTipoResumo(String tipoResumo) {
		this.tipoResumo = tipoResumo;
	}

	public String getFator() {
		return fator;
	}

	public void setFator(String fator) {
		this.fator = fator;
	}

	public String getConVlSBAtiv() {
		return conVlSBAtiv;
	}

	public void setConVlSBAtiv(String conVlSBAtiv) {
		this.conVlSBAtiv = conVlSBAtiv;
	}

	public String getComplementoFormulaSalarioDeBeneficio() {
		return complementoFormulaSalarioDeBeneficio;
	}

	public void setComplementoFormulaSalarioDeBeneficio(String complementoFormulaSalarioDeBeneficio) {
		this.complementoFormulaSalarioDeBeneficio = complementoFormulaSalarioDeBeneficio;
	}

	public String getExpectativaVida() {
		return expectativaVida;
	}

	public void setExpectativaVida(String expectativaVida) {
		this.expectativaVida = expectativaVida;
	}

	public String getIdade() {
		return idade;
	}

	public void setIdade(String idade) {
		this.idade = idade;
	}

	public String getMediaFinalContribuicao() {
		return mediaFinalContribuicao;
	}

	public void setMediaFinalContribuicao(String mediaFinalContribuicao) {
		this.mediaFinalContribuicao = mediaFinalContribuicao;
	}

	public String getDiaAdicionalContrib() {
		return diaAdicionalContrib;
	}

	public void setDiaAdicionalContrib(String diaAdicionalContrib) {
		this.diaAdicionalContrib = diaAdicionalContrib;
	}

	public String getMesAdicionalContrib() {
		return mesAdicionalContrib;
	}

	public void setMesAdicionalContrib(String mesAdicionalContrib) {
		this.mesAdicionalContrib = mesAdicionalContrib;
	}

	public String getAnoAdicionalContrib() {
		return anoAdicionalContrib;
	}

	public void setAnoAdicionalContrib(String anoAdicionalContrib) {
		this.anoAdicionalContrib = anoAdicionalContrib;
	}

	public String getCalculoFatorPrevidenciario() {
		return calculoFatorPrevidenciario;
	}

	public void setCalculoFatorPrevidenciario(String calculoFatorPrevidenciario) {
		this.calculoFatorPrevidenciario = calculoFatorPrevidenciario;
	}

	public String getAliquota() {
		return aliquota;
	}

	public void setAliquota(String aliquota) {
		this.aliquota = aliquota;
	}

	public String getNumeroMesesAposPublicacaoLei() {
		return numeroMesesAposPublicacaoLei;
	}

	public void setNumeroMesesAposPublicacaoLei(String numeroMesesAposPublicacaoLei) {
		this.numeroMesesAposPublicacaoLei = numeroMesesAposPublicacaoLei;
	}

	public String getSomatorioSalariosCorrigidos() {
		return somatorioSalariosCorrigidos;
	}

	public void setSomatorioSalariosCorrigidos(String somatorioSalariosCorrigidos) {
		this.somatorioSalariosCorrigidos = somatorioSalariosCorrigidos;
	}

	public String getFatorMultiplicacaoNumerador() {
		return fatorMultiplicacaoNumerador;
	}

	public void setFatorMultiplicacaoNumerador(String fatorMultiplicacaoNumerador) {
		this.fatorMultiplicacaoNumerador = fatorMultiplicacaoNumerador;
	}

	public String getFatorMultiplicacaoDenominador() {
		return fatorMultiplicacaoDenominador;
	}

	public void setFatorMultiplicacaoDenominador(String fatorMultiplicacaoDenominador) {
		this.fatorMultiplicacaoDenominador = fatorMultiplicacaoDenominador;
	}

	public String getFatorMultiplicacaoSalarioBeneficios() {
		return fatorMultiplicacaoSalarioBeneficios;
	}

	public void setFatorMultiplicacaoSalarioBeneficios(String fatorMultiplicacaoSalarioBeneficios) {
		this.fatorMultiplicacaoSalarioBeneficios = fatorMultiplicacaoSalarioBeneficios;
	}

	public String getNumeroDependentes() {
		return numeroDependentes;
	}

	public void setNumeroDependentes(String numeroDependentes) {
		this.numeroDependentes = numeroDependentes;
	}

	public boolean isExibirDetalheObservacao() {
		return exibirDetalheObservacao;
	}

	public void setExibirDetalheObservacao(boolean exibirDetalheObservacao) {
		this.exibirDetalheObservacao = exibirDetalheObservacao;
	}

	public String getRendaMensalInicialSemCoeficiente() {
		return rendaMensalInicialSemCoeficiente;
	}

	public void setRendaMensalInicialSemCoeficiente(String rendaMensalInicialSemCoeficiente) {
		this.rendaMensalInicialSemCoeficiente = rendaMensalInicialSemCoeficiente;
	}

}
