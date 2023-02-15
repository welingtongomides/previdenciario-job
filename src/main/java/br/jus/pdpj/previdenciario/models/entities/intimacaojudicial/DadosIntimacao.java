package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;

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

import br.jus.pdpj.previdenciario.enums.OrigemEnum;
import br.jus.pdpj.previdenciario.enums.ServicoEnum;

@Entity
@Table(name = DadosIntimacao.TABLE_NAME, schema = "previdenciario")
public class DadosIntimacao implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "dados_intimacao";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "origem")
	@Enumerated(EnumType.STRING)
	private OrigemEnum origem;

	@Column(name = "servico")
	@Enumerated(EnumType.STRING)
	private ServicoEnum servico;


	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "intimacao_judicial_id", referencedColumnName = "id")
	private IntimacaoJudicial intimacaoJudicial;

	@OneToOne(mappedBy = "dadosIntimacao", cascade = CascadeType.ALL)
	private ProcessoJudicial processo;

	@OneToOne(mappedBy = "dadosIntimacao", cascade = CascadeType.ALL)
	private Beneficio beneficio;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public IntimacaoJudicial getIntimacaoJudicial() {
		return intimacaoJudicial;
	}

	public void setIntimacaoJudicial(IntimacaoJudicial intimacaoJudicial) {
		this.intimacaoJudicial = intimacaoJudicial;
	}

	public OrigemEnum getOrigem() {
		return origem;
	}

	public void setOrigem(OrigemEnum origem) {
		this.origem = origem;
	}

	public ServicoEnum getServico() {
		return servico;
	}

	public void setServico(ServicoEnum servico) {
		this.servico = servico;
	}

	public ProcessoJudicial getProcesso() {
		return processo;
	}

	public void setProcesso(ProcessoJudicial processo) {
		this.processo = processo;
	}

	public Beneficio getBeneficio() {
		return beneficio;
	}

	public void setBeneficio(Beneficio beneficio) {
		this.beneficio = beneficio;
	}

}
