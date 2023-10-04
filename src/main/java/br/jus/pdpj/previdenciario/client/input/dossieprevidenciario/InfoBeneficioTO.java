package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InfoBeneficioTO
 */
@Validated

public class InfoBeneficioTO {
	@JsonProperty("nome")
	private String nome = null;

	@JsonProperty("nit")
	private String nit = null;

	@JsonProperty("idAps")
	private String idAps = null;

	@JsonProperty("numeroENomeAps")
	private String numeroENomeAps = null;

	@JsonProperty("numeroBeneficio")
	private String numeroBeneficio = null;

	@JsonProperty("dataConcessaoBeneficio")
	private String dataConcessaoBeneficio = null;

	@JsonProperty("tipoBeneficio")
	private String tipoBeneficio = null;

	@JsonProperty("dataRequerimento")
	private String dataRequerimento = null;

	@JsonProperty("valorRendaMensal")
	private String valorRendaMensal = null;

	@JsonProperty("inicioVigencia")
	private String inicioVigencia = null;

	@JsonProperty("diaUtilPagamento")
	private String diaUtilPagamento = null;

	@JsonProperty("infoDependenteInvalido")
	private String infoDependenteInvalido = null;

	@JsonProperty("codigoBeneficio")
	private String codigoBeneficio = null;

	@JsonProperty("valorRendaMensalSemMoeda")
	private String valorRendaMensalSemMoeda = null;

	@JsonProperty("tipoBeneficioSemCodigo")
	private String tipoBeneficioSemCodigo = null;

	@JsonProperty("dataInicioPagamento")
	private String dataInicioPagamento = null;

	@JsonProperty("sexo")
	private String sexo = null;

	@JsonProperty("cpf")
	private String cpf = null;

	@JsonProperty("instituidor")
	private String instituidor = null;

	@JsonProperty("percentualPensao")
	private String percentualPensao = null;

	@JsonProperty("salarioBeneficio")
	private String salarioBeneficio = null;

	@JsonProperty("valorBaseCalculo")
	private String valorBaseCalculo = null;

	@JsonProperty("coeficiente")
	private String coeficiente = null;

	@JsonProperty("nbAnterior")
	private String nbAnterior = null;

	@JsonProperty("nbBase")
	private String nbBase = null;

	@JsonProperty("nDependentes")
	private String nDependentes = null;

	@JsonProperty("numeroDependentes")
	private String numeroDependentes = null;

	@JsonProperty("tpCalculo")
	private String tpCalculo = null;

	@JsonProperty("tpCalculoDescricao")
	private String tpCalculoDescricao = null;

	@JsonProperty("cpfFormatado")
	private String cpfFormatado = null;

	@JsonProperty("numeroBeneficioFormatado")
	private String numeroBeneficioFormatado = null;

	@JsonProperty("nbAnteriorFormatado")
	private String nbAnteriorFormatado = null;

	@JsonProperty("nbBaseFormatado")
	private String nbBaseFormatado = null;

	public InfoBeneficioTO nome(String nome) {
		this.nome = nome;
		return this;
	}

	/**
	 * Get nome
	 * 
	 * @return nome
	 **/
	@ApiModelProperty(value = "")

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public InfoBeneficioTO nit(String nit) {
		this.nit = nit;
		return this;
	}

	/**
	 * Get nit
	 * 
	 * @return nit
	 **/
	@ApiModelProperty(value = "")

	public String getNit() {
		return nit;
	}

	public void setNit(String nit) {
		this.nit = nit;
	}

	public InfoBeneficioTO idAps(String idAps) {
		this.idAps = idAps;
		return this;
	}

	/**
	 * Get idAps
	 * 
	 * @return idAps
	 **/
	@ApiModelProperty(value = "")

	public String getIdAps() {
		return idAps;
	}

	public void setIdAps(String idAps) {
		this.idAps = idAps;
	}

	public InfoBeneficioTO numeroENomeAps(String numeroENomeAps) {
		this.numeroENomeAps = numeroENomeAps;
		return this;
	}

