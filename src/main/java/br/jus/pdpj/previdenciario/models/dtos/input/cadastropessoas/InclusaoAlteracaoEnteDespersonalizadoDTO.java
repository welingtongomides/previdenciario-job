package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InclusaoAlteracaoEnteDespersonalizadoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class InclusaoAlteracaoEnteDespersonalizadoDTO   {
  @JsonProperty("cpfPessoaFisicaResponsavel")
  private String cpfPessoaFisicaResponsavel = null;

  @JsonProperty("email")
  private String email = null;

  @JsonProperty("estrangeiro")
  private Boolean estrangeiro = null;

  @JsonProperty("nome")
  private String nome = null;

  public InclusaoAlteracaoEnteDespersonalizadoDTO cpfPessoaFisicaResponsavel(String cpfPessoaFisicaResponsavel) {
    this.cpfPessoaFisicaResponsavel = cpfPessoaFisicaResponsavel;
    return this;
  }

  /**
   * CPF da pessoa física responsável pelo ente
   * @return cpfPessoaFisicaResponsavel
  **/
  @ApiModelProperty(required = true, value = "CPF da pessoa física responsável pelo ente")
  @NotNull


  public String getCpfPessoaFisicaResponsavel() {
    return cpfPessoaFisicaResponsavel;
  }

  public void setCpfPessoaFisicaResponsavel(String cpfPessoaFisicaResponsavel) {
    this.cpfPessoaFisicaResponsavel = cpfPessoaFisicaResponsavel;
  }

  public InclusaoAlteracaoEnteDespersonalizadoDTO email(String email) {
    this.email = email;
    return this;
  }

  /**
   * E-mail (endereço eletrônico) da pessoa
   * @return email
  **/
  @ApiModelProperty(value = "E-mail (endereço eletrônico) da pessoa")


  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public InclusaoAlteracaoEnteDespersonalizadoDTO estrangeiro(Boolean estrangeiro) {
    this.estrangeiro = estrangeiro;
    return this;
  }

  /**
   * Se estrangeiro ou não
   * @return estrangeiro
  **/
  @ApiModelProperty(value = "Se estrangeiro ou não")


  public Boolean isEstrangeiro() {
    return estrangeiro;
  }

  public void setEstrangeiro(Boolean estrangeiro) {
    this.estrangeiro = estrangeiro;
  }

  public InclusaoAlteracaoEnteDespersonalizadoDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome do ente
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "Nome do ente")
  @NotNull


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InclusaoAlteracaoEnteDespersonalizadoDTO inclusaoAlteracaoEnteDespersonalizadoDTO = (InclusaoAlteracaoEnteDespersonalizadoDTO) o;
    return Objects.equals(this.cpfPessoaFisicaResponsavel, inclusaoAlteracaoEnteDespersonalizadoDTO.cpfPessoaFisicaResponsavel) &&
        Objects.equals(this.email, inclusaoAlteracaoEnteDespersonalizadoDTO.email) &&
        Objects.equals(this.estrangeiro, inclusaoAlteracaoEnteDespersonalizadoDTO.estrangeiro) &&
        Objects.equals(this.nome, inclusaoAlteracaoEnteDespersonalizadoDTO.nome);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cpfPessoaFisicaResponsavel, email, estrangeiro, nome);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InclusaoAlteracaoEnteDespersonalizadoDTO {\n");
    
    sb.append("    cpfPessoaFisicaResponsavel: ").append(toIndentedString(cpfPessoaFisicaResponsavel)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    estrangeiro: ").append(toIndentedString(estrangeiro)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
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

