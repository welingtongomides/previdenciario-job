package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.lang3.StringUtils;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.DateUtils;

@XmlRootElement(name = "identidadeTO")
public class IdentidadeTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String numero;
	private String serie;
	private Date dataEmissao;
	private String uf;
	private Byte idUFPrev;
	private Short csOrgaoEmissorIdentidade;
	private String orgaoEmissorIdentidade;
	private Short csTipoDocumentoCivil;

	public IdentidadeTO() {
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

	public void setIdUFPrev(Byte nuUFIBGE) {
		this.idUFPrev = nuUFIBGE;
	}

	public Short getCsOrgaoEmissorIdentidade() {
		return csOrgaoEmissorIdentidade;
	}

	public void setCsOrgaoEmissorIdentidade(Short csOrgaoEmissorIdentidade) {
		this.csOrgaoEmissorIdentidade = csOrgaoEmissorIdentidade;
	}

	public String getOrgaoEmissorIdentidade() {
		return orgaoEmissorIdentidade;
	}

	public void setOrgaoEmissorIdentidade(String orgaoEmissorIdentidade) {
		this.orgaoEmissorIdentidade = orgaoEmissorIdentidade;
	}

	public Short getCsTipoDocumentoCivil() {
		return csTipoDocumentoCivil;
	}

	public void setCsTipoDocumentoCivil(Short csTipoDocumentoCivil) {
		this.csTipoDocumentoCivil = csTipoDocumentoCivil;
	}

	@Override
	public String toString() {
		StringBuilder identidades = new StringBuilder("");
		if (StringUtils.isBlank(numero)) {
			return super.toString();
		}
		identidades.append("Número: " + numero);
		if (getOrgaoEmissorIdentidade() != null) {
			identidades.append(", Órgão Emissor: " + orgaoEmissorIdentidade);
		}
		if (uf != null) {
			identidades.append(", UF: " + uf);
		}
		if (dataEmissao != null) {
			identidades.append(", Data de Emissão: " + DateUtils.formataData(dataEmissao, "dd/MM/yyyy"));
		}
		return identidades.toString();
	}

}
