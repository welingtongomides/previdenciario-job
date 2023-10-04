package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * CabecalhoConcalTO
 */
@Validated

public class CabecalhoConcalTO {
	
	@JsonProperty("infoBeneficioTO")
	private InfoBeneficioTO infoBeneficioTO = null;

	@JsonProperty("orgaoPagadorTO")
	private OrgaoPagadorTO orgaoPagadorTO = null;

	@JsonProperty("conNuFtPrev")
	private String conNuFtPrev = null;

	@JsonProperty("exibeNormaCorrecaoSalContrib")
	private Boolean exibeNormaCorrecaoSalContrib = null;

	@JsonProperty("benNuNorma")
	private String benNuNorma = null;

	@JsonProperty("benDtEmiNor")
	private String benDtEmiNor = null;

	@JsonProperty("carencia1")
	private String carencia1 = null;

	@JsonProperty("anosTempoContrib1")
	private String anosTempoContrib1 = null;

	@JsonProperty("mesesTempoContrib1")
	private String mesesTempoContrib1 = null;

	@JsonProperty("diasTempoContrib1")
	private String diasTempoContrib1 = null;

	@JsonProperty("anosIdade1")
	private String anosIdade1 = null;

	@JsonProperty("mesesIdade1")
	private String mesesIdade1 = null;

	@JsonProperty("diasIdade1")
	private String diasIdade1 = null;

	@JsonProperty("pontos1")
	private String pontos1 = null;

	@JsonProperty("carencia2")
	private String carencia2 = null;

	@JsonProperty("anosTempoContrib2")
	private String anosTempoContrib2 = null;

	@JsonProperty("mesesTempoContrib2")
	private String mesesTempoContrib2 = null;

	@JsonProperty("diasTempoContrib2")
	private String diasTempoContrib2 = null;

	@JsonProperty("anosIdade2")
	private String anosIdade2 = null;

	@JsonProperty("mesesIdade2")
	private String mesesIdade2 = null;

	@JsonProperty("diasIdade2")
	private String diasIdade2 = null;

	@JsonProperty("pontos2")
	private String pontos2 = null;

	public CabecalhoConcalTO infoBeneficioTO(InfoBeneficioTO infoBeneficioTO) {
		this.infoBeneficioTO = infoBeneficioTO;
		return this;
	}

	/**
	 * Get infoBeneficioTO
	 * 
	 * @return infoBeneficioTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public InfoBeneficioTO getInfoBeneficioTO() {
		return infoBeneficioTO;
	}

	public void setInfoBeneficioTO(InfoBeneficioTO infoBeneficioTO) {
		this.infoBeneficioTO = infoBeneficioTO;
	}

	public CabecalhoConcalTO orgaoPagadorTO(OrgaoPagadorTO orgaoPagadorTO) {
		this.orgaoPagadorTO = orgaoPagadorTO;
		return this;
	}

	/**
	 * Get orgaoPagadorTO
	 * 
	 * @return orgaoPagadorTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public OrgaoPagadorTO getOrgaoPagadorTO() {
		return orgaoPagadorTO;
	}

	public void setOrgaoPagadorTO(OrgaoPagadorTO orgaoPagadorTO) {
		this.orgaoPagadorTO = orgaoPagadorTO;
	}

	public CabecalhoConcalTO conNuFtPrev(String conNuFtPrev) {
		this.conNuFtPrev = conNuFtPrev;
		return this;
	}

	/**
	 * Get conNuFtPrev
	 * 
	 * @return conNuFtPrev
	 **/
	@ApiModelProperty(value = "")

	public String getConNuFtPrev() {
		return conNuFtPrev;
	}

	public void setConNuFtPrev(String conNuFtPrev) {
		this.conNuFtPrev = conNuFtPrev;
	}

	public CabecalhoConcalTO exibeNormaCorrecaoSalContrib(Boolean exibeNormaCorrecaoSalContrib) {
		this.exibeNormaCorrecaoSalContrib = exibeNormaCorrecaoSalContrib;
		return this;
	}

	/**
	 * Get exibeNormaCorrecaoSalContrib
	 * 
	 * @return exibeNormaCorrecaoSalContrib
	 **/
	@ApiModelProperty(value = "")

	public Boolean isExibeNormaCorrecaoSalContrib() {
		return exibeNormaCorrecaoSalContrib;
	}

	public Boolean getExibeNormaCorrecaoSalContrib() {
		return exibeNormaCorrecaoSalContrib;
	}

	public void setExibeNormaCorrecaoSalContrib(Boolean exibeNormaCorrecaoSalContrib) {
		this.exibeNormaCorrecaoSalContrib = exibeNormaCorrecaoSalContrib;
	}