	/**
	 * Get numeroENomeAps
	 * 
	 * @return numeroENomeAps
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroENomeAps() {
		return numeroENomeAps;
	}

	public void setNumeroENomeAps(String numeroENomeAps) {
		this.numeroENomeAps = numeroENomeAps;
	}

	public InfoBeneficioTO numeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
		return this;
	}

	/**
	 * Get numeroBeneficio
	 * 
	 * @return numeroBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroBeneficio() {
		return numeroBeneficio;
	}

	public void setNumeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
	}

	public InfoBeneficioTO dataConcessaoBeneficio(String dataConcessaoBeneficio) {
		this.dataConcessaoBeneficio = dataConcessaoBeneficio;
		return this;
	}

	/**
	 * Get dataConcessaoBeneficio
	 * 
	 * @return dataConcessaoBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getDataConcessaoBeneficio() {
		return dataConcessaoBeneficio;
	}

	public void setDataConcessaoBeneficio(String dataConcessaoBeneficio) {
		this.dataConcessaoBeneficio = dataConcessaoBeneficio;
	}

	public InfoBeneficioTO tipoBeneficio(String tipoBeneficio) {
		this.tipoBeneficio = tipoBeneficio;
		return this;
	}

	/**
	 * Get tipoBeneficio
	 * 
	 * @return tipoBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getTipoBeneficio() {
		return tipoBeneficio;
	}

	public void setTipoBeneficio(String tipoBeneficio) {
		this.tipoBeneficio = tipoBeneficio;
	}

	public InfoBeneficioTO dataRequerimento(String dataRequerimento) {
		this.dataRequerimento = dataRequerimento;
		return this;
	}

	/**
	 * Get dataRequerimento
	 * 
	 * @return dataRequerimento
	 **/
	@ApiModelProperty(value = "")

	public String getDataRequerimento() {
		return dataRequerimento;
	}

	public void setDataRequerimento(String dataRequerimento) {
		this.dataRequerimento = dataRequerimento;
	}

	public InfoBeneficioTO valorRendaMensal(String valorRendaMensal) {
		this.valorRendaMensal = valorRendaMensal;
		return this;
	}

	/**
	 * Get valorRendaMensal
	 * 
	 * @return valorRendaMensal
	 **/
	@ApiModelProperty(value = "")

	public String getValorRendaMensal() {
		return valorRendaMensal;
	}

	public void setValorRendaMensal(String valorRendaMensal) {
		this.valorRendaMensal = valorRendaMensal;
	}

	public InfoBeneficioTO inicioVigencia(String inicioVigencia) {
		this.inicioVigencia = inicioVigencia;
		return this;
	}

	/**
	 * Get inicioVigencia
	 * 
	 * @return inicioVigencia
	 **/
	@ApiModelProperty(value = "")

	public String getInicioVigencia() {
		return inicioVigencia;
	}

	public void setInicioVigencia(String inicioVigencia) {
		this.inicioVigencia = inicioVigencia;
	}

	public InfoBeneficioTO diaUtilPagamento(String diaUtilPagamento) {
		this.diaUtilPagamento = diaUtilPagamento;
		return this;
	}

	/**
	 * Get diaUtilPagamento
	 * 
	 * @return diaUtilPagamento
	 **/
	@ApiModelProperty(value = "")

	public String getDiaUtilPagamento() {
		return diaUtilPagamento;
	}

	public void setDiaUtilPagamento(String diaUtilPagamento) {
		this.diaUtilPagamento = diaUtilPagamento;
	}

	public InfoBeneficioTO infoDependenteInvalido(String infoDependenteInvalido) {
		this.infoDependenteInvalido = infoDependenteInvalido;
		return this;
	}

	/**
	 * Get infoDependenteInvalido
	 * 
	 * @return infoDependenteInvalido
	 **/
	@ApiModelProperty(value = "")

	public String getInfoDependenteInvalido() {
		return infoDependenteInvalido;
	}

	public void setInfoDependenteInvalido(String infoDependenteInvalido) {
		this.infoDependenteInvalido = infoDependenteInvalido;
	}

	public InfoBeneficioTO codigoBeneficio(String codigoBeneficio) {
		this.codigoBeneficio = codigoBeneficio;
		return this;
	}

