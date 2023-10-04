package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * IndicadorTO
 */
@Validated

public class IndicadorTO extends DadosConsultaTO {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("codigo")
	private Integer codigo = null;

	@JsonProperty("sigla")
	private String sigla = null;

	@JsonProperty("descricao")
	private String descricao = null;

	public IndicadorTO codigo(Integer codigo) {
		this.codigo = codigo;
		return this;
	}

	/**
	 * Get codigo
	 * 
	 * @return codigo
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public IndicadorTO sigla(String sigla) {
		this.sigla = sigla;
		return this;
	}

	/**
	 * Get sigla
	 * 
	 * @return sigla
	 **/
	@ApiModelProperty(value = "")

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public IndicadorTO descricao(String descricao) {
		this.descricao = descricao;
		return this;
	}

	/**
	 * Get descricao
	 * 
	 * @return descricao
	 **/
	@ApiModelProperty(value = "")

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		IndicadorTO indicadorTO = (IndicadorTO) o;
		return Objects.equals(this.codigo, indicadorTO.codigo) && Objects.equals(this.sigla, indicadorTO.sigla)
				&& Objects.equals(this.descricao, indicadorTO.descricao);
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo, sigla, descricao);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class IndicadorTO {\n");

		sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
		sb.append("    sigla: ").append(toIndentedString(sigla)).append("\n");
		sb.append("    descricao: ").append(toIndentedString(descricao)).append("\n");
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
