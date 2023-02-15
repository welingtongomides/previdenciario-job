package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Objects;

import javax.validation.constraints.Max;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Abrangência do processo judicial
 */
@ApiModel(description = "Abrangência do processo judicial")
public class AbrangenciaProcesso {

	@JsonProperty("codigoForum")		
	private Integer codigoForum = null;

	@JsonProperty("nomeForum")	
	private String nomeForum = null;

	@JsonProperty("codigoIBGEMunicipioForum")
	private String codigoIBGEMunicipioForum = null;

	@JsonProperty("numeroVara")
	private Integer numeroVara = null;

	@JsonProperty("orgaoJulgador")
	private String orgaoJulgador = null;

	public AbrangenciaProcesso codigoForum(Integer codigoForum) {
		this.codigoForum = codigoForum;
		return this;
	}

	/**
	 * Código do fórum de origem da sentença.
	 * 
	 * @return codigoForum
	 **/
	@ApiModelProperty(example = "6301", value = "Código do fórum de origem da sentença.")
	@Max(value = 9999,  message = "O Código do Forum não pode ter mais que 4 dígitos")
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

	/**
	 * Nome do fórum de origem da sentença.
	 * 
	 * @return nomeForum
	 **/
	@ApiModelProperty(example = "JEF CÍVEL DE SÃO PAULO", value = "Nome do fórum de origem da sentença.")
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

	/**
	 * Código do IBGE do município do município de origem da sentença.
	 * 
	 * @return codigoIBGEMunicipioForum
	 **/
	@ApiModelProperty(example = "2301703", value = "Código do IBGE do município do município de origem da sentença.")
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

	/**
	 * Identifica o número da vara
	 * 
	 * @return numeroVara
	 **/
	@ApiModelProperty(example = "8", value = "Identifica o número da vara")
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

	/**
	 * Órgão julgador do processo judicial em que protocola a sentença.
	 * 
	 * @return orgaoJulgador
	 **/
	@ApiModelProperty(example = "8ª VARA GABINETE", value = "Órgão julgador do processo judicial em que protocola a sentença.")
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
