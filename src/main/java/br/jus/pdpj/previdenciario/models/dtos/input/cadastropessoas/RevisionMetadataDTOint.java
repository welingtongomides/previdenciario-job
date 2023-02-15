package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModelProperty;

/**
 * RevisionMetadataDTOint
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class RevisionMetadataDTOint   {
  @JsonProperty("delegate")
  private RevisionInfo delegate = null;

  @JsonProperty("requiredRevisionInstant")
  private OffsetDateTime requiredRevisionInstant = null;

  @JsonProperty("requiredRevisionNumber")
  private Integer requiredRevisionNumber = null;

  @JsonProperty("revisionInstant")
  private OptionalInstant revisionInstant = null;

  @JsonProperty("revisionNumber")
  private Optionalint revisionNumber = null;

  /**
   * Gets or Sets revisionType
   */
  public enum RevisionTypeEnum {
    UNKNOWN("UNKNOWN"),
    
    INSERT("INSERT"),
    
    UPDATE("UPDATE"),
    
    DELETE("DELETE");

    private String value;

    RevisionTypeEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static RevisionTypeEnum fromValue(String text) {
      for (RevisionTypeEnum b : RevisionTypeEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("revisionType")
  private RevisionTypeEnum revisionType = null;

  public RevisionMetadataDTOint delegate(RevisionInfo delegate) {
    this.delegate = delegate;
    return this;
  }

  /**
   * Get delegate
   * @return delegate
  **/
  @ApiModelProperty(value = "")

  @Valid

  public RevisionInfo getDelegate() {
    return delegate;
  }

  public void setDelegate(RevisionInfo delegate) {
    this.delegate = delegate;
  }

  public RevisionMetadataDTOint requiredRevisionInstant(OffsetDateTime requiredRevisionInstant) {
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

  public RevisionMetadataDTOint requiredRevisionNumber(Integer requiredRevisionNumber) {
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

  public RevisionMetadataDTOint revisionInstant(OptionalInstant revisionInstant) {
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

  public RevisionMetadataDTOint revisionNumber(Optionalint revisionNumber) {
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

  public RevisionMetadataDTOint revisionType(RevisionTypeEnum revisionType) {
    this.revisionType = revisionType;
    return this;
  }

  /**
   * Get revisionType
   * @return revisionType
  **/
  @ApiModelProperty(value = "")


  public RevisionTypeEnum getRevisionType() {
    return revisionType;
  }

  public void setRevisionType(RevisionTypeEnum revisionType) {
    this.revisionType = revisionType;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RevisionMetadataDTOint revisionMetadataDTOint = (RevisionMetadataDTOint) o;
    return Objects.equals(this.delegate, revisionMetadataDTOint.delegate) &&
        Objects.equals(this.requiredRevisionInstant, revisionMetadataDTOint.requiredRevisionInstant) &&
        Objects.equals(this.requiredRevisionNumber, revisionMetadataDTOint.requiredRevisionNumber) &&
        Objects.equals(this.revisionInstant, revisionMetadataDTOint.revisionInstant) &&
        Objects.equals(this.revisionNumber, revisionMetadataDTOint.revisionNumber) &&
        Objects.equals(this.revisionType, revisionMetadataDTOint.revisionType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(delegate, requiredRevisionInstant, requiredRevisionNumber, revisionInstant, revisionNumber, revisionType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RevisionMetadataDTOint {\n");
    
    sb.append("    delegate: ").append(toIndentedString(delegate)).append("\n");
    sb.append("    requiredRevisionInstant: ").append(toIndentedString(requiredRevisionInstant)).append("\n");
    sb.append("    requiredRevisionNumber: ").append(toIndentedString(requiredRevisionNumber)).append("\n");
    sb.append("    revisionInstant: ").append(toIndentedString(revisionInstant)).append("\n");
    sb.append("    revisionNumber: ").append(toIndentedString(revisionNumber)).append("\n");
    sb.append("    revisionType: ").append(toIndentedString(revisionType)).append("\n");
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

