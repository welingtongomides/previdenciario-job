package br.jus.pdpj.previdenciario.models;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.jus.pdpj.previdenciario.enums.StatusProtocoloIntimacao;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.IntimacaoJudicial;
import io.swagger.annotations.ApiModelProperty;

public class IntimacaoOutput {

	@ApiModelProperty(name = "id", value = "ID intimação judicial", example = "14851")
	private Long id;

	@ApiModelProperty(name = "dataCriacao", value = "Data de criação", example = "2022-01-01T00:00:00.001Z")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataCriacao;

	@ApiModelProperty(name = "numeroProtocoloPDPJ", value = "Nº do Protocolo PDPJ.", example = "f5135682-3597-4fde-8a69-49e632210fce")
	private String numeroProtocoloPdpj;
	
	@ApiModelProperty(name = "numeroProtocoloDataPrev", value = "Nº do Protocolo PDPJ.", example = "fcbeb85a-2010-4c63-80af-eda10c3eb7f4")
	private String numeroProtocoloDataPrev;

	@ApiModelProperty(name = "numeroProcesso", value = "Nº do Processo", example = "0016023-47.2019.4.03.1153")
	private String numeroProcesso;

	@ApiModelProperty(name = "cpf", value = "Nº do CPF.", example = "94765559229")
	private String cpf;

	@ApiModelProperty(name = "nome", value = "Nome", example = "Maria da Silva")
	private String nome;

	@ApiModelProperty(name = "cnpj", value = "Nº do CNPJ.", example = "28752775000265")
	private String cnpj;

	@ApiModelProperty(name = "nomeFantasia", value = "Nome Fantasia", example = "Industrias ACME")
	private String nomeFantasia;

//	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY,mappedBy="protocoloIntimacao")	
//	@JsonManagedReference
//	private List<ProtocoloIntimacao> protocolos;

//	public List<ProtocoloIntimacao> getProtocolos() {
//		return protocolos;
//	}
//
//	public void seProtocolos(List<ProtocoloIntimacao> protocolos) {
//		this.protocolos = protocolos;
//	}

	@ApiModelProperty(name = "status", value = "Eviada", example = "Enviada")
	private StatusProtocoloIntimacao status;

	public IntimacaoOutput() {

	}

	public IntimacaoOutput(Long id, Date dataCriacao, String numeroProtocolo, String numeroProcesso, String cpf,
			String nome, String cnpj, String nomeFantasia, StatusProtocoloIntimacao status) {
		super();
		this.id = id;
		this.dataCriacao = dataCriacao;
//		this.numeroProtocolo = numeroProtocolo;
		this.numeroProcesso = numeroProcesso;
		this.cpf = cpf;
		this.nome = nome;
		this.cnpj = cnpj;
		this.nomeFantasia = nomeFantasia;
		this.status = status;
	}

	public IntimacaoOutput(IntimacaoJudicial intimacaoJudicial) {
		super();
		this.id = intimacaoJudicial.getId();
		this.dataCriacao = intimacaoJudicial.getCreation();
		
//		if (intimacaoJudicial.getProtocoloAtivo()!=null) {
//			this.status = intimacaoJudicial.getProtocoloAtivo().getStatus();
////			this.numeroProtocolo = intimacaoJudicial.getProtocoloAtivo().getNumeroProtocoloDataPrev();
//			this.numeroProcesso = intimacaoJudicial.getProtocoloAtivo().getNumeroProcesso();
////			this.numeroProtocolo = intimacaoJudicial.getProtocoloAtivo().getNumeroProtocoloDataPrev();
//			this.numeroProcesso = intimacaoJudicial.getProtocoloAtivo().getNumeroProcesso();			
//		}
		
		// this.listaProtocoloIntimacao =
		// intimacaoJudicial.getListaProtocoloIntimacao();
		this.cpf = intimacaoJudicial.getDadosIntimacao().getProcesso().getTitular().getCpf();
		this.nome = intimacaoJudicial.getDadosIntimacao().getProcesso().getTitular().getNome();
		this.cnpj = intimacaoJudicial.getDadosIntimacao().getProcesso().getTitular().getCnpj();
		this.nomeFantasia = intimacaoJudicial.getDadosIntimacao().getProcesso().getTitular().getNomeFantasia();
		//this.protocolos = intimacaoJudicial.getProtocolos();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
	
	public String getNumeroProtocoloPdpj() {
		return numeroProtocoloPdpj;
	}

	public void setNumeroProtocoloPdpj(String numeroProtocoloPdpj) {
		this.numeroProtocoloPdpj = numeroProtocoloPdpj;
	}

	public String getNumeroProtocoloDataPrev() {
		return numeroProtocoloDataPrev;
	}

	public void setNumeroProtocoloDataPrev(String numeroProtocoloDataPrev) {
		this.numeroProtocoloDataPrev = numeroProtocoloDataPrev;
	}

	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getNomeFantasia() {
		return nomeFantasia;
	}

	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public StatusProtocoloIntimacao getStatus() {
		
		return status;
	}

	public void setStatus(StatusProtocoloIntimacao status) {
		this.status = status;
	}

}
