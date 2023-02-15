package br.gov.dataprev.centralservice.extratocnis.to;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "moedaTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class MoedaTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer codigo;

	private String sigla;

	private String descricao;

	private BigDecimal valorConversao;

	private String dataInicioValidade;

	private String dataFimValidade;

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public BigDecimal getValorConversao() {
		return valorConversao;
	}

	public void setValorConversao(BigDecimal valorConversao) {
		this.valorConversao = valorConversao;
	}

	public String getDataInicioValidade() {
		return dataInicioValidade;
	}

	public void setDataInicioValidade(String dataInicioValidade) {
		this.dataInicioValidade = dataInicioValidade;
	}

	public String getDataFimValidade() {
		return dataFimValidade;
	}

	public void setDataFimValidade(String dataFimValidade) {
		this.dataFimValidade = dataFimValidade;
	}

}
