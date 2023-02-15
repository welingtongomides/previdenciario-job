package br.jus.pdpj.previdenciario.models.laudomedico;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MedicoSabiTO
 */
@Validated
@Deprecated
public class MedicoSabiTO   {
  @JsonProperty("nmMedico")
  private String nmMedico = null;

  @JsonProperty("nuCRM")
  private String nuCRM = null;

  @JsonProperty("nuMatInss")
  private Long nuMatInss = null;

  public MedicoSabiTO nmMedico(String nmMedico) {
    this.nmMedico = nmMedico;
    return this;
  }

  /**
   * Get nmMedico
   * @return nmMedico
  **/
  @ApiModelProperty(value =  "")


  public String getNmMedico() {
    return nmMedico;
  }

  public void setNmMedico(String nmMedico) {
    this.nmMedico = nmMedico;
  }

  public MedicoSabiTO nuCRM(String nuCRM) {
    this.nuCRM = nuCRM;
    return this;
  }

  /**
   * Get nuCRM
   * @return nuCRM
  **/
  @ApiModelProperty(value =  "")


  public String getNuCRM() {
    return nuCRM;
  }

  public void setNuCRM(String nuCRM) {
    this.nuCRM = nuCRM;
  }

  public MedicoSabiTO nuMatInss(Long nuMatInss) {
    this.nuMatInss = nuMatInss;
    return this;
  }

  /**
   * Get nuMatInss
   * @return nuMatInss
  **/
  @ApiModelProperty(value =  "")


  public Long getNuMatInss() {
    return nuMatInss;
  }

  public void setNuMatInss(Long nuMatInss) {
    this.nuMatInss = nuMatInss;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MedicoSabiTO medicoSabiTO = (MedicoSabiTO) o;
    return Objects.equals(this.nmMedico, medicoSabiTO.nmMedico) &&
        Objects.equals(this.nuCRM, medicoSabiTO.nuCRM) &&
        Objects.equals(this.nuMatInss, medicoSabiTO.nuMatInss);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nmMedico, nuCRM, nuMatInss);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MedicoSabiTO {\n");
    
    sb.append("    nmMedico: ").append(toIndentedString(nmMedico)).append("\n");
    sb.append("    nuCRM: ").append(toIndentedString(nuCRM)).append("\n");
    sb.append("    nuMatInss: ").append(toIndentedString(nuMatInss)).append("\n");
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

