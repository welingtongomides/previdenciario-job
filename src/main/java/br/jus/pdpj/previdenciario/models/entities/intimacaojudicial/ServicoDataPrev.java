package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial.Servico;

@Entity
@Table(name = ServicoDataPrev.TABLE_NAME, schema = "previdenciario")
public class ServicoDataPrev {

	public static final String TABLE_NAME = "servico_dataprev";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_"
			+ TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "sigla")
	private String sigla = null;

	@Column(name = "nome")
	private String nome = null;

	@Column(name = "ativo")
	private Boolean ativo = null;

	public ServicoDataPrev() {
		super();
	}

	public ServicoDataPrev(Long id, String sigla, String nome, Boolean ativo) {
		super();
		this.id = id;
		this.sigla = sigla;
		this.nome = nome;
		this.ativo = ativo;
	}

	public ServicoDataPrev(Servico serv) {
		super();
		this.sigla = serv.getSigla();
		this.nome = serv.getNome();
		this.ativo = true;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public ServicoDataPrev sigla(String sigla) {
		this.sigla = sigla;
		return this;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public ServicoDataPrev nome(String nome) {
		this.nome = nome;
		return this;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public ServicoDataPrev ativo(Boolean ativo) {
		this.ativo = ativo;
		return this;
	}

	public Boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ServicoDataPrev servico = (ServicoDataPrev) o;
		return Objects.equals(this.sigla, servico.sigla) && Objects.equals(this.nome, servico.nome)
				&& Objects.equals(this.ativo, servico.ativo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(sigla, nome, ativo);
	}

}
