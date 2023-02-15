package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.swagger.annotations.ApiModelProperty;

/**
 * MensagemTO
 */
@Validated
public class MensagemTO {

	@JsonProperty("httpCode")
	private Integer httpCode = null;

	@JsonIgnore
	private Map<String, String> mensagens = null;
	
	@JsonProperty("result")
	List<Map<String, String>> result = null;

	public MensagemTO() {
		super();
	}

	public MensagemTO(Integer httpCode, Map<String, String> mensagens) {
		this.mensagens = mensagens;
		this.httpCode = httpCode;
	}

	public MensagemTO mensagens(Map<String, String> mensagens) {
		this.mensagens = mensagens;
		return this;
	}

	/**
	 * Get result
	 * 
	 * @return result
	 **/
	@ApiModelProperty(value = "")
	public List<Map<String, String>> getResult() {
		return result;
	}

	public void setResult(List<Map<String, String>> result) {
		this.result = result;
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
	

	public Map<String, String> getMensagens() {
		return mensagens;
	}

	public void setMensagens(Map<String, String> mensagens) {
		this.mensagens = mensagens;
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
		return Objects.hash(result, httpCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MensagemTO {\n");

		sb.append("    result: ").append(toIndentedString(result)).append("\n");
		sb.append("    httpCode: ").append(toIndentedString(httpCode)).append("\n");
		
		sb.append("}");
		return sb.toString();
	}

	public String toMessagem() {
		
		StringBuilder sb = new StringBuilder();
		ObjectMapper objectMapper = new ObjectMapper();

		try {
			
			String json = objectMapper.writeValueAsString(mensagens);
			
			sb.append("{\n");

			sb.append("    \"httpCode\": ").append(httpCode).append(",\n");
			sb.append("    \"result\": [").append(json).append("]\n");
			sb.append("}");
			
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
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
