package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "maritimoTO")
public class MaritimoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String numero;
	private Date dataEmissao;
	private String uf;
	private Short csTipoDocumentoCivil;

	public MaritimoTO() {
		// Intencionalmente deixado em branco
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public Date getDataEmissao() {
		return dataEmissao;
	}

	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public Short getCsTipoDocumentoCivil() {
		return csTipoDocumentoCivil;
	}

	public void setCsTipoDocumentoCivil(Short csTipoDocumentoCivil) {
		this.csTipoDocumentoCivil = csTipoDocumentoCivil;
	}

}
