package br.jus.pdpj.previdenciario.models;

import java.io.Serializable;
import java.util.Objects;

import io.swagger.annotations.ApiModelProperty;

/**
 * 
 * @author Murillo Pontes
 *
 */
public class Erro implements Serializable {

	@ApiModelProperty(example = "true", value = "status response")
	private Boolean status;
	@ApiModelProperty(value = "status code")
	private Integer codigo;
	@ApiModelProperty(value = "mensagem")
	private String mensagem;

	public Erro(Integer codigo, String mensagem) {
		this.status = true;
		this.codigo = codigo;
		this.mensagem = mensagem;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Erro erro = (Erro) o;
		return Objects.equals(status, erro.status) && Objects.equals(codigo, erro.codigo)
				&& Objects.equals(mensagem, erro.mensagem);
	}

	@Override
	public int hashCode() {
		return Objects.hash(status, codigo, mensagem);
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}
}
