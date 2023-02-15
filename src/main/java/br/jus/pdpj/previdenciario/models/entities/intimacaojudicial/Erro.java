package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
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

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.jus.pdpj.previdenciario.enums.CodigoEnum;

/**
 * Informações de erro de validação de dados.
 */
@Entity
@Table(name = Erro.TABLE_NAME, schema = "previdenciario")
public class Erro implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "erro";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "codigo")
	@Enumerated(EnumType.STRING)
	private CodigoEnum codigo = null;

	@Column(name = "mensagem")
	private String mensagem = null;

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

	public Erro codigo(CodigoEnum codigo) {
		this.codigo = codigo;
		return this;
	}

	public CodigoEnum getCodigo() {
		return codigo;
	}

	public void setCodigo(CodigoEnum codigo) {
		this.codigo = codigo;
	}

	public Erro mensagem(String mensagem) {
		this.mensagem = mensagem;
		return this;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Erro erro = (Erro) o;
		return Objects.equals(this.codigo, erro.codigo) && Objects.equals(this.mensagem, erro.mensagem);
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo, mensagem);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Erro {\n");
		sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
		sb.append("    mensagem: ").append(toIndentedString(mensagem)).append("\n");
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