	public CabecalhoConcalTO benNuNorma(String benNuNorma) {
		this.benNuNorma = benNuNorma;
		return this;
	}

	/**
	 * Get benNuNorma
	 * 
	 * @return benNuNorma
	 **/
	@ApiModelProperty(value = "")

	public String getBenNuNorma() {
		return benNuNorma;
	}

	public void setBenNuNorma(String benNuNorma) {
		this.benNuNorma = benNuNorma;
	}

	public CabecalhoConcalTO benDtEmiNor(String benDtEmiNor) {
		this.benDtEmiNor = benDtEmiNor;
		return this;
	}

	/**
	 * Get benDtEmiNor
	 * 
	 * @return benDtEmiNor
	 **/
	@ApiModelProperty(value = "")

	public String getBenDtEmiNor() {
		return benDtEmiNor;
	}

	public void setBenDtEmiNor(String benDtEmiNor) {
		this.benDtEmiNor = benDtEmiNor;
	}

	public CabecalhoConcalTO carencia1(String carencia1) {
		this.carencia1 = carencia1;
		return this;
	}

	/**
	 * Get carencia1
	 * 
	 * @return carencia1
	 **/
	@ApiModelProperty(value = "")

	public String getCarencia1() {
		return carencia1;
	}

	public void setCarencia1(String carencia1) {
		this.carencia1 = carencia1;
	}

	public CabecalhoConcalTO anosTempoContrib1(String anosTempoContrib1) {
		this.anosTempoContrib1 = anosTempoContrib1;
		return this;
	}

	/**
	 * Get anosTempoContrib1
	 * 
	 * @return anosTempoContrib1
	 **/
	@ApiModelProperty(value = "")

	public String getAnosTempoContrib1() {
		return anosTempoContrib1;
	}

	public void setAnosTempoContrib1(String anosTempoContrib1) {
		this.anosTempoContrib1 = anosTempoContrib1;
	}

	public CabecalhoConcalTO mesesTempoContrib1(String mesesTempoContrib1) {
		this.mesesTempoContrib1 = mesesTempoContrib1;
		return this;
	}

	/**
	 * Get mesesTempoContrib1
	 * 
	 * @return mesesTempoContrib1
	 **/
	@ApiModelProperty(value = "")

	public String getMesesTempoContrib1() {
		return mesesTempoContrib1;
	}

	public void setMesesTempoContrib1(String mesesTempoContrib1) {
		this.mesesTempoContrib1 = mesesTempoContrib1;
	}

	public CabecalhoConcalTO diasTempoContrib1(String diasTempoContrib1) {
		this.diasTempoContrib1 = diasTempoContrib1;
		return this;
	}

	/**
	 * Get diasTempoContrib1
	 * 
	 * @return diasTempoContrib1
	 **/
	@ApiModelProperty(value = "")

	public String getDiasTempoContrib1() {
		return diasTempoContrib1;
	}

	public void setDiasTempoContrib1(String diasTempoContrib1) {
		this.diasTempoContrib1 = diasTempoContrib1;
	}

	public CabecalhoConcalTO anosIdade1(String anosIdade1) {
		this.anosIdade1 = anosIdade1;
		return this;
	}

	/**
	 * Get anosIdade1
	 * 
	 * @return anosIdade1
	 **/
	@ApiModelProperty(value = "")

	public String getAnosIdade1() {
		return anosIdade1;
	}

	public void setAnosIdade1(String anosIdade1) {
		this.anosIdade1 = anosIdade1;
	}

	public CabecalhoConcalTO mesesIdade1(String mesesIdade1) {
		this.mesesIdade1 = mesesIdade1;
		return this;
	}

	/**
	 * Get mesesIdade1
	 * 
	 * @return mesesIdade1
	 **/
	@ApiModelProperty(value = "")

	public String getMesesIdade1() {
		return mesesIdade1;
	}

	public void setMesesIdade1(String mesesIdade1) {
		this.mesesIdade1 = mesesIdade1;
	}

	public CabecalhoConcalTO diasIdade1(String diasIdade1) {
		this.diasIdade1 = diasIdade1;
		return this;
	}

	/**
	 * Get diasIdade1
	 * 
	 * @return diasIdade1
	 **/
	@ApiModelProperty(value = "")

	public String getDiasIdade1() {
		return diasIdade1;
	}

	public void setDiasIdade1(String diasIdade1) {
		this.diasIdade1 = diasIdade1;
	}

	public CabecalhoConcalTO pontos1(String pontos1) {
		this.pontos1 = pontos1;
		return this;
	}

	/**
	 * Get pontos1
	 * 
	 * @return pontos1
	 **/
	@ApiModelProperty(value = "")

