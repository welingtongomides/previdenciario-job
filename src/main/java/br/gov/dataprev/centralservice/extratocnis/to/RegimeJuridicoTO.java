package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "regimeJuridicoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RegimeJuridicoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String descricao;
	private String tipo;
	private Date dataInicio;
	private Date dataFim;

	public RegimeJuridicoTO() {
		// Intencionalmente deixado em branco
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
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

}
