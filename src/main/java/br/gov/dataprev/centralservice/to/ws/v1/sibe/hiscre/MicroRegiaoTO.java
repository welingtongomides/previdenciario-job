package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class MicroRegiaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private int idMicroRegPrev;
	private MunicipioTO municipio;
	private AAPTO aapMenosBeneficio;
	private byte csTipoMicroReg;
	private APSTO aps;
	private APSTO apsExtra;
	private Boolean inAcessRestrito;
	private String dtInicVali;
	private AAPTO aapPreferencial;

	// private LotePregaoTO lote;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + getIdMicroRegPrev();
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
		MicroRegiaoTO other = (MicroRegiaoTO) obj;

		return (getIdMicroRegPrev() == other.getIdMicroRegPrev());
	}

	public AAPTO getAapPreferencial() {
		return this.aapPreferencial;
	}

	public void setAapPreferencial(AAPTO aapPreferencial) {
		this.aapPreferencial = aapPreferencial;
	}

	public void setCsTipoMicroReg(byte csTipoMicroReg) {
		this.csTipoMicroReg = csTipoMicroReg;
	}

	public byte getCsTipoMicroReg() {
		return this.csTipoMicroReg;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	public void setIdMicroRegPrev(int idMicroRegPrev) {
		this.idMicroRegPrev = idMicroRegPrev;
	}

	public int getIdMicroRegPrev() {
		return this.idMicroRegPrev;
	}

	public void setInAcessRestrito(Boolean inAcessRestrito) {
		this.inAcessRestrito = inAcessRestrito;
	}

	public Boolean getInAcessRestrito() {
		return this.inAcessRestrito;
	}

	public void setMunicipio(MunicipioTO municipio) {
		this.municipio = municipio;
	}

	public MunicipioTO getMunicipio() {
		return this.municipio;
	}

	public void setAps(APSTO aps) {
		this.aps = aps;
	}

	public APSTO getAps() {
		return this.aps;
	}

	public void setApsExtra(APSTO apsExtra) {
		this.apsExtra = apsExtra;
	}

	public APSTO getApsExtra() {
		return this.apsExtra;
	}

	public void setAapMenosBeneficio(AAPTO aapMenosBeneficio) {
		this.aapMenosBeneficio = aapMenosBeneficio;
	}

	public AAPTO getAapMenosBeneficio() {
		return this.aapMenosBeneficio;
	}

	// public void setLote(LotePregaoTO lote) {
	// this.lote = lote;
	// }
	//
	// public LotePregaoTO getLote() {
	// return this.lote;
	// }
}