	/**
	 * Get codigoBeneficio
	 * 
	 * @return codigoBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getCodigoBeneficio() {
		return codigoBeneficio;
	}

	public void setCodigoBeneficio(String codigoBeneficio) {
		this.codigoBeneficio = codigoBeneficio;
	}

	public InfoBeneficioTO valorRendaMensalSemMoeda(String valorRendaMensalSemMoeda) {
		this.valorRendaMensalSemMoeda = valorRendaMensalSemMoeda;
		return this;
	}

	/**
	 * Get valorRendaMensalSemMoeda
	 * 
	 * @return valorRendaMensalSemMoeda
	 **/
	@ApiModelProperty(value = "")

	public String getValorRendaMensalSemMoeda() {
		return valorRendaMensalSemMoeda;
	}

	public void setValorRendaMensalSemMoeda(String valorRendaMensalSemMoeda) {
		this.valorRendaMensalSemMoeda = valorRendaMensalSemMoeda;
	}

	public InfoBeneficioTO tipoBeneficioSemCodigo(String tipoBeneficioSemCodigo) {
		this.tipoBeneficioSemCodigo = tipoBeneficioSemCodigo;
		return this;
	}

	/**
	 * Get tipoBeneficioSemCodigo
	 * 
	 * @return tipoBeneficioSemCodigo
	 **/
	@ApiModelProperty(value = "")

	public String getTipoBeneficioSemCodigo() {
		return tipoBeneficioSemCodigo;
	}

	public void setTipoBeneficioSemCodigo(String tipoBeneficioSemCodigo) {
		this.tipoBeneficioSemCodigo = tipoBeneficioSemCodigo;
	}

	public InfoBeneficioTO dataInicioPagamento(String dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
		return this;
	}

	/**
	 * Get dataInicioPagamento
	 * 
	 * @return dataInicioPagamento
	 **/
	@ApiModelProperty(value = "")

	public String getDataInicioPagamento() {
		return dataInicioPagamento;
	}

	public void setDataInicioPagamento(String dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
	}

	public InfoBeneficioTO sexo(String sexo) {
		this.sexo = sexo;
		return this;
	}

	/**
	 * Get sexo
	 * 
	 * @return sexo
	 **/
	@ApiModelProperty(value = "")

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public InfoBeneficioTO cpf(String cpf) {
		this.cpf = cpf;
		return this;
	}

	/**
	 * Get cpf
	 * 
	 * @return cpf
	 **/
	@ApiModelProperty(value = "")

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public InfoBeneficioTO instituidor(String instituidor) {
		this.instituidor = instituidor;
		return this;
	}

	/**
	 * Get instituidor
	 * 
	 * @return instituidor
	 **/
	@ApiModelProperty(value = "")

	public String getInstituidor() {
		return instituidor;
	}

	public void setInstituidor(String instituidor) {
		this.instituidor = instituidor;
	}

	public InfoBeneficioTO percentualPensao(String percentualPensao) {
		this.percentualPensao = percentualPensao;
		return this;
	}

	/**
	 * Get percentualPensao
	 * 
	 * @return percentualPensao
	 **/
	@ApiModelProperty(value = "")

	public String getPercentualPensao() {
		return percentualPensao;
	}

	public void setPercentualPensao(String percentualPensao) {
		this.percentualPensao = percentualPensao;
	}

	public InfoBeneficioTO salarioBeneficio(String salarioBeneficio) {
		this.salarioBeneficio = salarioBeneficio;
		return this;
	}

	/**
	 * Get salarioBeneficio
	 * 
	 * @return salarioBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getSalarioBeneficio() {
		return salarioBeneficio;
	}

	public void setSalarioBeneficio(String salarioBeneficio) {
		this.salarioBeneficio = salarioBeneficio;
	}

	public InfoBeneficioTO valorBaseCalculo(String valorBaseCalculo) {
		this.valorBaseCalculo = valorBaseCalculo;
		return this;
	}

	/**
	 * Get valorBaseCalculo
	 * 
	 * @return valorBaseCalculo
	 **/
	@ApiModelProperty(value = "")

	public String getValorBaseCalculo() {
		return valorBaseCalculo;
	}

	public void setValorBaseCalculo(String valorBaseCalculo) {
		this.valorBaseCalculo = valorBaseCalculo;
	}