	public String getPontos1() {
		return pontos1;
	}

	public void setPontos1(String pontos1) {
		this.pontos1 = pontos1;
	}

	public CabecalhoConcalTO carencia2(String carencia2) {
		this.carencia2 = carencia2;
		return this;
	}

	/**
	 * Get carencia2
	 * 
	 * @return carencia2
	 **/
	@ApiModelProperty(value = "")

	public String getCarencia2() {
		return carencia2;
	}

	public void setCarencia2(String carencia2) {
		this.carencia2 = carencia2;
	}

	public CabecalhoConcalTO anosTempoContrib2(String anosTempoContrib2) {
		this.anosTempoContrib2 = anosTempoContrib2;
		return this;
	}

	/**
	 * Get anosTempoContrib2
	 * 
	 * @return anosTempoContrib2
	 **/
	@ApiModelProperty(value = "")

	public String getAnosTempoContrib2() {
		return anosTempoContrib2;
	}

	public void setAnosTempoContrib2(String anosTempoContrib2) {
		this.anosTempoContrib2 = anosTempoContrib2;
	}

	public CabecalhoConcalTO mesesTempoContrib2(String mesesTempoContrib2) {
		this.mesesTempoContrib2 = mesesTempoContrib2;
		return this;
	}

	/**
	 * Get mesesTempoContrib2
	 * 
	 * @return mesesTempoContrib2
	 **/
	@ApiModelProperty(value = "")

	public String getMesesTempoContrib2() {
		return mesesTempoContrib2;
	}

	public void setMesesTempoContrib2(String mesesTempoContrib2) {
		this.mesesTempoContrib2 = mesesTempoContrib2;
	}

	public CabecalhoConcalTO diasTempoContrib2(String diasTempoContrib2) {
		this.diasTempoContrib2 = diasTempoContrib2;
		return this;
	}

	/**
	 * Get diasTempoContrib2
	 * 
	 * @return diasTempoContrib2
	 **/
	@ApiModelProperty(value = "")

	public String getDiasTempoContrib2() {
		return diasTempoContrib2;
	}

	public void setDiasTempoContrib2(String diasTempoContrib2) {
		this.diasTempoContrib2 = diasTempoContrib2;
	}

	public CabecalhoConcalTO anosIdade2(String anosIdade2) {
		this.anosIdade2 = anosIdade2;
		return this;
	}

	/**
	 * Get anosIdade2
	 * 
	 * @return anosIdade2
	 **/
	@ApiModelProperty(value = "")

	public String getAnosIdade2() {
		return anosIdade2;
	}

	public void setAnosIdade2(String anosIdade2) {
		this.anosIdade2 = anosIdade2;
	}

	public CabecalhoConcalTO mesesIdade2(String mesesIdade2) {
		this.mesesIdade2 = mesesIdade2;
		return this;
	}

	/**
	 * Get mesesIdade2
	 * 
	 * @return mesesIdade2
	 **/
	@ApiModelProperty(value = "")

	public String getMesesIdade2() {
		return mesesIdade2;
	}

	public void setMesesIdade2(String mesesIdade2) {
		this.mesesIdade2 = mesesIdade2;
	}

	public CabecalhoConcalTO diasIdade2(String diasIdade2) {
		this.diasIdade2 = diasIdade2;
		return this;
	}

	/**
	 * Get diasIdade2
	 * 
	 * @return diasIdade2
	 **/
	@ApiModelProperty(value = "")

	public String getDiasIdade2() {
		return diasIdade2;
	}

	public void setDiasIdade2(String diasIdade2) {
		this.diasIdade2 = diasIdade2;
	}

	public CabecalhoConcalTO pontos2(String pontos2) {
		this.pontos2 = pontos2;
		return this;
	}

	/**
	 * Get pontos2
	 * 
	 * @return pontos2
	 **/
	@ApiModelProperty(value = "")

	public String getPontos2() {
		return pontos2;
	}

