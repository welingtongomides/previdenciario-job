package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RevisionintRedeSocialDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class RevisionintRedeSocialDTO   {
  @JsonProperty("entity")
  private RedeSocialDTO entity = null;

  @JsonProperty("metadata")
  private RevisionMetadataint metadata = null;

  @JsonProperty("requiredRevisionInstant")
  private OffsetDateTime requiredRevisionInstant = null;

  @JsonProperty("requiredRevisionNumber")
  private Integer requiredRevisionNumber = null;

  @JsonProperty("revisionInstant")
  private OptionalInstant revisionInstant = null;

  @JsonProperty("revisionNumber")
  private Optionalint revisionNumber = null;

  public RevisionintRedeSocialDTO entity(RedeSocialDTO entity) {
    this.entity = entity;
    return this;
  }

  /**
   * Get entity
   * @return entity
  **/
  @ApiModelProperty(value = "")

  @Valid

  public RedeSocialDTO getEntity() {
    return entity;
  }

  public void setEntity(RedeSocialDTO entity) {
    this.entity = entity;
  }

  public RevisionintRedeSocialDTO metadata(RevisionMetadataint metadata) {
    this.metadata = metadata;
    return this;
  }

  /**
   * Get metadata
   * @return metadata
  **/
  @ApiModelProperty(value = "")

  @Valid

  public RevisionMetadataint getMetadata() {
    return metadata;
  }

  public void setMetadata(RevisionMetadataint metadata) {
    this.metadata = metadata;
  }

  public RevisionintRedeSocialDTO requiredRevisionInstant(OffsetDateTime requiredRevisionInstant) {
    this.requiredRevisionInstant = requiredRevisionInstant;
    return this;
  }

  /**
   * Get requiredRevisionInstant
   * @return requiredRevisionInstant
  **/
  @ApiModelProperty(value = "")

  @Valid

  public OffsetDateTime getRequiredRevisionInstant() {
    return requiredRevisionInstant;
  }

  public void setRequiredRevisionInstant(OffsetDateTime requiredRevisionInstant) {
    this.requiredRevisionInstant = requiredRevisionInstant;
  }

  public RevisionintRedeSocialDTO requiredRevisionNumber(Integer requiredRevisionNumber) {
    this.requiredRevisionNumber = requiredRevisionNumber;
    return this;
  }

  /**
   * Get requiredRevisionNumber
   * @return requiredRevisionNumber
  **/
  @ApiModelProperty(value = "")


  public Integer getRequiredRevisionNumber() {
    return requiredRevisionNumber;
  }

  public void setRequiredRevisionNumber(Integer requiredRevisionNumber) {
    this.requiredRevisionNumber = requiredRevisionNumber;
  }

  public RevisionintRedeSocialDTO revisionInstant(OptionalInstant revisionInstant) {
    this.revisionInstant = revisionInstant;
    return this;
  }

  /**
   * Get revisionInstant
   * @return revisionInstant
  **/
  @ApiModelProperty(value = "")

  @Valid

  public OptionalInstant getRevisionInstant() {
    return revisionInstant;
  }

  public void setRevisionInstant(OptionalInstant revisionInstant) {
    this.revisionInstant = revisionInstant;
  }

  public RevisionintRedeSocialDTO revisionNumber(Optionalint revisionNumber) {
    this.revisionNumber = revisionNumber;
    return this;
  }

  /**
   * Get revisionNumber
   * @return revisionNumber
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Optionalint getRevisionNumber() {
    return revisionNumber;
  }

  public void setRevisionNumber(Optionalint revisionNumber) {
    this.revisionNumber = revisionNumber;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RevisionintRedeSocialDTO revisionintRedeSocialDTO = (RevisionintRedeSocialDTO) o;
    return Objects.equals(this.entity, revisionintRedeSocialDTO.entity) &&
        Objects.equals(this.metadata, revisionintRedeSocialDTO.metadata) &&
        Objects.equals(this.requiredRevisionInstant, revisionintRedeSocialDTO.requiredRevisionInstant) &&
        Objects.equals(this.requiredRevisionNumber, revisionintRedeSocialDTO.requiredRevisionNumber) &&
        Objects.equals(this.revisionInstant, revisionintRedeSocialDTO.revisionInstant) &&
        Objects.equals(this.revisionNumber, revisionintRedeSocialDTO.revisionNumber);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entity, metadata, requiredRevisionInstant, requiredRevisionNumber, revisionInstant, revisionNumber);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RevisionintRedeSocialDTO {\n");
    
    sb.append("    entity: ").append(toIndentedString(entity)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    requiredRevisionInstant: ").append(toIndentedString(requiredRevisionInstant)).append("\n");
    sb.append("    requiredRevisionNumber: ").append(toIndentedString(requiredRevisionNumber)).append("\n");
    sb.append("    revisionInstant: ").append(toIndentedString(revisionInstant)).append("\n");
    sb.append("    revisionNumber: ").append(toIndentedString(revisionNumber)).append("\n");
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

