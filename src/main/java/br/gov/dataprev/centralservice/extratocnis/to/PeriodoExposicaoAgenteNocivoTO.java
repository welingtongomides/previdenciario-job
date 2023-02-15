package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoExposicaoAgenteNocivoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoExposicaoAgenteNocivoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String fonteInformacao;
	private Long numeroDocumento;
	private Date dataInicio;
	private Date dataFim;
	private String tipoEnquadramento;
	private String numeroCodigo;
	private String decreto;
	private String anexo;
	private Integer tempoExposicao;

	public PeriodoExposicaoAgenteNocivoTO() {
		// Intencionalmente deixado em branco
	}

	public String getFonteInformacao() {
		return fonteInformacao;
	}

	public void setFonteInformacao(String fonteInformacao) {
		this.fonteInformacao = fonteInformacao;
	}

	public Long getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataFim() {
		return dataFim;
	}

	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	public String getTipoEnquadramento() {
		return tipoEnquadramento;
	}

	public void setTipoEnquadramento(String tipoEnquadramento) {
		this.tipoEnquadramento = tipoEnquadramento;
	}

	public String getNumeroCodigo() {
		return numeroCodigo;
	}

	public void setNumeroCodigo(String numeroCodigo) {
		this.numeroCodigo = numeroCodigo;
	}

	public String getDecreto() {
		return decreto;
	}

	public void setDecreto(String decreto) {
		this.decreto = decreto;
	}

	public String getAnexo() {
		return anexo;
	}

	public void setAnexo(String anexo) {
		this.anexo = anexo;
	}

	public Integer getTempoExposicao() {
		return tempoExposicao;
	}

	public void setTempoExposicao(Integer tempoExposicao) {
		this.tempoExposicao = tempoExposicao;
	}

}
