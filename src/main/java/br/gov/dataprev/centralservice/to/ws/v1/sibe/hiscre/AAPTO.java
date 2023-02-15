package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "AAPTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class AAPTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private int idAAP;
	private byte csCategoria;
	private APSTO aps;
	private MicroRegiaoTO microRegiao;
	private InstituicaoBancariaTO instituicaoBancaria;
	private int nuCAR;
	private byte csSituacao;
	private String dtTransferencia;
	private MunicipioTO municipio;
	private String sgUF;
	private int qtBeneficio;
	private String nmAAP;
	private String teEndereco;
	private String nmBairro;
	private int nuCEP;
	private Boolean inArrecAutorizada;
	private Boolean inPagtoAutorizado;
	private String dtExclusao;
	private String dtAbertura;
	private String dtFechamento;
	private String dtInicVali;
	private int dtFimVali;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + getIdAAP();

		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (super.getClass() != obj.getClass()) {
			return false;
		}
		AAPTO other = (AAPTO) obj;

		return (getIdAAP() == other.getIdAAP());
	}

	public void setCsCategoria(byte csCategoria) {
		this.csCategoria = csCategoria;
	}

	public byte getCsCategoria() {
		return this.csCategoria;
	}

	public APSTO getAps() {
		return this.aps;
	}

	public void setAps(APSTO aps) {
		this.aps = aps;
	}

	public void setCsSituacao(byte csSituacao) {
		this.csSituacao = csSituacao;
	}

	public byte getCsSituacao() {
		return this.csSituacao;
	}

	public void setDtAbertura(String dtAbertura) {
		this.dtAbertura = dtAbertura;
	}

	public String getDtAbertura() {
		return this.dtAbertura;
	}

	public void setDtExclusao(String dtExclusao) {
		this.dtExclusao = dtExclusao;
	}

	public String getDtExclusao() {
		return this.dtExclusao;
	}

	public void setDtFechamento(String dtFechamento) {
		this.dtFechamento = dtFechamento;
	}

	public String getDtFechamento() {
		return this.dtFechamento;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	public void setDtTransferencia(String dtTransferencia) {
		this.dtTransferencia = dtTransferencia;
	}

	public String getDtTransferencia() {
		return this.dtTransferencia;
	}

	public void setIdAAP(int idAAP) {
		this.idAAP = idAAP;
	}

	public int getIdAAP() {
		return this.idAAP;
	}

	public void setInArrecAutorizada(Boolean inArrecAutorizada) {
		this.inArrecAutorizada = inArrecAutorizada;
	}

	public Boolean getInArrecAutorizada() {
		return this.inArrecAutorizada;
	}

	public void setInPagtoAutorizado(Boolean inPagtoAutorizado) {
		this.inPagtoAutorizado = inPagtoAutorizado;
	}

	public Boolean getInPagtoAutorizado() {
		return this.inPagtoAutorizado;
	}

	public void setNmAAP(String nmAAP) {
		this.nmAAP = nmAAP;
	}

	public String getNmAAP() {
		return this.nmAAP;
	}

	public void setNmBairro(String nmBairro) {
		this.nmBairro = nmBairro;
	}

	public String getNmBairro() {
		return this.nmBairro;
	}

	public void setNuCAR(int nuCAR) {
		this.nuCAR = nuCAR;
	}

	public int getNuCAR() {
		return this.nuCAR;
	}

	public void setNuCEP(int nuCEP) {
		this.nuCEP = nuCEP;
	}

	public int getNuCEP() {
		return this.nuCEP;
	}

	public void setQtBeneficio(int qtBeneficio) {
		this.qtBeneficio = qtBeneficio;
	}

	public int getQtBeneficio() {
		return this.qtBeneficio;
	}

	public void setSgUF(String sgUF) {
		this.sgUF = sgUF;
	}

	public String getSgUF() {
		return this.sgUF;
	}

	public void setTeEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
	}

	public String getTeEndereco() {
		return this.teEndereco;
	}

	public void setMunicipio(MunicipioTO municipio) {
		this.municipio = municipio;
	}

	public MunicipioTO getMunicipio() {
		return this.municipio;
	}

	public void setInstituicaoBancaria(InstituicaoBancariaTO instituicaoBancaria) {
		this.instituicaoBancaria = instituicaoBancaria;
	}

	public InstituicaoBancariaTO getInstituicaoBancaria() {
		return this.instituicaoBancaria;
	}

	public void setMicroRegiao(MicroRegiaoTO microRegiao) {
		this.microRegiao = microRegiao;
	}

	public MicroRegiaoTO getMicroRegiao() {
		return this.microRegiao;
	}

	public void setDtFimVali(int dtFimVali) {
		this.dtFimVali = dtFimVali;
	}

	public int getDtFimVali() {
		return this.dtFimVali;
	}
}
