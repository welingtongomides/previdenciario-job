package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "relacaoTrabalhistaTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RelacaoTrabalhistaTO extends DadosConsultaTO {

	public static final String TIPO_EMPREGADO = "Empregado";
	public static final String TIPO_EMPREGADO_DOMESTICO = "Empregado Doméstico";
	public static final String TIPO_EMPREGADO_SERVICO_MILITAR = "Serviço Militar";

	private static final long serialVersionUID = 1L;

	private EmpregadorTO empregadorTO;
	private String ultimaRemuneracao;
	private Boolean extemporaneo;
	private Date dataInicioPeriodoExtemporaneo;
	private String causaRescisao;
	private Boolean possuiReclamatoria;
	private List<RegimeJuridicoTO> listaRegimesJuridicosTO;
	private List<RegimePrevidenciarioTO> listaRegimesPrevidenciariosTO;
	private List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO;
	private List<AfastamentoTO> listaAfastamentosTO;
	private List<PeriodoExposicaoAgenteNocivoTO> listaAgentesNocivosTO;
	private List<PeriodoEstabelecimentoTO> listaPeriodoEstabelecimentoTO;
	private List<RemuneracaoTO> listaRemuneracoesTO;
	private List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO;
	private ReclamatoriaTrabalhistaTO reclamatoriaTrabalhistaTO;
	private String descricaoTipoContrato;
	private String matriculaESocial;
	private Date dtCadESocial;
	private String origemAdmissao;
	private Date dtLimiteQuarentenaESocial;
	private Boolean inCadastroInicialVinculoESocial;
	private String tipoRelacaoTrabalhista;
	private String orgaoMinisterioDefesa;

	public RelacaoTrabalhistaTO() {
		// Intencionalmente deixado em branco
	}

	public EmpregadorTO getEmpregadorTO() {
		return empregadorTO;
	}

	public void setEmpregadorTO(EmpregadorTO empregadorTO) {
		this.empregadorTO = empregadorTO;
	}

	public String getUltimaRemuneracao() {
		return ultimaRemuneracao;
	}

	public void setUltimaRemuneracao(String ultimaRemuneracao) {
		this.ultimaRemuneracao = ultimaRemuneracao;
	}

	public Boolean getExtemporaneo() {
		return extemporaneo;
	}

	public void setExtemporaneo(Boolean extemporaneo) {
		this.extemporaneo = extemporaneo;
	}

	public Date getDataInicioPeriodoExtemporaneo() {
		return dataInicioPeriodoExtemporaneo;
	}

	public void setDataInicioPeriodoExtemporaneo(Date dataInicioPeriodoExtemporaneo) {
		this.dataInicioPeriodoExtemporaneo = dataInicioPeriodoExtemporaneo;
	}

	public String getCausaRescisao() {
		return causaRescisao;
	}

	public void setCausaRescisao(String causaRescisao) {
		this.causaRescisao = causaRescisao;
	}

	public Boolean getPossuiReclamatoria() {
		return possuiReclamatoria;
	}

	public void setPossuiReclamatoria(Boolean possuiReclamatoria) {
		this.possuiReclamatoria = possuiReclamatoria;
	}

	public List<RegimeJuridicoTO> getListaRegimesJuridicosTO() {
		return listaRegimesJuridicosTO;
	}

	public void setListaRegimesJuridicosTO(List<RegimeJuridicoTO> listaRegimesJuridicosTO) {
		this.listaRegimesJuridicosTO = listaRegimesJuridicosTO;
	}

	public List<RegimePrevidenciarioTO> getListaRegimesPrevidenciariosTO() {
		return listaRegimesPrevidenciariosTO;
	}

	public void setListaRegimesPrevidenciariosTO(List<RegimePrevidenciarioTO> listaRegimesPrevidenciariosTO) {
		this.listaRegimesPrevidenciariosTO = listaRegimesPrevidenciariosTO;
	}

	public List<PeriodoOcupacaoTO> getListaPeriodosOcupacoesTO() {
		return listaPeriodosOcupacoesTO;
	}

	public void setListaPeriodosOcupacoesTO(List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO) {
		this.listaPeriodosOcupacoesTO = listaPeriodosOcupacoesTO;
	}

	public List<AfastamentoTO> getListaAfastamentosTO() {
		return listaAfastamentosTO;
	}

	public void setListaAfastamentosTO(List<AfastamentoTO> listaAfastamentosTO) {
		this.listaAfastamentosTO = listaAfastamentosTO;
	}

	public List<PeriodoExposicaoAgenteNocivoTO> getListaAgentesNocivosTO() {
		return listaAgentesNocivosTO;
	}

	public void setListaAgentesNocivosTO(List<PeriodoExposicaoAgenteNocivoTO> listaAgentesNocivosTO) {
		this.listaAgentesNocivosTO = listaAgentesNocivosTO;
	}

	public List<PeriodoEstabelecimentoTO> getListaPeriodoEstabelecimentoTO() {
		return listaPeriodoEstabelecimentoTO;
	}

	public void setListaPeriodoEstabelecimentoTO(List<PeriodoEstabelecimentoTO> listaPeriodoEstabelecimentoTO) {
		this.listaPeriodoEstabelecimentoTO = listaPeriodoEstabelecimentoTO;
	}

	public List<RemuneracaoTO> getListaRemuneracoesTO() {
		return listaRemuneracoesTO;
	}

	public void setListaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
	}

	public List<RemuneracaoTO> getListaRemuneracoesDecimoTerceiroTO() {
		return listaRemuneracoesDecimoTerceiroTO;
	}

	public void setListaRemuneracoesDecimoTerceiroTO(List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO) {
		this.listaRemuneracoesDecimoTerceiroTO = listaRemuneracoesDecimoTerceiroTO;
	}

	public String getDescricaoExtemporaneo() {
		return getExtemporaneo() != null && getExtemporaneo().equals(Boolean.TRUE) ? "Sim" : "Não";
	}

	public String getDescricaoPossuiReclamatoria() {
		return getPossuiReclamatoria() != null && getPossuiReclamatoria().equals(Boolean.TRUE) ? "Sim" : "Não";
	}

	public Boolean possuiRegimesJuridicos() {
		return getListaRegimesJuridicosTO() != null && !getListaRegimesJuridicosTO().isEmpty();
	}

	public Boolean possuiRegimesPrevidenciarios() {
		return getListaRegimesPrevidenciariosTO() != null && !getListaRegimesPrevidenciariosTO().isEmpty();
	}

	public Boolean possuiPeriodosOcupacoes() {
		return getListaPeriodosOcupacoesTO() != null && !getListaPeriodosOcupacoesTO().isEmpty();
	}

	public Boolean possuiAgentesNocivos() {
		return getListaAgentesNocivosTO() != null && !getListaAgentesNocivosTO().isEmpty();
	}

	public Boolean possuiRemuneracoes() {
		return getListaRemuneracoesTO() != null && !getListaRemuneracoesTO().isEmpty();
	}

	public Boolean possuiRemuneracoesDecimoTerceiro() {
		return getListaRemuneracoesDecimoTerceiroTO() != null && !getListaRemuneracoesDecimoTerceiroTO().isEmpty();
	}

	public Boolean possuiQualquerRemuneracao() {
		return possuiRemuneracoes() || possuiRemuneracoesDecimoTerceiro();
	}

	public Boolean possuiAfastamentos() {
		return getListaAfastamentosTO() != null && !getListaAfastamentosTO().isEmpty();
	}

	public ReclamatoriaTrabalhistaTO getReclamatoriaTrabalhistaTO() {
		return reclamatoriaTrabalhistaTO;
	}

	public void setReclamatoriaTrabalhistaTO(ReclamatoriaTrabalhistaTO reclamatoriaTrabalhistaTO) {
		this.reclamatoriaTrabalhistaTO = reclamatoriaTrabalhistaTO;
	}

	public String getDescricaoTipoContrato() {
		return descricaoTipoContrato;
	}

	public void setDescricaoTipoContrato(String descricaoTipoContrato) {
		this.descricaoTipoContrato = descricaoTipoContrato;
	}

	public String getMatriculaESocial() {
		return matriculaESocial;
	}

	public void setMatriculaESocial(String matriculaESocial) {
		this.matriculaESocial = matriculaESocial;
	}

	public Date getDtCadESocial() {
		return dtCadESocial;
	}

	public void setDtCadESocial(Date dtCadESocial) {
		this.dtCadESocial = dtCadESocial;
	}

	public String getOrigemAdmissao() {
		return origemAdmissao;
	}

	public void setOrigemAdmissao(String origemAdmissao) {
		this.origemAdmissao = origemAdmissao;
	}

	public Date getDtLimiteQuarentenaESocial() {
		return dtLimiteQuarentenaESocial;
	}

	public void setDtLimiteQuarentenaESocial(Date dtLimiteQuarentenaESocial) {
		this.dtLimiteQuarentenaESocial = dtLimiteQuarentenaESocial;
	}

	public Boolean getInCadastroInicialVinculoESocial() {
		return inCadastroInicialVinculoESocial;
	}

	public void setInCadastroInicialVinculoESocial(Boolean inCadastroInicialVinculoESocial) {
		this.inCadastroInicialVinculoESocial = inCadastroInicialVinculoESocial;
	}

	public String getTipoRelacaoTrabalhista() {
		return tipoRelacaoTrabalhista;
	}

	public void setTipoRelacaoTrabalhista(String tipoRelacaoTrabalhista) {
		this.tipoRelacaoTrabalhista = tipoRelacaoTrabalhista;
	}

	public String getOrgaoMinisterioDefesa() {
		return orgaoMinisterioDefesa;
	}

	public void setOrgaoMinisterioDefesa(String orgaoMinisterioDefesa) {
		this.orgaoMinisterioDefesa = orgaoMinisterioDefesa;
	}

	public boolean isRelacaoTrabalhistaEmpregado() {
		return TIPO_EMPREGADO.equals(tipoRelacaoTrabalhista);
	}

	public boolean isRelacaoTrabalhistaEmpregadoDomestico() {
		return TIPO_EMPREGADO_DOMESTICO.equals(tipoRelacaoTrabalhista);
	}

	public boolean isRelacaoTrabalhistaServicoMilitar() {
		return TIPO_EMPREGADO_SERVICO_MILITAR.equals(tipoRelacaoTrabalhista);
	}

}
