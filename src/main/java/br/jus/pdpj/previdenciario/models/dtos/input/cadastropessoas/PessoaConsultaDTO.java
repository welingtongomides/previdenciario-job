package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModelProperty;

/**
 * PessoaConsultaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class PessoaConsultaDTO   {
  @JsonProperty("cpfCnpj")
  private String cpfCnpj = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  /**
   * Tipo da pessoa. Admite os valores F, J e E, para pessoa física, jurídica e ente despersonalizado, respectivamente.
   */
  public enum TipoPessoaEnum {
    F("F"),
    
    J("J"),
    
    E("E");

    private String value;

    TipoPessoaEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static TipoPessoaEnum fromValue(String text) {
      for (TipoPessoaEnum b : TipoPessoaEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("tipoPessoa")
  private TipoPessoaEnum tipoPessoa = null;

  public PessoaConsultaDTO cpfCnpj(String cpfCnpj) {
    this.cpfCnpj = cpfCnpj;
    return this;
  }

  /**
   * CPF/CNPJ da pessoa.
   * @return cpfCnpj
  **/
  @ApiModelProperty(value = "CPF/CNPJ da pessoa.")


  public String getCpfCnpj() {
    return cpfCnpj;
  }

  public void setCpfCnpj(String cpfCnpj) {
    this.cpfCnpj = cpfCnpj;
  }

  public PessoaConsultaDTO id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Id
   * @return id
  **/
  @ApiModelProperty(value = "Id")


  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public PessoaConsultaDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome da pessoa. No caso de pessoas jurídicas, busca tanto pelo nome fantasia quanto pela razão social. No caso de entes despersonalizados, pelo nome da pessoa responsável por ela.
   * @return nome
  **/
  @ApiModelProperty(value = "Nome da pessoa. No caso de pessoas jurídicas, busca tanto pelo nome fantasia quanto pela razão social. No caso de entes despersonalizados, pelo nome da pessoa responsável por ela.")


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public PessoaConsultaDTO tipoPessoa(TipoPessoaEnum tipoPessoa) {
    this.tipoPessoa = tipoPessoa;
    return this;
  }

  /**
   * Tipo da pessoa. Admite os valores F, J e E, para pessoa física, jurídica e ente despersonalizado, respectivamente.
   * @return tipoPessoa
  **/
  @ApiModelProperty(required = true, value = "Tipo da pessoa. Admite os valores F, J e E, para pessoa física, jurídica e ente despersonalizado, respectivamente.")
  @NotNull


  public TipoPessoaEnum getTipoPessoa() {
    return tipoPessoa;
  }

  public void setTipoPessoa(TipoPessoaEnum tipoPessoa) {
    this.tipoPessoa = tipoPessoa;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PessoaConsultaDTO pessoaConsultaDTO = (PessoaConsultaDTO) o;
    return Objects.equals(this.cpfCnpj, pessoaConsultaDTO.cpfCnpj) &&
        Objects.equals(this.id, pessoaConsultaDTO.id) &&
        Objects.equals(this.nome, pessoaConsultaDTO.nome) &&
        Objects.equals(this.tipoPessoa, pessoaConsultaDTO.tipoPessoa);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cpfCnpj, id, nome, tipoPessoa);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PessoaConsultaDTO {\n");
    
    sb.append("    cpfCnpj: ").append(toIndentedString(cpfCnpj)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    tipoPessoa: ").append(toIndentedString(tipoPessoa)).append("\n");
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

