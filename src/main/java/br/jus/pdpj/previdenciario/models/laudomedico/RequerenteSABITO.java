package br.jus.pdpj.previdenciario.models.laudomedico;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RequerenteSABITO
 */
@Validated
@Deprecated
public class RequerenteSABITO {
	
	@JsonProperty("nmRequerente")
	private String nmRequerente = null;

	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd/MM/yyyy", 
			  locale="pt-BR", timezone="Brazil/East")
	@JsonProperty("dtNascimento")
	private Date dtNascimento = null;

	@JsonProperty("sexo")
	private String sexo = null;

	@JsonProperty("nuIdentidade")
	private String nuIdentidade = null;

	@JsonProperty("ocupacao")
	private String ocupacao = null;

	public RequerenteSABITO nmRequerente(String nmRequerente) {
		this.nmRequerente = nmRequerente;
		return this;
	}

	/**
	 * Get nmRequerente
	 * 
	 * @return nmRequerente
	 **/
	@ApiModelProperty(value =  "")

	public String getNmRequerente() {
		return nmRequerente;
	}

	public void setNmRequerente(String nmRequerente) {
		this.nmRequerente = nmRequerente;
	}

	public RequerenteSABITO dtNascimento(Date dtNascimento) {
		this.dtNascimento = dtNascimento;
		return this;
	}

	/**
	 * Get dtNascimento
	 * 
	 * @return dtNascimento
	 **/
	@ApiModelProperty(value =  "")

	@Valid

	public Date getDtNascimento() {
		return dtNascimento;
	}

	public void setDtNascimento(Date dtNascimento) {
		this.dtNascimento = dtNascimento;
	}

	public RequerenteSABITO sexo(String sexo) {
		this.sexo = sexo;
		return this;
	}

	/**
	 * Get sexo
	 * 
	 * @return sexo
	 **/
	@ApiModelProperty(value =  "")

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public RequerenteSABITO nuIdentidade(String nuIdentidade) {
		this.nuIdentidade = nuIdentidade;
		return this;
	}

	/**
	 * Get nuIdentidade
	 * 
	 * @return nuIdentidade
	 **/
	@ApiModelProperty(value =  "")

	public String getNuIdentidade() {
		return nuIdentidade;
	}

	public void setNuIdentidade(String nuIdentidade) {
		this.nuIdentidade = nuIdentidade;
	}

	public RequerenteSABITO ocupacao(String ocupacao) {
		this.ocupacao = ocupacao;
		return this;
	}

	/**
	 * Get ocupacao
	 * 
	 * @return ocupacao
	 **/
	@ApiModelProperty(value =  "")

	public String getOcupacao() {
		return ocupacao;
	}

	public void setOcupacao(String ocupacao) {
		this.ocupacao = ocupacao;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RequerenteSABITO requerenteSABITO = (RequerenteSABITO) o;
		return Objects.equals(this.nmRequerente, requerenteSABITO.nmRequerente)
				&& Objects.equals(this.dtNascimento, requerenteSABITO.dtNascimento)
				&& Objects.equals(this.sexo, requerenteSABITO.sexo)
				&& Objects.equals(this.nuIdentidade, requerenteSABITO.nuIdentidade)
				&& Objects.equals(this.ocupacao, requerenteSABITO.ocupacao);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nmRequerente, dtNascimento, sexo, nuIdentidade, ocupacao);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RequerenteSABITO {\n");

		sb.append("    nmRequerente: ").append(toIndentedString(nmRequerente)).append("\n");
		sb.append("    dtNascimento: ").append(toIndentedString(dtNascimento)).append("\n");
		sb.append("    sexo: ").append(toIndentedString(sexo)).append("\n");
		sb.append("    nuIdentidade: ").append(toIndentedString(nuIdentidade)).append("\n");
		sb.append("    ocupacao: ").append(toIndentedString(ocupacao)).append("\n");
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
