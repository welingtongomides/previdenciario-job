package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ResponsePageProcessoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class ResponsePageProcessoDTO   {
  @JsonProperty("code")
  private Integer code = null;

  @JsonProperty("messages")
  @Valid
  private List<String> messages = null;

  @JsonProperty("page-info")
  private Page pageInfo = null;

  @JsonProperty("result")
  @Valid
  private List<ProcessoDTO> result = null;

  @JsonProperty("status")
  private String status = null;

  public ResponsePageProcessoDTO code(Integer code) {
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

  public ResponsePageProcessoDTO messages(List<String> messages) {
    this.messages = messages;
    return this;
  }

  public ResponsePageProcessoDTO addMessagesItem(String messagesItem) {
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

  public ResponsePageProcessoDTO pageInfo(Page pageInfo) {
    this.pageInfo = pageInfo;
    return this;
  }

  /**
   * Get pageInfo
   * @return pageInfo
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Page getPageInfo() {
    return pageInfo;
  }

  public void setPageInfo(Page pageInfo) {
    this.pageInfo = pageInfo;
  }

  public ResponsePageProcessoDTO result(List<ProcessoDTO> result) {
    this.result = result;
    return this;
  }

  public ResponsePageProcessoDTO addResultItem(ProcessoDTO resultItem) {
    if (this.result == null) {
      this.result = new ArrayList<ProcessoDTO>();
    }
    this.result.add(resultItem);
    return this;
  }

  /**
   * Get result
   * @return result
  **/
  @ApiModelProperty(value = "")

  @Valid

  public List<ProcessoDTO> getResult() {
    return result;
  }

  public void setResult(List<ProcessoDTO> result) {
    this.result = result;
  }

  public ResponsePageProcessoDTO status(String status) {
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
    ResponsePageProcessoDTO responsePageProcessoDTO = (ResponsePageProcessoDTO) o;
    return Objects.equals(this.code, responsePageProcessoDTO.code) &&
        Objects.equals(this.messages, responsePageProcessoDTO.messages) &&
        Objects.equals(this.pageInfo, responsePageProcessoDTO.pageInfo) &&
        Objects.equals(this.result, responsePageProcessoDTO.result) &&
        Objects.equals(this.status, responsePageProcessoDTO.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, messages, pageInfo, result, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResponsePageProcessoDTO {\n");
    
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    messages: ").append(toIndentedString(messages)).append("\n");
    sb.append("    pageInfo: ").append(toIndentedString(pageInfo)).append("\n");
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

