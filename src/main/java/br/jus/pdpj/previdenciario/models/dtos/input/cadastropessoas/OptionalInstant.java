package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * OptionalInstant
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class OptionalInstant   {
  @JsonProperty("empty")
  private Boolean empty = null;

  @JsonProperty("present")
  private Boolean present = null;

  public OptionalInstant empty(Boolean empty) {
    this.empty = empty;
    return this;
  }

  /**
   * Get empty
   * @return empty
  **/
  @ApiModelProperty(value = "")


  public Boolean isEmpty() {
    return empty;
  }

  public void setEmpty(Boolean empty) {
    this.empty = empty;
  }

  public OptionalInstant present(Boolean present) {
    this.present = present;
    return this;
  }

  /**
   * Get present
   * @return present
  **/
  @ApiModelProperty(value = "")


  public Boolean isPresent() {
    return present;
  }

  public void setPresent(Boolean present) {
    this.present = present;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OptionalInstant optionalInstant = (OptionalInstant) o;
    return Objects.equals(this.empty, optionalInstant.empty) &&
        Objects.equals(this.present, optionalInstant.present);
  }

  @Override
  public int hashCode() {
    return Objects.hash(empty, present);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OptionalInstant {\n");
    
    sb.append("    empty: ").append(toIndentedString(empty)).append("\n");
    sb.append("    present: ").append(toIndentedString(present)).append("\n");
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