	public void setPontos2(String pontos2) {
		this.pontos2 = pontos2;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		CabecalhoConcalTO cabecalhoConcalTO = (CabecalhoConcalTO) o;
		return Objects.equals(this.infoBeneficioTO, cabecalhoConcalTO.infoBeneficioTO)
				&& Objects.equals(this.orgaoPagadorTO, cabecalhoConcalTO.orgaoPagadorTO)
				&& Objects.equals(this.conNuFtPrev, cabecalhoConcalTO.conNuFtPrev)
				&& Objects.equals(this.exibeNormaCorrecaoSalContrib, cabecalhoConcalTO.exibeNormaCorrecaoSalContrib)
				&& Objects.equals(this.benNuNorma, cabecalhoConcalTO.benNuNorma)
				&& Objects.equals(this.benDtEmiNor, cabecalhoConcalTO.benDtEmiNor)
				&& Objects.equals(this.carencia1, cabecalhoConcalTO.carencia1)
				&& Objects.equals(this.anosTempoContrib1, cabecalhoConcalTO.anosTempoContrib1)
				&& Objects.equals(this.mesesTempoContrib1, cabecalhoConcalTO.mesesTempoContrib1)
				&& Objects.equals(this.diasTempoContrib1, cabecalhoConcalTO.diasTempoContrib1)
				&& Objects.equals(this.anosIdade1, cabecalhoConcalTO.anosIdade1)
				&& Objects.equals(this.mesesIdade1, cabecalhoConcalTO.mesesIdade1)
				&& Objects.equals(this.diasIdade1, cabecalhoConcalTO.diasIdade1)
				&& Objects.equals(this.pontos1, cabecalhoConcalTO.pontos1)
				&& Objects.equals(this.carencia2, cabecalhoConcalTO.carencia2)
				&& Objects.equals(this.anosTempoContrib2, cabecalhoConcalTO.anosTempoContrib2)
				&& Objects.equals(this.mesesTempoContrib2, cabecalhoConcalTO.mesesTempoContrib2)
				&& Objects.equals(this.diasTempoContrib2, cabecalhoConcalTO.diasTempoContrib2)
				&& Objects.equals(this.anosIdade2, cabecalhoConcalTO.anosIdade2)
				&& Objects.equals(this.mesesIdade2, cabecalhoConcalTO.mesesIdade2)
				&& Objects.equals(this.diasIdade2, cabecalhoConcalTO.diasIdade2)
				&& Objects.equals(this.pontos2, cabecalhoConcalTO.pontos2);
	}

	@Override
	public int hashCode() {
		return Objects.hash(infoBeneficioTO, orgaoPagadorTO, conNuFtPrev, exibeNormaCorrecaoSalContrib, benNuNorma,
				benDtEmiNor, carencia1, anosTempoContrib1, mesesTempoContrib1, diasTempoContrib1, anosIdade1,
				mesesIdade1, diasIdade1, pontos1, carencia2, anosTempoContrib2, mesesTempoContrib2, diasTempoContrib2,
				anosIdade2, mesesIdade2, diasIdade2, pontos2);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CabecalhoConcalTO {\n");

		sb.append("    infoBeneficioTO: ").append(toIndentedString(infoBeneficioTO)).append("\n");
		sb.append("    orgaoPagadorTO: ").append(toIndentedString(orgaoPagadorTO)).append("\n");
		sb.append("    conNuFtPrev: ").append(toIndentedString(conNuFtPrev)).append("\n");
		sb.append("    exibeNormaCorrecaoSalContrib: ").append(toIndentedString(exibeNormaCorrecaoSalContrib))
				.append("\n");
		sb.append("    benNuNorma: ").append(toIndentedString(benNuNorma)).append("\n");
		sb.append("    benDtEmiNor: ").append(toIndentedString(benDtEmiNor)).append("\n");
		sb.append("    carencia1: ").append(toIndentedString(carencia1)).append("\n");
		sb.append("    anosTempoContrib1: ").append(toIndentedString(anosTempoContrib1)).append("\n");
		sb.append("    mesesTempoContrib1: ").append(toIndentedString(mesesTempoContrib1)).append("\n");
		sb.append("    diasTempoContrib1: ").append(toIndentedString(diasTempoContrib1)).append("\n");
		sb.append("    anosIdade1: ").append(toIndentedString(anosIdade1)).append("\n");
		sb.append("    mesesIdade1: ").append(toIndentedString(mesesIdade1)).append("\n");
		sb.append("    diasIdade1: ").append(toIndentedString(diasIdade1)).append("\n");
		sb.append("    pontos1: ").append(toIndentedString(pontos1)).append("\n");
		sb.append("    carencia2: ").append(toIndentedString(carencia2)).append("\n");
		sb.append("    anosTempoContrib2: ").append(toIndentedString(anosTempoContrib2)).append("\n");
		sb.append("    mesesTempoContrib2: ").append(toIndentedString(mesesTempoContrib2)).append("\n");
		sb.append("    diasTempoContrib2: ").append(toIndentedString(diasTempoContrib2)).append("\n");
		sb.append("    anosIdade2: ").append(toIndentedString(anosIdade2)).append("\n");
		sb.append("    mesesIdade2: ").append(toIndentedString(mesesIdade2)).append("\n");
		sb.append("    diasIdade2: ").append(toIndentedString(diasIdade2)).append("\n");
		sb.append("    pontos2: ").append(toIndentedString(pontos2)).append("\n");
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
