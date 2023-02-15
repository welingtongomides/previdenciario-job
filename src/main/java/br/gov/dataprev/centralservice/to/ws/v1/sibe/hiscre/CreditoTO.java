package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.math.BigDecimal;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "creditoTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class CreditoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long idCredito;
	private Long dtCompetenciaCredito;
	private Long nb;
	private String dtInicioPeriodo;
	private String dtFimPeriodo;
	private String dtPgtoCredito;
	private Boolean inCreditoPago;
	private Boolean inRetornoBanco;
	private BigDecimal valorLiquido;
	private String dtInicioValidade;
	private String dtFimValidade;
	private Long nitRecebedor;
	private Integer idAapOrgaoPagador;
	private AAPTO orgaoPagadorTO;
	private String dtMovimentacao;
	private MeioPagamentoTO meioPagamentoTO;
	private OrigemCreditoTO origemCreditoTO;
	private OcorrenciaTO ocorrenciaTO;
	private List<RubricaCreditoTO> rubricasCreditoTO;
	private Integer idMoeda;
	private MoedaTO moedaTO;
	private TipoCredito tipoCredito;
	private EspecieBeneficioTO especieBeneficioTO;
	private Boolean creditoInvalido;
	private Boolean estorno;
	private Boolean isentoIR;
	private InvalidacaoTO invalidacaoTO;
	private TipoStatusCredito tipoStatusCredito;
	private int statusCreditoRetorno;

	private String dib;
	private String dip;
	private String dcb;
	private BigDecimal mr;

	public Long getIdCredito() {
		return idCredito;
	}

	public void setIdCredito(Long idCredito) {
		this.idCredito = idCredito;
	}

	public Long getDtCompetenciaCredito() {
		return dtCompetenciaCredito;
	}

	@JsonIgnore
	public String getDtCompetenciaCreditoFormatada() {
		String dtCompetenciaCreditoFormatada = null;
		if (dtCompetenciaCredito != null) {
			Long mes = dtCompetenciaCredito % 100;
			Long ano = dtCompetenciaCredito / 100;
			dtCompetenciaCreditoFormatada = (mes < 10L ? "0" : "") + mes.toString() + "/" + ano.toString();
		}
		return dtCompetenciaCreditoFormatada;
	}

	public void setDtCompetenciaCredito(Long dtCompetenciaCredito) {
		this.dtCompetenciaCredito = dtCompetenciaCredito;
	}

	public Long getNb() {
		return nb;
	}

	public void setNb(Long nb) {
		this.nb = nb;
	}

	public String getDtInicioPeriodo() {
		return dtInicioPeriodo;
	}

	public void setDtInicioPeriodo(String dtInicioPeriodo) {
		this.dtInicioPeriodo = dtInicioPeriodo;
	}

	public String getDtFimPeriodo() {
		return dtFimPeriodo;
	}

	public void setDtFimPeriodo(String dtFimPeriodo) {
		this.dtFimPeriodo = dtFimPeriodo;
	}

	public String getDtPgtoCredito() {
		return dtPgtoCredito;
	}

	public void setDtPgtoCredito(String dtPgtoCredito) {
		this.dtPgtoCredito = dtPgtoCredito;
	}

	public Boolean getInCreditoPago() {
		return inCreditoPago;
	}

	public void setInCreditoPago(Boolean inCreditoPago) {
		this.inCreditoPago = inCreditoPago;
	}

	public Boolean getInRetornoBanco() {
		return inRetornoBanco;
	}

	public void setInRetornoBanco(Boolean inRetornoBanco) {
		this.inRetornoBanco = inRetornoBanco;
	}

	public BigDecimal getValorLiquido() {
		return valorLiquido;
	}

	public void setValorLiquido(BigDecimal valorLiquido) {
		this.valorLiquido = valorLiquido;
	}

	public String getDtInicioValidade() {
		return dtInicioValidade;
	}

	public void setDtInicioValidade(String dtInicioValidade) {
		this.dtInicioValidade = dtInicioValidade;
	}

	public String getDtFimValidade() {
		return dtFimValidade;
	}

	public void setDtFimValidade(String dtFimValidade) {
		this.dtFimValidade = dtFimValidade;
	}

	public Long getNitRecebedor() {
		return nitRecebedor;
	}

	public void setNitRecebedor(Long nitRecebedor) {
		this.nitRecebedor = nitRecebedor;
	}

	public Integer getIdAapOrgaoPagador() {
		return idAapOrgaoPagador;
	}

	public void setIdAapOrgaoPagador(Integer idAapOrgaoPagador) {
		this.idAapOrgaoPagador = idAapOrgaoPagador;
	}

	public AAPTO getOrgaoPagadorTO() {
		return orgaoPagadorTO;
	}

	public void setOrgaoPagadorTO(AAPTO orgaoPagadorTO) {
		this.orgaoPagadorTO = orgaoPagadorTO;
	}

	public String getDtMovimentacao() {
		return dtMovimentacao;
	}

	public void setDtMovimentacao(String dtMovimentacao) {
		this.dtMovimentacao = dtMovimentacao;
	}

	public MeioPagamentoTO getMeioPagamentoTO() {
		return meioPagamentoTO;
	}

	public void setMeioPagamentoTO(MeioPagamentoTO meioPagamentoTO) {
		this.meioPagamentoTO = meioPagamentoTO;
	}

	public OrigemCreditoTO getOrigemCreditoTO() {
		return origemCreditoTO;
	}

	public void setOrigemCreditoTO(OrigemCreditoTO origemCreditoTO) {
		this.origemCreditoTO = origemCreditoTO;
	}

	public OcorrenciaTO getOcorrenciaTO() {
		return ocorrenciaTO;
	}

	public void setOcorrenciaTO(OcorrenciaTO ocorrencia) {
		this.ocorrenciaTO = ocorrencia;
	}

	public List<RubricaCreditoTO> getRubricasCreditoTO() {
		return rubricasCreditoTO;
	}

	public void setRubricasCreditoTO(List<RubricaCreditoTO> rubricasCreditoTO) {
		this.rubricasCreditoTO = rubricasCreditoTO;
	}

	public Integer getIdMoeda() {
		return idMoeda;
	}

	public void setIdMoeda(Integer idMoeda) {
		this.idMoeda = idMoeda;
	}

	public MoedaTO getMoedaTO() {
		return moedaTO;
	}

	public void setMoedaTO(MoedaTO moedaTO) {
		this.moedaTO = moedaTO;
	}

	public TipoCredito getTipoCredito() {
		return tipoCredito;
	}

	public void setTipoCredito(TipoCredito tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

	public EspecieBeneficioTO getEspecieBeneficioTO() {
		return especieBeneficioTO;
	}

	public void setEspecieBeneficioTO(EspecieBeneficioTO especieBeneficioTO) {
		this.especieBeneficioTO = especieBeneficioTO;
	}

	public Boolean getCreditoInvalido() {
		return creditoInvalido;
	}

	public void setCreditoInvalido(Boolean creditoInvalido) {
		this.creditoInvalido = creditoInvalido;
	}

	public Boolean getEstorno() {
		return estorno;
	}

	public void setEstorno(Boolean estorno) {
		this.estorno = estorno;
	}

	public Boolean getIsentoIR() {
		return isentoIR;
	}

	public void setIsentoIR(Boolean isentoIR) {
		this.isentoIR = isentoIR;
	}

	public InvalidacaoTO getInvalidacaoTO() {
		return invalidacaoTO;
	}

	public void setInvalidacaoTO(InvalidacaoTO invalidacaoTO) {
		this.invalidacaoTO = invalidacaoTO;
	}

	public TipoStatusCredito getTipoStatusCredito() {
		return tipoStatusCredito;
	}

	public void setTipoStatusCredito(TipoStatusCredito tipoStatusCredito) {
		this.tipoStatusCredito = tipoStatusCredito;
	}

	public int getStatusCreditoRetorno() {
		return statusCreditoRetorno;
	}

	public void setStatusCreditoRetorno(int statusCreditoRetorno) {
		this.statusCreditoRetorno = statusCreditoRetorno;
	}

	public String getDib() {
		return dib;
	}

	public void setDib(String dib) {
		this.dib = dib;
	}

	public String getDip() {
		return dip;
	}

	public void setDip(String dip) {
		this.dip = dip;
	}

	public String getDcb() {
		return dcb;
	}

	public void setDcb(String dcb) {
		this.dcb = dcb;
	}

	public BigDecimal getMr() {
		return mr;
	}

	public void setMr(BigDecimal mr) {
		this.mr = mr;
	}

}
