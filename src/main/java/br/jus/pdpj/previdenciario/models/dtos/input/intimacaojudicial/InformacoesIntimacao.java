package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;

/**
 * Protocolo de recebimento da intimação judicial
 */
@ApiModel(description = "Protocolo de recebimento da intimação judicial")
@Validated
public class InformacoesIntimacao {

	@JsonProperty("numeroProcesso")
	private String numeroProcesso = null;
	
	@JsonIgnore
	private boolean numeroProcessoEncontradoTabela;

	@JsonProperty("ordem")
	private String ordem = null;
	
	@JsonIgnore
	private boolean ordemEncontradoTabela = false;

	@JsonProperty("especieBeneficio")
	private String especieBeneficio = null;
	
	@JsonIgnore
	private boolean especieBeneficioEncontradoTabela = false;

	@JsonProperty("numeroBeneficio")
	private String numeroBeneficio = null;
	
	@JsonIgnore
	private boolean numeroBeneficioEncontradoTabela = false;

	@JsonProperty("dib")
	private String dib = null;
	
	@JsonIgnore
	private boolean dibEncontradoTabela = false;

	@JsonProperty("dcb")
	private String dcb = null;
	
	@JsonIgnore
	private boolean dcbEncontradoTabela = false;

	@JsonProperty("dip")
	private String dip = null;
	
	@JsonIgnore
	private boolean dipEncontradoTabela = false;

	@JsonProperty("rmi")
	private String rmi = null;
	
	@JsonIgnore
	private boolean rmiEncontradoTabela = false;

	@JsonProperty("rma")
	private String rma = null;
	
	@JsonIgnore
	private boolean rmaEncontradoTabela = false;

	@JsonProperty("dii")
	private String dii = null;
	
	@JsonIgnore
	private boolean diiEncontradoTabela = false;

	@JsonProperty("cid")
	private String cid = null;
	
	@JsonIgnore
	private boolean cidEncontradoTabela = false;

	@JsonProperty("seguradoEspecial")
	private String seguradoEspecial = null;
	
	@JsonIgnore
	private boolean seguradoEspecialEncontradoTabela = false;

	@JsonProperty("prazoCumprimentoDias")
	private String prazoCumprimentoDias = null;
	
	@JsonIgnore
	private boolean prazoCumprimentoDiasEncontradoTabela = false;

//	@JsonProperty("tipoSentenca")
//	private String tipoSentenca = null;
//	
//	@JsonProperty("acordo")
//	private String acordo = null;
//
//	@JsonProperty("codigoForum")
//	private String codigoForum = null;
//
//	@JsonProperty("sentencaTrasitadoJulgado")
//	private String sentencaTrasitadoJulgado = null;
//
//	@JsonProperty("prazoExecucaoDataInicio")
//	private String prazoExecucaoDataInicio = null;
//
//	@JsonProperty("prazoExecucaoDataFim")
//	private String prazoExecucaoDataFim = null;
//
//	@JsonProperty("atrasados")
//	private String atrasados;
//
//	@JsonProperty("dataCalculo")
//	private String dataCalculo;

//	public String getTipoSentenca() {
//		return tipoSentenca;
//	}
//
//	public void setTipoSentenca(String tipoSentenca) {
//		this.tipoSentenca = tipoSentenca;
//	}

	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	public String getEspecieBeneficio() {
		return especieBeneficio;
	}

	public void setEspecieBeneficio(String especieBeneficio) {
		this.especieBeneficio = especieBeneficio;
	}

	public String getNumeroBeneficio() {
		return numeroBeneficio;
	}

