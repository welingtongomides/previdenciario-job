package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import br.jus.pdpj.previdenciario.enums.StatusProtocoloIntimacao;
import br.jus.pdpj.previdenciario.enums.TipoProtocoloIntimacaoEnum;
import br.jus.pdpj.starter.base.BaseEntity;

@Entity
@Table(name = ProtocoloIntimacao.TABLE_NAME, schema = "previdenciario")
public class ProtocoloIntimacao extends BaseEntity<Long> implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "protocolo_intimacao";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_"
			+ TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	@Column(name = "id")
	private Long id;

	@NotNull
	@Column(name = "active")
	@JsonIgnore
	private Boolean active;

	@NotNull
	@Column(name = "creation", nullable = false)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date creation;

	@Column(name = "numero_protocolo_dataprev")
	private String numeroProtocoloDataPrev;

	@Column(name = "numero_protocolo_pdpj")
	private String numeroProtocoloPdpj;

	@Column(name = "ordem")
	private Integer ordem;

	@Column(name = "numeroProcesso")
	private String numeroProcesso;

	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	private StatusProtocoloIntimacao status;

	@Column(name = "tipo_protocolo")
	@Enumerated(EnumType.STRING)
	private TipoProtocoloIntimacaoEnum tipo;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "intimacao_judicial_id")
	@JsonBackReference
	private IntimacaoJudicial intimacaoJudicial;

	@OneToOne(mappedBy = "protocoloIntimacao", cascade = CascadeType.ALL)
	@JsonBackReference
	private Tarefa tarefa;

	@OneToOne(mappedBy = "protocoloIntimacao", cascade = CascadeType.ALL)
	@JsonBackReference
	private Erro erro;

	// @NotNull
	@Column(name = "xpdpjcpfusuariooperador")
	private String xpdpjcpfusuariooperador;

	@Column(name = "x_pdpj_cpf_usuario_autenticado")
	private String xPdpjCpfUsuarioAutenticado;

	public ProtocoloIntimacao() {
		super();
	}

	public ProtocoloIntimacao(Long id, @NotNull Boolean active, @NotNull Date creation, String numeroProtocoloDataPrev,
			Integer ordem, String numeroProcesso, StatusProtocoloIntimacao status, String numeroProtocoloPdpj,
			TipoProtocoloIntimacaoEnum tipo, IntimacaoJudicial intimacaoJudicial, Tarefa tarefa, Erro erro,
			String xpdpjcpfusuariooperador) {
		super();
		this.id = id;
		this.active = active;
		this.creation = creation;
		this.numeroProtocoloDataPrev = numeroProtocoloDataPrev;
		this.ordem = ordem;
		this.numeroProcesso = numeroProcesso;
		this.status = status;
		this.numeroProtocoloPdpj = numeroProtocoloPdpj;
		this.tipo = tipo;
		this.intimacaoJudicial = intimacaoJudicial;
		this.tarefa = tarefa;
		this.erro = erro;
		this.xpdpjcpfusuariooperador = xpdpjcpfusuariooperador;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Date getCreation() {
		return creation;
	}

	public void setCreation(Date creation) {
		this.creation = creation;
	}

	public String getNumeroProtocoloDataPrev() {
		return numeroProtocoloDataPrev;
	}

	public void setNumeroProtocoloDataPrev(String numeroProtocoloDataPrev) {
		this.numeroProtocoloDataPrev = numeroProtocoloDataPrev;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}

	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	public StatusProtocoloIntimacao getStatus() {
		return status;
	}

	public void setStatus(StatusProtocoloIntimacao status) {
		this.status = status;
	}

	public Erro getErro() {
		return erro;
	}

	public void setErro(Erro erro) {
		this.erro = erro;
	}

	public Tarefa getTarefa() {
		return tarefa;
	}

	public void setTarefa(Tarefa tarefa) {
		this.tarefa = tarefa;
	}

	public IntimacaoJudicial getIntimacaoJudicial() {
		return intimacaoJudicial;
	}

	public void setIntimacaoJudicial(IntimacaoJudicial intimacaoJudicial) {
		this.intimacaoJudicial = intimacaoJudicial;
	}

	public TipoProtocoloIntimacaoEnum getTipo() {
		return tipo;
	}

	public void setTipo(TipoProtocoloIntimacaoEnum tipo) {
		this.tipo = tipo;
	}

	public String getNumeroProtocoloPdpj() {
		return numeroProtocoloPdpj;
	}

	public void setNumeroProtocoloPdpj(String numeroProtocoloPdpj) {
		this.numeroProtocoloPdpj = numeroProtocoloPdpj;
	}

	public String getXpdpjcpfusuariooperador() {
		return xpdpjcpfusuariooperador;
	}

	public void setXpdpjcpfusuariooperador(String xpdpjcpfusuariooperador) {
		this.xpdpjcpfusuariooperador = xpdpjcpfusuariooperador;
	}

	public String getxPdpjCpfUsuarioAutenticado() {
		return xPdpjCpfUsuarioAutenticado;
	}

	public void setxPdpjCpfUsuarioAutenticado(String xPdpjCpfUsuarioAutenticado) {
		this.xPdpjCpfUsuarioAutenticado = xPdpjCpfUsuarioAutenticado;
	}

	@Override
	public int hashCode() {
		return Objects.hash(active, creation, erro, id, intimacaoJudicial, numeroProcesso, numeroProtocoloDataPrev,
				numeroProtocoloPdpj, ordem, status, tarefa, tipo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProtocoloIntimacao other = (ProtocoloIntimacao) obj;
		return Objects.equals(active, other.active) && Objects.equals(creation, other.creation)
				&& Objects.equals(erro, other.erro) && Objects.equals(id, other.id)
				&& Objects.equals(intimacaoJudicial, other.intimacaoJudicial)
				&& Objects.equals(numeroProcesso, other.numeroProcesso)
				&& Objects.equals(numeroProtocoloDataPrev, other.numeroProtocoloDataPrev)
				&& Objects.equals(numeroProtocoloPdpj, other.numeroProtocoloPdpj) && Objects.equals(ordem, other.ordem)
				&& status == other.status && Objects.equals(tarefa, other.tarefa) && tipo == other.tipo;
	}

	@Override
	public String toString() {
		return "ProtocoloIntimacao [id=" + id + ", active=" + active + ", creation=" + creation
				+ ", numeroProtocoloDataPrev=" + numeroProtocoloDataPrev + ", ordem=" + ordem + ", numeroProcesso="
				+ numeroProcesso + ", status=" + status + ", numeroProtocoloPdpj=" + numeroProtocoloPdpj + ", tipo="
				+ tipo + ", intimacaoJudicial=" + intimacaoJudicial + ", tarefa=" + tarefa + ", erro=" + erro + "]";
	}

}
