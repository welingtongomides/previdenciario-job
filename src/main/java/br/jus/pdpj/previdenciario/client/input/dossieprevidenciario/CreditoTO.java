package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * CreditoTO
 */
@Validated
 


public class CreditoTO implements Comparable<CreditoTO>  {

  @JsonProperty("idCredito")
  private Long idCredito = null;

  @JsonProperty("dtCompetenciaCredito")
  private Long dtCompetenciaCredito = null;

  @JsonProperty("nb")
  private Long nb = null;

  @JsonProperty("dtInicioPeriodo")
  private String dtInicioPeriodo = null;

  @JsonProperty("dtFimPeriodo")
  private String dtFimPeriodo = null;

  @JsonProperty("dtPgtoCredito")
  private String dtPgtoCredito = null;

  @JsonProperty("inCreditoPago")
  private Boolean inCreditoPago = null;

  @JsonProperty("inRetornoBanco")
  private Boolean inRetornoBanco = null;

  @JsonProperty("valorLiquido")
  private Double valorLiquido = null;

  @JsonProperty("dtInicioValidade")
  private String dtInicioValidade = null;

  @JsonProperty("dtFimValidade")
  private String dtFimValidade = null;

  @JsonProperty("nitRecebedor")
  private Long nitRecebedor = null;

  @JsonProperty("idAapOrgaoPagador")
  private Integer idAapOrgaoPagador = null;

  @JsonProperty("orgaoPagadorTO")
  private AAPTO orgaoPagadorTO = null;

  @JsonProperty("dtMovimentacao")
  private String dtMovimentacao = null;

  @JsonProperty("meioPagamentoTO")
  private MeioPagamentoTO meioPagamentoTO = null;

  @JsonProperty("origemCreditoTO")
  private OrigemCreditoTO origemCreditoTO = null;

  @JsonProperty("ocorrenciaTO")
  private OcorrenciaTO ocorrenciaTO = null;

  @JsonProperty("rubricasCreditoTO")
  @Valid
  private List<RubricaCreditoTO> rubricasCreditoTO = null;

  @JsonProperty("idMoeda")
  private Integer idMoeda = null;

  @JsonProperty("moedaTO")
  private MoedaTO moedaTO = null;

  @JsonProperty("tipoCredito")
  private TipoCredito tipoCredito = null;

  @JsonProperty("especieBeneficioTO")
  private EspecieBeneficioTO especieBeneficioTO = null;

  @JsonProperty("creditoInvalido")
  private Boolean creditoInvalido = null;

  @JsonProperty("estorno")
  private Boolean estorno = null;

  @JsonProperty("isentoIR")
  private Boolean isentoIR = null;

  @JsonProperty("invalidacaoTO")
  private InvalidacaoTO invalidacaoTO = null;

  @JsonProperty("tipoStatusCredito")
  private TipoStatusCredito tipoStatusCredito = null;

  @JsonProperty("statusCreditoRetorno")
  private Integer statusCreditoRetorno = null;

  @JsonProperty("dib")
  private String dib = null;

  @JsonProperty("dip")
  private String dip = null;

  @JsonProperty("dcb")
  private String dcb = null;

  @JsonProperty("mr")
  private BigDecimal mr = null;
   
  @JsonProperty("nbHiscreTO")
  private NbHiscreTO nbHiscreTO = null;
  
  
  /**
   * Get tipoStatusCredito
   * @return tipoStatusCredito
  **/
  @ApiModelProperty(value = "")

  @Valid

  public NbHiscreTO getNbHiscreTO() {
    return nbHiscreTO;
  }

  public void setNbHiscreTO(NbHiscreTO nbHiscreTO) {
    this.nbHiscreTO = nbHiscreTO;
  }

    public CreditoTO idCredito(Long idCredito) {
    this.idCredito = idCredito;
    return this;
  }

  /**
   * Get idCredito
   * @return idCredito
  **/
  @ApiModelProperty(value = "")


