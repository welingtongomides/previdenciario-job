package br.jus.pdpj.previdenciario.models.repositorio;

import java.io.Serializable;

import io.swagger.annotations.ApiModelProperty;

public class DownloadDTO implements Serializable{

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "URL pré-assinada para download do arquivo do repositório S3.")
	private String url;
	
	@ApiModelProperty(value = "MIME type do arquivo, conforme informado no seu upload.", example="application/pdf")
	private String contentType;

	@Override
	public String toString() {
		return "DownloadDTO [url=" + url + ", contentType=" + contentType + "]";
	}
	
	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}
}