	public InfoBeneficioTO coeficiente(String coeficiente) {
		this.coeficiente = coeficiente;
		return this;
	}

	/**
	 * Get coeficiente
	 * 
	 * @return coeficiente
	 **/
	@ApiModelProperty(value = "")

	public String getCoeficiente() {
		return coeficiente;
	}

	public void setCoeficiente(String coeficiente) {
		this.coeficiente = coeficiente;
	}

	public InfoBeneficioTO nbAnterior(String nbAnterior) {
		this.nbAnterior = nbAnterior;
		return this;
	}

	/**
	 * Get nbAnterior
	 * 
	 * @return nbAnterior
	 **/
	@ApiModelProperty(value = "")

	public String getNbAnterior() {
		return nbAnterior;
	}

	public void setNbAnterior(String nbAnterior) {
		this.nbAnterior = nbAnterior;
	}

	public InfoBeneficioTO nbBase(String nbBase) {
		this.nbBase = nbBase;
		return this;
	}

	/**
	 * Get nbBase
	 * 
	 * @return nbBase
	 **/
	@ApiModelProperty(value = "")

	public String getNbBase() {
		return nbBase;
	}

	public void setNbBase(String nbBase) {
		this.nbBase = nbBase;
	}

	public InfoBeneficioTO getnDependentes(String nDependentes) {
		this.nDependentes = nDependentes;
		return this;
	}

	/**
	 * Get getnDependentes
	 * 
	 * @return getnDependentes
	 **/
	@ApiModelProperty(value = "")

	public String getnDependentes() {
		return nDependentes;
	}

	public void setnDependentes(String nDependentes) {
		this.nDependentes = nDependentes;
	}

	public InfoBeneficioTO numeroDependentes(String numeroDependentes) {
		this.numeroDependentes = numeroDependentes;
		return this;
	}

	/**
	 * Get numeroDependentes
	 * 
	 * @return numeroDependentes
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroDependentes() {
		return numeroDependentes;
	}

	public void setNumeroDependentes(String numeroDependentes) {
		this.numeroDependentes = numeroDependentes;
	}

	public InfoBeneficioTO tpCalculo(String tpCalculo) {
		this.tpCalculo = tpCalculo;
		return this;
	}

	/**
	 * Get tpCalculo
	 * 
	 * @return tpCalculo
	 **/
	@ApiModelProperty(value = "")

	public String getTpCalculo() {
		return tpCalculo;
	}

	public void setTpCalculo(String tpCalculo) {
		this.tpCalculo = tpCalculo;
	}

	public InfoBeneficioTO tpCalculoDescricao(String tpCalculoDescricao) {
		this.tpCalculoDescricao = tpCalculoDescricao;
		return this;
	}

	/**
	 * Get tpCalculoDescricao
	 * 
	 * @return tpCalculoDescricao
	 **/
	@ApiModelProperty(value = "")

	public String getTpCalculoDescricao() {
		return tpCalculoDescricao;
	}

	public void setTpCalculoDescricao(String tpCalculoDescricao) {
		this.tpCalculoDescricao = tpCalculoDescricao;
	}

	public InfoBeneficioTO cpfFormatado(String cpfFormatado) {
		this.cpfFormatado = cpfFormatado;
		return this;
	}

