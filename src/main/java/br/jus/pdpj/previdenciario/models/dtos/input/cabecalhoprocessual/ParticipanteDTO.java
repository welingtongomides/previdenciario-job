package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModelProperty;

/**
 * ParticipanteDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class ParticipanteDTO   {
  /**
   * Modalidade de participação. Admite os valores TF, AT, AS, CP, RP, AP, SP, T, C, A, E, M, D, P. Ex: 'A' para advogado, 'C' para curador, 'TF', para testemunha de fato, etc. Vide documentação do MNI e XSD do DATAJUD para o signficado de todos valores possíveis
   */
  public enum ModalidadeParticipacaoEnum {
    TF("TF"),
    
    AT("AT"),
    
    AS("AS"),
    
    CP("CP"),
    
    RP("RP"),
    
    AP("AP"),
    
    SP("SP"),
    
    T("T"),
    
    C("C"),
    
    A("A"),
    
    E("E"),
    
    M("M"),
    
    D("D"),
    
    P("P");

    private String value;

    ModalidadeParticipacaoEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ModalidadeParticipacaoEnum fromValue(String text) {
      for (ModalidadeParticipacaoEnum b : ModalidadeParticipacaoEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("modalidadeParticipacao")
  private ModalidadeParticipacaoEnum modalidadeParticipacao = null;

  @JsonProperty("pessoa")
  private PessoaDTO pessoa = null;

  public ParticipanteDTO modalidadeParticipacao(ModalidadeParticipacaoEnum modalidadeParticipacao) {
    this.modalidadeParticipacao = modalidadeParticipacao;
    return this;
  }

  /**
   * Modalidade de participação. Admite os valores TF, AT, AS, CP, RP, AP, SP, T, C, A, E, M, D, P. Ex: 'A' para advogado, 'C' para curador, 'TF', para testemunha de fato, etc. Vide documentação do MNI e XSD do DATAJUD para o signficado de todos valores possíveis
   * @return modalidadeParticipacao
  **/
  @ApiModelProperty(required = true, value = "Modalidade de participação. Admite os valores TF, AT, AS, CP, RP, AP, SP, T, C, A, E, M, D, P. Ex: 'A' para advogado, 'C' para curador, 'TF', para testemunha de fato, etc. Vide documentação do MNI e XSD do DATAJUD para o signficado de todos valores possíveis")
  @NotNull


  public ModalidadeParticipacaoEnum getModalidadeParticipacao() {
    return modalidadeParticipacao;
  }

  public void setModalidadeParticipacao(ModalidadeParticipacaoEnum modalidadeParticipacao) {
    this.modalidadeParticipacao = modalidadeParticipacao;
  }

  public ParticipanteDTO pessoa(PessoaDTO pessoa) {
    this.pessoa = pessoa;
    return this;
  }

  /**
   * Pessoa a que se refere este participante
   * @return pessoa
  **/
  @ApiModelProperty(required = true, value = "Pessoa a que se refere este participante")
  @NotNull

  @Valid

  public PessoaDTO getPessoa() {
    return pessoa;
  }

  public void setPessoa(PessoaDTO pessoa) {
    this.pessoa = pessoa;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ParticipanteDTO participanteDTO = (ParticipanteDTO) o;
    return Objects.equals(this.modalidadeParticipacao, participanteDTO.modalidadeParticipacao) &&
        Objects.equals(this.pessoa, participanteDTO.pessoa);
  }

  @Override
  public int hashCode() {
    return Objects.hash(modalidadeParticipacao, pessoa);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ParticipanteDTO {\n");
    
    sb.append("    modalidadeParticipacao: ").append(toIndentedString(modalidadeParticipacao)).append("\n");
    sb.append("    pessoa: ").append(toIndentedString(pessoa)).append("\n");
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

