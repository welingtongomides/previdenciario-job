package br.jus.pdpj.previdenciario.models.repositorio;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class MetadadosDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private long length;
	private String contentType;
	@JsonFormat(pattern = "dd/MM/yyyy HH:mm")
	private Date createdTime;
	
	@Override
	public String toString() {
		return "MetadadosDTO [name=" + name + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getCreatedTime() {
		return createdTime;
	}

	public void setCreatedTime(Date createdTime) {
		this.createdTime = createdTime;
	}

	public long getLength() {
		return length;
	}

	public void setLength(long length) {
		this.length = length;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}
}
