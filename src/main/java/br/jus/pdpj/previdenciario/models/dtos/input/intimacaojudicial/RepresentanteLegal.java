package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.annotations.ConditionalRepresentanteLegal;
import br.jus.pdpj.previdenciario.annotations.CpfCnpjValido;
import br.jus.pdpj.previdenciario.enums.TipoEnum;
import br.jus.pdpj.previdenciario.enums.TipoRepresentacaoEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Representante legal do processo judicial
 */
@ApiModel(description = "Representante legal do processo judicial")
@Validated
//@Conditional(selected = "cpf", required = {"nome", "tipoRepresentacao", "dataInicioRepresentacao"})
//@Conditional(selected = "nome", required = {"cpf", "tipoRepresentacao", "dataInicioRepresentacao"})
//@Conditional(selected = "tipoRepresentacao", conditionalValue="REPRESENTANTE_LEGAL", required={"tipo"},
//			 message = "Para REPRESENTANTE_LEGAL, é necessário informar o tipo de representante.")
//@Conditional(selected = "dataInicioRepresentacao", required = {"nome", "cpf", "tipoRepresentacao"})
@ConditionalRepresentanteLegal
public class RepresentanteLegal {
	
	@JsonProperty("cpf")
	@CpfCnpjValido(error="CPF invalido: ${validatedValue}.", type="CPF")	
	private String cpf;

	@JsonProperty("nome")
	private String nome;
	
	@JsonProperty("tipo")
	private TipoEnum tipo;
	
	@JsonProperty("tipoRepresentacao")
	private TipoRepresentacaoEnum tipoRepresentacao;

	@JsonProperty("dataInicioRepresentacao")	
	private Date dataInicioRepresentacao;
	
//	/**
//	 * Tipo do representante legal
//	 */
//	public enum TipoEnum {
//		TUTOR("TUTOR"),
//
//		CURADOR("CURADOR"),
//
//		TUTOR_NATO("TUTOR_NATO"),
//
//		TERMO_DE_GUARDA("TERMO_DE_GUARDA"),
//
//		ADMINISTRADOR_PROVISORIO("ADMINISTRADOR_PROVISORIO");
//
//		private String value;
//
//		TipoEnum(String value) {
//			this.value = value;
//		}
//
//		@Override
//		@JsonValue
//		public String toString() {
//			return String.valueOf(value);
//		}
//
//		@JsonCreator
//		public static TipoEnum fromValue(String text) {
//			for (TipoEnum b : TipoEnum.values()) {
//				if (String.valueOf(b.value).equals(text)) {
//					return b;
//				}
//			}
//			return null;
//		}
//	}

//	/**
//	 * Tipo da representação do representante legal
//	 */
//	public enum TipoRepresentacaoEnum {
//		REPRESENTANTE_LEGAL("REPRESENTANTE_LEGAL"),
//
//		PROCURADOR("PROCURADOR");
//
//		private String value;
//
//		TipoRepresentacaoEnum(String value) {
//			this.value = value;
//		}
//
//		@Override
//		@JsonValue
//		public String toString() {
//			return String.valueOf(value);
//		}
//
//		@JsonCreator
//		public static TipoRepresentacaoEnum fromValue(String text) {
//			for (TipoRepresentacaoEnum b : TipoRepresentacaoEnum.values()) {
//				if (String.valueOf(b.value).equals(text)) {
//					return b;
//				}
//			}
//			return null;
//		}
//	}

	

	public RepresentanteLegal cpf(String cpf) {
		this.cpf = cpf;
		return this;
	}

	/**
	 * CPF do representante legal da ação judicial.
	 * 
	 * @return cpf
	 **/
	@ApiModelProperty(example = "06275236760", value = "CPF da pessoa física titular da ação.")
	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public RepresentanteLegal nome(String nome) {
		this.nome = nome;
		return this;
	}

	/**
	 * Nome do representante legal da ação judicial.
	 * 
	 * @return nome
	 **/
	@ApiModelProperty(example = "IRENE MANOEL CINTRA", value = "Nome do representante legal da ação judicial.")
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public RepresentanteLegal tipo(TipoEnum tipo) {
		this.tipo = tipo;
		return this;
	}

	/**
	 * Tipo do representante legal
	 * 
	 * @return tipo
	 **/
	@ApiModelProperty(example = "TUTOR", value = "Tipo do representante legal")
	public TipoEnum getTipo() {
		return tipo;
	}

	public void setTipo(TipoEnum tipo) {
		this.tipo = tipo;
	}

	public RepresentanteLegal tipoRepresentacao(TipoRepresentacaoEnum tipoRepresentacao) {
		this.tipoRepresentacao = tipoRepresentacao;
		return this;
	}

	/**
	 * Tipo da representação do representante legal
	 * 
	 * @return tipoRepresentacao
	 **/
	@ApiModelProperty(example = "REPRESENTANTE_LEGAL", value = "Tipo da representação do representante legal")
	public TipoRepresentacaoEnum getTipoRepresentacao() {
		return tipoRepresentacao;
	}

	public void setTipoRepresentacao(TipoRepresentacaoEnum tipoRepresentacao) {
		this.tipoRepresentacao = tipoRepresentacao;
	}

	public RepresentanteLegal dataInicioRepresentacao(Date dataInicioRepresentacao) {
		this.dataInicioRepresentacao = dataInicioRepresentacao;
		return this;
	}

	/**
	 * Data de inicio da representação do representante legal em formato ISO 8601
	 * 
	 * @return dataInicioRepresentacao
	 **/
	@ApiModelProperty(example = "2022-01-05T19:41:36.329Z", value = "Data de inicio da representação do representante legal em formato ISO 8601")
	@Valid
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	public Date getDataInicioRepresentacao() {
		return dataInicioRepresentacao;
	}

	public void setDataInicioRepresentacao(Date dataInicioRepresentacao) {
		this.dataInicioRepresentacao = dataInicioRepresentacao;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RepresentanteLegal representanteLegal = (RepresentanteLegal) o;
		return Objects.equals(this.cpf, representanteLegal.cpf) && Objects.equals(this.nome, representanteLegal.nome)
				&& Objects.equals(this.tipo, representanteLegal.tipo)
				&& Objects.equals(this.tipoRepresentacao, representanteLegal.tipoRepresentacao)
				&& Objects.equals(this.dataInicioRepresentacao, representanteLegal.dataInicioRepresentacao);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cpf, nome, tipo, tipoRepresentacao, dataInicioRepresentacao);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RepresentanteLegal {\n");
		sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
		sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
		sb.append("    tipo: ").append(toIndentedString(tipo)).append("\n");
		sb.append("    tipoRepresentacao: ").append(toIndentedString(tipoRepresentacao)).append("\n");
		sb.append("    dataInicioRepresentacao: ").append(toIndentedString(dataInicioRepresentacao)).append("\n");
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
