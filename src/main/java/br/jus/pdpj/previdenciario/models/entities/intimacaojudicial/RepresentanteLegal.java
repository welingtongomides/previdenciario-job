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

import br.jus.pdpj.previdenciario.enums.TipoEnum;
import br.jus.pdpj.previdenciario.enums.TipoRepresentacaoEnum;

/**
 * Representante legal do processo judicial
 */
@Entity
@Table(name = RepresentanteLegal.TABLE_NAME, schema = "previdenciario")
public class RepresentanteLegal implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "representante_legal";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	private Long id;

	@Column(name = "cpf")
	private String cpf = null;

	@Column(name = "nome")
	private String nome = null;

	@Column(name = "tipo")
	@Enumerated(EnumType.STRING)
	private TipoEnum tipo = null;

	@Column(name = "tipoRepresentacao")
	@Enumerated(EnumType.STRING)
	private TipoRepresentacaoEnum tipoRepresentacao = null;

	@Column(name = "dataInicioRepresentacao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicioRepresentacao = null;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "processo_judicial_id", referencedColumnName = "id")
	private ProcessoJudicial processoJudicial;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ProcessoJudicial getProcessoJudicial() {
		return processoJudicial;
	}

	public void setProcessoJudicial(ProcessoJudicial processoJudicial) {
		this.processoJudicial = processoJudicial;
	}

	public RepresentanteLegal cpf(String cpf) {
		this.cpf = cpf;
		return this;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public RepresentanteLegal nome(String nome) {
		this.nome = nome;
		return this;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public RepresentanteLegal tipo(TipoEnum tipo) {
		this.tipo = tipo;
		return this;
	}

	public TipoEnum getTipo() {
		return tipo;
	}

	public void setTipo(TipoEnum tipo) {
		this.tipo = tipo;
	}

	public RepresentanteLegal tipoRepresentacao(TipoRepresentacaoEnum tipoRepresentacao) {
		this.tipoRepresentacao = tipoRepresentacao;
		return this;
	}

	public TipoRepresentacaoEnum getTipoRepresentacao() {
		return tipoRepresentacao;
	}

	public void setTipoRepresentacao(TipoRepresentacaoEnum tipoRepresentacao) {
		this.tipoRepresentacao = tipoRepresentacao;
	}

	public RepresentanteLegal dataInicioRepresentacao(Date dataInicioRepresentacao) {
		this.dataInicioRepresentacao = dataInicioRepresentacao;
		return this;
	}

	public Date getDataInicioRepresentacao() {
		return dataInicioRepresentacao;
	}

	public void setDataInicioRepresentacao(Date dataInicioRepresentacao) {
		this.dataInicioRepresentacao = dataInicioRepresentacao;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RepresentanteLegal representanteLegal = (RepresentanteLegal) o;
		return Objects.equals(this.cpf, representanteLegal.cpf) && Objects.equals(this.nome, representanteLegal.nome)
				&& Objects.equals(this.tipo, representanteLegal.tipo)
				&& Objects.equals(this.tipoRepresentacao, representanteLegal.tipoRepresentacao)
				&& Objects.equals(this.dataInicioRepresentacao, representanteLegal.dataInicioRepresentacao);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cpf, nome, tipo, tipoRepresentacao, dataInicioRepresentacao);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RepresentanteLegal {\n");
		sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
		sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
		sb.append("    tipo: ").append(toIndentedString(tipo)).append("\n");
		sb.append("    tipoRepresentacao: ").append(toIndentedString(tipoRepresentacao)).append("\n");
		sb.append("    dataInicioRepresentacao: ").append(toIndentedString(dataInicioRepresentacao)).append("\n");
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
