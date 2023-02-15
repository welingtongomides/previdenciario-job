package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "meioPagamentoTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class MeioPagamentoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Short codigo;
	private String nome;

	public MeioPagamentoTO() {
	}

	public MeioPagamentoTO(Short codigo) {
		this.codigo = codigo;
	}

	public Short getCodigo() {
		return this.codigo;
	}

	public void setCodigo(Short codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String toString() {
		return "MeioPagamento (codigo = " + this.codigo + ", nome = " + this.nome + ")";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((codigo == null) ? 0 : codigo.hashCode());
		result = prime * result + ((nome == null) ? 0 : nome.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass()) return false;
		MeioPagamentoTO other = (MeioPagamentoTO) obj;
		if (codigo == null) {
			if (other.codigo != null) return false;
		} else if (!codigo.equals(other.codigo)) return false;
		if (nome == null) {
			if (other.nome != null) return false;
		} else if (!nome.equals(other.nome)) return false;
		return true;
	}

	public String getSiglaMeioPagamento() {
		if (this.getNome() != null) {
			int hifen = this.getNome().indexOf(45);
			return hifen == -1 ? this.getNome() : this.getNome().substring(0, hifen).trim();
		} else {
			return null;
		}
	}

}
