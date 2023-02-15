package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "afastamentoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class AfastamentoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String fonteInformacao;
	private Long numeroDocumento;
	private Date dataInicio;
	private Date dataFim;
	private Integer idTipoMovimentacao;
	private String motivoAfastamento;
	private String tipoMovimento;

	public AfastamentoTO() {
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

	public Integer getIdTipoMovimentacao() {
		return idTipoMovimentacao;
	}

	public void setIdTipoMovimentacao(Integer idTipoMovimentacao) {
		this.idTipoMovimentacao = idTipoMovimentacao;
	}

	public String getMotivoAfastamento() {
		return motivoAfastamento;
	}

	public void setMotivoAfastamento(String motivoAfastamento) {
		this.motivoAfastamento = motivoAfastamento;
	}

	public String getTipoMovimento() {
		return tipoMovimento;
	}

	public void setTipoMovimento(String tipoMovimento) {
		this.tipoMovimento = tipoMovimento;
	}

}
