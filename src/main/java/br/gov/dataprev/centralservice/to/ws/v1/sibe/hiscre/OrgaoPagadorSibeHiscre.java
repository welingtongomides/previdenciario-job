package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;



// import br.gov.dataprev.sdc.to.InstituicaoBancariaTO;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OrgaoPagadorSibeHiscre {

	private int idAAP;
	private String nmAAP;
	private byte csCategoria;

	private String teEndereco;
	private String nmBairro;
	private String sgUF;
	private int idMunicipioPrev;
	private String nmMunicipio;

	private int idMicroRegPrev;
	private String idUnidadeOrganica;
	private InstituicaoBancariaTO instituicaoBancaria;

	public int getIdAAP() {
		return idAAP;
	}

	public void setIdAAP(int idAAP) {
		this.idAAP = idAAP;
	}

	public String getNmAAP() {
		return nmAAP;
	}

	public void setNmAAP(String nmAAP) {
		this.nmAAP = nmAAP;
	}

	public byte getCsCategoria() {
		return csCategoria;
	}

	public void setCsCategoria(byte csCategoria) {
		this.csCategoria = csCategoria;
	}

	public String getTeEndereco() {
		return teEndereco;
	}

	public void setTeEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
	}

	public String getNmBairro() {
		return nmBairro;
	}

	public void setNmBairro(String nmBairro) {
		this.nmBairro = nmBairro;
	}

	public String getSgUF() {
		return sgUF;
	}

	public void setSgUF(String sgUF) {
		this.sgUF = sgUF;
	}

	public int getIdMunicipioPrev() {
		return idMunicipioPrev;
	}

	public void setIdMunicipioPrev(int idMunicipioPrev) {
		this.idMunicipioPrev = idMunicipioPrev;
	}

	public String getNmMunicipio() {
		return nmMunicipio;
	}

	public void setNmMunicipio(String nmMunicipio) {
		this.nmMunicipio = nmMunicipio;
	}

	public int getIdMicroRegPrev() {
		return idMicroRegPrev;
	}

	public void setIdMicroRegPrev(int idMicroRegPrev) {
		this.idMicroRegPrev = idMicroRegPrev;
	}

	public String getIdUnidadeOrganica() {
		return idUnidadeOrganica;
	}

	public void setIdUnidadeOrganica(String idUnidadeOrganica) {
		this.idUnidadeOrganica = idUnidadeOrganica;
	}

	public InstituicaoBancariaTO getInstituicaoBancaria() {
		return instituicaoBancaria;
	}

	public void setInstituicaoBancaria(InstituicaoBancariaTO instituicaoBancaria) {
		this.instituicaoBancaria = instituicaoBancaria;
	}
}
