package br.jus.pdpj.previdenciario.models.pap;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Protocolo retornado pela requerimento do documento do PAP.
 */
@ApiModel(description = "Protocolo retornado pela requerimento do documento do PAP.")
@Validated
public class ProtocoloRequerimento {

	@JsonProperty("protocoloRequerimento")
	private String protocoloRequerimento = null;

	@JsonProperty("data")
	private OffsetDateTime data = null;

	/**
	 * Status do requerimento.
	 */
	public enum StatusEnum {
		RECEBIDO("RECEBIDO"),

		EM_ATENDIMENTO("EM_ATENDIMENTO"),

		CONCLUIDO("CONCLUIDO");

		private String value;

		StatusEnum(String value) {
			this.value = value;
		}

		@Override
		@JsonValue
		public String toString() {
			return String.valueOf(value);
		}

		@JsonCreator
		public static StatusEnum fromValue(String text) {
			for (StatusEnum b : StatusEnum.values()) {
				if (String.valueOf(b.value).equals(text)) {
					return b;
				}
			}
			return null;
		}
	}

	@JsonProperty("status")
	private StatusEnum status = null;

	@JsonProperty("codigoErro")
	private String codigoErro = null;

	@JsonProperty("mensagemErro")
	private String mensagemErro = null;

	public ProtocoloRequerimento protocoloRequerimento(String protocoloRequerimento) {
		this.protocoloRequerimento = protocoloRequerimento;
		return this;
	}

	/**
	 * Número do protocolo do requerimento.
	 * 
	 * @return protocoloRequerimento
	 **/
	@ApiModelProperty(example = "543508905", value = "Número do protocolo do requerimento.")
	public String getProtocoloRequerimento() {
		return protocoloRequerimento;
	}

	public void setProtocoloRequerimento(String protocoloRequerimento) {
		this.protocoloRequerimento = protocoloRequerimento;
	}

	public ProtocoloRequerimento data(OffsetDateTime data) {
		this.data = data;
		return this;
	}

	/**
	 * Data e hora de recebimento do requerimento.
	 * 
	 * @return data
	 **/
	@ApiModelProperty(example = "2020-07-10T16:09:25.860+0000", value = "Data e hora de recebimento do requerimento.")
	@Valid
	public OffsetDateTime getData() {
		return data;
	}

	public void setData(OffsetDateTime data) {
		this.data = data;
	}

	public ProtocoloRequerimento status(StatusEnum status) {
		this.status = status;
		return this;
	}

	/**
	 * Status do requerimento.
	 * 
	 * @return status
	 **/
	@ApiModelProperty(example = "RECEBIDO", value = "Status do requerimento.")
	public StatusEnum getStatus() {
		return status;
	}

	public void setStatus(StatusEnum status) {
		this.status = status;
	}

	public ProtocoloRequerimento codigoErro(String codigoErro) {
		this.codigoErro = codigoErro;
		return this;
	}

	/**
	 * Código de erro
	 * 
	 * @return codigoErro
	 **/
	@ApiModelProperty(example = "FORMATO_REQUERIMENTO_INVALIDO", value = "Código de erro")
	public String getCodigoErro() {
		return codigoErro;
	}

	public void setCodigoErro(String codigoErro) {
		this.codigoErro = codigoErro;
	}

	public ProtocoloRequerimento mensagemErro(String mensagemErro) {
		this.mensagemErro = mensagemErro;
		return this;
	}

	/**
	 * Mesagem de erro
	 * 
	 * @return mensagemErro
	 **/
	@ApiModelProperty(example = "O requerimento deve ser informado no formato JSON válido.", value = "Mesagem de erro")
	public String getMensagemErro() {
		return mensagemErro;
	}

	public void setMensagemErro(String mensagemErro) {
		this.mensagemErro = mensagemErro;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ProtocoloRequerimento protocoloRequerimento = (ProtocoloRequerimento) o;
		return Objects.equals(this.protocoloRequerimento, protocoloRequerimento.protocoloRequerimento)
				&& Objects.equals(this.data, protocoloRequerimento.data)
				&& Objects.equals(this.status, protocoloRequerimento.status)
				&& Objects.equals(this.codigoErro, protocoloRequerimento.codigoErro)
				&& Objects.equals(this.mensagemErro, protocoloRequerimento.mensagemErro);
	}

	@Override
	public int hashCode() {
		return Objects.hash(protocoloRequerimento, data, status, codigoErro, mensagemErro);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProtocoloRequerimento {\n");
		sb.append("    protocoloRequerimento: ").append(toIndentedString(protocoloRequerimento)).append("\n");
		sb.append("    data: ").append(toIndentedString(data)).append("\n");
		sb.append("    status: ").append(toIndentedString(status)).append("\n");
		sb.append("    codigoErro: ").append(toIndentedString(codigoErro)).append("\n");
		sb.append("    mensagemErro: ").append(toIndentedString(mensagemErro)).append("\n");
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
