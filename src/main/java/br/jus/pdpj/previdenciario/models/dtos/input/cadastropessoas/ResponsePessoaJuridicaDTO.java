package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ResponsePessoaJuridicaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class ResponsePessoaJuridicaDTO   {
  @JsonProperty("code")
  private Integer code = null;

  @JsonProperty("messages")
  @Valid
  private List<String> messages = null;

  @JsonProperty("result")
  private PessoaJuridicaDTO result = null;

  @JsonProperty("status")
  private String status = null;

  public ResponsePessoaJuridicaDTO code(Integer code) {
    this.code = code;
    return this;
  }

  /**
   * Get code
   * @return code
  **/
  @ApiModelProperty(value = "")


  public Integer getCode() {
    return code;
  }

  public void setCode(Integer code) {
    this.code = code;
  }

  public ResponsePessoaJuridicaDTO messages(List<String> messages) {
    this.messages = messages;
    return this;
  }

  public ResponsePessoaJuridicaDTO addMessagesItem(String messagesItem) {
    if (this.messages == null) {
      this.messages = new ArrayList<String>();
    }
    this.messages.add(messagesItem);
    return this;
  }

  /**
   * Get messages
   * @return messages
  **/
  @ApiModelProperty(value = "")


  public List<String> getMessages() {
    return messages;
  }

  public void setMessages(List<String> messages) {
    this.messages = messages;
  }

  public ResponsePessoaJuridicaDTO result(PessoaJuridicaDTO result) {
    this.result = result;
    return this;
  }

  /**
   * Get result
   * @return result
  **/
  @ApiModelProperty(value = "")

  @Valid

  public PessoaJuridicaDTO getResult() {
    return result;
  }

  public void setResult(PessoaJuridicaDTO result) {
    this.result = result;
  }

  public ResponsePessoaJuridicaDTO status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
  **/
  @ApiModelProperty(value = "")


  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ResponsePessoaJuridicaDTO responsePessoaJuridicaDTO = (ResponsePessoaJuridicaDTO) o;
    return Objects.equals(this.code, responsePessoaJuridicaDTO.code) &&
        Objects.equals(this.messages, responsePessoaJuridicaDTO.messages) &&
        Objects.equals(this.result, responsePessoaJuridicaDTO.result) &&
        Objects.equals(this.status, responsePessoaJuridicaDTO.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, messages, result, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResponsePessoaJuridicaDTO {\n");
    
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    messages: ").append(toIndentedString(messages)).append("\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

