package br.jus.pdpj.previdenciario.models.dtos.output;

import java.util.Date;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;

@ApiModel(description = "Sentença judicial Download")
@Validated
public class DownloadSentencaJudicial {

//	@JsonProperty("id")
//	private Integer id;

	@JsonProperty("dataRequisicao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", locale = "pt-BR", timezone = "Brazil/East")
	private Date dataRequisicao;

	@JsonProperty("protocoloRequisicao")
	private String protocoloRequisicao;

	@JsonProperty("urlDownload")
	private String urlDownload;

	@JsonProperty("md5")
	private String md5;

	@JsonProperty("mimetype")
	private String mimetype;

	@JsonProperty("assinatura")
	private String assinatura;

	@JsonProperty("nomeAssinatura")
	private String nomeAssinatura;

	@JsonProperty("certChain")
	private String certChain;

	@JsonProperty("dataAssinatura")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", locale = "pt-BR", timezone = "Brazil/East")
	private Date dataAssinatura;

	public Date getDataRequisicao() {
		return dataRequisicao;
	}

	public void setDataRequisicao(Date dataRequisicao) {
		this.dataRequisicao = dataRequisicao;
	}

	public String getProtocoloRequisicao() {
		return protocoloRequisicao;
	}

	public void setProtocoloRequisicao(String protocoloRequisicao) {
		this.protocoloRequisicao = protocoloRequisicao;
	}

	public String getUrlDownload() {
		return urlDownload;
	}

	public void setUrlDownload(String urlDownload) {
		this.urlDownload = urlDownload;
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

//	public Integer getId() {
//		return id;
//	}
//
//	public void setId(Integer id) {
//		this.id = id;
//	}

}
