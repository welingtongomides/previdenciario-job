package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RevisionInfo
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class RevisionInfo   {
  @JsonProperty("cpfoperador")
  private String cpfoperador = null;

  @JsonProperty("id")
  private Integer id = null;

  @JsonProperty("ip")
  private String ip = null;

  @JsonProperty("revisionDate")
  private OffsetDateTime revisionDate = null;

  @JsonProperty("timestamp")
  private Long timestamp = null;

  @JsonProperty("useragent")
  private String useragent = null;

  @JsonProperty("username")
  private String username = null;

  public RevisionInfo cpfoperador(String cpfoperador) {
    this.cpfoperador = cpfoperador;
    return this;
  }

  /**
   * Get cpfoperador
   * @return cpfoperador
  **/
  @ApiModelProperty(value = "")


  public String getCpfoperador() {
    return cpfoperador;
  }

  public void setCpfoperador(String cpfoperador) {
    this.cpfoperador = cpfoperador;
  }

  public RevisionInfo id(Integer id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
  **/
  @ApiModelProperty(value = "")


  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public RevisionInfo ip(String ip) {
    this.ip = ip;
    return this;
  }

  /**
   * Get ip
   * @return ip
  **/
  @ApiModelProperty(value = "")


  public String getIp() {
    return ip;
  }

  public void setIp(String ip) {
    this.ip = ip;
  }

  public RevisionInfo revisionDate(OffsetDateTime revisionDate) {
    this.revisionDate = revisionDate;
    return this;
  }

  /**
   * Get revisionDate
   * @return revisionDate
  **/
  @ApiModelProperty(value = "")

  @Valid

  public OffsetDateTime getRevisionDate() {
    return revisionDate;
  }

  public void setRevisionDate(OffsetDateTime revisionDate) {
    this.revisionDate = revisionDate;
  }

  public RevisionInfo timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

  /**
   * Get timestamp
   * @return timestamp
  **/
  @ApiModelProperty(value = "")


  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public RevisionInfo useragent(String useragent) {
    this.useragent = useragent;
    return this;
  }

  /**
   * Get useragent
   * @return useragent
  **/
  @ApiModelProperty(value = "")


  public String getUseragent() {
    return useragent;
  }

  public void setUseragent(String useragent) {
    this.useragent = useragent;
  }

  public RevisionInfo username(String username) {
    this.username = username;
    return this;
  }

  /**
   * Get username
   * @return username
  **/
  @ApiModelProperty(value = "")


  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RevisionInfo revisionInfo = (RevisionInfo) o;
    return Objects.equals(this.cpfoperador, revisionInfo.cpfoperador) &&
        Objects.equals(this.id, revisionInfo.id) &&
        Objects.equals(this.ip, revisionInfo.ip) &&
        Objects.equals(this.revisionDate, revisionInfo.revisionDate) &&
        Objects.equals(this.timestamp, revisionInfo.timestamp) &&
        Objects.equals(this.useragent, revisionInfo.useragent) &&
        Objects.equals(this.username, revisionInfo.username);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cpfoperador, id, ip, revisionDate, timestamp, useragent, username);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RevisionInfo {\n");
    
    sb.append("    cpfoperador: ").append(toIndentedString(cpfoperador)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    ip: ").append(toIndentedString(ip)).append("\n");
    sb.append("    revisionDate: ").append(toIndentedString(revisionDate)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    useragent: ").append(toIndentedString(useragent)).append("\n");
    sb.append("    username: ").append(toIndentedString(username)).append("\n");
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

