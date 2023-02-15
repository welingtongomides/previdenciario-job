package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class InstituicaoBancariaTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private short idBancoCentral;
	private String nmBancoAbrev;
	private String nuTelefoneSede;
	private byte csTipoInstituicao;
	private String nmInstituicaoAAP;
	private String teEndereco;
	private String nomeBairro;
	private int nuCEP;
	private MunicipioTO municipio;
	private AgenciaBancariaTO centralizadoraNacional;
	private int nuCGCRadical;
	private short nuFilialSede;
	private byte nuCGCDV;
	private String dtInicVali;
	private byte nuDDDTelContatoBanco;
	private int nuTelContatoBanco;
	private short nuRamalContatoBanco;
	private String idEmailContatoBanco;
	private int nuFaxContatoBanco;
	private String nmContatoBanco;
	private String teObservacoesContatoBanco;
	private String dtInicioContrato;
	private String dtFimContrato;
	private short nuCBCDeposito;
	private short nuBancoDeposito;
	private short nuAgenciaDeposito;
	private char nuAgenciaDepositoDV;
	private int nuCTADeposito;
	private char nuCTADepositoDV;
	private String dtInicioConvenio;
	private String dtFimConvenio;
	private String dtTesteConvenio;
	private String dtImplantacaoConvenio;
	private byte nuDDDTelContatoConvenio;
	private int nuTelContatoConvenio;
	private short nuRamalContatoConvenio;
	private String idEmailContatoConvenio;
	private int nuFaxContatoConvenio;
	private String nmContatoConvenio;
	private String teObservacoesContatoConvenio;
	private String dtPublicaoDOU;
	private int nuDOU;
	private String nuPublicacaoBoletim;
	private boolean inConvenio;
	private boolean inContrato;
	private int dtFimVali;
	private InstituicaoBancariaTO bancoIncorporador;
	private boolean participantePregao;

	@Override
	public int hashCode() {
		int result = 1;
		result = 31 * result + getIdBancoCentral();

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
		InstituicaoBancariaTO other = (InstituicaoBancariaTO) obj;

		return (getIdBancoCentral() == other.getIdBancoCentral());
	}

	public void setIdBancoCentral(short idBancoCentral) {
		this.idBancoCentral = idBancoCentral;
	}

	public short getIdBancoCentral() {
		return this.idBancoCentral;
	}

	public void setNmBancoAbrev(String nmBancoAbrev) {
		this.nmBancoAbrev = nmBancoAbrev;
	}

	public String getNmBancoAbrev() {
		return this.nmBancoAbrev;
	}

	public void setNuTelefoneSede(String nuTelefoneSede) {
		this.nuTelefoneSede = nuTelefoneSede;
	}

	public String getNuTelefoneSede() {
		return this.nuTelefoneSede;
	}

	public void setCsTipoInstituicao(byte csTipoInstituicao) {
		this.csTipoInstituicao = csTipoInstituicao;
	}

	public byte getCsTipoInstituicao() {
		return this.csTipoInstituicao;
	}

	public void setNmInstituicaoAAP(String nmInstituicaoAAP) {
		this.nmInstituicaoAAP = nmInstituicaoAAP;
	}

	public String getNmInstituicaoAAP() {
		return this.nmInstituicaoAAP;
	}

	public void setTeEndereco(String teEndereco) {
		this.teEndereco = teEndereco;
	}

	public String getTeEndereco() {
		return this.teEndereco;
	}

	public void setNomeBairro(String nomeBairro) {
		this.nomeBairro = nomeBairro;
	}

	public String getNomeBairro() {
		return this.nomeBairro;
	}

	public void setNuCEP(int nuCEP) {
		this.nuCEP = nuCEP;
	}

	public int getNuCEP() {
		return this.nuCEP;
	}

	public void setMunicipio(MunicipioTO municipio) {
		this.municipio = municipio;
	}

	public MunicipioTO getMunicipio() {
		return this.municipio;
	}

	public void setCentralizadoraNacional(AgenciaBancariaTO centralizadoraNacional) {
		this.centralizadoraNacional = centralizadoraNacional;
	}

	public AgenciaBancariaTO getCentralizadoraNacional() {
		return this.centralizadoraNacional;
	}

	public void setNuCGCRadical(int nuCGCRadical) {
		this.nuCGCRadical = nuCGCRadical;
	}

	public int getNuCGCRadical() {
		return this.nuCGCRadical;
	}

	public void setNuFilialSede(short nuFilialSede) {
		this.nuFilialSede = nuFilialSede;
	}

	public short getNuFilialSede() {
		return this.nuFilialSede;
	}

	public void setNuCGCDV(byte nuCGCDV) {
		this.nuCGCDV = nuCGCDV;
	}

	public byte getNuCGCDV() {
		return this.nuCGCDV;
	}

	public void setDtInicVali(String dtInicVali) {
		this.dtInicVali = dtInicVali;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	@Deprecated
	public void setNuDDDTelContatoBanco(byte nuDDDTelContatoBanco) {
		this.nuDDDTelContatoBanco = nuDDDTelContatoBanco;
	}

	@Deprecated
	public byte getNuDDDTelContatoBanco() {
		return this.nuDDDTelContatoBanco;
	}

	@Deprecated
	public void setNuTelContatoBanco(int nuTelContatoBanco) {
		this.nuTelContatoBanco = nuTelContatoBanco;
	}

	@Deprecated
	public int getNuTelContatoBanco() {
		return this.nuTelContatoBanco;
	}

	@Deprecated
	public void setNuRamalContatoBanco(short nuRamalContatoBanco) {
		this.nuRamalContatoBanco = nuRamalContatoBanco;
	}

	@Deprecated
	public short getNuRamalContatoBanco() {
		return this.nuRamalContatoBanco;
	}

	@Deprecated
	public void setIdEmailContatoBanco(String idEmailContatoBanco) {
		this.idEmailContatoBanco = idEmailContatoBanco;
	}

	@Deprecated
	public String getIdEmailContatoBanco() {
		return this.idEmailContatoBanco;
	}

	@Deprecated
	public void setNuFaxContatoBanco(int nuFaxContatoBanco) {
		this.nuFaxContatoBanco = nuFaxContatoBanco;
	}

	@Deprecated
	public int getNuFaxContatoBanco() {
		return this.nuFaxContatoBanco;
	}

	@Deprecated
	public void setNmContatoBanco(String nmContatoBanco) {
		this.nmContatoBanco = nmContatoBanco;
	}

	@Deprecated
	public String getNmContatoBanco() {
		return this.nmContatoBanco;
	}

	@Deprecated
	public void setTeObservacoesContatoBanco(String teObservacoesContatoBanco) {
		this.teObservacoesContatoBanco = teObservacoesContatoBanco;
	}

	@Deprecated
	public String getTeObservacoesContatoBanco() {
		return this.teObservacoesContatoBanco;
	}

	@Deprecated
	public void setDtInicioContrato(String dtInicioContrato) {
		this.dtInicioContrato = dtInicioContrato;
	}

	@Deprecated
	public String getDtInicioContrato() {
		return this.dtInicioContrato;
	}

	@Deprecated
	public void setDtFimContrato(String dtFimContrato) {
		this.dtFimContrato = dtFimContrato;
	}

	@Deprecated
	public String getDtFimContrato() {
		return this.dtFimContrato;
	}

	@Deprecated
	public void setNuCBCDeposito(short nuCBCDeposito) {
		this.nuCBCDeposito = nuCBCDeposito;
	}

	@Deprecated
	public short getNuCBCDeposito() {
		return this.nuCBCDeposito;
	}

	@Deprecated
	public void setNuBancoDeposito(short nuBancoDeposito) {
		this.nuBancoDeposito = nuBancoDeposito;
	}

	@Deprecated
	public short getNuBancoDeposito() {
		return this.nuBancoDeposito;
	}

	@Deprecated
	public void setNuAgenciaDeposito(short nuAgenciaDeposito) {
		this.nuAgenciaDeposito = nuAgenciaDeposito;
	}

	@Deprecated
	public short getNuAgenciaDeposito() {
		return this.nuAgenciaDeposito;
	}

	@Deprecated
	public void setNuAgenciaDepositoDV(char nuAgenciaDepositoDV) {
		this.nuAgenciaDepositoDV = nuAgenciaDepositoDV;
	}

	@Deprecated
	public char getNuAgenciaDepositoDV() {
		return this.nuAgenciaDepositoDV;
	}

	@Deprecated
	public void setNuCTADeposito(int nuCTADeposito) {
		this.nuCTADeposito = nuCTADeposito;
	}

	@Deprecated
	public int getNuCTADeposito() {
		return this.nuCTADeposito;
	}

	@Deprecated
	public void setNuCTADepositoDV(char nuCTADepositoDV) {
		this.nuCTADepositoDV = nuCTADepositoDV;
	}

	@Deprecated
	public char getNuCTADepositoDV() {
		return this.nuCTADepositoDV;
	}

	@Deprecated
	public void setDtInicioConvenio(String dtInicioConvenio) {
		this.dtInicioConvenio = dtInicioConvenio;
	}

	@Deprecated
	public String getDtInicioConvenio() {
		return this.dtInicioConvenio;
	}

	@Deprecated
	public void setDtFimConvenio(String dtFimConvenio) {
		this.dtFimConvenio = dtFimConvenio;
	}

	@Deprecated
	public String getDtFimConvenio() {
		return this.dtFimConvenio;
	}

	@Deprecated
	public void setDtTesteConvenio(String dtTesteConvenio) {
		this.dtTesteConvenio = dtTesteConvenio;
	}

	@Deprecated
	public String getDtTesteConvenio() {
		return this.dtTesteConvenio;
	}

	@Deprecated
	public void setDtImplantacaoConvenio(String dtImplantacaoConvenio) {
		this.dtImplantacaoConvenio = dtImplantacaoConvenio;
	}

	@Deprecated
	public String getDtImplantacaoConvenio() {
		return this.dtImplantacaoConvenio;
	}

	@Deprecated
	public void setNuDDDTelContatoConvenio(byte nuDDDTelContatoConvenio) {
		this.nuDDDTelContatoConvenio = nuDDDTelContatoConvenio;
	}

	@Deprecated
	public byte getNuDDDTelContatoConvenio() {
		return this.nuDDDTelContatoConvenio;
	}

	@Deprecated
	public void setNuTelContatoConvenio(int nuTelContatoConvenio) {
		this.nuTelContatoConvenio = nuTelContatoConvenio;
	}

	@Deprecated
	public int getNuTelContatoConvenio() {
		return this.nuTelContatoConvenio;
	}

	@Deprecated
	public void setNuRamalContatoConvenio(short nuRamalContatoConvenio) {
		this.nuRamalContatoConvenio = nuRamalContatoConvenio;
	}

	@Deprecated
	public short getNuRamalContatoConvenio() {
		return this.nuRamalContatoConvenio;
	}

	@Deprecated
	public void setIdEmailContatoConvenio(String idEmailContatoConvenio) {
		this.idEmailContatoConvenio = idEmailContatoConvenio;
	}

	@Deprecated
	public String getIdEmailContatoConvenio() {
		return this.idEmailContatoConvenio;
	}

	@Deprecated
	public void setNuFaxContatoConvenio(int nuFaxContatoConvenio) {
		this.nuFaxContatoConvenio = nuFaxContatoConvenio;
	}

	@Deprecated
	public int getNuFaxContatoConvenio() {
		return this.nuFaxContatoConvenio;
	}

	@Deprecated
	public void setNmContatoConvenio(String nmContatoConvenio) {
		this.nmContatoConvenio = nmContatoConvenio;
	}

	@Deprecated
	public String getNmContatoConvenio() {
		return this.nmContatoConvenio;
	}

	@Deprecated
	public void setTeObservacoesContatoConvenio(String teObservacoesContatoConvenio) {
		this.teObservacoesContatoConvenio = teObservacoesContatoConvenio;
	}

	@Deprecated
	public String getTeObservacoesContatoConvenio() {
		return this.teObservacoesContatoConvenio;
	}

	@Deprecated
	public void setDtPublicaoDOU(String dtPublicaoDOU) {
		this.dtPublicaoDOU = dtPublicaoDOU;
	}

	@Deprecated
	public String getDtPublicaoDOU() {
		return this.dtPublicaoDOU;
	}

	@Deprecated
	public void setNuDOU(int nuDOU) {
		this.nuDOU = nuDOU;
	}

	@Deprecated
	public int getNuDOU() {
		return this.nuDOU;
	}

	@Deprecated
	public void setNuPublicacaoBoletim(String nuPublicacaoBoletim) {
		this.nuPublicacaoBoletim = nuPublicacaoBoletim;
	}

	@Deprecated
	public String getNuPublicacaoBoletim() {
		return this.nuPublicacaoBoletim;
	}

	@Deprecated
	public void setInConvenio(boolean inConvenio) {
		this.inConvenio = inConvenio;
	}

	@Deprecated
	public boolean isInConvenio() {
		return this.inConvenio;
	}

	@Deprecated
	public void setInContrato(boolean inContrato) {
		this.inContrato = inContrato;
	}

	@Deprecated
	public boolean isInContrato() {
		return this.inContrato;
	}

	public void setDtFimVali(int dtFimVali) {
		this.dtFimVali = dtFimVali;
	}

	public int getDtFimVali() {
		return this.dtFimVali;
	}

	public void setBancoIncorporador(InstituicaoBancariaTO bancoIncorporador) {
		this.bancoIncorporador = bancoIncorporador;
	}

	public InstituicaoBancariaTO getBancoIncorporador() {
		return this.bancoIncorporador;
	}

	public boolean isParticipantePregao() {
		return this.participantePregao;
	}

	public void setParticipantePregao(boolean participantePregao) {
		this.participantePregao = participantePregao;
	}
}
