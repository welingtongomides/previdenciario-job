package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.util.FormatUtils;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "infoBeneficioTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class InfoBeneficioTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String nome;
	private String nit;
	private String idAps;
	private String numeroENomeAps;
	private String numeroBeneficio;
	private String dataConcessaoBeneficio;
	private String tipoBeneficio;
	private String dataRequerimento;
	private String valorRendaMensal;
	private String inicioVigencia;
	private String diaUtilPagamento;
	private String infoDependenteInvalido;
	private String codigoBeneficio;
	// campos novos
	private String valorRendaMensalSemMoeda;
	private String tipoBeneficioSemCodigo;
	private String dataInicioPagamento;
	private String sexo;
	private String cpf;
	private String instituidor;
	private String percentualPensao;
	private String salarioBeneficio;
	private String valorBaseCalculo;
	private String coeficiente;
	private String nbAnterior;
	private String nbBase;
	private String nDependentes;
	private String numeroDependentes;
	// campos novos B42
	private String tpCalculo;
	private String tpCalculoDescricao;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNit() {
		return nit;
	}

	public void setNit(String nit) {
		this.nit = nit;
	}

	public String getIdAps() {
		return idAps;
	}

	public void setIdAps(String idAps) {
		this.idAps = idAps;
	}

	public String getNumeroENomeAps() {
		return numeroENomeAps;
	}

	public void setNumeroENomeAps(String numeroAps) {
		this.numeroENomeAps = numeroAps;
	}

	public String getNumeroBeneficio() {
		return numeroBeneficio;
	}

	public void setNumeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
	}

	public String getDataConcessaoBeneficio() {
		return dataConcessaoBeneficio;
	}

	public void setDataConcessaoBeneficio(String dataConcessaoBeneficio) {
		this.dataConcessaoBeneficio = dataConcessaoBeneficio;
	}

	public String getTipoBeneficio() {
		return tipoBeneficio;
	}

	public void setTipoBeneficio(String tipoBeneficio) {
		this.tipoBeneficio = tipoBeneficio;
	}

	public String getDataRequerimento() {
		return dataRequerimento;
	}

	public void setDataRequerimento(String dataRequerimento) {
		this.dataRequerimento = dataRequerimento;
	}

	public String getValorRendaMensal() {
		return valorRendaMensal;
	}

	public void setValorRendaMensal(String valorRendaMensal) {
		this.valorRendaMensal = valorRendaMensal;
	}

	public String getTipoBeneficioSemCodigo() {
		return tipoBeneficioSemCodigo;
	}

	public void setTipoBeneficioSemCodigo(String tipoBeneficioSemCodigo) {
		this.tipoBeneficioSemCodigo = tipoBeneficioSemCodigo;
	}

	public String getInicioVigencia() {
		return inicioVigencia;
	}

	public void setInicioVigencia(String inicioVigencia) {
		this.inicioVigencia = inicioVigencia;
	}

	public String getDiaUtilPagamento() {
		return diaUtilPagamento;
	}

	public void setDiaUtilPagamento(String diaUtilPagamento) {
		this.diaUtilPagamento = diaUtilPagamento;
	}

	public String getInfoDependenteInvalido() {
		return infoDependenteInvalido;
	}

	public void setInfoDependenteInvalido(String infoDependenteInvalido) {
		this.infoDependenteInvalido = infoDependenteInvalido;
	}

	public String getCodigoBeneficio() {
		return codigoBeneficio;
	}

	public void setCodigoBeneficio(String codigoBeneficio) {
		this.codigoBeneficio = codigoBeneficio;
	}

	public String getValorRendaMensalSemMoeda() {
		return valorRendaMensalSemMoeda;
	}

	public void setValorRendaMensalSemMoeda(String valorRendaMensalSemMoeda) {
		this.valorRendaMensalSemMoeda = valorRendaMensalSemMoeda;
	}

	public String getDataInicioPagamento() {
		return dataInicioPagamento;
	}

	public void setDataInicioPagamento(String dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getInstituidor() {
		return instituidor;
	}

	public void setInstituidor(String instituidor) {
		this.instituidor = instituidor;
	}

	public String getPercentualPensao() {
		return percentualPensao;
	}

	public void setPercentualPensao(String percentualPensao) {
		this.percentualPensao = percentualPensao;
	}

	public String getSalarioBeneficio() {
		return salarioBeneficio;
	}

	public void setSalarioBeneficio(String salarioBeneficio) {
		this.salarioBeneficio = salarioBeneficio;
	}

	public String getValorBaseCalculo() {
		return valorBaseCalculo;
	}

	public void setValorBaseCalculo(String valorBaseCalculo) {
		this.valorBaseCalculo = valorBaseCalculo;
	}

	public String getCoeficiente() {
		return coeficiente;
	}

	public void setCoeficiente(String coeficiente) {
		this.coeficiente = coeficiente;
	}

	public String getNbAnterior() {
		return nbAnterior;
	}

	public void setNbAnterior(String nbAnterior) {
		this.nbAnterior = nbAnterior;
	}

	public String getNbBase() {
		return nbBase;
	}

	public void setNbBase(String nbBase) {
		this.nbBase = nbBase;
	}

	public String getnDependentes() {
		return nDependentes;
	}

	public void setnDependentes(String nDependentes) {
		this.nDependentes = nDependentes;
	}

	public String getNumeroDependentes() {
		return numeroDependentes;
	}

	public void setNumeroDependentes(String numeroDependentes) {
		this.numeroDependentes = numeroDependentes;
	}

	public String getNumeroBeneficioFormatado() {
		return (numeroBeneficio == null || numeroBeneficio.equals("")) ? null
				: FormatUtils.getNbFormatado(Long.valueOf(numeroBeneficio.replace("-", "")));
	}

	public String getNbAnteriorFormatado() {
		return (nbAnterior == null || nbAnterior.equals("")) ? null
				: FormatUtils.getNbFormatado(Long.valueOf(nbAnterior.replace("-", "")));
	}

	public String getNbBaseFormatado() {
		return (nbBase == null || nbBase.equals("")) ? null
				: FormatUtils.getNbFormatado(Long.valueOf(nbBase.replace("-", "")));
	}

	public String getCpfFormatado() {
		return (cpf == null || cpf.equals("")) ? null : FormatUtils.getCpfFormatado(Long.valueOf(cpf.replace("-", "")));
	}

	public String getTpCalculo() {
		return tpCalculo;
	}

	public void setTpCalculo(String tpCalculo) {
		this.tpCalculo = tpCalculo;
	}

	public String getTpCalculoDescricao() {
		return tpCalculoDescricao;
	}

	public void setTpCalculoDescricao(String tpCalculoDescricao) {
		this.tpCalculoDescricao = tpCalculoDescricao;
	}

}
