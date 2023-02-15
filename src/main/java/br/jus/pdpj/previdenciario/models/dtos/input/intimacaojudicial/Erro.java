package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Informações de erro de validação de dados.
 */
@ApiModel(description = "Informações de erro de validação de dados.")
@Validated
public class Erro {

	/**
	 * Código do erro de validação.
	 */
	public enum CodigoEnum {
		VALOR_NAO_INFORMADO("VALOR_NAO_INFORMADO"),

		VALOR_INVALIDO("VALOR_INVALIDO"),

		ERRO_INTERNO("ERRO_INTERNO"),

		DADO_NAO_ENCONTRADO("DADO_NAO_ENCONTRADO");

		private String value;

		CodigoEnum(String value) {
			this.value = value;
		}

		@Override
		@JsonValue
		public String toString() {
			return String.valueOf(value);
		}

		@JsonCreator
		public static CodigoEnum fromValue(String text) {
			for (CodigoEnum b : CodigoEnum.values()) {
				if (String.valueOf(b.value).equals(text)) {
					return b;
				}
			}
			return null;
		}
	}

	@JsonProperty("codigo")
	private CodigoEnum codigo = null;

	@JsonProperty("mensagem")
	private String mensagem = null;

	public Erro codigo(CodigoEnum codigo) {
		this.codigo = codigo;
		return this;
	}

	/**
	 * Código do erro de validação.
	 * 
	 * @return codigo
	 **/
	@ApiModelProperty(example = "VALOR_INVALIDO", required = true, value = "Código do erro de validação.")
	@NotNull
	public CodigoEnum getCodigo() {
		return codigo;
	}

	public void setCodigo(CodigoEnum codigo) {
		this.codigo = codigo;
	}

	public Erro mensagem(String mensagem) {
		this.mensagem = mensagem;
		return this;
	}

	/**
	 * Mensagem do erro de validação.
	 * 
	 * @return mensagem
	 **/
	@ApiModelProperty(example = "O valor '11122233300' é inválido para o atributo 'processo.titular.cpf'", value = "Mensagem do erro de validação.")
	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Erro erro = (Erro) o;
		return Objects.equals(this.codigo, erro.codigo) && Objects.equals(this.mensagem, erro.mensagem);
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo, mensagem);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Erro {\n");
		sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
		sb.append("    mensagem: ").append(toIndentedString(mensagem)).append("\n");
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
