package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * UnidadeOrganicaINSSTO
 */
@Validated

public class UnidadeOrganicaINSSTO   {

	@JsonProperty("idUnidadeOrganica")
	private String idUnidadeOrganica = null;

	@JsonProperty("csCategoria")
	private String csCategoria = null;

	@JsonProperty("nmUnidadeOrganica")
	private String nmUnidadeOrganica = null;

	@JsonProperty("sgUnidadeOrganica")
	private String sgUnidadeOrganica = null;

	@JsonProperty("teEndereco")
	private String teEndereco = null;

	@JsonProperty("teEnderecoComplemento")
	private String teEnderecoComplemento = null;

	@JsonProperty("nmBairro")
	private String nmBairro = null;

	@JsonProperty("nuCEP")
	private Integer nuCEP = null;

	@JsonProperty("municipio")
	private MunicipioTO municipio = null;

	@JsonProperty("sgUF")
	private String sgUF = null;

	@JsonProperty("nuDDD")
	private String nuDDD = null;

	@JsonProperty("nuTelefone")
	private String nuTelefone = null;

	@JsonProperty("nuRamal")
	private String nuRamal = null;

	@JsonProperty("nuFax")
	private String nuFax = null;

	@JsonProperty("idEmail")
	private String idEmail = null;

	@JsonProperty("nuMatriculaTitular")
	private Integer nuMatriculaTitular = null;

	@JsonProperty("nmTitular")
	private String nmTitular = null;

	@JsonProperty("nuMatriculaSubstituto")
	private Integer nuMatriculaSubstituto = null;

	@JsonProperty("nmSubstituto")
	private String nmSubstituto = null;

	@JsonProperty("csPorte")
	private String csPorte = null;

	@JsonProperty("idUOAnterior")
	private String idUOAnterior = null;

	@JsonProperty("idUG")
	private Integer idUG = null;

	@JsonProperty("nuCNPJ")
	private String nuCNPJ = null;

	@JsonProperty("inUnidadeAtiva")
	private Boolean inUnidadeAtiva = null;

	@JsonProperty("csSituacao")
	private String csSituacao = null;

	@JsonProperty("hrInicFuncionamento")
	private Integer hrInicFuncionamento = null;

	@JsonProperty("hrFimFuncionamento")
	private Integer hrFimFuncionamento = null;

	@JsonProperty("idSIAPE")
	private String idSIAPE = null;

	@JsonProperty("dtInicVali")
	private String dtInicVali = null;

	@JsonProperty("uOSuperior")
	private UnidadeOrganicaINSSTO uOSuperior = null;

	public UnidadeOrganicaINSSTO idUnidadeOrganica(String idUnidadeOrganica) {
		this.idUnidadeOrganica = idUnidadeOrganica;
		return this;
	}

	public String obterUnidade() {
		return idUnidadeOrganica + " - " + nmUnidadeOrganica;
	}

	/**
	 * Get idUnidadeOrganica
	 * @return idUnidadeOrganica
	 **/
	@ApiModelProperty(value = "")


	public String getIdUnidadeOrganica() {
		return idUnidadeOrganica;
	}

	public void setIdUnidadeOrganica(String idUnidadeOrganica) {
		this.idUnidadeOrganica = idUnidadeOrganica;
	}

	public UnidadeOrganicaINSSTO csCategoria(String csCategoria) {
		this.csCategoria = csCategoria;
		return this;
	}

	/**
	 * Get csCategoria
	 * @return csCategoria
	 **/
	@ApiModelProperty(value = "")


	public String getCsCategoria() {
		return csCategoria;
	}

	public void setCsCategoria(String csCategoria) {
		this.csCategoria = csCategoria;
	}

	public UnidadeOrganicaINSSTO nmUnidadeOrganica(String nmUnidadeOrganica) {
		this.nmUnidadeOrganica = nmUnidadeOrganica;
		return this;
	}

