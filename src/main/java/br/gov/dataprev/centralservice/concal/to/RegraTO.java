package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "regra")
@XmlAccessorType(XmlAccessType.FIELD)
public class RegraTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String regra;
	private String tempoExigido;
	private String tempoCumprido;
	private String idadeExigida;
	private String pontosExigidos;
	private String pontosCumpridos;
	private String fator;
	private String rmiSemDescartes;
	private String info;
	private String anosTempoCumprido;
	private String mesesTempoCumprido;
	private String diasTempoCumprido;
	private String anosPontosCumpridos;
	private String mesesPontosCumpridos;
	private String diasPontosCumpridos;
	private String anosTempoExigido;
	private String mesesTempoExigido;
	private String diasTempoExigido;
	private String anosPontosExigidos;
	private String mesesPontosExigidos;
	private String diasPontosExigidos;

	/**
	 * Retorna uma string do fator percentual
	 * 
	 * @return
	 */
	public String getFatorPercentual() {
		return !fator.isEmpty() ? new BigDecimal(fator.replaceAll(",", ".")).multiply(BigDecimal.valueOf(100))
				.stripTrailingZeros().toPlainString() : "";
	}

	public String getRegra() {
		return regra;
	}

	public void setRegra(String regra) {
		this.regra = regra;
	}

	public String getTempoExigido() {
		return tempoExigido;
	}

	public void setTempoExigido(String tempoExigido) {
		this.tempoExigido = tempoExigido;
	}

	public String getTempoCumprido() {
		return tempoCumprido;
	}

	public void setTempoCumprido(String tempoCumprido) {
		this.tempoCumprido = tempoCumprido;
	}

	public String getIdadeExigida() {
		return idadeExigida;
	}

	public void setIdadeExigida(String idadeExigida) {
		this.idadeExigida = idadeExigida;
	}

	public String getPontosExigidos() {
		return pontosExigidos;
	}

	public void setPontosExigidos(String pontosExigidos) {
		this.pontosExigidos = pontosExigidos;
	}

	public String getPontosCumpridos() {
		return pontosCumpridos;
	}

	public void setPontosCumpridos(String pontosCumpridos) {
		this.pontosCumpridos = pontosCumpridos;
	}

	public String getFator() {
		return fator;
	}

	public void setFator(String fator) {
		this.fator = fator;
	}

	public String getRmiSemDescartes() {
		return rmiSemDescartes;
	}

	public void setRmiSemDescartes(String rmiSemDescartes) {
		this.rmiSemDescartes = rmiSemDescartes;
	}

	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {
		this.info = info;
	}

	public String getAnosTempoCumprido() {
		return anosTempoCumprido;
	}

	public void setAnosTempoCumprido(String anosTempoCumprido) {
		this.anosTempoCumprido = anosTempoCumprido;
	}

	public String getMesesTempoCumprido() {
		return mesesTempoCumprido;
	}

	public void setMesesTempoCumprido(String mesesTempoCumprido) {
		this.mesesTempoCumprido = mesesTempoCumprido;
	}

	public String getDiasTempoCumprido() {
		return diasTempoCumprido;
	}

	public void setDiasTempoCumprido(String diasTempoCumprido) {
		this.diasTempoCumprido = diasTempoCumprido;
	}

	public String getAnosPontosCumpridos() {
		return anosPontosCumpridos;
	}

	public void setAnosPontosCumpridos(String anosPontosCumpridos) {
		this.anosPontosCumpridos = anosPontosCumpridos;
	}

	public String getMesesPontosCumpridos() {
		return mesesPontosCumpridos;
	}

	public void setMesesPontosCumpridos(String mesesPontosCumpridos) {
		this.mesesPontosCumpridos = mesesPontosCumpridos;
	}

	public String getDiasPontosCumpridos() {
		return diasPontosCumpridos;
	}

	public void setDiasPontosCumpridos(String diasPontosCumpridos) {
		this.diasPontosCumpridos = diasPontosCumpridos;
	}

	public String getAnosTempoExigido() {
		return anosTempoExigido;
	}

	public void setAnosTempoExigido(String anosTempoExigido) {
		this.anosTempoExigido = anosTempoExigido;
	}

	public String getMesesTempoExigido() {
		return mesesTempoExigido;
	}

	public void setMesesTempoExigido(String mesesTempoExigido) {
		this.mesesTempoExigido = mesesTempoExigido;
	}

	public String getDiasTempoExigido() {
		return diasTempoExigido;
	}

	public void setDiasTempoExigido(String diasTempoExigido) {
		this.diasTempoExigido = diasTempoExigido;
	}

	public String getAnosPontosExigidos() {
		return anosPontosExigidos;
	}

	public void setAnosPontosExigidos(String anosPontosExigido) {
		this.anosPontosExigidos = anosPontosExigido;
	}

	public String getMesesPontosExigidos() {
		return mesesPontosExigidos;
	}

	public void setMesesPontosExigidos(String mesesPontosExigido) {
		this.mesesPontosExigidos = mesesPontosExigido;
	}

	public String getDiasPontosExigidos() {
		return diasPontosExigidos;
	}

	public void setDiasPontosExigidos(String diasPontosExigido) {
		this.diasPontosExigidos = diasPontosExigido;
	}

}