	/**
	 * Get cpfFormatado
	 * 
	 * @return cpfFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getCpfFormatado() {
		return cpfFormatado;
	}

	public void setCpfFormatado(String cpfFormatado) {
		this.cpfFormatado = cpfFormatado;
	}

	public InfoBeneficioTO numeroBeneficioFormatado(String numeroBeneficioFormatado) {
		this.numeroBeneficioFormatado = numeroBeneficioFormatado;
		return this;
	}

	/**
	 * Get numeroBeneficioFormatado
	 * 
	 * @return numeroBeneficioFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroBeneficioFormatado() {
		return numeroBeneficioFormatado;
	}

	public void setNumeroBeneficioFormatado(String numeroBeneficioFormatado) {
		this.numeroBeneficioFormatado = numeroBeneficioFormatado;
	}

	public InfoBeneficioTO nbAnteriorFormatado(String nbAnteriorFormatado) {
		this.nbAnteriorFormatado = nbAnteriorFormatado;
		return this;
	}

	/**
	 * Get nbAnteriorFormatado
	 * 
	 * @return nbAnteriorFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getNbAnteriorFormatado() {
		return nbAnteriorFormatado;
	}

	public void setNbAnteriorFormatado(String nbAnteriorFormatado) {
		this.nbAnteriorFormatado = nbAnteriorFormatado;
	}

	public InfoBeneficioTO nbBaseFormatado(String nbBaseFormatado) {
		this.nbBaseFormatado = nbBaseFormatado;
		return this;
	}

	/**
	 * Get nbBaseFormatado
	 * 
	 * @return nbBaseFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getNbBaseFormatado() {
		return nbBaseFormatado;
	}

	public void setNbBaseFormatado(String nbBaseFormatado) {
		this.nbBaseFormatado = nbBaseFormatado;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		InfoBeneficioTO infoBeneficioTO = (InfoBeneficioTO) o;
		return Objects.equals(this.nome, infoBeneficioTO.nome) && Objects.equals(this.nit, infoBeneficioTO.nit)
				&& Objects.equals(this.idAps, infoBeneficioTO.idAps)
				&& Objects.equals(this.numeroENomeAps, infoBeneficioTO.numeroENomeAps)
				&& Objects.equals(this.numeroBeneficio, infoBeneficioTO.numeroBeneficio)
				&& Objects.equals(this.dataConcessaoBeneficio, infoBeneficioTO.dataConcessaoBeneficio)
				&& Objects.equals(this.tipoBeneficio, infoBeneficioTO.tipoBeneficio)
				&& Objects.equals(this.dataRequerimento, infoBeneficioTO.dataRequerimento)
				&& Objects.equals(this.valorRendaMensal, infoBeneficioTO.valorRendaMensal)
				&& Objects.equals(this.inicioVigencia, infoBeneficioTO.inicioVigencia)
				&& Objects.equals(this.diaUtilPagamento, infoBeneficioTO.diaUtilPagamento)
				&& Objects.equals(this.infoDependenteInvalido, infoBeneficioTO.infoDependenteInvalido)
				&& Objects.equals(this.codigoBeneficio, infoBeneficioTO.codigoBeneficio)
				&& Objects.equals(this.valorRendaMensalSemMoeda, infoBeneficioTO.valorRendaMensalSemMoeda)
				&& Objects.equals(this.tipoBeneficioSemCodigo, infoBeneficioTO.tipoBeneficioSemCodigo)
				&& Objects.equals(this.dataInicioPagamento, infoBeneficioTO.dataInicioPagamento)
				&& Objects.equals(this.sexo, infoBeneficioTO.sexo) && Objects.equals(this.cpf, infoBeneficioTO.cpf)
				&& Objects.equals(this.instituidor, infoBeneficioTO.instituidor)
				&& Objects.equals(this.percentualPensao, infoBeneficioTO.percentualPensao)
				&& Objects.equals(this.salarioBeneficio, infoBeneficioTO.salarioBeneficio)
				&& Objects.equals(this.valorBaseCalculo, infoBeneficioTO.valorBaseCalculo)
				&& Objects.equals(this.coeficiente, infoBeneficioTO.coeficiente)
				&& Objects.equals(this.nbAnterior, infoBeneficioTO.nbAnterior)
				&& Objects.equals(this.nbBase, infoBeneficioTO.nbBase)
				&& Objects.equals(this.nDependentes, infoBeneficioTO.nDependentes)
				&& Objects.equals(this.numeroDependentes, infoBeneficioTO.numeroDependentes)
				&& Objects.equals(this.tpCalculo, infoBeneficioTO.tpCalculo)
				&& Objects.equals(this.tpCalculoDescricao, infoBeneficioTO.tpCalculoDescricao)
				&& Objects.equals(this.cpfFormatado, infoBeneficioTO.cpfFormatado)
				&& Objects.equals(this.numeroBeneficioFormatado, infoBeneficioTO.numeroBeneficioFormatado)
				&& Objects.equals(this.nbAnteriorFormatado, infoBeneficioTO.nbAnteriorFormatado)
				&& Objects.equals(this.nbBaseFormatado, infoBeneficioTO.nbBaseFormatado);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nome, nit, idAps, numeroENomeAps, numeroBeneficio, dataConcessaoBeneficio, tipoBeneficio,
				dataRequerimento, valorRendaMensal, inicioVigencia, diaUtilPagamento, infoDependenteInvalido,
				codigoBeneficio, valorRendaMensalSemMoeda, tipoBeneficioSemCodigo, dataInicioPagamento, sexo, cpf,
				instituidor, percentualPensao, salarioBeneficio, valorBaseCalculo, coeficiente, nbAnterior, nbBase,
				nDependentes, numeroDependentes, tpCalculo, tpCalculoDescricao, cpfFormatado,
				numeroBeneficioFormatado, nbAnteriorFormatado, nbBaseFormatado);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class InfoBeneficioTO {\n");

		sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
		sb.append("    nit: ").append(toIndentedString(nit)).append("\n");
		sb.append("    idAps: ").append(toIndentedString(idAps)).append("\n");
		sb.append("    numeroENomeAps: ").append(toIndentedString(numeroENomeAps)).append("\n");
		sb.append("    numeroBeneficio: ").append(toIndentedString(numeroBeneficio)).append("\n");
		sb.append("    dataConcessaoBeneficio: ").append(toIndentedString(dataConcessaoBeneficio)).append("\n");
		sb.append("    tipoBeneficio: ").append(toIndentedString(tipoBeneficio)).append("\n");
		sb.append("    dataRequerimento: ").append(toIndentedString(dataRequerimento)).append("\n");
		sb.append("    valorRendaMensal: ").append(toIndentedString(valorRendaMensal)).append("\n");
		sb.append("    inicioVigencia: ").append(toIndentedString(inicioVigencia)).append("\n");
		sb.append("    diaUtilPagamento: ").append(toIndentedString(diaUtilPagamento)).append("\n");
		sb.append("    infoDependenteInvalido: ").append(toIndentedString(infoDependenteInvalido)).append("\n");
		sb.append("    codigoBeneficio: ").append(toIndentedString(codigoBeneficio)).append("\n");
		sb.append("    valorRendaMensalSemMoeda: ").append(toIndentedString(valorRendaMensalSemMoeda)).append("\n");
		sb.append("    tipoBeneficioSemCodigo: ").append(toIndentedString(tipoBeneficioSemCodigo)).append("\n");
		sb.append("    dataInicioPagamento: ").append(toIndentedString(dataInicioPagamento)).append("\n");
		sb.append("    sexo: ").append(toIndentedString(sexo)).append("\n");
		sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
		sb.append("    instituidor: ").append(toIndentedString(instituidor)).append("\n");
		sb.append("    percentualPensao: ").append(toIndentedString(percentualPensao)).append("\n");
		sb.append("    salarioBeneficio: ").append(toIndentedString(salarioBeneficio)).append("\n");
		sb.append("    valorBaseCalculo: ").append(toIndentedString(valorBaseCalculo)).append("\n");
		sb.append("    coeficiente: ").append(toIndentedString(coeficiente)).append("\n");
		sb.append("    nbAnterior: ").append(toIndentedString(nbAnterior)).append("\n");
		sb.append("    nbBase: ").append(toIndentedString(nbBase)).append("\n");
		sb.append("    getnDependentes: ").append(toIndentedString(nDependentes)).append("\n");
		sb.append("    numeroDependentes: ").append(toIndentedString(numeroDependentes)).append("\n");
		sb.append("    tpCalculo: ").append(toIndentedString(tpCalculo)).append("\n");
		sb.append("    tpCalculoDescricao: ").append(toIndentedString(tpCalculoDescricao)).append("\n");
		sb.append("    cpfFormatado: ").append(toIndentedString(cpfFormatado)).append("\n");
		sb.append("    numeroBeneficioFormatado: ").append(toIndentedString(numeroBeneficioFormatado)).append("\n");
		sb.append("    nbAnteriorFormatado: ").append(toIndentedString(nbAnteriorFormatado)).append("\n");
		sb.append("    nbBaseFormatado: ").append(toIndentedString(nbBaseFormatado)).append("\n");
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
