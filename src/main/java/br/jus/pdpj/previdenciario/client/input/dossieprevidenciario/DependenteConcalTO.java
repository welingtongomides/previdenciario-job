package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * DependenteConcalTO
 */
@Validated

public class DependenteConcalTO   {
	
  @JsonProperty("seq")
  private String seq = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd/MM/yyyy", 
		  locale="pt-BR", timezone="Brazil/East")
  @JsonProperty("dtnasc")
  private String dtnasc = null;

  @JsonProperty("vinculo")
  private String vinculo = null;

  @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd/MM/yyyy", 
		  locale="pt-BR", timezone="Brazil/East")
  @JsonProperty("dtexti")
  private String dtexti = null;

  @JsonProperty("causa")
  private String causa = null;

  public DependenteConcalTO seq(String seq) {
    this.seq = seq;
    return this;
  }

  /**
   * Get seq
   * @return seq
  **/
  @ApiModelProperty(value = "")


  public String getSeq() {
    return seq;
  }

  public void setSeq(String seq) {
    this.seq = seq;
  }

  public DependenteConcalTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Get nome
   * @return nome
  **/
  @ApiModelProperty(value = "")


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public DependenteConcalTO dtnasc(String dtnasc) {
    this.dtnasc = dtnasc;
    return this;
  }

  /**
   * Get dtnasc
   * @return dtnasc
  **/
  @ApiModelProperty(value = "")


  public String getDtnasc() {
    return dtnasc;
  }

  public void setDtnasc(String dtnasc) {
    this.dtnasc = dtnasc;
  }

  public DependenteConcalTO vinculo(String vinculo) {
    this.vinculo = vinculo;
    return this;
  }

  /**
   * Get vinculo
   * @return vinculo
  **/
  @ApiModelProperty(value = "")


  public String getVinculo() {
    return vinculo;
  }

  public void setVinculo(String vinculo) {
    this.vinculo = vinculo;
  }

  public DependenteConcalTO dtexti(String dtexti) {
    this.dtexti = dtexti;
    return this;
  }

  /**
   * Get dtexti
   * @return dtexti
  **/
  @ApiModelProperty(value = "")


  public String getDtexti() {
    return dtexti;
  }

  public void setDtexti(String dtexti) {
    this.dtexti = dtexti;
  }

  public DependenteConcalTO causa(String causa) {
    this.causa = causa;
    return this;
  }

  /**
   * Get causa
   * @return causa
  **/
  @ApiModelProperty(value = "")


  public String getCausa() {
    return causa;
  }

  public void setCausa(String causa) {
    this.causa = causa;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DependenteConcalTO dependenteConcalTO = (DependenteConcalTO) o;
    return Objects.equals(this.seq, dependenteConcalTO.seq) &&
        Objects.equals(this.nome, dependenteConcalTO.nome) &&
        Objects.equals(this.dtnasc, dependenteConcalTO.dtnasc) &&
        Objects.equals(this.vinculo, dependenteConcalTO.vinculo) &&
        Objects.equals(this.dtexti, dependenteConcalTO.dtexti) &&
        Objects.equals(this.causa, dependenteConcalTO.causa);
  }

  @Override
  public int hashCode() {
    return Objects.hash(seq, nome, dtnasc, vinculo, dtexti, causa);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DependenteConcalTO {\n");
    
    sb.append("    seq: ").append(toIndentedString(seq)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    dtnasc: ").append(toIndentedString(dtnasc)).append("\n");
    sb.append("    vinculo: ").append(toIndentedString(vinculo)).append("\n");
    sb.append("    dtexti: ").append(toIndentedString(dtexti)).append("\n");
    sb.append("    causa: ").append(toIndentedString(causa)).append("\n");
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

