package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "cabecalhoConcalTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class CabecalhoConcalTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private InfoBeneficioTO infoBeneficioTO;
	private OrgaoPagadorTO orgaoPagadorTO;
	private String conNuFtPrev;
	private Boolean exibeNormaCorrecaoSalContrib;
	private String benNuNorma;
	private String benDtEmiNor;

	private String carencia1;
	private String anosTempoContrib1;
	private String mesesTempoContrib1;
	private String diasTempoContrib1;
	private String anosIdade1;
	private String mesesIdade1;
	private String diasIdade1;
	private String pontos1;

	private String carencia2;
	private String anosTempoContrib2;
	private String mesesTempoContrib2;
	private String diasTempoContrib2;
	private String anosIdade2;
	private String mesesIdade2;
	private String diasIdade2;
	private String pontos2;

	@JsonIgnore
	private transient String json;

	public InfoBeneficioTO getInfoBeneficioTO() {
		return infoBeneficioTO;
	}

	public void setInfoBeneficioTO(InfoBeneficioTO infoBeneficioTO) {
		this.infoBeneficioTO = infoBeneficioTO;
	}

	public OrgaoPagadorTO getOrgaoPagadorTO() {
		return orgaoPagadorTO;
	}

	public void setOrgaoPagadorTO(OrgaoPagadorTO orgaoPagadorTO) {
		this.orgaoPagadorTO = orgaoPagadorTO;
	}

	public String getConNuFtPrev() {
		return conNuFtPrev;
	}

	public void setConNuFtPrev(String conNuFtPrev) {
		this.conNuFtPrev = conNuFtPrev;
	}

	public Boolean isExibeNormaCorrecaoSalContrib() {
		return exibeNormaCorrecaoSalContrib;
	}

	public void setExibeNormaCorrecaoSalContrib(Boolean exibeNormaCorrecaoSalContrib) {
		this.exibeNormaCorrecaoSalContrib = exibeNormaCorrecaoSalContrib;
	}

	public String getBenNuNorma() {
		return benNuNorma;
	}

	public void setBenNuNorma(String benNuNorma) {
		this.benNuNorma = benNuNorma;
	}

	public String getBenDtEmiNor() {
		return benDtEmiNor;
	}

	public void setBenDtEmiNor(String benDtEmiNor) {
		this.benDtEmiNor = benDtEmiNor;
	}

	public String getJson() {
		return json;
	}

	public String getCarencia1() {
		return carencia1;
	}

	public void setCarencia1(String carencia1) {
		this.carencia1 = carencia1;
	}

	public String getPontos1() {
		return pontos1;
	}

	public void setPontos1(String pontos1) {
		this.pontos1 = pontos1;
	}

	public String getCarencia2() {
		return carencia2;
	}

	public void setCarencia2(String carencia2) {
		this.carencia2 = carencia2;
	}

	public String getPontos2() {
		return pontos2;
	}

	public String getAnosTempoContrib1() {
		return anosTempoContrib1;
	}

	public void setAnosTempoContrib1(String anosTempoContrib1) {
		this.anosTempoContrib1 = anosTempoContrib1;
	}

	public String getMesesTempoContrib1() {
		return mesesTempoContrib1;
	}

	public void setMesesTempoContrib1(String mesesTempoContrib1) {
		this.mesesTempoContrib1 = mesesTempoContrib1;
	}

	public String getDiasTempoContrib1() {
		return diasTempoContrib1;
	}

	public void setDiasTempoContrib1(String diasTempoContrib1) {
		this.diasTempoContrib1 = diasTempoContrib1;
	}

	public String getAnosIdade1() {
		return anosIdade1;
	}

	public void setAnosIdade1(String anosIdade1) {
		this.anosIdade1 = anosIdade1;
	}

	public String getMesesIdade1() {
		return mesesIdade1;
	}

	public void setMesesIdade1(String mesesIdade1) {
		this.mesesIdade1 = mesesIdade1;
	}

	public String getDiasIdade1() {
		return diasIdade1;
	}

	public void setDiasIdade1(String diasIdade1) {
		this.diasIdade1 = diasIdade1;
	}

	public String getAnosTempoContrib2() {
		return anosTempoContrib2;
	}

	public void setAnosTempoContrib2(String anosTempoContrib2) {
		this.anosTempoContrib2 = anosTempoContrib2;
	}

	public String getMesesTempoContrib2() {
		return mesesTempoContrib2;
	}

	public void setMesesTempoContrib2(String mesesTempoContrib2) {
		this.mesesTempoContrib2 = mesesTempoContrib2;
	}

	public String getDiasTempoContrib2() {
		return diasTempoContrib2;
	}

	public void setDiasTempoContrib2(String diasTempoContrib2) {
		this.diasTempoContrib2 = diasTempoContrib2;
	}

	public String getAnosIdade2() {
		return anosIdade2;
	}

	public void setAnosIdade2(String anosIdade2) {
		this.anosIdade2 = anosIdade2;
	}

	public String getMesesIdade2() {
		return mesesIdade2;
	}

	public void setMesesIdade2(String mesesIdade2) {
		this.mesesIdade2 = mesesIdade2;
	}

	public String getDiasIdade2() {
		return diasIdade2;
	}

	public void setDiasIdade2(String diasIdade2) {
		this.diasIdade2 = diasIdade2;
	}

	public Boolean getExibeNormaCorrecaoSalContrib() {
		return exibeNormaCorrecaoSalContrib;
	}

	public void setPontos2(String pontos2) {
		this.pontos2 = pontos2;
	}

	public void setJson(String json) {
		this.json = json;
	}

}
