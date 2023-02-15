package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Date;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "Protocolo de recebimento do cumprimento da intimação judicial pelo INSS")
@Validated
public class ProtocoloRecebimentoIntimacaoPDPJ {

	@JsonProperty("dataRecebimento")
	private Date dataRecebimento = null;

	@JsonProperty("numeroProtocoloRecebimento")
	private String numeroProtocoloRecebimento = null;

	@JsonProperty("status")
	private StatusEnum status = null;

	public enum StatusEnum {

		RECEBIDA("RECEBIDA_COM_SUCESSO"),

		RESPONDIDA_COM_JUSTIFICATIVA("RESPONDIDA_COM_JUSTIFICATIVA");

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

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	public Date getDataRecebimento() {
		return dataRecebimento;
	}

	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}

	@ApiModelProperty(example = "87", required = true, value = "Número do protocolo de recebimento da PDPJ.")
	public String getNumeroProtocoloRecebimento() {
		return numeroProtocoloRecebimento;
	}

	public void setNumeroProtocoloRecebimento(String numeroProtocoloRecebimento) {
		this.numeroProtocoloRecebimento = numeroProtocoloRecebimento;
	}

	@ApiModelProperty(example = "RECEBIDA_COM_SUCESSO", required = true, value = "Status da notificação de cumprimento da sentença.")
	public StatusEnum getStatus() {
		return status;
	}

	public void setStatus(StatusEnum status) {
		this.status = status;
	}

}
