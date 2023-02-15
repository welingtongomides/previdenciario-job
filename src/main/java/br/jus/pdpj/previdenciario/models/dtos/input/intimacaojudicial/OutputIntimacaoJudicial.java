package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.annotations.EnumPattern;
import br.jus.pdpj.previdenciario.enums.OrigemEnum;
import br.jus.pdpj.previdenciario.enums.ServicoEnum;
import br.jus.pdpj.previdenciario.enums.StatusProtocoloIntimacao;
import br.jus.pdpj.previdenciario.models.entities.intimacaojudicial.ProtocoloIntimacao;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Dados para registro da intimação judicial
 */
@ApiModel(description = "Dados para registro da intimação judicial")
@Validated
public class OutputIntimacaoJudicial implements Serializable {

	private static final long serialVersionUID = 1L;

	@JsonProperty("id")
	private Long id;
	
	@JsonProperty("protocoloDataprev")
	private String numeroProtocoloDataprev;
	
	@JsonProperty("protocoloPdpj")
	private String numeroProtocoloPdpj;
	
	@JsonProperty("protocolos")
	private List<ProtocoloIntimacao> protocolos;

	@JsonProperty("status")
	private StatusProtocoloIntimacao status;

	@JsonProperty("urlDownloadSentenca")
	private String urlDownloadSentenca;

//	@JsonProperty("sentencaBase64")
//	private String sentencaBase64;

	@JsonProperty("dataTransitadoJulgado")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataTransitadoJulgado;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date creation;

	@JsonProperty("origem")
	@EnumPattern(enumClass = OrigemEnum.class, error = "A Origem informada é inválida.")
	private OrigemEnum origem;

	@JsonProperty("servico")
	@EnumPattern(enumClass = ServicoEnum.class, error = "O Serviço informado é inválido.")
	private ServicoEnum servico;

	@JsonProperty("processo")
	private ProcessoJudicial processo = null;

	@JsonProperty("beneficio")
	private Beneficio beneficio = null;

	@JsonProperty("tarefa")
	private Tarefa tarefa = null;

	public OutputIntimacaoJudicial() {

	}
	
	@ApiModelProperty(example = "1001", value = "Código de registro sequencial.")
	public Long getId() {
		return id;
	}

	@ApiModelProperty(example = "2b477796-d53a-4f92-b2b8-bd79f6b9de44", value = "Número do protocolo recebido da DATAPREV.")
	public String getNumeroProtocoloDataprev() {
		return numeroProtocoloDataprev;
	}

	public void setNumeroProtocoloDataprev(String numeroProtocoloDataprev) {
		this.numeroProtocoloDataprev = numeroProtocoloDataprev;
	}

	@ApiModelProperty(example = "6cdf7953-44ee-4e7f-bd07-b631d8a2f5d3", value = "Número do protocolo gerado pelo PDPJ.")
	public String getNumeroProtocoloPdpj() {
		return numeroProtocoloPdpj;
	}

	public void setNumeroProtocoloPdpj(String numeroProtocoloPdpj) {
		this.numeroProtocoloPdpj = numeroProtocoloPdpj;
	}

	public List<ProtocoloIntimacao> getProtocolos() {
		return protocolos;
	}

	public void setProtocolos(List<ProtocoloIntimacao> protocolos) {
		this.protocolos = protocolos;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@ApiModelProperty(example = "JUDBAI", value = "Sigla do serviço da intimação judicial.")	
	public ServicoEnum getServico() {
		return servico;
	}

	public void setServico(ServicoEnum servico) {
		this.servico = servico;
	}

	@ApiModelProperty(example = "http://www.exemplo.com.br/arquivo.pdf", value = "Url da sentença.")
	public String getUrlDownloadSentenca() {
		return urlDownloadSentenca;
	}

	public void setUrlDownloadSentenca(String urlDownloadSentenca) {
		this.urlDownloadSentenca = urlDownloadSentenca;
	}

//	@ApiModelProperty(example = "JVBERi0xLjUKJYCBgoMKMSAwIG9iago8PC9GaWx0ZXIvRmxhdGVEZWNvZGUvRmlyc3QgMTQxL04gMjAvTGVuZ3==", value = "Sentença em Base64.")
//	public String getSentencaBase64() {
//		return sentencaBase64;
//	}
//
//	public void setSentencaBase64(String sentencaBase64) {
//		this.sentencaBase64 = sentencaBase64;
//	}
	
	public Date getDataTransitadoJulgado() {
		return dataTransitadoJulgado;
	}

	public void setDataTransitadoJulgado(Date dataTransitadoJulgado) {
		this.dataTransitadoJulgado = dataTransitadoJulgado;
	}

	public Date getCreation() {
		return creation;
	}

	public OrigemEnum getOrigem() {
		return origem;
	}

	public void setOrigem(OrigemEnum origem) {
		this.origem = origem;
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


	public StatusProtocoloIntimacao getStatus() {
		return status;
	}

	public void setStatus(StatusProtocoloIntimacao status) {
		this.status = status;
	}

	public void setCreation(Date creation) {
		this.creation = creation;
	}

	public Tarefa getTarefa() {
		return tarefa;
	}

	public void setTarefa(Tarefa tarefa) {
		this.tarefa = tarefa;
	}

}
