package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * RelacaoTrabalhistaTO
 */
@Validated

public class RelacaoTrabalhistaTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("empregadorTO")
	private EmpregadorTO empregadorTO = null;

	@JsonProperty("ultimaRemuneracao")
	private String ultimaRemuneracao = null;

	@JsonProperty("extemporaneo")
	private Boolean extemporaneo = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataInicioPeriodoExtemporaneo")
	private Date dataInicioPeriodoExtemporaneo = null;

	@JsonProperty("causaRescisao")
	private String causaRescisao = null;

	@JsonProperty("possuiReclamatoria")
	private Boolean possuiReclamatoria = null;

	@JsonProperty("listaRegimesJuridicosTO")
	@Valid
	private List<RegimeJuridicoTO> listaRegimesJuridicosTO = null;

	@JsonProperty("listaRegimesPrevidenciariosTO")
	@Valid
	private List<RegimePrevidenciarioTO> listaRegimesPrevidenciariosTO = null;

	@JsonProperty("listaPeriodosOcupacoesTO")
	@Valid
	private List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO = null;

	@JsonProperty("listaAfastamentosTO")
	@Valid
	private List<AfastamentoTO> listaAfastamentosTO = null;

	@JsonProperty("listaAgentesNocivosTO")
	@Valid
	private List<PeriodoExposicaoAgenteNocivoTO> listaAgentesNocivosTO = null;

	@JsonProperty("listaPeriodoEstabelecimentoTO")
	@Valid
	private List<PeriodoEstabelecimentoTO> listaPeriodoEstabelecimentoTO = null;

	@JsonProperty("listaRemuneracoesTO")
	@Valid
	private List<RemuneracaoTO> listaRemuneracoesTO = null;

	@JsonProperty("listaRemuneracoesDecimoTerceiroTO")
	@Valid
	private List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO = null;

	@JsonProperty("reclamatoriaTrabalhistaTO")
	private ReclamatoriaTrabalhistaTO reclamatoriaTrabalhistaTO = null;

	@JsonProperty("descricaoTipoContrato")
	private String descricaoTipoContrato = null;

	@JsonProperty("matriculaESocial")
	private String matriculaESocial = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtCadESocial")
	private Date dtCadESocial = null;

	@JsonProperty("origemAdmissao")
	private String origemAdmissao = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtLimiteQuarentenaESocial")
	private Date dtLimiteQuarentenaESocial = null;

	@JsonProperty("inCadastroInicialVinculoESocial")
	private Boolean inCadastroInicialVinculoESocial = null;

	@JsonProperty("tipoRelacaoTrabalhista")
	private String tipoRelacaoTrabalhista = null;

	@JsonProperty("orgaoMinisterioDefesa")
	private String orgaoMinisterioDefesa = null;

	@JsonProperty("descricaoExtemporaneo")
	private String descricaoExtemporaneo = null;

	@JsonProperty("descricaoPossuiReclamatoria")
	private String descricaoPossuiReclamatoria = null;

	@JsonProperty("relacaoTrabalhistaEmpregado")
	private Boolean relacaoTrabalhistaEmpregado = null;

	@JsonProperty("relacaoTrabalhistaEmpregadoDomestico")
	private Boolean relacaoTrabalhistaEmpregadoDomestico = null;

	@JsonProperty("relacaoTrabalhistaServicoMilitar")
	private Boolean relacaoTrabalhistaServicoMilitar = null;

	public RelacaoTrabalhistaTO empregadorTO(EmpregadorTO empregadorTO) {
		this.empregadorTO = empregadorTO;
		return this;
	}

	/**
	 * Get empregadorTO
	 * 
	 * @return empregadorTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public EmpregadorTO getEmpregadorTO() {
		return empregadorTO;
	}

	public void setEmpregadorTO(EmpregadorTO empregadorTO) {
		this.empregadorTO = empregadorTO;
	}

	public RelacaoTrabalhistaTO ultimaRemuneracao(String ultimaRemuneracao) {
		this.ultimaRemuneracao = ultimaRemuneracao;
		return this;
	}

	/**
	 * Get ultimaRemuneracao
	 * 
	 * @return ultimaRemuneracao
	 **/
	@ApiModelProperty(value = "")

	public String getUltimaRemuneracao() {
		return ultimaRemuneracao;
	}

	public void setUltimaRemuneracao(String ultimaRemuneracao) {
		this.ultimaRemuneracao = ultimaRemuneracao;
	}

	public RelacaoTrabalhistaTO extemporaneo(Boolean extemporaneo) {
		this.extemporaneo = extemporaneo;
		return this;
	}

	/**
	 * Get extemporaneo
	 * 
	 * @return extemporaneo
	 **/
	@ApiModelProperty(value = "")

	public Boolean isExtemporaneo() {
		return extemporaneo;
	}

	public void setExtemporaneo(Boolean extemporaneo) {
		this.extemporaneo = extemporaneo;
	}

	public RelacaoTrabalhistaTO dataInicioPeriodoExtemporaneo(Date dataInicioPeriodoExtemporaneo) {
		this.dataInicioPeriodoExtemporaneo = dataInicioPeriodoExtemporaneo;
		return this;
	}

	/**
	 * Get dataInicioPeriodoExtemporaneo
	 * 
	 * @return dataInicioPeriodoExtemporaneo
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataInicioPeriodoExtemporaneo() {
		return dataInicioPeriodoExtemporaneo;
	}

	public void setDataInicioPeriodoExtemporaneo(Date dataInicioPeriodoExtemporaneo) {
		this.dataInicioPeriodoExtemporaneo = dataInicioPeriodoExtemporaneo;
	}

	public RelacaoTrabalhistaTO causaRescisao(String causaRescisao) {
		this.causaRescisao = causaRescisao;
		return this;
	}

	/**
	 * Get causaRescisao
	 * 
	 * @return causaRescisao
	 **/
	@ApiModelProperty(value = "")

	public String getCausaRescisao() {
		return causaRescisao;
	}

	public void setCausaRescisao(String causaRescisao) {
		this.causaRescisao = causaRescisao;
	}

	public RelacaoTrabalhistaTO possuiReclamatoria(Boolean possuiReclamatoria) {
		this.possuiReclamatoria = possuiReclamatoria;
		return this;
	}

	/**
	 * Get possuiReclamatoria
	 * 
	 * @return possuiReclamatoria
	 **/
	@ApiModelProperty(value = "")

	public Boolean isPossuiReclamatoria() {
		return possuiReclamatoria;
	}

	public void setPossuiReclamatoria(Boolean possuiReclamatoria) {
		this.possuiReclamatoria = possuiReclamatoria;
	}

	public RelacaoTrabalhistaTO listaRegimesJuridicosTO(List<RegimeJuridicoTO> listaRegimesJuridicosTO) {
		this.listaRegimesJuridicosTO = listaRegimesJuridicosTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaRegimesJuridicosTOItem(RegimeJuridicoTO listaRegimesJuridicosTOItem) {
		if (this.listaRegimesJuridicosTO == null) {
			this.listaRegimesJuridicosTO = new ArrayList<RegimeJuridicoTO>();
		}
		this.listaRegimesJuridicosTO.add(listaRegimesJuridicosTOItem);
		return this;
	}

	/**
	 * Get listaRegimesJuridicosTO
	 * 
	 * @return listaRegimesJuridicosTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<RegimeJuridicoTO> getListaRegimesJuridicosTO() {
		return listaRegimesJuridicosTO;
	}

	public void setListaRegimesJuridicosTO(List<RegimeJuridicoTO> listaRegimesJuridicosTO) {
		this.listaRegimesJuridicosTO = listaRegimesJuridicosTO;
	}

	public RelacaoTrabalhistaTO listaRegimesPrevidenciariosTO(
			List<RegimePrevidenciarioTO> listaRegimesPrevidenciariosTO) {
		this.listaRegimesPrevidenciariosTO = listaRegimesPrevidenciariosTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaRegimesPrevidenciariosTOItem(
			RegimePrevidenciarioTO listaRegimesPrevidenciariosTOItem) {
		if (this.listaRegimesPrevidenciariosTO == null) {
			this.listaRegimesPrevidenciariosTO = new ArrayList<RegimePrevidenciarioTO>();
		}
		this.listaRegimesPrevidenciariosTO.add(listaRegimesPrevidenciariosTOItem);
		return this;
	}

	/**
	 * Get listaRegimesPrevidenciariosTO
	 * 
	 * @return listaRegimesPrevidenciariosTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<RegimePrevidenciarioTO> getListaRegimesPrevidenciariosTO() {
		return listaRegimesPrevidenciariosTO;
	}

	public void setListaRegimesPrevidenciariosTO(List<RegimePrevidenciarioTO> listaRegimesPrevidenciariosTO) {
		this.listaRegimesPrevidenciariosTO = listaRegimesPrevidenciariosTO;
	}

	public RelacaoTrabalhistaTO listaPeriodosOcupacoesTO(List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO) {
		this.listaPeriodosOcupacoesTO = listaPeriodosOcupacoesTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaPeriodosOcupacoesTOItem(PeriodoOcupacaoTO listaPeriodosOcupacoesTOItem) {
		if (this.listaPeriodosOcupacoesTO == null) {
			this.listaPeriodosOcupacoesTO = new ArrayList<PeriodoOcupacaoTO>();
		}
		this.listaPeriodosOcupacoesTO.add(listaPeriodosOcupacoesTOItem);
		return this;
	}

	/**
	 * Get listaPeriodosOcupacoesTO
	 * 
	 * @return listaPeriodosOcupacoesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PeriodoOcupacaoTO> getListaPeriodosOcupacoesTO() {
		return listaPeriodosOcupacoesTO;
	}

	public void setListaPeriodosOcupacoesTO(List<PeriodoOcupacaoTO> listaPeriodosOcupacoesTO) {
		this.listaPeriodosOcupacoesTO = listaPeriodosOcupacoesTO;
	}

	public RelacaoTrabalhistaTO listaAfastamentosTO(List<AfastamentoTO> listaAfastamentosTO) {
		this.listaAfastamentosTO = listaAfastamentosTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaAfastamentosTOItem(AfastamentoTO listaAfastamentosTOItem) {
		if (this.listaAfastamentosTO == null) {
			this.listaAfastamentosTO = new ArrayList<AfastamentoTO>();
		}
		this.listaAfastamentosTO.add(listaAfastamentosTOItem);
		return this;
	}

	/**
	 * Get listaAfastamentosTO
	 * 
	 * @return listaAfastamentosTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<AfastamentoTO> getListaAfastamentosTO() {
		return listaAfastamentosTO;
	}

	public void setListaAfastamentosTO(List<AfastamentoTO> listaAfastamentosTO) {
		this.listaAfastamentosTO = listaAfastamentosTO;
	}

	public RelacaoTrabalhistaTO listaAgentesNocivosTO(List<PeriodoExposicaoAgenteNocivoTO> listaAgentesNocivosTO) {
		this.listaAgentesNocivosTO = listaAgentesNocivosTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaAgentesNocivosTOItem(PeriodoExposicaoAgenteNocivoTO listaAgentesNocivosTOItem) {
		if (this.listaAgentesNocivosTO == null) {
			this.listaAgentesNocivosTO = new ArrayList<PeriodoExposicaoAgenteNocivoTO>();
		}
		this.listaAgentesNocivosTO.add(listaAgentesNocivosTOItem);
		return this;
	}

	/**
	 * Get listaAgentesNocivosTO
	 * 
	 * @return listaAgentesNocivosTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PeriodoExposicaoAgenteNocivoTO> getListaAgentesNocivosTO() {
		return listaAgentesNocivosTO;
	}

	public void setListaAgentesNocivosTO(List<PeriodoExposicaoAgenteNocivoTO> listaAgentesNocivosTO) {
		this.listaAgentesNocivosTO = listaAgentesNocivosTO;
	}

	public RelacaoTrabalhistaTO listaPeriodoEstabelecimentoTO(
			List<PeriodoEstabelecimentoTO> listaPeriodoEstabelecimentoTO) {
		this.listaPeriodoEstabelecimentoTO = listaPeriodoEstabelecimentoTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaPeriodoEstabelecimentoTOItem(
			PeriodoEstabelecimentoTO listaPeriodoEstabelecimentoTOItem) {
		if (this.listaPeriodoEstabelecimentoTO == null) {
			this.listaPeriodoEstabelecimentoTO = new ArrayList<PeriodoEstabelecimentoTO>();
		}
		this.listaPeriodoEstabelecimentoTO.add(listaPeriodoEstabelecimentoTOItem);
		return this;
	}

	/**
	 * Get listaPeriodoEstabelecimentoTO
	 * 
	 * @return listaPeriodoEstabelecimentoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PeriodoEstabelecimentoTO> getListaPeriodoEstabelecimentoTO() {
		return listaPeriodoEstabelecimentoTO;
	}

	public void setListaPeriodoEstabelecimentoTO(List<PeriodoEstabelecimentoTO> listaPeriodoEstabelecimentoTO) {
		this.listaPeriodoEstabelecimentoTO = listaPeriodoEstabelecimentoTO;
	}

	public RelacaoTrabalhistaTO listaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaRemuneracoesTOItem(RemuneracaoTO listaRemuneracoesTOItem) {
		if (this.listaRemuneracoesTO == null) {
			this.listaRemuneracoesTO = new ArrayList<RemuneracaoTO>();
		}
		this.listaRemuneracoesTO.add(listaRemuneracoesTOItem);
		return this;
	}

	/**
	 * Get listaRemuneracoesTO
	 * 
	 * @return listaRemuneracoesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<RemuneracaoTO> getListaRemuneracoesTO() {
		return listaRemuneracoesTO;
	}

	public void setListaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
	}

	public RelacaoTrabalhistaTO listaRemuneracoesDecimoTerceiroTO(
			List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO) {
		this.listaRemuneracoesDecimoTerceiroTO = listaRemuneracoesDecimoTerceiroTO;
		return this;
	}

	public RelacaoTrabalhistaTO addListaRemuneracoesDecimoTerceiroTOItem(
			RemuneracaoTO listaRemuneracoesDecimoTerceiroTOItem) {
		if (this.listaRemuneracoesDecimoTerceiroTO == null) {
			this.listaRemuneracoesDecimoTerceiroTO = new ArrayList<RemuneracaoTO>();
		}
		this.listaRemuneracoesDecimoTerceiroTO.add(listaRemuneracoesDecimoTerceiroTOItem);
		return this;
	}

	/**
	 * Get listaRemuneracoesDecimoTerceiroTO
	 * 
	 * @return listaRemuneracoesDecimoTerceiroTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<RemuneracaoTO> getListaRemuneracoesDecimoTerceiroTO() {
		return listaRemuneracoesDecimoTerceiroTO;
	}

	public void setListaRemuneracoesDecimoTerceiroTO(List<RemuneracaoTO> listaRemuneracoesDecimoTerceiroTO) {
		this.listaRemuneracoesDecimoTerceiroTO = listaRemuneracoesDecimoTerceiroTO;
	}

	public RelacaoTrabalhistaTO reclamatoriaTrabalhistaTO(ReclamatoriaTrabalhistaTO reclamatoriaTrabalhistaTO) {
		this.reclamatoriaTrabalhistaTO = reclamatoriaTrabalhistaTO;
		return this;
	}

	/**
	 * Get reclamatoriaTrabalhistaTO
	 * 
	 * @return reclamatoriaTrabalhistaTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ReclamatoriaTrabalhistaTO getReclamatoriaTrabalhistaTO() {
		return reclamatoriaTrabalhistaTO;
	}

	public void setReclamatoriaTrabalhistaTO(ReclamatoriaTrabalhistaTO reclamatoriaTrabalhistaTO) {
		this.reclamatoriaTrabalhistaTO = reclamatoriaTrabalhistaTO;
	}

	public RelacaoTrabalhistaTO descricaoTipoContrato(String descricaoTipoContrato) {
		this.descricaoTipoContrato = descricaoTipoContrato;
		return this;
	}

	/**
	 * Get descricaoTipoContrato
	 * 
	 * @return descricaoTipoContrato
	 **/
	@ApiModelProperty(value = "")

	public String getDescricaoTipoContrato() {
		return descricaoTipoContrato;
	}

	public void setDescricaoTipoContrato(String descricaoTipoContrato) {
		this.descricaoTipoContrato = descricaoTipoContrato;
	}

	public RelacaoTrabalhistaTO matriculaESocial(String matriculaESocial) {
		this.matriculaESocial = matriculaESocial;
		return this;
	}

	/**
	 * Get matriculaESocial
	 * 
	 * @return matriculaESocial
	 **/
	@ApiModelProperty(value = "")

	public String getMatriculaESocial() {
		return matriculaESocial;
	}

	public void setMatriculaESocial(String matriculaESocial) {
		this.matriculaESocial = matriculaESocial;
	}

	public RelacaoTrabalhistaTO dtCadESocial(Date dtCadESocial) {
		this.dtCadESocial = dtCadESocial;
		return this;
	}

	/**
	 * Get dtCadESocial
	 * 
	 * @return dtCadESocial
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDtCadESocial() {
		return dtCadESocial;
	}

	public void setDtCadESocial(Date dtCadESocial) {
		this.dtCadESocial = dtCadESocial;
	}

	public RelacaoTrabalhistaTO origemAdmissao(String origemAdmissao) {
		this.origemAdmissao = origemAdmissao;
		return this;
	}

	/**
	 * Get origemAdmissao
	 * 
	 * @return origemAdmissao
	 **/
	@ApiModelProperty(value = "")

	public String getOrigemAdmissao() {
		return origemAdmissao;
	}

	public void setOrigemAdmissao(String origemAdmissao) {
		this.origemAdmissao = origemAdmissao;
	}

	public RelacaoTrabalhistaTO dtLimiteQuarentenaESocial(Date dtLimiteQuarentenaESocial) {
		this.dtLimiteQuarentenaESocial = dtLimiteQuarentenaESocial;
		return this;
	}

	/**
	 * Get dtLimiteQuarentenaESocial
	 * 
	 * @return dtLimiteQuarentenaESocial
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDtLimiteQuarentenaESocial() {
		return dtLimiteQuarentenaESocial;
	}

	public void setDtLimiteQuarentenaESocial(Date dtLimiteQuarentenaESocial) {
		this.dtLimiteQuarentenaESocial = dtLimiteQuarentenaESocial;
	}

	public RelacaoTrabalhistaTO inCadastroInicialVinculoESocial(Boolean inCadastroInicialVinculoESocial) {
		this.inCadastroInicialVinculoESocial = inCadastroInicialVinculoESocial;
		return this;
	}

	/**
	 * Get inCadastroInicialVinculoESocial
	 * 
	 * @return inCadastroInicialVinculoESocial
	 **/
	@ApiModelProperty(value = "")

	public Boolean isInCadastroInicialVinculoESocial() {
		return inCadastroInicialVinculoESocial;
	}

	public void setInCadastroInicialVinculoESocial(Boolean inCadastroInicialVinculoESocial) {
		this.inCadastroInicialVinculoESocial = inCadastroInicialVinculoESocial;
	}

	public RelacaoTrabalhistaTO tipoRelacaoTrabalhista(String tipoRelacaoTrabalhista) {
		this.tipoRelacaoTrabalhista = tipoRelacaoTrabalhista;
		return this;
	}

	/**
	 * Get tipoRelacaoTrabalhista
	 * 
	 * @return tipoRelacaoTrabalhista
	 **/
	@ApiModelProperty(value = "")

	public String getTipoRelacaoTrabalhista() {
		return tipoRelacaoTrabalhista;
	}

	public void setTipoRelacaoTrabalhista(String tipoRelacaoTrabalhista) {
		this.tipoRelacaoTrabalhista = tipoRelacaoTrabalhista;
	}

	public RelacaoTrabalhistaTO orgaoMinisterioDefesa(String orgaoMinisterioDefesa) {
		this.orgaoMinisterioDefesa = orgaoMinisterioDefesa;
		return this;
	}

	/**
	 * Get orgaoMinisterioDefesa
	 * 
	 * @return orgaoMinisterioDefesa
	 **/
	@ApiModelProperty(value = "")

	public String getOrgaoMinisterioDefesa() {
		return orgaoMinisterioDefesa;
	}

	public void setOrgaoMinisterioDefesa(String orgaoMinisterioDefesa) {
		this.orgaoMinisterioDefesa = orgaoMinisterioDefesa;
	}

	public RelacaoTrabalhistaTO descricaoExtemporaneo(String descricaoExtemporaneo) {
		this.descricaoExtemporaneo = descricaoExtemporaneo;
		return this;
	}

	/**
	 * Get descricaoExtemporaneo
	 * 
	 * @return descricaoExtemporaneo
	 **/
	@ApiModelProperty(value = "")

	public String getDescricaoExtemporaneo() {
		return descricaoExtemporaneo;
	}

	public void setDescricaoExtemporaneo(String descricaoExtemporaneo) {
		this.descricaoExtemporaneo = descricaoExtemporaneo;
	}

	public RelacaoTrabalhistaTO descricaoPossuiReclamatoria(String descricaoPossuiReclamatoria) {
		this.descricaoPossuiReclamatoria = descricaoPossuiReclamatoria;
		return this;
	}

	/**
	 * Get descricaoPossuiReclamatoria
	 * 
	 * @return descricaoPossuiReclamatoria
	 **/
	@ApiModelProperty(value = "")

	public String getDescricaoPossuiReclamatoria() {
		return descricaoPossuiReclamatoria;
	}

	public void setDescricaoPossuiReclamatoria(String descricaoPossuiReclamatoria) {
		this.descricaoPossuiReclamatoria = descricaoPossuiReclamatoria;
	}

	public RelacaoTrabalhistaTO relacaoTrabalhistaEmpregado(Boolean relacaoTrabalhistaEmpregado) {
		this.relacaoTrabalhistaEmpregado = relacaoTrabalhistaEmpregado;
		return this;
	}

	/**
	 * Get relacaoTrabalhistaEmpregado
	 * 
	 * @return relacaoTrabalhistaEmpregado
	 **/
	@ApiModelProperty(value = "")

	public Boolean isRelacaoTrabalhistaEmpregado() {
		return relacaoTrabalhistaEmpregado;
	}

	public void setRelacaoTrabalhistaEmpregado(Boolean relacaoTrabalhistaEmpregado) {
		this.relacaoTrabalhistaEmpregado = relacaoTrabalhistaEmpregado;
	}

	public RelacaoTrabalhistaTO relacaoTrabalhistaEmpregadoDomestico(Boolean relacaoTrabalhistaEmpregadoDomestico) {
		this.relacaoTrabalhistaEmpregadoDomestico = relacaoTrabalhistaEmpregadoDomestico;
		return this;
	}

	/**
	 * Get relacaoTrabalhistaEmpregadoDomestico
	 * 
	 * @return relacaoTrabalhistaEmpregadoDomestico
	 **/
	@ApiModelProperty(value = "")

	public Boolean isRelacaoTrabalhistaEmpregadoDomestico() {
		return relacaoTrabalhistaEmpregadoDomestico;
	}

	public void setRelacaoTrabalhistaEmpregadoDomestico(Boolean relacaoTrabalhistaEmpregadoDomestico) {
		this.relacaoTrabalhistaEmpregadoDomestico = relacaoTrabalhistaEmpregadoDomestico;
	}

	public RelacaoTrabalhistaTO relacaoTrabalhistaServicoMilitar(Boolean relacaoTrabalhistaServicoMilitar) {
		this.relacaoTrabalhistaServicoMilitar = relacaoTrabalhistaServicoMilitar;
		return this;
	}

	/**
	 * Get relacaoTrabalhistaServicoMilitar
	 * 
	 * @return relacaoTrabalhistaServicoMilitar
	 **/
	@ApiModelProperty(value = "")
	public Boolean isRelacaoTrabalhistaServicoMilitar() {
		return relacaoTrabalhistaServicoMilitar;
	}

	public void setRelacaoTrabalhistaServicoMilitar(Boolean relacaoTrabalhistaServicoMilitar) {
		this.relacaoTrabalhistaServicoMilitar = relacaoTrabalhistaServicoMilitar;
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

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RelacaoTrabalhistaTO relacaoTrabalhistaTO = (RelacaoTrabalhistaTO) o;
		return Objects.equals(this.empregadorTO, relacaoTrabalhistaTO.empregadorTO)
				&& Objects.equals(this.ultimaRemuneracao, relacaoTrabalhistaTO.ultimaRemuneracao)
				&& Objects.equals(this.extemporaneo, relacaoTrabalhistaTO.extemporaneo)
				&& Objects.equals(this.dataInicioPeriodoExtemporaneo,
						relacaoTrabalhistaTO.dataInicioPeriodoExtemporaneo)
				&& Objects.equals(this.causaRescisao, relacaoTrabalhistaTO.causaRescisao)
				&& Objects.equals(this.possuiReclamatoria, relacaoTrabalhistaTO.possuiReclamatoria)
				&& Objects.equals(this.listaRegimesJuridicosTO, relacaoTrabalhistaTO.listaRegimesJuridicosTO)
				&& Objects.equals(this.listaRegimesPrevidenciariosTO,
						relacaoTrabalhistaTO.listaRegimesPrevidenciariosTO)
				&& Objects.equals(this.listaPeriodosOcupacoesTO, relacaoTrabalhistaTO.listaPeriodosOcupacoesTO)
				&& Objects.equals(this.listaAfastamentosTO, relacaoTrabalhistaTO.listaAfastamentosTO)
				&& Objects.equals(this.listaAgentesNocivosTO, relacaoTrabalhistaTO.listaAgentesNocivosTO)
				&& Objects.equals(this.listaPeriodoEstabelecimentoTO,
						relacaoTrabalhistaTO.listaPeriodoEstabelecimentoTO)
				&& Objects.equals(this.listaRemuneracoesTO, relacaoTrabalhistaTO.listaRemuneracoesTO)
				&& Objects.equals(this.listaRemuneracoesDecimoTerceiroTO,
						relacaoTrabalhistaTO.listaRemuneracoesDecimoTerceiroTO)
				&& Objects.equals(this.reclamatoriaTrabalhistaTO, relacaoTrabalhistaTO.reclamatoriaTrabalhistaTO)
				&& Objects.equals(this.descricaoTipoContrato, relacaoTrabalhistaTO.descricaoTipoContrato)
				&& Objects.equals(this.matriculaESocial, relacaoTrabalhistaTO.matriculaESocial)
				&& Objects.equals(this.dtCadESocial, relacaoTrabalhistaTO.dtCadESocial)
				&& Objects.equals(this.origemAdmissao, relacaoTrabalhistaTO.origemAdmissao)
				&& Objects.equals(this.dtLimiteQuarentenaESocial, relacaoTrabalhistaTO.dtLimiteQuarentenaESocial)
				&& Objects.equals(this.inCadastroInicialVinculoESocial,
						relacaoTrabalhistaTO.inCadastroInicialVinculoESocial)
				&& Objects.equals(this.tipoRelacaoTrabalhista, relacaoTrabalhistaTO.tipoRelacaoTrabalhista)
				&& Objects.equals(this.orgaoMinisterioDefesa, relacaoTrabalhistaTO.orgaoMinisterioDefesa)
				&& Objects.equals(this.descricaoExtemporaneo, relacaoTrabalhistaTO.descricaoExtemporaneo)
				&& Objects.equals(this.descricaoPossuiReclamatoria, relacaoTrabalhistaTO.descricaoPossuiReclamatoria)
				&& Objects.equals(this.relacaoTrabalhistaEmpregado, relacaoTrabalhistaTO.relacaoTrabalhistaEmpregado)
				&& Objects.equals(this.relacaoTrabalhistaEmpregadoDomestico,
						relacaoTrabalhistaTO.relacaoTrabalhistaEmpregadoDomestico)
				&& Objects.equals(this.relacaoTrabalhistaServicoMilitar,
						relacaoTrabalhistaTO.relacaoTrabalhistaServicoMilitar);
	}

	@Override
	public int hashCode() {
		return Objects.hash(empregadorTO, ultimaRemuneracao, extemporaneo, dataInicioPeriodoExtemporaneo, causaRescisao,
				possuiReclamatoria, listaRegimesJuridicosTO, listaRegimesPrevidenciariosTO, listaPeriodosOcupacoesTO,
				listaAfastamentosTO, listaAgentesNocivosTO, listaPeriodoEstabelecimentoTO, listaRemuneracoesTO,
				listaRemuneracoesDecimoTerceiroTO, reclamatoriaTrabalhistaTO, descricaoTipoContrato, matriculaESocial,
				dtCadESocial, origemAdmissao, dtLimiteQuarentenaESocial, inCadastroInicialVinculoESocial,
				tipoRelacaoTrabalhista, orgaoMinisterioDefesa, descricaoExtemporaneo, descricaoPossuiReclamatoria,
				relacaoTrabalhistaEmpregado, relacaoTrabalhistaEmpregadoDomestico, relacaoTrabalhistaServicoMilitar);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RelacaoTrabalhistaTO {\n");

		sb.append("    empregadorTO: ").append(toIndentedString(empregadorTO)).append("\n");
		sb.append("    ultimaRemuneracao: ").append(toIndentedString(ultimaRemuneracao)).append("\n");
		sb.append("    extemporaneo: ").append(toIndentedString(extemporaneo)).append("\n");
		sb.append("    dataInicioPeriodoExtemporaneo: ").append(toIndentedString(dataInicioPeriodoExtemporaneo))
				.append("\n");
		sb.append("    causaRescisao: ").append(toIndentedString(causaRescisao)).append("\n");
		sb.append("    possuiReclamatoria: ").append(toIndentedString(possuiReclamatoria)).append("\n");
		sb.append("    listaRegimesJuridicosTO: ").append(toIndentedString(listaRegimesJuridicosTO)).append("\n");
		sb.append("    listaRegimesPrevidenciariosTO: ").append(toIndentedString(listaRegimesPrevidenciariosTO))
				.append("\n");
		sb.append("    listaPeriodosOcupacoesTO: ").append(toIndentedString(listaPeriodosOcupacoesTO)).append("\n");
		sb.append("    listaAfastamentosTO: ").append(toIndentedString(listaAfastamentosTO)).append("\n");
		sb.append("    listaAgentesNocivosTO: ").append(toIndentedString(listaAgentesNocivosTO)).append("\n");
		sb.append("    listaPeriodoEstabelecimentoTO: ").append(toIndentedString(listaPeriodoEstabelecimentoTO))
				.append("\n");
		sb.append("    listaRemuneracoesTO: ").append(toIndentedString(listaRemuneracoesTO)).append("\n");
		sb.append("    listaRemuneracoesDecimoTerceiroTO: ").append(toIndentedString(listaRemuneracoesDecimoTerceiroTO))
				.append("\n");
		sb.append("    reclamatoriaTrabalhistaTO: ").append(toIndentedString(reclamatoriaTrabalhistaTO)).append("\n");
		sb.append("    descricaoTipoContrato: ").append(toIndentedString(descricaoTipoContrato)).append("\n");
		sb.append("    matriculaESocial: ").append(toIndentedString(matriculaESocial)).append("\n");
		sb.append("    dtCadESocial: ").append(toIndentedString(dtCadESocial)).append("\n");
		sb.append("    origemAdmissao: ").append(toIndentedString(origemAdmissao)).append("\n");
		sb.append("    dtLimiteQuarentenaESocial: ").append(toIndentedString(dtLimiteQuarentenaESocial)).append("\n");
		sb.append("    inCadastroInicialVinculoESocial: ").append(toIndentedString(inCadastroInicialVinculoESocial))
				.append("\n");
		sb.append("    tipoRelacaoTrabalhista: ").append(toIndentedString(tipoRelacaoTrabalhista)).append("\n");
		sb.append("    orgaoMinisterioDefesa: ").append(toIndentedString(orgaoMinisterioDefesa)).append("\n");
		sb.append("    descricaoExtemporaneo: ").append(toIndentedString(descricaoExtemporaneo)).append("\n");
		sb.append("    descricaoPossuiReclamatoria: ").append(toIndentedString(descricaoPossuiReclamatoria))
				.append("\n");
		sb.append("    relacaoTrabalhistaEmpregado: ").append(toIndentedString(relacaoTrabalhistaEmpregado))
				.append("\n");
		sb.append("    relacaoTrabalhistaEmpregadoDomestico: ")
				.append(toIndentedString(relacaoTrabalhistaEmpregadoDomestico)).append("\n");
		sb.append("    relacaoTrabalhistaServicoMilitar: ").append(toIndentedString(relacaoTrabalhistaServicoMilitar))
				.append("\n");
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
