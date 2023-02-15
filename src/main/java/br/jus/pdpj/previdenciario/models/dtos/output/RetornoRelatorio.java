package br.jus.pdpj.previdenciario.models.dtos.output;

import java.util.Date;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;

@ApiModel(description = "Sentença judicial Download")
@Validated
public class RetornoRelatorio {

	@JsonProperty("dataRequisicao")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", 
	locale = "pt-BR", timezone = "Brazil/East")
	private Date dataRequisicao;

	@JsonProperty("protocoloRequisicao")
	private String protocoloRequisicao;

	@JsonProperty("pdfBase64")
	private String pdfBase64;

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

	public String getPdfBase64() {
		return pdfBase64;
	}

	public void setPdfBase64(String pdfBase64) {
		this.pdfBase64 = pdfBase64;
	}
}
