package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = ServicoIntimacao.TABLE_NAME, schema = "previdenciario")
public class ServicoIntimacao implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "servico_intimacao";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_"
			+ TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "servico")
	private String servico = null;

	@Column(name = "tipo_origem")
	private String tipoOrigem = null;

	@Column(name = "objetivo")
	private String objetivo = null;

	@Column(name = "concessao_automatica")
	private Boolean concessaoAutomatica;

	@Column(name = "dados_basicos")
	private Boolean dadosBasicos;

	@Column(name = "dados_forum")
	private Boolean dadosForum;

	@Column(name = "transitado_em_julgado")
	private Boolean transitadoEmJulgado;

	@Column(name = "acordo")
	private Boolean acordo;

	@Column(name = "data_inicio_prazo")
	private Boolean dataInicioPrazo;

	@Column(name = "data_final_prazo")
	private Boolean dataFinalPrazo;

	@Column(name = "especie")
	private Boolean especie;

	@Column(name = "nb")
	private Boolean nb;

	@Column(name = "dib")
	private Boolean dib;

	@Column(name = "dip")
	private Boolean dip;

	@Column(name = "dcb")
	private Boolean dcb;

	@Column(name = "rmi")
	private Boolean rmi;

	@Column(name = "rma")
	private Boolean rma;

	@Column(name = "dip_reativacao")
	private Boolean dipReativacao;

	@Column(name = "dip_revisao")
	private Boolean dipRevisao;

	@Column(name = "dii")
	private Boolean dii;

	@Column(name = "cid")
	private Boolean cid;

	@Column(name = "ctc")
	private Boolean ctc;

	@Column(name = "atc")
	private Boolean atc;

	@Column(name = "segurado_especial")
	private Boolean seguradoEspecial;

	@Column(name = "implantacao_padrao")
	private Boolean implantacaoPadrao;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "servico_intimacao_id")	
	private List<BeneficioIntimacao> listaBeneficios;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public String getTipoOrigem() {
		return tipoOrigem;
	}

	public void setTipoOrigem(String tipoOrigem) {
		this.tipoOrigem = tipoOrigem;
	}

	public String getObjetivo() {
		return objetivo;
	}

	public void setObjetivo(String objetivo) {
		this.objetivo = objetivo;
	}

	public Boolean getConcessaoAutomatica() {
		return concessaoAutomatica;
	}

	public void setConcessaoAutomatica(Boolean concessaoAutomatica) {
		this.concessaoAutomatica = concessaoAutomatica;
	}

	public Boolean getDadosBasicos() {
		return dadosBasicos;
	}

	public void setDadosBasicos(Boolean dadosBasicos) {
		this.dadosBasicos = dadosBasicos;
	}

	public Boolean getDadosForum() {
		return dadosForum;
	}

	public void setDadosForum(Boolean dadosForum) {
		this.dadosForum = dadosForum;
	}

	public Boolean getTransitadoEmJulgado() {
		return transitadoEmJulgado;
	}

	public void setTransitadoEmJulgado(Boolean transitadoEmJulgado) {
		this.transitadoEmJulgado = transitadoEmJulgado;
	}

	public Boolean getAcordo() {
		return acordo;
	}

	public void setAcordo(Boolean acordo) {
		this.acordo = acordo;
	}

	public Boolean getDataInicioPrazo() {
		return dataInicioPrazo;
	}

	public void setDataInicioPrazo(Boolean dataInicioPrazo) {
		this.dataInicioPrazo = dataInicioPrazo;
	}

	public Boolean getDataFinalPrazo() {
		return dataFinalPrazo;
	}

	public void setDataFinalPrazo(Boolean dataFinalPrazo) {
		this.dataFinalPrazo = dataFinalPrazo;
	}

	public Boolean getEspecie() {
		return especie;
	}

	public void setEspecie(Boolean especie) {
		this.especie = especie;
	}

	public Boolean getNb() {
		return nb;
	}

	public void setNb(Boolean nb) {
		this.nb = nb;
	}

	public Boolean getDib() {
		return dib;
	}

	public void setDib(Boolean dib) {
		this.dib = dib;
	}

	public Boolean getDip() {
		return dip;
	}

	public void setDip(Boolean dip) {
		this.dip = dip;
	}

	public Boolean getDcb() {
		return dcb;
	}

	public void setDcb(Boolean dcb) {
		this.dcb = dcb;
	}

	public Boolean getRmi() {
		return rmi;
	}

	public void setRmi(Boolean rmi) {
		this.rmi = rmi;
	}

	public Boolean getRma() {
		return rma;
	}

	public void setRma(Boolean rma) {
		this.rma = rma;
	}

	public Boolean getDipReativacao() {
		return dipReativacao;
	}

	public void setDipReativacao(Boolean dipReativacao) {
		this.dipReativacao = dipReativacao;
	}

	public Boolean getDipRevisao() {
		return dipRevisao;
	}

	public void setDipRevisao(Boolean dipRevisao) {
		this.dipRevisao = dipRevisao;
	}

	public Boolean getDii() {
		return dii;
	}

	public void setDii(Boolean dii) {
		this.dii = dii;
	}

	public Boolean getCid() {
		return cid;
	}

	public void setCid(Boolean cid) {
		this.cid = cid;
	}

	public Boolean getCtc() {
		return ctc;
	}

	public void setCtc(Boolean ctc) {
		this.ctc = ctc;
	}

	public Boolean getAtc() {
		return atc;
	}

	public void setAtc(Boolean atc) {
		this.atc = atc;
	}

	public Boolean getSeguradoEspecial() {
		return seguradoEspecial;
	}

	public void setSeguradoEspecial(Boolean seguradoEspecial) {
		this.seguradoEspecial = seguradoEspecial;
	}

	public Boolean getImplantacaoPadrao() {
		return implantacaoPadrao;
	}

	public void setImplantacaoPadrao(Boolean implantacaoPadrao) {
		this.implantacaoPadrao = implantacaoPadrao;
	}

	public List<BeneficioIntimacao> getListaBeneficios() {
		return listaBeneficios;
	}

	public void setListaBeneficios(List<BeneficioIntimacao> listaBeneficios) {
		this.listaBeneficios = listaBeneficios;
	}

}
