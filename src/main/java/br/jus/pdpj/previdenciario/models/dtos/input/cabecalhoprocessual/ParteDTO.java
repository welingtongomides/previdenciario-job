package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModelProperty;

/**
 * ParteDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class ParteDTO   {
  @JsonProperty("advogados")
  @Valid
  private List<ParticipanteDTO> advogados = null;

  @JsonProperty("assistenciaJudiciaria")
  private Boolean assistenciaJudiciaria = null;

  /**
   * Admite os valores AT, PA, TC, FL, TJ, AD, VI. Vide documentação do MNI
   */
  public enum ModalidadePoloEnum {
    AT("AT"),
    
    PA("PA"),
    
    TC("TC"),
    
    FL("FL"),
    
    TJ("TJ"),
    
    AD("AD"),
    
    VI("VI");

    private String value;

    ModalidadePoloEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ModalidadePoloEnum fromValue(String text) {
      for (ModalidadePoloEnum b : ModalidadePoloEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("modalidadePolo")
  private ModalidadePoloEnum modalidadePolo = null;

  @JsonProperty("participantes")
  @Valid
  private List<ParticipanteDTO> participantes = new ArrayList<ParticipanteDTO>();

  @JsonProperty("pessoa")
  private PessoaDTO pessoa = null;

  @JsonProperty("representantes")
  @Valid
  private List<ParticipanteDTO> representantes = null;

  public ParteDTO advogados(List<ParticipanteDTO> advogados) {
    this.advogados = advogados;
    return this;
  }

  public ParteDTO addAdvogadosItem(ParticipanteDTO advogadosItem) {
    if (this.advogados == null) {
      this.advogados = new ArrayList<ParticipanteDTO>();
    }
    this.advogados.add(advogadosItem);
    return this;
  }

  /**
   * Preenchido automaticamente a partir da lista de participantes vinculados à parte
   * @return advogados
  **/
  @ApiModelProperty(readOnly = true, value = "Preenchido automaticamente a partir da lista de participantes vinculados à parte")

  @Valid

  public List<ParticipanteDTO> getAdvogados() {
    return advogados;
  }

  public void setAdvogados(List<ParticipanteDTO> advogados) {
    this.advogados = advogados;
  }

  public ParteDTO assistenciaJudiciaria(Boolean assistenciaJudiciaria) {
    this.assistenciaJudiciaria = assistenciaJudiciaria;
    return this;
  }

  /**
   * Get assistenciaJudiciaria
   * @return assistenciaJudiciaria
  **/
  @ApiModelProperty(value = "")


  public Boolean isAssistenciaJudiciaria() {
    return assistenciaJudiciaria;
  }

  public void setAssistenciaJudiciaria(Boolean assistenciaJudiciaria) {
    this.assistenciaJudiciaria = assistenciaJudiciaria;
  }

  public ParteDTO modalidadePolo(ModalidadePoloEnum modalidadePolo) {
    this.modalidadePolo = modalidadePolo;
    return this;
  }

  /**
   * Admite os valores AT, PA, TC, FL, TJ, AD, VI. Vide documentação do MNI
   * @return modalidadePolo
  **/
  @ApiModelProperty(required = true, value = "Admite os valores AT, PA, TC, FL, TJ, AD, VI. Vide documentação do MNI")
  @NotNull


  public ModalidadePoloEnum getModalidadePolo() {
    return modalidadePolo;
  }

  public void setModalidadePolo(ModalidadePoloEnum modalidadePolo) {
    this.modalidadePolo = modalidadePolo;
  }

  public ParteDTO participantes(List<ParticipanteDTO> participantes) {
    this.participantes = participantes;
    return this;
  }

  public ParteDTO addParticipantesItem(ParticipanteDTO participantesItem) {
    this.participantes.add(participantesItem);
    return this;
  }

  /**
   * Advogados, representantes, assistentes, testemunhas e quaisquer outro participante relacionado com a parte
   * @return participantes
  **/
  @ApiModelProperty(required = true, value = "Advogados, representantes, assistentes, testemunhas e quaisquer outro participante relacionado com a parte")
  @NotNull

  @Valid

  public List<ParticipanteDTO> getParticipantes() {
    return participantes;
  }

  public void setParticipantes(List<ParticipanteDTO> participantes) {
    this.participantes = participantes;
  }

  public ParteDTO pessoa(PessoaDTO pessoa) {
    this.pessoa = pessoa;
    return this;
  }

  /**
   * A pessoa a que essa parte se refere
   * @return pessoa
  **/
  @ApiModelProperty(required = true, value = "A pessoa a que essa parte se refere")
  @NotNull

  @Valid

  public PessoaDTO getPessoa() {
    return pessoa;
  }

  public void setPessoa(PessoaDTO pessoa) {
    this.pessoa = pessoa;
  }

  public ParteDTO representantes(List<ParticipanteDTO> representantes) {
    this.representantes = representantes;
    return this;
  }

  public ParteDTO addRepresentantesItem(ParticipanteDTO representantesItem) {
    if (this.representantes == null) {
      this.representantes = new ArrayList<ParticipanteDTO>();
    }
    this.representantes.add(representantesItem);
    return this;
  }

  /**
   * Preenchido automaticamente a partir da lista de participantes vinculados à parte
   * @return representantes
  **/
  @ApiModelProperty(readOnly = true, value = "Preenchido automaticamente a partir da lista de participantes vinculados à parte")

  @Valid

  public List<ParticipanteDTO> getRepresentantes() {
    return representantes;
  }

  public void setRepresentantes(List<ParticipanteDTO> representantes) {
    this.representantes = representantes;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ParteDTO parteDTO = (ParteDTO) o;
    return Objects.equals(this.advogados, parteDTO.advogados) &&
        Objects.equals(this.assistenciaJudiciaria, parteDTO.assistenciaJudiciaria) &&
        Objects.equals(this.modalidadePolo, parteDTO.modalidadePolo) &&
        Objects.equals(this.participantes, parteDTO.participantes) &&
        Objects.equals(this.pessoa, parteDTO.pessoa) &&
        Objects.equals(this.representantes, parteDTO.representantes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(advogados, assistenciaJudiciaria, modalidadePolo, participantes, pessoa, representantes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ParteDTO {\n");
    
    sb.append("    advogados: ").append(toIndentedString(advogados)).append("\n");
    sb.append("    assistenciaJudiciaria: ").append(toIndentedString(assistenciaJudiciaria)).append("\n");
    sb.append("    modalidadePolo: ").append(toIndentedString(modalidadePolo)).append("\n");
    sb.append("    participantes: ").append(toIndentedString(participantes)).append("\n");
    sb.append("    pessoa: ").append(toIndentedString(pessoa)).append("\n");
    sb.append("    representantes: ").append(toIndentedString(representantes)).append("\n");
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

