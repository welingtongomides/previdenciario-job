package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.lang3.StringUtils;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.DateUtils;

@XmlRootElement(name = "documentoEstrangeiroTO")
public class DocumentoEstrangeiroTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String numero;
	private Date dataEmissao;
	private Short csTipoDocumentoCivil;
	private Short idPais;

	public DocumentoEstrangeiroTO() {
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

	public Short getCsTipoDocumentoCivil() {
		return csTipoDocumentoCivil;
	}

	public void setCsTipoDocumentoCivil(Short csTipoDocumentoCivil) {
		this.csTipoDocumentoCivil = csTipoDocumentoCivil;
	}

	public Short getIdPais() {
		return idPais;
	}

	public void setIdPais(Short idPais) {
		this.idPais = idPais;
	}

	public String getDocEstrangeiroAsString() {
		if (StringUtils.isBlank(numero)) {
			return null;
		}
		String docEstrangeiro = "Número: " + numero;
		if (dataEmissao != null) {
			docEstrangeiro = docEstrangeiro + ", Data de Emissão: " + DateUtils.formataData(dataEmissao, "dd/MM/yyyy");
		}
		return docEstrangeiro;
	}

}
