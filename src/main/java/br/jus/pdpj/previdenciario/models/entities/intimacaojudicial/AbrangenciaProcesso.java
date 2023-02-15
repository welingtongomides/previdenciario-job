package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Abrangência do processo judicial
 */
@Entity
@Table(name = AbrangenciaProcesso.TABLE_NAME, schema = "previdenciario")
public class AbrangenciaProcesso implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "abrangencia_processo";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "codigoForum")
	private Integer codigoForum = null;

	@Column(name = "nomeForum")
	private String nomeForum = null;

	@Column(name = "codigoIBGEMunicipioForum")
	private String codigoIBGEMunicipioForum = null;

	@Column(name = "numeroVara")
	private Integer numeroVara = null;

	@Column(name = "orgaoJulgador")
	private String orgaoJulgador = null;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "processo_judicial_id", referencedColumnName = "id")
	private ProcessoJudicial processoJudicial;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ProcessoJudicial getProcessoJudicial() {
		return processoJudicial;
	}

	public void setProcessoJudicial(ProcessoJudicial processoJudicial) {
		this.processoJudicial = processoJudicial;
	}

	public AbrangenciaProcesso codigoForum(Integer codigoForum) {
		this.codigoForum = codigoForum;
		return this;
	}

	public Integer getCodigoForum() {
		return codigoForum;
	}

	public void setCodigoForum(Integer codigoForum) {
		this.codigoForum = codigoForum;
	}

	public AbrangenciaProcesso nomeForum(String nomeForum) {
		this.nomeForum = nomeForum;
		return this;
	}

	public String getNomeForum() {
		return nomeForum;
	}

	public void setNomeForum(String nomeForum) {
		this.nomeForum = nomeForum;
	}

	public AbrangenciaProcesso codigoIBGEMunicipioForum(String codigoIBGEMunicipioForum) {
		this.codigoIBGEMunicipioForum = codigoIBGEMunicipioForum;
		return this;
	}

	public String getCodigoIBGEMunicipioForum() {
		return codigoIBGEMunicipioForum;
	}

	public void setCodigoIBGEMunicipioForum(String codigoIBGEMunicipioForum) {
		this.codigoIBGEMunicipioForum = codigoIBGEMunicipioForum;
	}

	public AbrangenciaProcesso numeroVara(Integer numeroVara) {
		this.numeroVara = numeroVara;
		return this;
	}

	public Integer getNumeroVara() {
		return numeroVara;
	}

	public void setNumeroVara(Integer numeroVara) {
		this.numeroVara = numeroVara;
	}

	public AbrangenciaProcesso orgaoJulgador(String orgaoJulgador) {
		this.orgaoJulgador = orgaoJulgador;
		return this;
	}

	public String getOrgaoJulgador() {
		return orgaoJulgador;
	}

	public void setOrgaoJulgador(String orgaoJulgador) {
		this.orgaoJulgador = orgaoJulgador;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		AbrangenciaProcesso abrangenciaProcesso = (AbrangenciaProcesso) o;
		return Objects.equals(this.codigoForum, abrangenciaProcesso.codigoForum)
				&& Objects.equals(this.nomeForum, abrangenciaProcesso.nomeForum)
				&& Objects.equals(this.codigoIBGEMunicipioForum, abrangenciaProcesso.codigoIBGEMunicipioForum)
				&& Objects.equals(this.numeroVara, abrangenciaProcesso.numeroVara)
				&& Objects.equals(this.orgaoJulgador, abrangenciaProcesso.orgaoJulgador);
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigoForum, nomeForum, codigoIBGEMunicipioForum, numeroVara, orgaoJulgador);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AbrangenciaProcesso {\n");
		sb.append("    codigoForum: ").append(toIndentedString(codigoForum)).append("\n");
		sb.append("    nomeForum: ").append(toIndentedString(nomeForum)).append("\n");
		sb.append("    codigoIBGEMunicipioForum: ").append(toIndentedString(codigoIBGEMunicipioForum)).append("\n");
		sb.append("    numeroVara: ").append(toIndentedString(numeroVara)).append("\n");
		sb.append("    orgaoJulgador: ").append(toIndentedString(orgaoJulgador)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