  public Long getIdCredito() {
    return idCredito;
  }

  public void setIdCredito(Long idCredito) {
    this.idCredito = idCredito;
  }

  public CreditoTO dtCompetenciaCredito(Long dtCompetenciaCredito) {
    this.dtCompetenciaCredito = dtCompetenciaCredito;
    return this;
  }

  /**
   * Get dtCompetenciaCredito
   * @return dtCompetenciaCredito
  **/
  @ApiModelProperty(value = "")


  public Long getDtCompetenciaCredito() {
    return dtCompetenciaCredito;
  }

  public void setDtCompetenciaCredito(Long dtCompetenciaCredito) {
    this.dtCompetenciaCredito = dtCompetenciaCredito;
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

  public CreditoTO nb(Long nb) {
    this.nb = nb;
    return this;
  }

  /**
   * Get nb
   * @return nb
  **/
  @ApiModelProperty(value = "")


  public Long getNb() {
    return nb;
  }

  public void setNb(Long nb) {
    this.nb = nb;
  }

  public CreditoTO dtInicioPeriodo(String dtInicioPeriodo) {
    this.dtInicioPeriodo = dtInicioPeriodo;
    return this;
  }

  /**
   * Get dtInicioPeriodo
   * @return dtInicioPeriodo
  **/
  @ApiModelProperty(value = "")


  public String getDtInicioPeriodo() {
    return dtInicioPeriodo;
  }

  public void setDtInicioPeriodo(String dtInicioPeriodo) {
    this.dtInicioPeriodo = dtInicioPeriodo;
  }

  public CreditoTO dtFimPeriodo(String dtFimPeriodo) {
    this.dtFimPeriodo = dtFimPeriodo;
    return this;
  }

  /**
   * Get dtFimPeriodo
   * @return dtFimPeriodo
  **/
  @ApiModelProperty(value = "")


  public String getDtFimPeriodo() {
    return dtFimPeriodo;
  }

  public void setDtFimPeriodo(String dtFimPeriodo) {
    this.dtFimPeriodo = dtFimPeriodo;
  }

  public CreditoTO dtPgtoCredito(String dtPgtoCredito) {
    this.dtPgtoCredito = dtPgtoCredito;
    return this;
  }

  /**
   * Get dtPgtoCredito
   * @return dtPgtoCredito
  **/
  @ApiModelProperty(value = "")


  public String getDtPgtoCredito() {
    return dtPgtoCredito;
  }

  public void setDtPgtoCredito(String dtPgtoCredito) {
    this.dtPgtoCredito = dtPgtoCredito;
  }

  public CreditoTO inCreditoPago(Boolean inCreditoPago) {
    this.inCreditoPago = inCreditoPago;
    return this;
  }

  /**
   * Get inCreditoPago
   * @return inCreditoPago
  **/
  @ApiModelProperty(value = "")


  public Boolean isInCreditoPago() {
    return inCreditoPago;
  }

  public Boolean getInCreditoPago() {
	return inCreditoPago;
}

public void setInCreditoPago(Boolean inCreditoPago) {
    this.inCreditoPago = inCreditoPago;
  }

  public CreditoTO inRetornoBanco(Boolean inRetornoBanco) {
    this.inRetornoBanco = inRetornoBanco;
    return this;
  }

  /**
   * Get inRetornoBanco
   * @return inRetornoBanco
  **/
  @ApiModelProperty(value = "")


  public Boolean isInRetornoBanco() {
    return inRetornoBanco;
  }

  public Boolean getInRetornoBanco() {
	return inRetornoBanco;
}

public void setInRetornoBanco(Boolean inRetornoBanco) {
    this.inRetornoBanco = inRetornoBanco;
  }

  public CreditoTO valorLiquido(Double valorLiquido) {
    this.valorLiquido = valorLiquido;
    return this;
  }

  /**
   * Get valorLiquido
   * @return valorLiquido
  **/
  @ApiModelProperty(value = "")


  public Double getValorLiquido() {
    return valorLiquido;
  }

  public void setValorLiquido(Double valorLiquido) {
    this.valorLiquido = valorLiquido;
  }

  public CreditoTO dtInicioValidade(String dtInicioValidade) {
    this.dtInicioValidade = dtInicioValidade;
    return this;
  }

  /**
   * Get dtInicioValidade
   * @return dtInicioValidade
  **/
  @ApiModelProperty(value = "")


  public String getDtInicioValidade() {
    return dtInicioValidade;
  }

  public void setDtInicioValidade(String dtInicioValidade) {
    this.dtInicioValidade = dtInicioValidade;
  }

  public CreditoTO dtFimValidade(String dtFimValidade) {
    this.dtFimValidade = dtFimValidade;
    return this;
  }

  /**
   * Get dtFimValidade
   * @return dtFimValidade
  **/
  @ApiModelProperty(value = "")


  public String getDtFimValidade() {
    return dtFimValidade;
  }

  public void setDtFimValidade(String dtFimValidade) {
    this.dtFimValidade = dtFimValidade;
  }

  public CreditoTO nitRecebedor(Long nitRecebedor) {
    this.nitRecebedor = nitRecebedor;
    return this;
  }

  /**
   * Get nitRecebedor
   * @return nitRecebedor
  **/
  @ApiModelProperty(value = "")


  public Long getNitRecebedor() {
    return nitRecebedor;
  }

  public void setNitRecebedor(Long nitRecebedor) {
    this.nitRecebedor = nitRecebedor;
  }

  public CreditoTO idAapOrgaoPagador(Integer idAapOrgaoPagador) {
    this.idAapOrgaoPagador = idAapOrgaoPagador;
    return this;
  }

  /**
   * Get idAapOrgaoPagador
   * @return idAapOrgaoPagador
  **/
  @ApiModelProperty(value = "")


  public Integer getIdAapOrgaoPagador() {
    return idAapOrgaoPagador;
  }

  public void setIdAapOrgaoPagador(Integer idAapOrgaoPagador) {
    this.idAapOrgaoPagador = idAapOrgaoPagador;
  }

  public CreditoTO orgaoPagadorTO(AAPTO orgaoPagadorTO) {
    this.orgaoPagadorTO = orgaoPagadorTO;
    return this;
  }

  /**
   * Get orgaoPagadorTO
   * @return orgaoPagadorTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public AAPTO getOrgaoPagadorTO() {
    return orgaoPagadorTO;
  }

  public void setOrgaoPagadorTO(AAPTO orgaoPagadorTO) {
    this.orgaoPagadorTO = orgaoPagadorTO;
  }

  public CreditoTO dtMovimentacao(String dtMovimentacao) {
    this.dtMovimentacao = dtMovimentacao;
    return this;
  }

  /**
   * Get dtMovimentacao
   * @return dtMovimentacao
  **/
  @ApiModelProperty(value = "")


  public String getDtMovimentacao() {
    return dtMovimentacao;
  }

  public void setDtMovimentacao(String dtMovimentacao) {
    this.dtMovimentacao = dtMovimentacao;
  }

  public CreditoTO meioPagamentoTO(MeioPagamentoTO meioPagamentoTO) {
    this.meioPagamentoTO = meioPagamentoTO;
    return this;
  }

  /**
   * Get meioPagamentoTO
   * @return meioPagamentoTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public MeioPagamentoTO getMeioPagamentoTO() {
    return meioPagamentoTO;
  }

  public void setMeioPagamentoTO(MeioPagamentoTO meioPagamentoTO) {
    this.meioPagamentoTO = meioPagamentoTO;
  }

  public CreditoTO origemCreditoTO(OrigemCreditoTO origemCreditoTO) {
    this.origemCreditoTO = origemCreditoTO;
    return this;
  }

  /**
   * Get origemCreditoTO
   * @return origemCreditoTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public OrigemCreditoTO getOrigemCreditoTO() {
    return origemCreditoTO;
  }

  public void setOrigemCreditoTO(OrigemCreditoTO origemCreditoTO) {
    this.origemCreditoTO = origemCreditoTO;
  }

  public CreditoTO ocorrenciaTO(OcorrenciaTO ocorrenciaTO) {
    this.ocorrenciaTO = ocorrenciaTO;
    return this;
  }

  /**
   * Get ocorrenciaTO
   * @return ocorrenciaTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public OcorrenciaTO getOcorrenciaTO() {
    return ocorrenciaTO;
  }

  public void setOcorrenciaTO(OcorrenciaTO ocorrenciaTO) {
    this.ocorrenciaTO = ocorrenciaTO;
  }

  public CreditoTO rubricasCreditoTO(List<RubricaCreditoTO> rubricasCreditoTO) {
    this.rubricasCreditoTO = rubricasCreditoTO;
    return this;
  }

  public CreditoTO addRubricasCreditoTOItem(RubricaCreditoTO rubricasCreditoTOItem) {
    if (this.rubricasCreditoTO == null) {
      this.rubricasCreditoTO = new ArrayList<RubricaCreditoTO>();
    }
    this.rubricasCreditoTO.add(rubricasCreditoTOItem);
    return this;
  }

  /**
   * Get rubricasCreditoTO
   * @return rubricasCreditoTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public List<RubricaCreditoTO> getRubricasCreditoTO() {
    return rubricasCreditoTO;
  }

  public void setRubricasCreditoTO(List<RubricaCreditoTO> rubricasCreditoTO) {
    this.rubricasCreditoTO = rubricasCreditoTO;
  }

  public CreditoTO idMoeda(Integer idMoeda) {
    this.idMoeda = idMoeda;
    return this;
  }

  /**
   * Get idMoeda
   * @return idMoeda
  **/
  @ApiModelProperty(value = "")


  public Integer getIdMoeda() {
    return idMoeda;
  }

  public void setIdMoeda(Integer idMoeda) {
    this.idMoeda = idMoeda;
  }

  public CreditoTO moedaTO(MoedaTO moedaTO) {
    this.moedaTO = moedaTO;
    return this;
  }

  /**
   * Get moedaTO
   * @return moedaTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public MoedaTO getMoedaTO() {
    return moedaTO;
  }

  public void setMoedaTO(MoedaTO moedaTO) {
    this.moedaTO = moedaTO;
  }

  public CreditoTO tipoCredito(TipoCredito tipoCredito) {
    this.tipoCredito = tipoCredito;
    return this;
  }

  /**
   * Get tipoCredito
   * @return tipoCredito
  **/
  @ApiModelProperty(value = "")

  @Valid

  public TipoCredito getTipoCredito() {
    return tipoCredito;
  }

  public void setTipoCredito(TipoCredito tipoCredito) {
    this.tipoCredito = tipoCredito;
  }

  public CreditoTO especieBeneficioTO(EspecieBeneficioTO especieBeneficioTO) {
    this.especieBeneficioTO = especieBeneficioTO;
    return this;
  }

  /**
   * Get especieBeneficioTO
   * @return especieBeneficioTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public EspecieBeneficioTO getEspecieBeneficioTO() {
    return especieBeneficioTO;
  }

  public void setEspecieBeneficioTO(EspecieBeneficioTO especieBeneficioTO) {
    this.especieBeneficioTO = especieBeneficioTO;
  }

  public Boolean getCreditoInvalido() {
		return creditoInvalido;
	}

  public CreditoTO creditoInvalido(Boolean creditoInvalido) {
    this.creditoInvalido = creditoInvalido;
    return this;
  }

  /**
   * Get creditoInvalido
   * @return creditoInvalido
  **/
  @ApiModelProperty(value = "")


  public Boolean isCreditoInvalido() {
    return creditoInvalido;
  }

  public void setCreditoInvalido(Boolean creditoInvalido) {
    this.creditoInvalido = creditoInvalido;
  }

  public CreditoTO estorno(Boolean estorno) {
    this.estorno = estorno;
    return this;
  }

  /**
   * Get estorno
   * @return estorno
  **/
  @ApiModelProperty(value = "")


  public Boolean isEstorno() {
    return estorno;
  }

  public void setEstorno(Boolean estorno) {
    this.estorno = estorno;
  }

  public Boolean getIsentoIR() {
		return isentoIR;
	}

  public CreditoTO isentoIR(Boolean isentoIR) {
    this.isentoIR = isentoIR;
    return this;
  }

  /**
   * Get isentoIR
   * @return isentoIR
  **/
  @ApiModelProperty(value = "")


  public Boolean isIsentoIR() {
    return isentoIR;
  }

  public void setIsentoIR(Boolean isentoIR) {
    this.isentoIR = isentoIR;
  }

  public CreditoTO invalidacaoTO(InvalidacaoTO invalidacaoTO) {
    this.invalidacaoTO = invalidacaoTO;
    return this;
  }

  /**
   * Get invalidacaoTO
   * @return invalidacaoTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public InvalidacaoTO getInvalidacaoTO() {
    return invalidacaoTO;
  }

  public void setInvalidacaoTO(InvalidacaoTO invalidacaoTO) {
    this.invalidacaoTO = invalidacaoTO;
  }

  public CreditoTO tipoStatusCredito(TipoStatusCredito tipoStatusCredito) {
    this.tipoStatusCredito = tipoStatusCredito;
    return this;
  }

  /**
   * Get tipoStatusCredito
   * @return tipoStatusCredito
  **/
  @ApiModelProperty(value = "")

  @Valid

  public TipoStatusCredito getTipoStatusCredito() {
    return tipoStatusCredito;
  }

  public void setTipoStatusCredito(TipoStatusCredito tipoStatusCredito) {
    this.tipoStatusCredito = tipoStatusCredito;
  }

  public CreditoTO statusCreditoRetorno(Integer statusCreditoRetorno) {
    this.statusCreditoRetorno = statusCreditoRetorno;
    return this;
  }

  /**
   * Get statusCreditoRetorno
   * @return statusCreditoRetorno
  **/
  @ApiModelProperty(value = "")


  public Integer getStatusCreditoRetorno() {
    return statusCreditoRetorno;
  }

  public void setStatusCreditoRetorno(Integer statusCreditoRetorno) {
    this.statusCreditoRetorno = statusCreditoRetorno;
  }

  public CreditoTO dib(String dib) {
    this.dib = dib;
    return this;
  }

  /**
   * Get dib
   * @return dib
  **/
  @ApiModelProperty(value = "")


  public String getDib() {
    return dib;
  }

  public void setDib(String dib) {
    this.dib = dib;
  }

  public CreditoTO dip(String dip) {
    this.dip = dip;
    return this;
  }

  /**
   * Get dip
   * @return dip
  **/
  @ApiModelProperty(value = "")


  public String getDip() {
    return dip;
  }

  public void setDip(String dip) {
    this.dip = dip;
  }

  public CreditoTO dcb(String dcb) {
    this.dcb = dcb;
    return this;
  }

  /**
   * Get dcb
   * @return dcb
  **/
  @ApiModelProperty(value = "")


  public String getDcb() {
    return dcb;
  }

  public void setDcb(String dcb) {
    this.dcb = dcb;
  }

  public CreditoTO mr(BigDecimal mr) {
    this.mr = mr;
    return this;
  }

  /**
   * Get mr
   * @return mr
  **/
  @ApiModelProperty(value = "")
	public BigDecimal getMr() {
		return mr;
	}

	public void setMr(BigDecimal mr) {
		this.mr = mr;
	}

  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreditoTO creditoTO = (CreditoTO) o;
    return Objects.equals(this.idCredito, creditoTO.idCredito) &&
        Objects.equals(this.dtCompetenciaCredito, creditoTO.dtCompetenciaCredito) &&
        Objects.equals(this.nb, creditoTO.nb) &&
        Objects.equals(this.dtInicioPeriodo, creditoTO.dtInicioPeriodo) &&
        Objects.equals(this.dtFimPeriodo, creditoTO.dtFimPeriodo) &&
        Objects.equals(this.dtPgtoCredito, creditoTO.dtPgtoCredito) &&
        Objects.equals(this.inCreditoPago, creditoTO.inCreditoPago) &&
        Objects.equals(this.inRetornoBanco, creditoTO.inRetornoBanco) &&
        Objects.equals(this.valorLiquido, creditoTO.valorLiquido) &&
        Objects.equals(this.dtInicioValidade, creditoTO.dtInicioValidade) &&
        Objects.equals(this.dtFimValidade, creditoTO.dtFimValidade) &&
        Objects.equals(this.nitRecebedor, creditoTO.nitRecebedor) &&
        Objects.equals(this.idAapOrgaoPagador, creditoTO.idAapOrgaoPagador) &&
        Objects.equals(this.orgaoPagadorTO, creditoTO.orgaoPagadorTO) &&
        Objects.equals(this.dtMovimentacao, creditoTO.dtMovimentacao) &&
        Objects.equals(this.meioPagamentoTO, creditoTO.meioPagamentoTO) &&
        Objects.equals(this.origemCreditoTO, creditoTO.origemCreditoTO) &&
        Objects.equals(this.ocorrenciaTO, creditoTO.ocorrenciaTO) &&
        Objects.equals(this.rubricasCreditoTO, creditoTO.rubricasCreditoTO) &&
        Objects.equals(this.idMoeda, creditoTO.idMoeda) &&
        Objects.equals(this.moedaTO, creditoTO.moedaTO) &&
        Objects.equals(this.tipoCredito, creditoTO.tipoCredito) &&
        Objects.equals(this.especieBeneficioTO, creditoTO.especieBeneficioTO) &&
        Objects.equals(this.creditoInvalido, creditoTO.creditoInvalido) &&
        Objects.equals(this.estorno, creditoTO.estorno) &&
        Objects.equals(this.isentoIR, creditoTO.isentoIR) &&
        Objects.equals(this.invalidacaoTO, creditoTO.invalidacaoTO) &&
        Objects.equals(this.tipoStatusCredito, creditoTO.tipoStatusCredito) &&
        Objects.equals(this.statusCreditoRetorno, creditoTO.statusCreditoRetorno) &&
        Objects.equals(this.dib, creditoTO.dib) &&
        Objects.equals(this.dip, creditoTO.dip) &&
        Objects.equals(this.dcb, creditoTO.dcb) &&
        Objects.equals(this.mr, creditoTO.mr) &&
    	Objects.equals(this.nbHiscreTO, creditoTO.nbHiscreTO);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idCredito, dtCompetenciaCredito, nb, dtInicioPeriodo, dtFimPeriodo, dtPgtoCredito, inCreditoPago, inRetornoBanco, valorLiquido, dtInicioValidade, dtFimValidade, nitRecebedor, idAapOrgaoPagador, orgaoPagadorTO, dtMovimentacao, meioPagamentoTO, origemCreditoTO, ocorrenciaTO, rubricasCreditoTO, idMoeda, moedaTO, tipoCredito, especieBeneficioTO, creditoInvalido, estorno, isentoIR, invalidacaoTO, tipoStatusCredito, statusCreditoRetorno, dib, dip, dcb, mr, nbHiscreTO);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreditoTO {\n");
    
    sb.append("    idCredito: ").append(toIndentedString(idCredito)).append("\n");
    sb.append("    dtCompetenciaCredito: ").append(toIndentedString(dtCompetenciaCredito)).append("\n");
    sb.append("    nb: ").append(toIndentedString(nb)).append("\n");
    sb.append("    dtInicioPeriodo: ").append(toIndentedString(dtInicioPeriodo)).append("\n");
    sb.append("    dtFimPeriodo: ").append(toIndentedString(dtFimPeriodo)).append("\n");
    sb.append("    dtPgtoCredito: ").append(toIndentedString(dtPgtoCredito)).append("\n");
    sb.append("    inCreditoPago: ").append(toIndentedString(inCreditoPago)).append("\n");
    sb.append("    inRetornoBanco: ").append(toIndentedString(inRetornoBanco)).append("\n");
    sb.append("    valorLiquido: ").append(toIndentedString(valorLiquido)).append("\n");
    sb.append("    dtInicioValidade: ").append(toIndentedString(dtInicioValidade)).append("\n");
    sb.append("    dtFimValidade: ").append(toIndentedString(dtFimValidade)).append("\n");
    sb.append("    nitRecebedor: ").append(toIndentedString(nitRecebedor)).append("\n");
    sb.append("    idAapOrgaoPagador: ").append(toIndentedString(idAapOrgaoPagador)).append("\n");
    sb.append("    orgaoPagadorTO: ").append(toIndentedString(orgaoPagadorTO)).append("\n");
    sb.append("    dtMovimentacao: ").append(toIndentedString(dtMovimentacao)).append("\n");
    sb.append("    meioPagamentoTO: ").append(toIndentedString(meioPagamentoTO)).append("\n");
    sb.append("    origemCreditoTO: ").append(toIndentedString(origemCreditoTO)).append("\n");
    sb.append("    ocorrenciaTO: ").append(toIndentedString(ocorrenciaTO)).append("\n");
    sb.append("    rubricasCreditoTO: ").append(toIndentedString(rubricasCreditoTO)).append("\n");
    sb.append("    idMoeda: ").append(toIndentedString(idMoeda)).append("\n");
    sb.append("    moedaTO: ").append(toIndentedString(moedaTO)).append("\n");
    sb.append("    tipoCredito: ").append(toIndentedString(tipoCredito)).append("\n");
    sb.append("    especieBeneficioTO: ").append(toIndentedString(especieBeneficioTO)).append("\n");
    sb.append("    creditoInvalido: ").append(toIndentedString(creditoInvalido)).append("\n");
    sb.append("    estorno: ").append(toIndentedString(estorno)).append("\n");
    sb.append("    isentoIR: ").append(toIndentedString(isentoIR)).append("\n");
    sb.append("    invalidacaoTO: ").append(toIndentedString(invalidacaoTO)).append("\n");
    sb.append("    tipoStatusCredito: ").append(toIndentedString(tipoStatusCredito)).append("\n");
    sb.append("    statusCreditoRetorno: ").append(toIndentedString(statusCreditoRetorno)).append("\n");
    sb.append("    dib: ").append(toIndentedString(dib)).append("\n");
    sb.append("    dip: ").append(toIndentedString(dip)).append("\n");
    sb.append("    dcb: ").append(toIndentedString(dcb)).append("\n");
    sb.append("    mr: ").append(toIndentedString(mr)).append("\n");
    sb.append("    nbHiscreTO: ").append(toIndentedString(nbHiscreTO)).append("\n");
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

	@Override
	public int compareTo(CreditoTO o) {
		
		org.joda.time.format.DateTimeFormatter dtf = DateTimeFormat.forPattern("dd/MM/yyyy");
		LocalDate firstDate = dtf.parseLocalDate(this.dtInicioPeriodo);
		LocalDate secondDate = dtf.parseLocalDate(o.getDtInicioPeriodo());
		
		 if (firstDate.isAfter(secondDate)) return 1;
		    else if (firstDate.isBefore(secondDate)) return -1;
		    else return 0;
	}
	
}

