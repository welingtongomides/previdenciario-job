package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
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
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import br.jus.pdpj.previdenciario.enums.OrigemEnum;
import br.jus.pdpj.previdenciario.enums.ServicoEnum;
import br.jus.pdpj.starter.base.BaseEntity;

/**
 * 
 * @author Murillo Pontes
 *
 */
@Entity
@Table(name = IntimacaoJudicial.TABLE_NAME, schema = "previdenciario")
public class IntimacaoJudicial extends BaseEntity<Long> implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final String TABLE_NAME = "intimacao_judicial";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_"
			+ TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	@Column(name = "id")
	private Long id;

	@NotNull
	@Column(name = "xPdpjCpfUsuarioOperado", nullable = false)
	private String xPdpjCpfUsuarioOperado;

	@Column(name = "xPdpjCpfUsuarioAutenticado", nullable = true)
	private String xPdpjCpfUsuarioAutenticado;

	@Column(name = "url_download_sentenca_s3_aws")
	private String urlDownloadSentencaS3Aws;

	@Column(name = "data_transitado_julgado", nullable = false)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataTransitadoJulgado;

	@NotNull
	@Column(name = "active")
	private Boolean active;

	@NotNull
	@Column(name = "creation", nullable = false)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date creation;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "intimacao_judicial_id")
	@JsonManagedReference
	private List<ProtocoloIntimacao> protocolos;

	@OneToOne(mappedBy = "intimacaoJudicial", cascade = CascadeType.ALL)
	@JsonIgnore
	private DadosIntimacao dadosIntimacao;

	@Column(name = "origem")
	@Enumerated(EnumType.STRING)
	private OrigemEnum origem;

	@Column(name = "servico")
	@Enumerated(EnumType.STRING)
	private ServicoEnum servico;

	@Column(name = "md5", nullable = false)
	private String md5;

	@Column(name = "mimetype", nullable = false)
	private String mimetype;

	@Column(name = "assinatura", nullable = false)
	private String assinatura;

	@Column(name = "nomeAssinatura", nullable = false)
	private String nomeAssinatura;

	@Column(name = "certChain", nullable = false)
	private String certChain;

	@Column(name = "dataAssinatura", nullable = false)
	private Date dataAssinatura;

