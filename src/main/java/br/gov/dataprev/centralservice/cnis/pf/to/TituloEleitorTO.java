package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.lang3.StringUtils;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.DateUtils;

@XmlRootElement(name = "tituloEleitorTO")
public class TituloEleitorTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String numero;
	private String serie;
	private Date dataEmissao;
	private String uf;
	private Short csTipoDocumentoCivil;

	public TituloEleitorTO() {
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

	public Short getCsTipoDocumentoCivil() {
		return csTipoDocumentoCivil;
	}

	public void setCsTipoDocumentoCivil(Short csTipoDocumentoCivil) {
		this.csTipoDocumentoCivil = csTipoDocumentoCivil;
	}

	public String getTituloAsString() {
		if (StringUtils.isBlank(numero)) {
			return null;
		}
		String titulo = "Número: " + numero;
		if (StringUtils.isNotBlank(uf)) {
			titulo = titulo + ", Órgão Emissor: " + uf;
		}
		if (dataEmissao != null) {
			titulo = titulo + ", Data de Emissão: " + DateUtils.formataData(dataEmissao, "dd/MM/yyyy");
		}
		return titulo;
	}

}
