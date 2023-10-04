package br.jus.pdpj.previdenciario.models;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MensagemTO
 */
@Validated
public class MensagemTO {

	@JsonProperty("result")
	@JsonAlias({"message", "messages"})
	private String result = null;

	@JsonProperty("httpCode")
	@JsonAlias({"code"})
	private Integer httpCode = null;

	@JsonProperty("errorMessage")
	private String errorMessage = null;
	
	public MensagemTO() {
		super();
	}
	
	public MensagemTO(Integer httpCode, String result) {
		this.result = result;
		this.httpCode = httpCode;
	}

	public MensagemTO(Integer httpCode, String result,String errorMessage) {
		this.result = result;
		this.httpCode = httpCode;
		this.errorMessage = errorMessage;
	}

	public MensagemTO result(String result) {
		this.result = result;
		return this;
	}

	/**
	 * Get result
	 * 
	 * @return result
	 **/
	@ApiModelProperty(value = "")
	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}
	
	/**
	 * Get errorMessage
	 * 
	 * @return errorMessage
	 **/
	@ApiModelProperty(value = "")
	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public MensagemTO httpCode(Integer httpCode) {
		this.httpCode = httpCode;
		return this;
	}

	/**
	 * Get httpCode
	 * 
	 * @return httpCode
	 **/
	@ApiModelProperty(value = "")

	public Integer getHttpCode() {
		return httpCode;
	}

	public void setHttpCode(Integer httpCode) {
		this.httpCode = httpCode;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		MensagemTO mensagemTO = (MensagemTO) o;
		return Objects.equals(this.result, mensagemTO.result) && Objects.equals(this.httpCode, mensagemTO.httpCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(errorMessage, result, httpCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MensagemTO {\n");
		sb.append("    result: ").append(toIndentedString(result)).append("\n");
		sb.append("    errorMessage: ").append(toIndentedString(errorMessage)).append("\n");
		sb.append("    httpCode: ").append(toIndentedString(httpCode)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	public String toMessagem() {
		StringBuilder sb = new StringBuilder();
		sb.append("{\n");

		sb.append("    \"httpCode\": ").append(httpCode).append(",\n");
		sb.append("    \"result\": \"").append(toIndentedString(result)).append("\"\n");
		sb.append("    \"errorMessage\": \"").append(toIndentedString(errorMessage)).append("\"\n");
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
