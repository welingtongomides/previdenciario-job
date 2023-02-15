package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(Include.NON_NULL)
public class UnidadeOrganicaINSSTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String idUnidadeOrganica;
	private byte csCategoria;
	private String nmUnidadeOrganica;
	private String sgUnidadeOrganica;
	private String teEndereco;
	private String teEnderecoComplemento;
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
	private int nuMatriculaSubstituto;
	private String nmSubstituto;
	private String csPorte;
	private UnidadeOrganicaINSSTO uOSuperior;
	private String idUOAnterior;
	private int idUG;
	private String nuCNPJ;
	private Boolean inUnidadeAtiva;
	private byte csSituacao;
	private short hrInicFuncionamento;
	private short hrFimFuncionamento;
	private String idSIAPE;
	private String dtInicVali;

	@Override
	public int hashCode() {
		int result = 1;
		result = 31 * result + ((getIdUnidadeOrganica() == null) ? 0 : getIdUnidadeOrganica().hashCode());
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
		UnidadeOrganicaINSSTO other = (UnidadeOrganicaINSSTO) obj;
		if (getIdUnidadeOrganica() == null) {
			if (other.getIdUnidadeOrganica() != null) {
				return false;
			}
		} else if (!(getIdUnidadeOrganica().equals(other.getIdUnidadeOrganica()))) {
			return false;
		}
		return true;
	}

	public void setIdUnidadeOrganica(String idUnidadeOrganica) {
		this.idUnidadeOrganica = idUnidadeOrganica;
	}

	public String getIdUnidadeOrganica() {
		return this.idUnidadeOrganica;
	}

	public void setCsCategoria(byte csCategoria) {
		this.csCategoria = csCategoria;
	}

	public byte getCsCategoria() {
		return this.csCategoria;
	}

	public void setNmUnidadeOrganica(String nmUnidadeOrganica) {
		this.nmUnidadeOrganica = nmUnidadeOrganica;
	}

	public String getNmUnidadeOrganica() {
		return this.nmUnidadeOrganica;
	}

	public void setSgUnidadeOrganica(String sgUnidadeOrganica) {
		this.sgUnidadeOrganica = sgUnidadeOrganica;
	}

	public String getSgUnidadeOrganica() {
		return this.sgUnidadeOrganica;
	}

	public void setTeEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
	}

	public String getTeEndereco() {
		return this.teEndereco;
	}

	public void setTeEnderecoComplemento(String teEnderecoComplemento) {
		this.teEnderecoComplemento = teEnderecoComplemento;
	}

	public String getTeEnderecoComplemento() {
		return this.teEnderecoComplemento;
	}

	public void setNmBairro(String nmBairro) {
		this.nmBairro = nmBairro;
	}

	public String getNmBairro() {
		return this.nmBairro;
	}

	public void setNuCEP(int nuCEP) {
		this.nuCEP = nuCEP;
	}

	public int getNuCEP() {
		return this.nuCEP;
	}

	public void setSgUF(String sgUF) {
		this.sgUF = sgUF;
	}

	public String getSgUF() {
		return this.sgUF;
	}

	public void setNuDDD(byte nuDDD) {
		this.nuDDD = nuDDD;
	}

	public byte getNuDDD() {
		return this.nuDDD;
	}

	public void setNuTelefone(String nuTelefone) {
		this.nuTelefone = nuTelefone;
	}

	public String getNuTelefone() {
		return this.nuTelefone;
	}

	@Deprecated
	public void setNuRamal(String nuRamal) {
		this.nuRamal = nuRamal;
	}

	@Deprecated
	public String getNuRamal() {
		return this.nuRamal;
	}

	public void setNuFax(String nuFax) {
		this.nuFax = nuFax;
	}

	public String getNuFax() {
		return this.nuFax;
	}

	public void setIdEmail(String idEmail) {
		this.idEmail = idEmail;
	}

	public String getIdEmail() {
		return this.idEmail;
	}

	public void setNuMatriculaTitular(int nuMatriculaTitular) {
		this.nuMatriculaTitular = nuMatriculaTitular;
	}

	public int getNuMatriculaTitular() {
		return this.nuMatriculaTitular;
	}

	public void setNmTitular(String nmTitular) {
		this.nmTitular = nmTitular;
	}

	public String getNmTitular() {
		return this.nmTitular;
	}

	public void setCsPorte(String csPorte) {
		this.csPorte = csPorte;
	}

	public String getCsPorte() {
		return this.csPorte;
	}

	@Deprecated
	public void setNuCNPJ(String nuCNPJ) {
		this.nuCNPJ = nuCNPJ;
	}

	@Deprecated
	public String getNuCNPJ() {
		return this.nuCNPJ;
	}

	public void setIdUG(int idUG) {
		this.idUG = idUG;
	}

	public int getIdUG() {
		return this.idUG;
	}

	public void setInUnidadeAtiva(Boolean inUnidadeAtiva) {
		this.inUnidadeAtiva = inUnidadeAtiva;
	}

	public Boolean getInUnidadeAtiva() {
		return this.inUnidadeAtiva;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	public void setIdUOAnterior(String idUOAnterior) {
		this.idUOAnterior = idUOAnterior;
	}

	public String getIdUOAnterior() {
		return this.idUOAnterior;
	}

	public void setCsSituacao(byte csSituacao) {
		this.csSituacao = csSituacao;
	}

	public byte getCsSituacao() {
		return this.csSituacao;
	}

	public void setHrInicFuncionamento(short hrInicFuncionamento) {
		this.hrInicFuncionamento = hrInicFuncionamento;
	}

	public short getHrInicFuncionamento() {
		return this.hrInicFuncionamento;
	}

	public void setHrFimFuncionamento(short hrFimFuncionamento) {
		this.hrFimFuncionamento = hrFimFuncionamento;
	}

	public short getHrFimFuncionamento() {
		return this.hrFimFuncionamento;
	}

	public void setMunicipio(MunicipioTO municipio) {
		this.municipio = municipio;
	}

	public MunicipioTO getMunicipio() {
		return this.municipio;
	}

	public void setUOSuperior(UnidadeOrganicaINSSTO uOSuperior) {
		this.uOSuperior = uOSuperior;
	}

	@JsonProperty("uOSuperior")
	public UnidadeOrganicaINSSTO getUOSuperior() {
		return this.uOSuperior;
	}

	public int getNuMatriculaSubstituto() {
		return this.nuMatriculaSubstituto;
	}

	public void setNuMatriculaSubstituto(int nuMatriculaSubstituto) {
		this.nuMatriculaSubstituto = nuMatriculaSubstituto;
	}

	public String getNmSubstituto() {
		return this.nmSubstituto;
	}

	public void setNmSubstituto(String nmSubstituto) {
		this.nmSubstituto = nmSubstituto;
	}

	public String getIdSIAPE() {
		return this.idSIAPE;
	}

	public void setIdSIAPE(String idSIAPE) {
		this.idSIAPE = idSIAPE;
	}

	@Override
	public String toString() {
		return idUnidadeOrganica + " - " + nmUnidadeOrganica;
	}

}
