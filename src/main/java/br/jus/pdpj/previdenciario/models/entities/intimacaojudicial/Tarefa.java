package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Tarefa do sistema de processo administrativo do INSS (GET)
 */
@Entity
@Table(name = Tarefa.TABLE_NAME, schema = "previdenciario")
public class Tarefa implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "tarefa";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "protocolo")
	private String protocolo = null;

	@Column(name = "dataConclusao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataConclusao = null;

	@Column(name = "observacao")
	private String observacao = null;

	@Column(name = "nb")
	private Long nb = null;

	@Column(name = "especie")
	private Integer especie = null;

	@Column(name = "rendaMensalInicial")
	private Double rendaMensalInicial = null;

	@Column(name = "valorAtualBeneficio")
	private Double valorAtualBeneficio = null;

	@Column(name = "dataInicio")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicio = null;

	@Column(name = "dataInicioPagamento")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicioPagamento = null;

	@Column(name = "dataInicioPagamentoReativacao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicioPagamentoReativacao = null;

	@Column(name = "dataInicioPagamentoRevisao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicioPagamentoRevisao = null;

	@Column(name = "dataCessacao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataCessacao = null;

	@Column(name = "protocoloCtc")
	private String protocoloCtc = null;

	@Column(name = "protocoloAtc")
	private String protocoloAtc = null;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "protocolo_intimacao_id", referencedColumnName = "id")
	private ProtocoloIntimacao protocoloIntimacao;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ProtocoloIntimacao getProtocoloIntimacao() {
		return protocoloIntimacao;
	}

	public void setProtocoloIntimacao(ProtocoloIntimacao protocoloIntimacao) {
		this.protocoloIntimacao = protocoloIntimacao;
	}

	public Tarefa protocolo(String protocolo) {
		this.protocolo = protocolo;
		return this;
	}

	public String getProtocolo() {
		return protocolo;
	}

	public void setProtocolo(String protocolo) {
		this.protocolo = protocolo;
	}

	public Tarefa dataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
		return this;
	}

	public Date getDataConclusao() {
		return dataConclusao;
	}

	public void setDataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
	}

	public Tarefa observacao(String observacao) {
		this.observacao = observacao;
		return this;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Tarefa nb(Long nb) {
		this.nb = nb;
		return this;
	}

	public Long getNb() {
		return nb;
	}

	public void setNb(Long nb) {
		this.nb = nb;
	}

	public Tarefa especie(Integer especie) {
		this.especie = especie;
		return this;
	}

	public Integer getEspecie() {
		return especie;
	}

	public void setEspecie(Integer especie) {
		this.especie = especie;
	}

	public Tarefa rendaMensalInicial(Double rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
		return this;
	}

	public Double getRendaMensalInicial() {
		return rendaMensalInicial;
	}

	public void setRendaMensalInicial(Double rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
	}

	public Tarefa valorAtualBeneficio(Double valorAtualBeneficio) {
		this.valorAtualBeneficio = valorAtualBeneficio;
		return this;
	}

	public Double getValorAtualBeneficio() {
		return valorAtualBeneficio;
	}

	public void setValorAtualBeneficio(Double valorAtualBeneficio) {
		this.valorAtualBeneficio = valorAtualBeneficio;
	}

	public Tarefa dataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
		return this;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Tarefa dataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
		return this;
	}

	public Date getDataInicioPagamento() {
		return dataInicioPagamento;
	}

	public void setDataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
	}

	public Tarefa dataInicioPagamentoReativacao(Date dataInicioPagamentoReativacao) {
		this.dataInicioPagamentoReativacao = dataInicioPagamentoReativacao;
		return this;
	}

	public Date getDataInicioPagamentoReativacao() {
		return dataInicioPagamentoReativacao;
	}

	public void setDataInicioPagamentoReativacao(Date dataInicioPagamentoReativacao) {
		this.dataInicioPagamentoReativacao = dataInicioPagamentoReativacao;
	}

	public Tarefa dataInicioPagamentoRevisao(Date dataInicioPagamentoRevisao) {
		this.dataInicioPagamentoRevisao = dataInicioPagamentoRevisao;
		return this;
	}

	public Date getDataInicioPagamentoRevisao() {
		return dataInicioPagamentoRevisao;
	}

	public void setDataInicioPagamentoRevisao(Date dataInicioPagamentoRevisao) {
		this.dataInicioPagamentoRevisao = dataInicioPagamentoRevisao;
	}

	public Tarefa dataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
		return this;
	}

	public Date getDataCessacao() {
		return dataCessacao;
	}

	public void setDataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
	}

	public Tarefa protocoloCtc(String protocoloCtc) {
		this.protocoloCtc = protocoloCtc;
		return this;
	}

	public String getProtocoloCtc() {
		return protocoloCtc;
	}

	public void setProtocoloCtc(String protocoloCtc) {
		this.protocoloCtc = protocoloCtc;
	}

	public Tarefa protocoloAtc(String protocoloAtc) {
		this.protocoloAtc = protocoloAtc;
		return this;
	}

	public String getProtocoloAtc() {
		return protocoloAtc;
	}

	public void setProtocoloAtc(String protocoloAtc) {
		this.protocoloAtc = protocoloAtc;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Tarefa tarefa = (Tarefa) o;
		return Objects.equals(this.protocolo, tarefa.protocolo)
				&& Objects.equals(this.dataConclusao, tarefa.dataConclusao)
				&& Objects.equals(this.observacao, tarefa.observacao) && Objects.equals(this.nb, tarefa.nb)
				&& Objects.equals(this.especie, tarefa.especie)
				&& Objects.equals(this.rendaMensalInicial, tarefa.rendaMensalInicial)
				&& Objects.equals(this.valorAtualBeneficio, tarefa.valorAtualBeneficio)
				&& Objects.equals(this.dataInicio, tarefa.dataInicio)
				&& Objects.equals(this.dataInicioPagamento, tarefa.dataInicioPagamento)
				&& Objects.equals(this.dataInicioPagamentoReativacao, tarefa.dataInicioPagamentoReativacao)
				&& Objects.equals(this.dataInicioPagamentoRevisao, tarefa.dataInicioPagamentoRevisao)
				&& Objects.equals(this.dataCessacao, tarefa.dataCessacao)
				&& Objects.equals(this.protocoloCtc, tarefa.protocoloCtc)
				&& Objects.equals(this.protocoloAtc, tarefa.protocoloAtc);
	}

	@Override
	public int hashCode() {
		return Objects.hash(protocolo, dataConclusao, observacao, nb, especie, rendaMensalInicial, valorAtualBeneficio,
				dataInicio, dataInicioPagamento, dataInicioPagamentoReativacao, dataInicioPagamentoRevisao,
				dataCessacao, protocoloCtc, protocoloAtc);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Tarefa {\n");
		sb.append("    protocolo: ").append(toIndentedString(protocolo)).append("\n");
		sb.append("    dataConclusao: ").append(toIndentedString(dataConclusao)).append("\n");
		sb.append("    observacao: ").append(toIndentedString(observacao)).append("\n");
		sb.append("    nb: ").append(toIndentedString(nb)).append("\n");
		sb.append("    especie: ").append(toIndentedString(especie)).append("\n");
		sb.append("    rendaMensalInicial: ").append(toIndentedString(rendaMensalInicial)).append("\n");
		sb.append("    valorAtualBeneficio: ").append(toIndentedString(valorAtualBeneficio)).append("\n");
		sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
		sb.append("    dataInicioPagamento: ").append(toIndentedString(dataInicioPagamento)).append("\n");
		sb.append("    dataInicioPagamentoReativacao: ").append(toIndentedString(dataInicioPagamentoReativacao))
				.append("\n");
		sb.append("    dataInicioPagamentoRevisao: ").append(toIndentedString(dataInicioPagamentoRevisao)).append("\n");
		sb.append("    dataCessacao: ").append(toIndentedString(dataCessacao)).append("\n");
		sb.append("    protocoloCtc: ").append(toIndentedString(protocoloCtc)).append("\n");
		sb.append("    protocoloAtc: ").append(toIndentedString(protocoloAtc)).append("\n");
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
