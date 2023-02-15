package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RevisionintEnteDespersonalizadoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class RevisionintEnteDespersonalizadoDTO   {
  @JsonProperty("entity")
  private EnteDespersonalizadoDTO entity = null;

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

  public RevisionintEnteDespersonalizadoDTO entity(EnteDespersonalizadoDTO entity) {
    this.entity = entity;
    return this;
  }

  /**
   * Get entity
   * @return entity
  **/
  @ApiModelProperty(value = "")

  @Valid

  public EnteDespersonalizadoDTO getEntity() {
    return entity;
  }

  public void setEntity(EnteDespersonalizadoDTO entity) {
    this.entity = entity;
  }

  public RevisionintEnteDespersonalizadoDTO metadata(RevisionMetadataint metadata) {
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

  public RevisionintEnteDespersonalizadoDTO requiredRevisionInstant(OffsetDateTime requiredRevisionInstant) {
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

  public RevisionintEnteDespersonalizadoDTO requiredRevisionNumber(Integer requiredRevisionNumber) {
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

  public RevisionintEnteDespersonalizadoDTO revisionInstant(OptionalInstant revisionInstant) {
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

  public RevisionintEnteDespersonalizadoDTO revisionNumber(Optionalint revisionNumber) {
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
    RevisionintEnteDespersonalizadoDTO revisionintEnteDespersonalizadoDTO = (RevisionintEnteDespersonalizadoDTO) o;
    return Objects.equals(this.entity, revisionintEnteDespersonalizadoDTO.entity) &&
        Objects.equals(this.metadata, revisionintEnteDespersonalizadoDTO.metadata) &&
        Objects.equals(this.requiredRevisionInstant, revisionintEnteDespersonalizadoDTO.requiredRevisionInstant) &&
        Objects.equals(this.requiredRevisionNumber, revisionintEnteDespersonalizadoDTO.requiredRevisionNumber) &&
        Objects.equals(this.revisionInstant, revisionintEnteDespersonalizadoDTO.revisionInstant) &&
        Objects.equals(this.revisionNumber, revisionintEnteDespersonalizadoDTO.revisionNumber);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entity, metadata, requiredRevisionInstant, requiredRevisionNumber, revisionInstant, revisionNumber);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RevisionintEnteDespersonalizadoDTO {\n");
    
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

