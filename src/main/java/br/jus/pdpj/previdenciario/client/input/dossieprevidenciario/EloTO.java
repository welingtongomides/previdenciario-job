package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * EloTO
 */
@Validated

public class EloTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("nitPrincipal")
	private Long nitPrincipal = null;

	@JsonProperty("nitSecundario")
	private Long nitSecundario = null;

	@JsonProperty("dataFormacao")
	private String dataFormacao = null;

	@JsonProperty("idTipoElo")
	private Integer idTipoElo = null;

	@JsonProperty("descricaoFonteOrigem")
	private String descricaoFonteOrigem = null;

	@JsonProperty("nitPrincipalFormatado")
	private String nitPrincipalFormatado = null;

	@JsonProperty("nitSecundarioFormatado")
	private String nitSecundarioFormatado = null;

	public EloTO nitPrincipal(Long nitPrincipal) {
		this.nitPrincipal = nitPrincipal;
		return this;
	}

	/**
	 * Get nitPrincipal
	 * 
	 * @return nitPrincipal
	 **/
	@ApiModelProperty(value = "")

	public Long getNitPrincipal() {
		return nitPrincipal;
	}

	public void setNitPrincipal(Long nitPrincipal) {
		this.nitPrincipal = nitPrincipal;
	}

	public EloTO nitSecundario(Long nitSecundario) {
		this.nitSecundario = nitSecundario;
		return this;
	}

	/**
	 * Get nitSecundario
	 * 
	 * @return nitSecundario
	 **/
	@ApiModelProperty(value = "")

	public Long getNitSecundario() {
		return nitSecundario;
	}

	public void setNitSecundario(Long nitSecundario) {
		this.nitSecundario = nitSecundario;
	}

	public EloTO dataFormacao(String dataFormacao) {
		this.dataFormacao = dataFormacao;
		return this;
	}

	/**
	 * Get dataFormacao
	 * 
	 * @return dataFormacao
	 **/
	@ApiModelProperty(value = "")

	public String getDataFormacao() {
		return dataFormacao;
	}

	public void setDataFormacao(String dataFormacao) {
		this.dataFormacao = dataFormacao;
	}

	public EloTO idTipoElo(Integer idTipoElo) {
		this.idTipoElo = idTipoElo;
		return this;
	}

	/**
	 * Get idTipoElo
	 * 
	 * @return idTipoElo
	 **/
	@ApiModelProperty(value = "")

	public Integer getIdTipoElo() {
		return idTipoElo;
	}

	public void setIdTipoElo(Integer idTipoElo) {
		this.idTipoElo = idTipoElo;
	}

	public EloTO descricaoFonteOrigem(String descricaoFonteOrigem) {
		this.descricaoFonteOrigem = descricaoFonteOrigem;
		return this;
	}

	/**
	 * Get descricaoFonteOrigem
	 * 
	 * @return descricaoFonteOrigem
	 **/
	@ApiModelProperty(value = "")

	public String getDescricaoFonteOrigem() {
		return descricaoFonteOrigem;
	}

	public void setDescricaoFonteOrigem(String descricaoFonteOrigem) {
		this.descricaoFonteOrigem = descricaoFonteOrigem;
	}

	public EloTO nitPrincipalFormatado(String nitPrincipalFormatado) {
		this.nitPrincipalFormatado = nitPrincipalFormatado;
		return this;
	}

	/**
	 * Get nitPrincipalFormatado
	 * 
	 * @return nitPrincipalFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getNitPrincipalFormatado() {
		return nitPrincipalFormatado;
	}

	public void setNitPrincipalFormatado(String nitPrincipalFormatado) {
		this.nitPrincipalFormatado = nitPrincipalFormatado;
	}

	public EloTO nitSecundarioFormatado(String nitSecundarioFormatado) {
		this.nitSecundarioFormatado = nitSecundarioFormatado;
		return this;
	}

	/**
	 * Get nitSecundarioFormatado
	 * 
	 * @return nitSecundarioFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getNitSecundarioFormatado() {
		return nitSecundarioFormatado;
	}

	public void setNitSecundarioFormatado(String nitSecundarioFormatado) {
		this.nitSecundarioFormatado = nitSecundarioFormatado;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		EloTO eloTO = (EloTO) o;
		return Objects.equals(this.nitPrincipal, eloTO.nitPrincipal)
				&& Objects.equals(this.nitSecundario, eloTO.nitSecundario)
				&& Objects.equals(this.dataFormacao, eloTO.dataFormacao)
				&& Objects.equals(this.idTipoElo, eloTO.idTipoElo)
				&& Objects.equals(this.descricaoFonteOrigem, eloTO.descricaoFonteOrigem)
				&& Objects.equals(this.nitPrincipalFormatado, eloTO.nitPrincipalFormatado)
				&& Objects.equals(this.nitSecundarioFormatado, eloTO.nitSecundarioFormatado);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nitPrincipal, nitSecundario, dataFormacao, idTipoElo, descricaoFonteOrigem,
				nitPrincipalFormatado, nitSecundarioFormatado);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class EloTO {\n");

		sb.append("    nitPrincipal: ").append(toIndentedString(nitPrincipal)).append("\n");
		sb.append("    nitSecundario: ").append(toIndentedString(nitSecundario)).append("\n");
		sb.append("    dataFormacao: ").append(toIndentedString(dataFormacao)).append("\n");
		sb.append("    idTipoElo: ").append(toIndentedString(idTipoElo)).append("\n");
		sb.append("    descricaoFonteOrigem: ").append(toIndentedString(descricaoFonteOrigem)).append("\n");
		sb.append("    nitPrincipalFormatado: ").append(toIndentedString(nitPrincipalFormatado)).append("\n");
		sb.append("    nitSecundarioFormatado: ").append(toIndentedString(nitSecundarioFormatado)).append("\n");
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
