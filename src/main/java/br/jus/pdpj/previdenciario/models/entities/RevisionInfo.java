package br.jus.pdpj.previdenciario.models.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.envers.DefaultRevisionEntity;
import org.hibernate.envers.RevisionEntity;

import br.jus.pdpj.previdenciario.listeners.EnversListener;

/**
 * @deprecated
 * @author murillo.marinho
 *
 */
@Entity
@RevisionEntity(EnversListener.class)
@Table(name = "revinfo", schema = "previdenciario")
public class RevisionInfo extends DefaultRevisionEntity {

	private static final long serialVersionUID = 1L;

	private String username;

	private String ip;

	private String useragent;

	private String cpfoperador;

	public RevisionInfo() {
	}

	public RevisionInfo(String username, String ip, String useragent, String cpfoperador) {
		super();
		this.username = username;
		this.ip = ip;
		this.useragent = useragent;
		this.cpfoperador = cpfoperador;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getUseragent() {
		return useragent;
	}

	public void setUseragent(String useragent) {
		this.useragent = useragent;
	}

	public String getCpfoperador() {
		return cpfoperador;
	}

	public void setCpfoperador(String cpfoperador) {
		this.cpfoperador = cpfoperador;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((cpfoperador == null) ? 0 : cpfoperador.hashCode());
		result = prime * result + ((ip == null) ? 0 : ip.hashCode());
		result = prime * result + ((useragent == null) ? 0 : useragent.hashCode());
		result = prime * result + ((username == null) ? 0 : username.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		RevisionInfo other = (RevisionInfo) obj;
		if (cpfoperador == null) {
			if (other.cpfoperador != null)
				return false;
		} else if (!cpfoperador.equals(other.cpfoperador))
			return false;
		if (ip == null) {
			if (other.ip != null)
				return false;
		} else if (!ip.equals(other.ip))
			return false;
		if (useragent == null) {
			if (other.useragent != null)
				return false;
		} else if (!useragent.equals(other.useragent))
			return false;
		if (username == null) {
			if (other.username != null)
				return false;
		} else if (!username.equals(other.username))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "RevisionInfo [username=" + username + ", ip=" + ip + ", useragent=" + useragent + ", cpfoperador="
				+ cpfoperador + "]";
	}

}
