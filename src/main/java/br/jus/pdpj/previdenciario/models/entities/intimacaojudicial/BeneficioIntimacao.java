package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = BeneficioIntimacao.TABLE_NAME, schema = "previdenciario")
public class BeneficioIntimacao implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "beneficio_intimacao";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_"
			+ TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "codigo")
	private Integer codigo = null;

	@Column(name = "descricao")
	private String descricao = null;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

}