	/**
	 * Get nmUnidadeOrganica
	 * @return nmUnidadeOrganica
	 **/
	@ApiModelProperty(value = "")


	public String getNmUnidadeOrganica() {
		return nmUnidadeOrganica;
	}

	public void setNmUnidadeOrganica(String nmUnidadeOrganica) {
		this.nmUnidadeOrganica = nmUnidadeOrganica;
	}

	public UnidadeOrganicaINSSTO sgUnidadeOrganica(String sgUnidadeOrganica) {
		this.sgUnidadeOrganica = sgUnidadeOrganica;
		return this;
	}

	/**
	 * Get sgUnidadeOrganica
	 * @return sgUnidadeOrganica
	 **/
	@ApiModelProperty(value = "")


	public String getSgUnidadeOrganica() {
		return sgUnidadeOrganica;
	}

	public void setSgUnidadeOrganica(String sgUnidadeOrganica) {
		this.sgUnidadeOrganica = sgUnidadeOrganica;
	}

	public UnidadeOrganicaINSSTO teEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
		return this;
	}

	/**
	 * Get teEndereco
	 * @return teEndereco
	 **/
	@ApiModelProperty(value = "")


	public String getTeEndereco() {
		return teEndereco;
	}

	public void setTeEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
	}

	public UnidadeOrganicaINSSTO teEnderecoComplemento(String teEnderecoComplemento) {
		this.teEnderecoComplemento = teEnderecoComplemento;
		return this;
	}

	/**
	 * Get teEnderecoComplemento
	 * @return teEnderecoComplemento
	 **/
	@ApiModelProperty(value = "")


	public String getTeEnderecoComplemento() {
		return teEnderecoComplemento;
	}

	public void setTeEnderecoComplemento(String teEnderecoComplemento) {
		this.teEnderecoComplemento = teEnderecoComplemento;
	}

	public UnidadeOrganicaINSSTO nmBairro(String nmBairro) {
		this.nmBairro = nmBairro;
		return this;
	}

	/**
	 * Get nmBairro
	 * @return nmBairro
	 **/
	@ApiModelProperty(value = "")


	public String getNmBairro() {
		return nmBairro;
	}

	public void setNmBairro(String nmBairro) {
		this.nmBairro = nmBairro;
	}

	public UnidadeOrganicaINSSTO nuCEP(Integer nuCEP) {
		this.nuCEP = nuCEP;
		return this;
	}

	/**
	 * Get nuCEP
	 * @return nuCEP
	 **/
	@ApiModelProperty(value = "")


	public Integer getNuCEP() {
		return nuCEP;
	}

	public void setNuCEP(Integer nuCEP) {
		this.nuCEP = nuCEP;
	}

	public UnidadeOrganicaINSSTO municipio(MunicipioTO municipio) {
		this.municipio = municipio;
		return this;
	}

	/**
	 * Get municipio
	 * @return municipio
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public MunicipioTO getMunicipio() {
		return municipio;
	}

	public void setMunicipio(MunicipioTO municipio) {
		this.municipio = municipio;
	}

	public UnidadeOrganicaINSSTO sgUF(String sgUF) {
		this.sgUF = sgUF;
		return this;
	}

	/**
	 * Get sgUF
	 * @return sgUF
	 **/
	@ApiModelProperty(value = "")


	public String getSgUF() {
		return sgUF;
	}

	public void setSgUF(String sgUF) {
		this.sgUF = sgUF;
	}

	public UnidadeOrganicaINSSTO nuDDD(String nuDDD) {
		this.nuDDD = nuDDD;
		return this;
	}

	/**
	 * Get nuDDD
	 * @return nuDDD
	 **/
	@ApiModelProperty(value = "")


	public String getNuDDD() {
		return nuDDD;
	}

	public void setNuDDD(String nuDDD) {
		this.nuDDD = nuDDD;
	}

	public UnidadeOrganicaINSSTO nuTelefone(String nuTelefone) {
		this.nuTelefone = nuTelefone;
		return this;
	}

	/**
	 * Get nuTelefone
	 * @return nuTelefone
	 **/
	@ApiModelProperty(value = "")


	public String getNuTelefone() {
		return nuTelefone;
	}

	public void setNuTelefone(String nuTelefone) {
		this.nuTelefone = nuTelefone;
	}

	public UnidadeOrganicaINSSTO nuRamal(String nuRamal) {
		this.nuRamal = nuRamal;
		return this;
	}

	/**
	 * Get nuRamal
	 * @return nuRamal
	 **/
	@ApiModelProperty(value = "")


	public String getNuRamal() {
		return nuRamal;
	}

	public void setNuRamal(String nuRamal) {
		this.nuRamal = nuRamal;
	}

	public UnidadeOrganicaINSSTO nuFax(String nuFax) {
		this.nuFax = nuFax;
		return this;
	}

	/**
	 * Get nuFax
	 * @return nuFax
	 **/
	@ApiModelProperty(value = "")


	public String getNuFax() {
		return nuFax;
	}

	public void setNuFax(String nuFax) {
		this.nuFax = nuFax;
	}

	public UnidadeOrganicaINSSTO idEmail(String idEmail) {
		this.idEmail = idEmail;
		return this;
	}

	/**
	 * Get idEmail
	 * @return idEmail
	 **/
	@ApiModelProperty(value = "")


	public String getIdEmail() {
		return idEmail;
	}

	public void setIdEmail(String idEmail) {
		this.idEmail = idEmail;
	}

	public UnidadeOrganicaINSSTO nuMatriculaTitular(Integer nuMatriculaTitular) {
		this.nuMatriculaTitular = nuMatriculaTitular;
		return this;
	}

	/**
	 * Get nuMatriculaTitular
	 * @return nuMatriculaTitular
	 **/
	@ApiModelProperty(value = "")


	public Integer getNuMatriculaTitular() {
		return nuMatriculaTitular;
	}

	public void setNuMatriculaTitular(Integer nuMatriculaTitular) {
		this.nuMatriculaTitular = nuMatriculaTitular;
	}

	public UnidadeOrganicaINSSTO nmTitular(String nmTitular) {
		this.nmTitular = nmTitular;
		return this;
	}

	/**
	 * Get nmTitular
	 * @return nmTitular
	 **/
	@ApiModelProperty(value = "")


	public String getNmTitular() {
		return nmTitular;
	}

	public void setNmTitular(String nmTitular) {
		this.nmTitular = nmTitular;
	}

	public UnidadeOrganicaINSSTO nuMatriculaSubstituto(Integer nuMatriculaSubstituto) {
		this.nuMatriculaSubstituto = nuMatriculaSubstituto;
		return this;
	}

	/**
	 * Get nuMatriculaSubstituto
	 * @return nuMatriculaSubstituto
	 **/
	@ApiModelProperty(value = "")


	public Integer getNuMatriculaSubstituto() {
		return nuMatriculaSubstituto;
	}

	public void setNuMatriculaSubstituto(Integer nuMatriculaSubstituto) {
		this.nuMatriculaSubstituto = nuMatriculaSubstituto;
	}

	public UnidadeOrganicaINSSTO nmSubstituto(String nmSubstituto) {
		this.nmSubstituto = nmSubstituto;
		return this;
	}

	/**
	 * Get nmSubstituto
	 * @return nmSubstituto
	 **/
	@ApiModelProperty(value = "")


	public String getNmSubstituto() {
		return nmSubstituto;
	}

	public void setNmSubstituto(String nmSubstituto) {
		this.nmSubstituto = nmSubstituto;
	}

	public UnidadeOrganicaINSSTO csPorte(String csPorte) {
		this.csPorte = csPorte;
		return this;
	}

	/**
	 * Get csPorte
	 * @return csPorte
	 **/
	@ApiModelProperty(value = "")


	public String getCsPorte() {
		return csPorte;
	}

	public void setCsPorte(String csPorte) {
		this.csPorte = csPorte;
	}

	public UnidadeOrganicaINSSTO idUOAnterior(String idUOAnterior) {
		this.idUOAnterior = idUOAnterior;
		return this;
	}

	/**
	 * Get idUOAnterior
	 * @return idUOAnterior
	 **/
	@ApiModelProperty(value = "")


	public String getIdUOAnterior() {
		return idUOAnterior;
	}

	public void setIdUOAnterior(String idUOAnterior) {
		this.idUOAnterior = idUOAnterior;
	}

	public UnidadeOrganicaINSSTO idUG(Integer idUG) {
		this.idUG = idUG;
		return this;
	}

	/**
	 * Get idUG
	 * @return idUG
	 **/
	@ApiModelProperty(value = "")


	public Integer getIdUG() {
		return idUG;
	}

	public void setIdUG(Integer idUG) {
		this.idUG = idUG;
	}

	public UnidadeOrganicaINSSTO nuCNPJ(String nuCNPJ) {
		this.nuCNPJ = nuCNPJ;
		return this;
	}

	/**
	 * Get nuCNPJ
	 * @return nuCNPJ
	 **/
	@ApiModelProperty(value = "")


	public String getNuCNPJ() {
		return nuCNPJ;
	}

	public void setNuCNPJ(String nuCNPJ) {
		this.nuCNPJ = nuCNPJ;
	}

	public UnidadeOrganicaINSSTO inUnidadeAtiva(Boolean inUnidadeAtiva) {
		this.inUnidadeAtiva = inUnidadeAtiva;
		return this;
	}

	/**
	 * Get inUnidadeAtiva
	 * @return inUnidadeAtiva
	 **/
	@ApiModelProperty(value = "")


	public Boolean isInUnidadeAtiva() {
		return inUnidadeAtiva;
	}

	public void setInUnidadeAtiva(Boolean inUnidadeAtiva) {
		this.inUnidadeAtiva = inUnidadeAtiva;
	}

	public UnidadeOrganicaINSSTO csSituacao(String csSituacao) {
		this.csSituacao = csSituacao;
		return this;
	}

	/**
	 * Get csSituacao
	 * @return csSituacao
	 **/
	@ApiModelProperty(value = "")


	public String getCsSituacao() {
		return csSituacao;
	}

	public void setCsSituacao(String csSituacao) {
		this.csSituacao = csSituacao;
	}

	public UnidadeOrganicaINSSTO hrInicFuncionamento(Integer hrInicFuncionamento) {
		this.hrInicFuncionamento = hrInicFuncionamento;
		return this;
	}

	/**
	 * Get hrInicFuncionamento
	 * @return hrInicFuncionamento
	 **/
	@ApiModelProperty(value = "")


	public Integer getHrInicFuncionamento() {
		return hrInicFuncionamento;
	}

	public void setHrInicFuncionamento(Integer hrInicFuncionamento) {
		this.hrInicFuncionamento = hrInicFuncionamento;
	}

	public UnidadeOrganicaINSSTO hrFimFuncionamento(Integer hrFimFuncionamento) {
		this.hrFimFuncionamento = hrFimFuncionamento;
		return this;
	}

	/**
	 * Get hrFimFuncionamento
	 * @return hrFimFuncionamento
	 **/
	@ApiModelProperty(value = "")


	public Integer getHrFimFuncionamento() {
		return hrFimFuncionamento;
	}

	public void setHrFimFuncionamento(Integer hrFimFuncionamento) {
		this.hrFimFuncionamento = hrFimFuncionamento;
	}

	public UnidadeOrganicaINSSTO idSIAPE(String idSIAPE) {
		this.idSIAPE = idSIAPE;
		return this;
	}

	/**
	 * Get idSIAPE
	 * @return idSIAPE
	 **/
	@ApiModelProperty(value = "")


	public String getIdSIAPE() {
		return idSIAPE;
	}

	public void setIdSIAPE(String idSIAPE) {
		this.idSIAPE = idSIAPE;
	}

	public UnidadeOrganicaINSSTO dtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
		return this;
	}

	/**
	 * Get dtInicVali
	 * @return dtInicVali
	 **/
	@ApiModelProperty(value = "")


	public String getDtInicVali() {
		return dtInicVali;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public UnidadeOrganicaINSSTO uOSuperior(UnidadeOrganicaINSSTO uOSuperior) {
		this.uOSuperior = uOSuperior;
		return this;
	}

	/**
	 * Get uOSuperior
	 * @return uOSuperior
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public UnidadeOrganicaINSSTO getUOSuperior() {
		return uOSuperior;
	}

	public void setUOSuperior(UnidadeOrganicaINSSTO uOSuperior) {
		this.uOSuperior = uOSuperior;
	}


	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		UnidadeOrganicaINSSTO unidadeOrganicaINSSTO = (UnidadeOrganicaINSSTO) o;
		return Objects.equals(this.idUnidadeOrganica, unidadeOrganicaINSSTO.idUnidadeOrganica) &&
				Objects.equals(this.csCategoria, unidadeOrganicaINSSTO.csCategoria) &&
				Objects.equals(this.nmUnidadeOrganica, unidadeOrganicaINSSTO.nmUnidadeOrganica) &&
				Objects.equals(this.sgUnidadeOrganica, unidadeOrganicaINSSTO.sgUnidadeOrganica) &&
				Objects.equals(this.teEndereco, unidadeOrganicaINSSTO.teEndereco) &&
				Objects.equals(this.teEnderecoComplemento, unidadeOrganicaINSSTO.teEnderecoComplemento) &&
				Objects.equals(this.nmBairro, unidadeOrganicaINSSTO.nmBairro) &&
				Objects.equals(this.nuCEP, unidadeOrganicaINSSTO.nuCEP) &&
				Objects.equals(this.municipio, unidadeOrganicaINSSTO.municipio) &&
				Objects.equals(this.sgUF, unidadeOrganicaINSSTO.sgUF) &&
				Objects.equals(this.nuDDD, unidadeOrganicaINSSTO.nuDDD) &&
				Objects.equals(this.nuTelefone, unidadeOrganicaINSSTO.nuTelefone) &&
				Objects.equals(this.nuRamal, unidadeOrganicaINSSTO.nuRamal) &&
				Objects.equals(this.nuFax, unidadeOrganicaINSSTO.nuFax) &&
				Objects.equals(this.idEmail, unidadeOrganicaINSSTO.idEmail) &&
				Objects.equals(this.nuMatriculaTitular, unidadeOrganicaINSSTO.nuMatriculaTitular) &&
				Objects.equals(this.nmTitular, unidadeOrganicaINSSTO.nmTitular) &&
				Objects.equals(this.nuMatriculaSubstituto, unidadeOrganicaINSSTO.nuMatriculaSubstituto) &&
				Objects.equals(this.nmSubstituto, unidadeOrganicaINSSTO.nmSubstituto) &&
				Objects.equals(this.csPorte, unidadeOrganicaINSSTO.csPorte) &&
				Objects.equals(this.idUOAnterior, unidadeOrganicaINSSTO.idUOAnterior) &&
				Objects.equals(this.idUG, unidadeOrganicaINSSTO.idUG) &&
				Objects.equals(this.nuCNPJ, unidadeOrganicaINSSTO.nuCNPJ) &&
				Objects.equals(this.inUnidadeAtiva, unidadeOrganicaINSSTO.inUnidadeAtiva) &&
				Objects.equals(this.csSituacao, unidadeOrganicaINSSTO.csSituacao) &&
				Objects.equals(this.hrInicFuncionamento, unidadeOrganicaINSSTO.hrInicFuncionamento) &&
				Objects.equals(this.hrFimFuncionamento, unidadeOrganicaINSSTO.hrFimFuncionamento) &&
				Objects.equals(this.idSIAPE, unidadeOrganicaINSSTO.idSIAPE) &&
				Objects.equals(this.dtInicVali, unidadeOrganicaINSSTO.dtInicVali) &&
				Objects.equals(this.uOSuperior, unidadeOrganicaINSSTO.uOSuperior);
	}

	@Override
	public int hashCode() {
		return Objects.hash(idUnidadeOrganica, csCategoria, nmUnidadeOrganica, sgUnidadeOrganica, teEndereco, teEnderecoComplemento, nmBairro, nuCEP, municipio, sgUF, nuDDD, nuTelefone, nuRamal, nuFax, idEmail, nuMatriculaTitular, nmTitular, nuMatriculaSubstituto, nmSubstituto, csPorte, idUOAnterior, idUG, nuCNPJ, inUnidadeAtiva, csSituacao, hrInicFuncionamento, hrFimFuncionamento, idSIAPE, dtInicVali, uOSuperior);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class UnidadeOrganicaINSSTO {\n");

		sb.append("    idUnidadeOrganica: ").append(toIndentedString(idUnidadeOrganica)).append("\n");
		sb.append("    csCategoria: ").append(toIndentedString(csCategoria)).append("\n");
		sb.append("    nmUnidadeOrganica: ").append(toIndentedString(nmUnidadeOrganica)).append("\n");
		sb.append("    sgUnidadeOrganica: ").append(toIndentedString(sgUnidadeOrganica)).append("\n");
		sb.append("    teEndereco: ").append(toIndentedString(teEndereco)).append("\n");
		sb.append("    teEnderecoComplemento: ").append(toIndentedString(teEnderecoComplemento)).append("\n");
		sb.append("    nmBairro: ").append(toIndentedString(nmBairro)).append("\n");
		sb.append("    nuCEP: ").append(toIndentedString(nuCEP)).append("\n");
		sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
		sb.append("    sgUF: ").append(toIndentedString(sgUF)).append("\n");
		sb.append("    nuDDD: ").append(toIndentedString(nuDDD)).append("\n");
		sb.append("    nuTelefone: ").append(toIndentedString(nuTelefone)).append("\n");
		sb.append("    nuRamal: ").append(toIndentedString(nuRamal)).append("\n");
		sb.append("    nuFax: ").append(toIndentedString(nuFax)).append("\n");
		sb.append("    idEmail: ").append(toIndentedString(idEmail)).append("\n");
		sb.append("    nuMatriculaTitular: ").append(toIndentedString(nuMatriculaTitular)).append("\n");
		sb.append("    nmTitular: ").append(toIndentedString(nmTitular)).append("\n");
		sb.append("    nuMatriculaSubstituto: ").append(toIndentedString(nuMatriculaSubstituto)).append("\n");
		sb.append("    nmSubstituto: ").append(toIndentedString(nmSubstituto)).append("\n");
		sb.append("    csPorte: ").append(toIndentedString(csPorte)).append("\n");
		sb.append("    idUOAnterior: ").append(toIndentedString(idUOAnterior)).append("\n");
		sb.append("    idUG: ").append(toIndentedString(idUG)).append("\n");
		sb.append("    nuCNPJ: ").append(toIndentedString(nuCNPJ)).append("\n");
		sb.append("    inUnidadeAtiva: ").append(toIndentedString(inUnidadeAtiva)).append("\n");
		sb.append("    csSituacao: ").append(toIndentedString(csSituacao)).append("\n");
		sb.append("    hrInicFuncionamento: ").append(toIndentedString(hrInicFuncionamento)).append("\n");
		sb.append("    hrFimFuncionamento: ").append(toIndentedString(hrFimFuncionamento)).append("\n");
		sb.append("    idSIAPE: ").append(toIndentedString(idSIAPE)).append("\n");
		sb.append("    dtInicVali: ").append(toIndentedString(dtInicVali)).append("\n");
		sb.append("    uOSuperior: ").append(toIndentedString(uOSuperior)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}