//	@OneToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "id", updatable = false)
//	private Sentenca sentenca;

	public IntimacaoJudicial() {
		super();
	}

	public IntimacaoJudicial(Long id, @NotNull String xPdpjCpfUsuarioOperado, Date dataTransitadoJulgado,
			@NotNull Boolean active, @NotNull Date creation, List<ProtocoloIntimacao> protocolos,
			DadosIntimacao dadosIntimacao, OrigemEnum origem, ServicoEnum servico, String urlDownloadSentencaS3Aws) {
		super();
		this.id = id;
		this.xPdpjCpfUsuarioOperado = xPdpjCpfUsuarioOperado;
		 
		this.dataTransitadoJulgado = dataTransitadoJulgado;
		this.active = active;
		this.creation = creation;
		this.protocolos = protocolos;
		this.dadosIntimacao = dadosIntimacao;
		this.origem = origem;
		this.servico = servico;
		this.urlDownloadSentencaS3Aws = urlDownloadSentencaS3Aws;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getxPdpjCpfUsuarioOperado() {
		return xPdpjCpfUsuarioOperado;
	}

	public void setxPdpjCpfUsuarioOperado(String xPdpjCpfUsuarioOperado) {
		this.xPdpjCpfUsuarioOperado = xPdpjCpfUsuarioOperado;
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

	public List<ProtocoloIntimacao> getProtocolos() {
		return protocolos;
	}

	public void setProtocolos(List<ProtocoloIntimacao> protocolos) {
		this.protocolos = protocolos;
	}

	public void addProtocoloIntimacao(ProtocoloIntimacao protocoloIntimacao) {
		if (protocolos == null) {
			protocolos = new ArrayList<ProtocoloIntimacao>();
		}
//		protocoloIntimacao.setIntimacaoJudicial(this);
		protocolos.add(protocoloIntimacao);
	}

	public DadosIntimacao getDadosIntimacao() {
		return dadosIntimacao;
	}

	public void setDadosIntimacao(DadosIntimacao dadosIntimacao) {
		this.dadosIntimacao = dadosIntimacao;
	}

	public Date getDataTransitadoJulgado() {
		return dataTransitadoJulgado;
	}

	public void setDataTransitadoJulgado(Date dataTransitadoJulgado) {
		this.dataTransitadoJulgado = dataTransitadoJulgado;
	}

	/* Retorna o ultimo protocolo criado para a Intimação */
	public ProtocoloIntimacao getProtocoloAtivo() {

		if (this.getProtocolos().stream().count() > 1) {

			ProtocoloIntimacao last = this.getProtocolos().stream()
					.sorted(Comparator.comparing(ProtocoloIntimacao::getId).reversed()).findFirst().get();

			return last;

		}
		return null;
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

	public String getMd5() {
		return md5;
	}

	public void setMd5(String md5) {
		this.md5 = md5;
	}

	public String getMimetype() {
		return mimetype;
	}

	public void setMimetype(String mimetype) {
		this.mimetype = mimetype;
	}

	public String getAssinatura() {
		return assinatura;
	}

	public void setAssinatura(String assinatura) {
		this.assinatura = assinatura;
	}

	public String getNomeAssinatura() {
		return nomeAssinatura;
	}

	public void setNomeAssinatura(String nomeAssinatura) {
		this.nomeAssinatura = nomeAssinatura;
	}

	public String getCertChain() {
		return certChain;
	}

	public void setCertChain(String certChain) {
		this.certChain = certChain;
	}

	public Date getDataAssinatura() {
		return dataAssinatura;
	}

	public void setDataAssinatura(Date dataAssinatura) {
		this.dataAssinatura = dataAssinatura;
	}

	public String getUrlDownloadSentencaS3Aws() {
		return urlDownloadSentencaS3Aws;
	}

	public void setUrlDownloadSentencaS3Aws(String urlDownloadSentencaS3Aws) {
		this.urlDownloadSentencaS3Aws = urlDownloadSentencaS3Aws;
	}

	public String getxPdpjCpfUsuarioAutenticado() {
		return xPdpjCpfUsuarioAutenticado;
	}

	public void setxPdpjCpfUsuarioAutenticado(String xPdpjCpfUsuarioAutenticado) {
		this.xPdpjCpfUsuarioAutenticado = xPdpjCpfUsuarioAutenticado;
	}

	@Override
	public int hashCode() {
		return Objects.hash(active, creation, dadosIntimacao, dataTransitadoJulgado, id, protocolos, origem, servico,
				xPdpjCpfUsuarioOperado);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		IntimacaoJudicial other = (IntimacaoJudicial) obj;
		return Objects.equals(active, other.active) && Objects.equals(creation, other.creation)
				&& Objects.equals(dadosIntimacao, other.dadosIntimacao)
				&& Objects.equals(dataTransitadoJulgado, other.dataTransitadoJulgado) && Objects.equals(id, other.id)
				&& Objects.equals(protocolos, other.protocolos) && origem == other.origem
				&& Objects.equals(servico, other.servico)
				&& Objects.equals(xPdpjCpfUsuarioOperado, other.xPdpjCpfUsuarioOperado);
	}

	@Override
	public String toString() {
		return "IntimacaoJudicial [id=" + id + ", xPdpjCpfUsuarioOperado=" + xPdpjCpfUsuarioOperado
				+ ", dataTransitadoJulgado=" + dataTransitadoJulgado + ", active=" + active + ", creation=" + creation
				+ ", protocolos=" + protocolos + ", dadosIntimacao=" + dadosIntimacao + ", origem=" + origem
				+ ", servico=" + servico + "]";
	}

}
