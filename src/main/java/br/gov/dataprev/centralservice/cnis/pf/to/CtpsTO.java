package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "ctpsTO")
public class CtpsTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String numero;
	private String serie;
	private Date dataEmissao;
	private String uf;
	private Byte idUFPrev;
	private Short csTipoDocumentoCivil;

	public CtpsTO() {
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

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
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

	public Byte getIdUFPrev() {
		return idUFPrev;
	}

	public void setIdUFPrev(Byte idUFPrev) {
		this.idUFPrev = idUFPrev;
	}

	public Short getCsTipoDocumentoCivil() {
		return csTipoDocumentoCivil;
	}

	public void setCsTipoDocumentoCivil(Short csTipoDocumentoCivil) {
		this.csTipoDocumentoCivil = csTipoDocumentoCivil;
	}

}
