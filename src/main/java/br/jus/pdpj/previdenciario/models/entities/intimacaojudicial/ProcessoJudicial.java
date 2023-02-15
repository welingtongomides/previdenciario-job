package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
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

/**
 * Processo judicial
 */
@Entity
@Table(name = ProcessoJudicial.TABLE_NAME, schema = "previdenciario")
public class ProcessoJudicial implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "processo_judicial";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	private Long id;

	@Column(name = "ordem")
	private Long ordem = null;

	@Column(name = "numero")
	private String numero = null;

	@Column(name = "instancia")
	private Integer instancia = null;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dados_intimacao_id", referencedColumnName = "id")
	private DadosIntimacao dadosIntimacao;

	@OneToOne(mappedBy = "processoJudicial", cascade = CascadeType.ALL)
	private Titular titular = null;

	@OneToOne(mappedBy = "processoJudicial", cascade = CascadeType.ALL)
	private RepresentanteLegal representanteLegal = null;

	@OneToOne(mappedBy = "processoJudicial", cascade = CascadeType.ALL)
	private AbrangenciaProcesso abrangencia = null;

	@OneToOne(mappedBy = "processoJudicial", cascade = CascadeType.ALL)
	private Sentenca sentenca = null;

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

	public ProcessoJudicial ordem(Long ordem) {
		this.ordem = ordem;
		return this;
	}

	public Long getOrdem() {
		return ordem;
	}

	public void setOrdem(Long ordem) {
		this.ordem = ordem;
	}

	public ProcessoJudicial numero(String numero) {
		this.numero = numero;
		return this;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public ProcessoJudicial instancia(Integer instancia) {
		this.instancia = instancia;
		return this;
	}

	public Integer getInstancia() {
		return instancia;
	}

	public void setInstancia(Integer instancia) {
		this.instancia = instancia;
	}

	public ProcessoJudicial titular(Titular titular) {
		this.titular = titular;
		return this;
	}

	public Titular getTitular() {
		return titular;
	}

	public void setTitular(Titular titular) {
		this.titular = titular;
	}

	public ProcessoJudicial representanteLegal(RepresentanteLegal representanteLegal) {
		this.representanteLegal = representanteLegal;
		return this;
	}

	public RepresentanteLegal getRepresentanteLegal() {
		return representanteLegal;
	}

	public void setRepresentanteLegal(RepresentanteLegal representanteLegal) {
		this.representanteLegal = representanteLegal;
	}

	public ProcessoJudicial abrangencia(AbrangenciaProcesso abrangencia) {
		this.abrangencia = abrangencia;
		return this;
	}

	public AbrangenciaProcesso getAbrangencia() {
		return abrangencia;
	}

	public void setAbrangencia(AbrangenciaProcesso abrangencia) {
		this.abrangencia = abrangencia;
	}

	public ProcessoJudicial sentenca(Sentenca sentenca) {
		this.sentenca = sentenca;
		return this;
	}

	public Sentenca getSentenca() {
		return sentenca;
	}

	public void setSentenca(Sentenca sentenca) {
		this.sentenca = sentenca;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ProcessoJudicial processoJudicial = (ProcessoJudicial) o;
		return Objects.equals(this.ordem, processoJudicial.ordem)
				&& Objects.equals(this.numero, processoJudicial.numero)
				&& Objects.equals(this.instancia, processoJudicial.instancia)
				&& Objects.equals(this.titular, processoJudicial.titular)
				&& Objects.equals(this.representanteLegal, processoJudicial.representanteLegal)
				&& Objects.equals(this.abrangencia, processoJudicial.abrangencia)
				&& Objects.equals(this.sentenca, processoJudicial.sentenca);
	}

	@Override
	public int hashCode() {
		return Objects.hash(ordem, numero, instancia, titular, representanteLegal, abrangencia, sentenca);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProcessoJudicial {\n");
		sb.append("    ordem: ").append(toIndentedString(ordem)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    instancia: ").append(toIndentedString(instancia)).append("\n");
		sb.append("    titular: ").append(toIndentedString(titular)).append("\n");
		sb.append("    representanteLegal: ").append(toIndentedString(representanteLegal)).append("\n");
		sb.append("    abrangencia: ").append(toIndentedString(abrangencia)).append("\n");
		sb.append("    sentenca: ").append(toIndentedString(sentenca)).append("\n");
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
