package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "certidaoCivilTO")
public class CertidaoCivilTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String tipo;
	private CartorioTO cartorioTO;
	private String folha;
	private String livro;
	private String termo;
	private Date dataEvento;
	private Date dataRegistro;
	private Date dataEmissao2via;

	public CertidaoCivilTO() {
		// Intencionalmente deixado em branco
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public CartorioTO getCartorioTO() {
		return cartorioTO;
	}

	public void setCartorioTO(CartorioTO cartorioTO) {
		this.cartorioTO = cartorioTO;
	}

	public String getFolha() {
		return folha;
	}

	public void setFolha(String folha) {
		this.folha = folha;
	}

	public String getLivro() {
		return livro;
	}

	public void setLivro(String livro) {
		this.livro = livro;
	}

	public String getTermo() {
		return termo;
	}

	public void setTermo(String termo) {
		this.termo = termo;
	}

	public Date getDataEvento() {
		return dataEvento;
	}

	public void setDataEvento(Date dataEvento) {
		this.dataEvento = dataEvento;
	}

	public Date getDataRegistro() {
		return dataRegistro;
	}

	public void setDataRegistro(Date dataRegistro) {
		this.dataRegistro = dataRegistro;
	}

	public Date getDataEmissao2via() {
		return dataEmissao2via;
	}

	public void setDataEmissao2via(Date dataEmissao2via) {
		this.dataEmissao2via = dataEmissao2via;
	}

}