	public void setNumeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
	}

	public String getRma() {
		return rma;
	}

	public void setRma(String rma) {
		this.rma = rma;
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

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

//	public String getAcordo() {
//		return acordo;
//	}
//
//	public void setAcordo(String acordo) {
//		this.acordo = acordo;
//	}
//
//	public String getCodigoForum() {
//		return codigoForum;
//	}
//
//	public void setCodigoForum(String codigoForum) {
//		this.codigoForum = codigoForum;
//	}
//
//	public String getSentencaTrasitadoJulgado() {
//		return sentencaTrasitadoJulgado;
//	}
//
//	public void setSentencaTrasitadoJulgado(String sentencaTrasitadoJulgado) {
//		this.sentencaTrasitadoJulgado = sentencaTrasitadoJulgado;
//	}
//
//	public String getPrazoExecucaoDataInicio() {
//		return prazoExecucaoDataInicio;
//	}
//
//	public void setPrazoExecucaoDataInicio(String prazoExecucaoDataInicio) {
//		this.prazoExecucaoDataInicio = prazoExecucaoDataInicio;
//	}
//
//	public String getPrazoExecucaoDataFim() {
//		return prazoExecucaoDataFim;
//	}
//
//	public void setPrazoExecucaoDataFim(String prazoExecucaoDataFim) {
//		this.prazoExecucaoDataFim = prazoExecucaoDataFim;
//	}

	public String getRmi() {
		return rmi;
	}

	public void setRmi(String rmi) {
		this.rmi = rmi;
	}

	public String getDcb() {
		return dcb;
	}

	public void setDcb(String dcb) {
		this.dcb = dcb;
	}

	public String getOrdem() {
		return ordem;
	}

	public void setOrdem(String ordem) {
		this.ordem = ordem;
	}

	public String getDii() {
		return dii;
	}

	public void setDii(String dii) {
		this.dii = dii;
	}

	public String getSeguradoEspecial() {
		return seguradoEspecial;
	}

	public void setSeguradoEspecial(String seguradoEspecial) {
		this.seguradoEspecial = seguradoEspecial;
	}

	public String getPrazoCumprimentoDias() {
		return prazoCumprimentoDias;
	}

	public void setPrazoCumprimentoDias(String prazoCumprimentoDias) {
		this.prazoCumprimentoDias = prazoCumprimentoDias;
	}

	public boolean isNumeroProcessoEncontradoTabela() {
		return numeroProcessoEncontradoTabela;
	}

	public void setNumeroProcessoEncontradoTabela(boolean numeroProcessoEncontradoTabela) {
		this.numeroProcessoEncontradoTabela = numeroProcessoEncontradoTabela;
	}

	public boolean isOrdemEncontradoTabela() {
		return ordemEncontradoTabela;
	}

	public void setOrdemEncontradoTabela(boolean ordemEncontradoTabela) {
		this.ordemEncontradoTabela = ordemEncontradoTabela;
	}

	public boolean isEspecieBeneficioEncontradoTabela() {
		return especieBeneficioEncontradoTabela;
	}

	public void setEspecieBeneficioEncontradoTabela(boolean especieBeneficioEncontradoTabela) {
		this.especieBeneficioEncontradoTabela = especieBeneficioEncontradoTabela;
	}

	public boolean isNumeroBeneficioEncontradoTabela() {
		return numeroBeneficioEncontradoTabela;
	}

	public void setNumeroBeneficioEncontradoTabela(boolean numeroBeneficioEncontradoTabela) {
		this.numeroBeneficioEncontradoTabela = numeroBeneficioEncontradoTabela;
	}

	public boolean isDibEncontradoTabela() {
		return dibEncontradoTabela;
	}

	public void setDibEncontradoTabela(boolean dibEncontradoTabela) {
		this.dibEncontradoTabela = dibEncontradoTabela;
	}

	public boolean isDcbEncontradoTabela() {
		return dcbEncontradoTabela;
	}

	public void setDcbEncontradoTabela(boolean dcbEncontradoTabela) {
		this.dcbEncontradoTabela = dcbEncontradoTabela;
	}

	public boolean isDipEncontradoTabela() {
		return dipEncontradoTabela;
	}

	public void setDipEncontradoTabela(boolean dipEncontradoTabela) {
		this.dipEncontradoTabela = dipEncontradoTabela;
	}

	public boolean isRmiEncontradoTabela() {
		return rmiEncontradoTabela;
	}

	public void setRmiEncontradoTabela(boolean rmiEncontradoTabela) {
		this.rmiEncontradoTabela = rmiEncontradoTabela;
	}

	public boolean isRmaEncontradoTabela() {
		return rmaEncontradoTabela;
	}

	public void setRmaEncontradoTabela(boolean rmaEncontradoTabela) {
		this.rmaEncontradoTabela = rmaEncontradoTabela;
	}

	public boolean isDiiEncontradoTabela() {
		return diiEncontradoTabela;
	}

	public void setDiiEncontradoTabela(boolean diiEncontradoTabela) {
		this.diiEncontradoTabela = diiEncontradoTabela;
	}

	public boolean isCidEncontradoTabela() {
		return cidEncontradoTabela;
	}

	public void setCidEncontradoTabela(boolean cidEncontradoTabela) {
		this.cidEncontradoTabela = cidEncontradoTabela;
	}

	public boolean isSeguradoEspecialEncontradoTabela() {
		return seguradoEspecialEncontradoTabela;
	}

	public void setSeguradoEspecialEncontradoTabela(boolean seguradoEspecialEncontradoTabela) {
		this.seguradoEspecialEncontradoTabela = seguradoEspecialEncontradoTabela;
	}

	public boolean isPrazoCumprimentoDiasEncontradoTabela() {
		return prazoCumprimentoDiasEncontradoTabela;
	}

	public void setPrazoCumprimentoDiasEncontradoTabela(boolean prazoCumprimentoDiasEncontradoTabela) {
		this.prazoCumprimentoDiasEncontradoTabela = prazoCumprimentoDiasEncontradoTabela;
	}

//	public String getAtrasados() {
//		return atrasados;
//	}
//
//	public void setAtrasados(String atrasados) {
//		this.atrasados = atrasados;
//	}
//
//	public String getDataCalculo() {
//		return dataCalculo;
//	}
//
//	public void setDataCalculo(String dataCalculo) {
//		this.dataCalculo = dataCalculo;
//	}

}
