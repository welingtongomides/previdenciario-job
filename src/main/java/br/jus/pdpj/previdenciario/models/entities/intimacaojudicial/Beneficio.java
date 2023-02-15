package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import br.jus.pdpj.previdenciario.enums.ImplantacaoPadraoEnum;
import br.jus.pdpj.previdenciario.enums.SeguradoEspecialEnum;

/**
 * Benefício previdênciário
 */
@Entity
@Table(name = Beneficio.TABLE_NAME, schema = "previdenciario")
public class Beneficio implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "beneficio";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "nb")
	private String nb = null;

	@Column(name = "especie")
	private Integer especie = null;

	@Column(name = "dataInicio")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicio = null;

	@Column(name = "dataInicioPagamento")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicioPagamento = null;

	@Column(name = "dataCessacao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataCessacao = null;

	@Column(name = "rendaMensalInicial")
	private Double rendaMensalInicial = null;

	@Column(name = "implantacaoPadrao")
	@Enumerated(EnumType.STRING)
	private ImplantacaoPadraoEnum implantacaoPadrao = null;

	@Column(name = "dataInicioIncapacidade")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicioIncapacidade = null;

	@Column(name = "cid")
	private String cid = null;

	@Column(name = "seguradoEspecial")
	@Enumerated(EnumType.STRING)
	private SeguradoEspecialEnum seguradoEspecial = null;

	@OneToOne(cascade = CascadeType.ALL, orphanRemoval = false)
	@JoinColumn(name = "dados_intimacao_id", referencedColumnName = "id")
	private DadosIntimacao dadosIntimacao;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public DadosIntimacao getDadosIntimacao() {
		return dadosIntimacao;
	}

	public void setDadosIntimacao(DadosIntimacao dadosIntimacao) {
		this.dadosIntimacao = dadosIntimacao;
	}

	public Beneficio nb(String nb) {
		this.nb = nb;
		return this;
	}

	public String getNb() {
		return nb;
	}

	public void setNb(String nb) {
		this.nb = nb;
	}

	public Beneficio especie(Integer especie) {
		this.especie = especie;
		return this;
	}

	public Integer getEspecie() {
		return especie;
	}

	public void setEspecie(Integer especie) {
		this.especie = especie;
	}

	public Beneficio dataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
		return this;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Beneficio dataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
		return this;
	}

	public Date getDataInicioPagamento() {
		return dataInicioPagamento;
	}

	public void setDataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
	}

	public Beneficio dataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
		return this;
	}

	public Date getDataCessacao() {
		return dataCessacao;
	}

	public void setDataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
	}

	public Beneficio rendaMensalInicial(Double rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
		return this;
	}

	public Double getRendaMensalInicial() {
		return rendaMensalInicial;
	}

	public void setRendaMensalInicial(Double rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
	}

	public Beneficio implantacaoPadrao(ImplantacaoPadraoEnum implantacaoPadrao) {
		this.implantacaoPadrao = implantacaoPadrao;
		return this;
	}

	public ImplantacaoPadraoEnum getImplantacaoPadrao() {
		return implantacaoPadrao;
	}

	public void setImplantacaoPadrao(ImplantacaoPadraoEnum implantacaoPadrao) {
		this.implantacaoPadrao = implantacaoPadrao;
	}

	public Beneficio dataInicioIncapacidade(Date dataInicioIncapacidade) {
		this.dataInicioIncapacidade = dataInicioIncapacidade;
		return this;
	}

	public Date getDataInicioIncapacidade() {
		return dataInicioIncapacidade;
	}

	public void setDataInicioIncapacidade(Date dataInicioIncapacidade) {
		this.dataInicioIncapacidade = dataInicioIncapacidade;
	}

	public Beneficio cid(String cid) {
		this.cid = cid;
		return this;
	}

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public Beneficio seguradoEspecial(SeguradoEspecialEnum seguradoEspecial) {
		this.seguradoEspecial = seguradoEspecial;
		return this;
	}

	public SeguradoEspecialEnum getSeguradoEspecial() {
		return seguradoEspecial;
	}

	public void setSeguradoEspecial(SeguradoEspecialEnum seguradoEspecial) {
		this.seguradoEspecial = seguradoEspecial;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Beneficio beneficio = (Beneficio) o;
		return Objects.equals(this.nb, beneficio.nb) && Objects.equals(this.especie, beneficio.especie)
				&& Objects.equals(this.dataInicio, beneficio.dataInicio)
				&& Objects.equals(this.dataInicioPagamento, beneficio.dataInicioPagamento)
				&& Objects.equals(this.dataCessacao, beneficio.dataCessacao)
				&& Objects.equals(this.rendaMensalInicial, beneficio.rendaMensalInicial)
				&& Objects.equals(this.implantacaoPadrao, beneficio.implantacaoPadrao)
				&& Objects.equals(this.dataInicioIncapacidade, beneficio.dataInicioIncapacidade)
				&& Objects.equals(this.cid, beneficio.cid)
				&& Objects.equals(this.seguradoEspecial, beneficio.seguradoEspecial);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nb, especie, dataInicio, dataInicioPagamento, dataCessacao, rendaMensalInicial,
				implantacaoPadrao, dataInicioIncapacidade, cid, seguradoEspecial);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Beneficio {\n");
		sb.append("    nb: ").append(toIndentedString(nb)).append("\n");
		sb.append("    especie: ").append(toIndentedString(especie)).append("\n");
		sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
		sb.append("    dataInicioPagamento: ").append(toIndentedString(dataInicioPagamento)).append("\n");
		sb.append("    dataCessacao: ").append(toIndentedString(dataCessacao)).append("\n");
		sb.append("    rendaMensalInicial: ").append(toIndentedString(rendaMensalInicial)).append("\n");
		sb.append("    implantacaoPadrao: ").append(toIndentedString(implantacaoPadrao)).append("\n");
		sb.append("    dataInicioIncapacidade: ").append(toIndentedString(dataInicioIncapacidade)).append("\n");
		sb.append("    cid: ").append(toIndentedString(cid)).append("\n");
		sb.append("    seguradoEspecial: ").append(toIndentedString(seguradoEspecial)).append("\n");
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
