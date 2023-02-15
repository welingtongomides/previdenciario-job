package br.jus.pdpj.previdenciario.models.dtos.input.cabecalhoprocessual;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PessoaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T21:46:30.623Z")


public class PessoaDTO   {
  @JsonProperty("idServicoPessoa")
  private Long idServicoPessoa = null;

  @JsonProperty("modalidadeDocumentoIdentificador")
  private String modalidadeDocumentoIdentificador = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("numeroDocumentoPrincipal")
  private String numeroDocumentoPrincipal = null;

  public PessoaDTO idServicoPessoa(Long idServicoPessoa) {
    this.idServicoPessoa = idServicoPessoa;
    return this;
  }

  /**
   * Id desta pessoa no serviço de pessoas da PDPJ. Será utilizado para buscar os dados da pessoa, ainda que outro nome ou número de identificação tenha sido informado.
   * @return idServicoPessoa
  **/
  @ApiModelProperty(value = "Id desta pessoa no serviço de pessoas da PDPJ. Será utilizado para buscar os dados da pessoa, ainda que outro nome ou número de identificação tenha sido informado.")


  public Long getIdServicoPessoa() {
    return idServicoPessoa;
  }

  public void setIdServicoPessoa(Long idServicoPessoa) {
    this.idServicoPessoa = idServicoPessoa;
  }

  public PessoaDTO modalidadeDocumentoIdentificador(String modalidadeDocumentoIdentificador) {
    this.modalidadeDocumentoIdentificador = modalidadeDocumentoIdentificador;
    return this;
  }

  /**
   * Admite os seguintes valores: CI, CNH, TE, CN, CC, PAS, CT, RIC, CMF, PIS_PASEP, CEI, NIT, CP, IF, OAB, RJC, RGE, NB. Vide definição XSD do DATAJUD
   * @return modalidadeDocumentoIdentificador
  **/
  @ApiModelProperty(value = "Admite os seguintes valores: CI, CNH, TE, CN, CC, PAS, CT, RIC, CMF, PIS_PASEP, CEI, NIT, CP, IF, OAB, RJC, RGE, NB. Vide definição XSD do DATAJUD")


  public String getModalidadeDocumentoIdentificador() {
    return modalidadeDocumentoIdentificador;
  }

  public void setModalidadeDocumentoIdentificador(String modalidadeDocumentoIdentificador) {
    this.modalidadeDocumentoIdentificador = modalidadeDocumentoIdentificador;
  }

  public PessoaDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Get nome
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "")
  @NotNull


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public PessoaDTO numeroDocumentoPrincipal(String numeroDocumentoPrincipal) {
    this.numeroDocumentoPrincipal = numeroDocumentoPrincipal;
    return this;
  }

  /**
   * Get numeroDocumentoPrincipal
   * @return numeroDocumentoPrincipal
  **/
  @ApiModelProperty(value = "")


  public String getNumeroDocumentoPrincipal() {
    return numeroDocumentoPrincipal;
  }

  public void setNumeroDocumentoPrincipal(String numeroDocumentoPrincipal) {
    this.numeroDocumentoPrincipal = numeroDocumentoPrincipal;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PessoaDTO pessoaDTO = (PessoaDTO) o;
    return Objects.equals(this.idServicoPessoa, pessoaDTO.idServicoPessoa) &&
        Objects.equals(this.modalidadeDocumentoIdentificador, pessoaDTO.modalidadeDocumentoIdentificador) &&
        Objects.equals(this.nome, pessoaDTO.nome) &&
        Objects.equals(this.numeroDocumentoPrincipal, pessoaDTO.numeroDocumentoPrincipal);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idServicoPessoa, modalidadeDocumentoIdentificador, nome, numeroDocumentoPrincipal);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PessoaDTO {\n");
    
    sb.append("    idServicoPessoa: ").append(toIndentedString(idServicoPessoa)).append("\n");
    sb.append("    modalidadeDocumentoIdentificador: ").append(toIndentedString(modalidadeDocumentoIdentificador)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    numeroDocumentoPrincipal: ").append(toIndentedString(numeroDocumentoPrincipal)).append("\n");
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

