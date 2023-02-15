package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class AgenciaBancariaTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private AAPTO aap;
	private short nuAgencia;
	private char nuAgenciaDV;
	private int nuCAR;
	private String nmAgencia;
	private String nmAgenciaAbrev;
	private AgenciaBancariaTO centralizadoraEstadual;
	private InstituicaoBancariaTO instituicaoBancaria;
	private String nuCNPJ;
	private String teEndereco;
	private String nmBairro;
	private int nuCEP;
	private MunicipioTO municipio;
	private byte csNivelAutom;
	private Boolean inPgtoCartaoMagn;
	private Boolean inPgtoCCMagn;
	private Boolean inPgtoCCListagem;
	private Boolean inPgtoOrdemBanc;
	private Boolean inPgtoAlternativoBenef;
	private Boolean inCentralizadora;
	private String dtInicVali;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + ((this.aap == null) ? 0 : this.aap.hashCode());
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
		AgenciaBancariaTO other = (AgenciaBancariaTO) obj;
		if (this.aap == null) {
			if (other.aap != null) {
				return false;
			}
		} else if (!this.aap.equals(other.aap)) {
			return false;
		}
		return true;
	}

	public void setNuAgencia(short nuAgencia) {
		this.nuAgencia = nuAgencia;
	}

	public short getNuAgencia() {
		return this.nuAgencia;
	}

	public void setNuAgenciaDV(char nuAgenciaDV) {
		this.nuAgenciaDV = nuAgenciaDV;
	}

	public char getNuAgenciaDV() {
		return this.nuAgenciaDV;
	}

	public void setNuCAR(int nuCAR) {
		this.nuCAR = nuCAR;
	}

	public int getNuCAR() {
		return this.nuCAR;
	}

	public void setNmAgencia(String nmAgencia) {
		this.nmAgencia = nmAgencia;
	}

	public String getNmAgencia() {
		return this.nmAgencia;
	}

	public void setNmAgenciaAbrev(String nmAgenciaAbrev) {
		this.nmAgenciaAbrev = nmAgenciaAbrev;
	}

	public String getNmAgenciaAbrev() {
		return this.nmAgenciaAbrev;
	}

	public void setNuCNPJ(String nuCNPJ) {
		this.nuCNPJ = nuCNPJ;
	}

	public String getNuCNPJ() {
		return this.nuCNPJ;
	}

	public void setTeEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
	}

	public String getTeEndereco() {
		return this.teEndereco;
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

	public void setCsNivelAutom(byte csNivelAutom) {
		this.csNivelAutom = csNivelAutom;
	}

	public byte getCsNivelAutom() {
		return this.csNivelAutom;
	}

	public void setInPgtoCartaoMagn(Boolean inPgtoCartaoMagn) {
		this.inPgtoCartaoMagn = inPgtoCartaoMagn;
	}

	public Boolean getInPgtoCartaoMagn() {
		return this.inPgtoCartaoMagn;
	}

	public void setInPgtoCCMagn(Boolean inPgtoCCMagn) {
		this.inPgtoCCMagn = inPgtoCCMagn;
	}

	public Boolean getInPgtoCCMagn() {
		return this.inPgtoCCMagn;
	}

	public void setInPgtoCCListagem(Boolean inPgtoCCListagem) {
		this.inPgtoCCListagem = inPgtoCCListagem;
	}

	public Boolean getInPgtoCCListagem() {
		return this.inPgtoCCListagem;
	}

	public void setInPgtoOrdemBanc(Boolean inPgtoOrdemBanc) {
		this.inPgtoOrdemBanc = inPgtoOrdemBanc;
	}

	public Boolean getInPgtoOrdemBanc() {
		return this.inPgtoOrdemBanc;
	}

	public void setInPgtoAlternativoBenef(Boolean inPgtoAlternativoBenef) {
		this.inPgtoAlternativoBenef = inPgtoAlternativoBenef;
	}

	public Boolean getInPgtoAlternativoBenef() {
		return this.inPgtoAlternativoBenef;
	}

	public void setInCentralizadora(Boolean inCentralizadora) {
		this.inCentralizadora = inCentralizadora;
	}

	public Boolean getInCentralizadora() {
		return this.inCentralizadora;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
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

	public void setAap(AAPTO aap) {
		this.aap = aap;
	}

	public AAPTO getAap() {
		return this.aap;
	}

	public void setCentralizadoraEstadual(AgenciaBancariaTO centralizadoraEstadual) {
		this.centralizadoraEstadual = centralizadoraEstadual;
	}

	public AgenciaBancariaTO getCentralizadoraEstadual() {
		return this.centralizadoraEstadual;
	}
}
