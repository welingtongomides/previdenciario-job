package br.gov.dataprev.centralservice.extratocnis.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "pendenciaTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PendenciaTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Integer codigo;
	private String sigla;
	private String descricao;

	public PendenciaTO() {
		// Intencionalmente deixado em branco
	}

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

}
