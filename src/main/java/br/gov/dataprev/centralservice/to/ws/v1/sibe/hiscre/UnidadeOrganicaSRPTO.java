package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class UnidadeOrganicaSRPTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String idUnidadeOrganicaSRP;
	private byte csCategoria;
	private String nmUnidadeOrganicaSRP;
	private String sgUnidadeOrganicaSRP;
	private String teEndereco;
	private String teEndereceoComplemento;
	private String nmBairro;
	private int nuCEP;
	private MunicipioTO municipio;
	private String sgUF;
	private byte nuDDD;
	private String nuTelefone;
	private String nuRamal;
	private String nuFax;
	private String idEmail;
	private int nuMatriculaTitular;
	private String nmTitular;
	private char csPorte;
	private UnidadeOrganicaSRPTO sRPSuperior;
	private ProcuradoriaTO procuradoria;
	private byte csSituacao;
	private String dtInicVali;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + ((getIdUnidadeOrganicaSRP() == null) ? 0 : getIdUnidadeOrganicaSRP().hashCode());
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
		UnidadeOrganicaSRPTO other = (UnidadeOrganicaSRPTO) obj;
		if (getIdUnidadeOrganicaSRP() == null) {
			if (other.getIdUnidadeOrganicaSRP() != null) {
				return false;
			}
		} else if (!(getIdUnidadeOrganicaSRP().equals(other.getIdUnidadeOrganicaSRP()))) {
			return false;
		}
		return true;
	}

	public void setIdUnidadeOrganicaSRP(String idUnidadeOrganicaSRP) {
		this.idUnidadeOrganicaSRP = idUnidadeOrganicaSRP;
	}

	public String getIdUnidadeOrganicaSRP() {
		return this.idUnidadeOrganicaSRP;
	}

	public void setCsCategoria(byte csCategoria) {
		this.csCategoria = csCategoria;
	}

	public byte getCsCategoria() {
		return this.csCategoria;
	}

	public void setCsPorte(char csPorte) {
		this.csPorte = csPorte;
	}

	public char getCsPorte() {
		return this.csPorte;
	}

	public void setCsSituacao(byte csSituacao) {
		this.csSituacao = csSituacao;
	}

	public byte getCsSituacao() {
		return this.csSituacao;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	public void setIdEmail(String idEmail) {
		this.idEmail = idEmail;
	}

	public String getIdEmail() {
		return this.idEmail;
	}

	public void setNmBairro(String nmBairro) {
		this.nmBairro = nmBairro;
	}

	public String getNmBairro() {
		return this.nmBairro;
	}

	public void setNmTitular(String nmTitular) {
		this.nmTitular = nmTitular;
	}

	public String getNmTitular() {
		return this.nmTitular;
	}

	public void setNmUnidadeOrganicaSRP(String nmUnidadeOrganicaSRP) {
		this.nmUnidadeOrganicaSRP = nmUnidadeOrganicaSRP;
	}

	public String getNmUnidadeOrganicaSRP() {
		return this.nmUnidadeOrganicaSRP;
	}

	public void setNuCEP(int nuCEP) {
		this.nuCEP = nuCEP;
	}

	public int getNuCEP() {
		return this.nuCEP;
	}

	public void setNuDDD(byte nuDDD) {
		this.nuDDD = nuDDD;
	}

	public byte getNuDDD() {
		return this.nuDDD;
	}

	public void setNuFax(String nuFax) {
		this.nuFax = nuFax;
	}

	public String getNuFax() {
		return this.nuFax;
	}

	public void setNuMatriculaTitular(int nuMatriculaTitular) {
		this.nuMatriculaTitular = nuMatriculaTitular;
	}

	public int getNuMatriculaTitular() {
		return this.nuMatriculaTitular;
	}

	public void setNuRamal(String nuRamal) {
		this.nuRamal = nuRamal;
	}

	public String getNuRamal() {
		return this.nuRamal;
	}

	public void setNuTelefone(String nuTelefone) {
		this.nuTelefone = nuTelefone;
	}

	public String getNuTelefone() {
		return this.nuTelefone;
	}

	public void setSgUF(String sgUF) {
		this.sgUF = sgUF;
	}

	public String getSgUF() {
		return this.sgUF;
	}

	public void setSgUnidadeOrganicaSRP(String sgUnidadeOrganicaSRP) {
		this.sgUnidadeOrganicaSRP = sgUnidadeOrganicaSRP;
	}

	public String getSgUnidadeOrganicaSRP() {
		return this.sgUnidadeOrganicaSRP;
	}

	public void setTeEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
	}

	public String getTeEndereco() {
		return this.teEndereco;
	}

	public void setTeEndereceoComplemento(String teEndereceoComplemento) {
		this.teEndereceoComplemento = teEndereceoComplemento;
	}

	public String getTeEndereceoComplemento() {
		return this.teEndereceoComplemento;
	}

	public void setSRPSuperior(UnidadeOrganicaSRPTO sRPSuperior) {
		this.sRPSuperior = sRPSuperior;
	}

	public UnidadeOrganicaSRPTO getSRPSuperior() {
		return this.sRPSuperior;
	}

	public ProcuradoriaTO getProcuradoria() {
		return this.procuradoria;
	}

	public void setProcuradoria(ProcuradoriaTO procuradoria) {
		this.procuradoria = procuradoria;
	}

	public MunicipioTO getMunicipio() {
		return this.municipio;
	}

	public void setMunicipio(MunicipioTO municipio) {
		this.municipio = municipio;
	}
}
