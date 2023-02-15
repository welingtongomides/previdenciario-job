package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoBeneficioTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoBeneficioTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String nomeBeneficio;
	private String numeroBeneficio;
	private Long numeroDocumento;
	private String situacaoBeneficio;
	private String especieBeneficio;
	private List<RemuneracaoTO> listaRemuneracoesTO;
	private Integer codigoBeneficio;

	public PeriodoBeneficioTO() {
		// Intencionalmente deixado em branco
	}

	public String getNomeBeneficio() {
		return nomeBeneficio;
	}

	public void setNomeBeneficio(String nomeBeneficio) {
		this.nomeBeneficio = nomeBeneficio;
	}

	public String getNumeroBeneficio() {
		return numeroBeneficio;
	}

	public void setNumeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
	}

	public Long getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public String getSituacaoBeneficio() {
		return situacaoBeneficio;
	}

	public void setSituacaoBeneficio(String situacaoBeneficio) {
		this.situacaoBeneficio = situacaoBeneficio;
	}

	public String getEspecieBeneficio() {
		return especieBeneficio;
	}

	public void setEspecieBeneficio(String especieBeneficio) {
		this.especieBeneficio = especieBeneficio;
	}

	public List<RemuneracaoTO> getListaRemuneracoesTO() {
		return listaRemuneracoesTO;
	}

	public void setListaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
	}

	public Integer getCodigoBeneficio() {
		return codigoBeneficio;
	}

	public void setCodigoBeneficio(Integer codigoBeneficio) {
		this.codigoBeneficio = codigoBeneficio;
	}

	public Boolean possuiRemuneracoes() {
		return getListaRemuneracoesTO() != null && !getListaRemuneracoesTO().isEmpty();
	}

}
