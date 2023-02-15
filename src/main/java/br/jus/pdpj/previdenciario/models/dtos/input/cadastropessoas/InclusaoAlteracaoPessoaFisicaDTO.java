package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModelProperty;

/**
 * InclusaoAlteracaoPessoaFisicaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class InclusaoAlteracaoPessoaFisicaDTO   {
  @JsonProperty("cpf")
  private String cpf = null;

  @JsonProperty("dataNascimento")
  private String dataNascimento = null;

  @JsonProperty("dataObito")
  private String dataObito = null;

  @JsonProperty("dataProvavelParto")
  private OffsetDateTime dataProvavelParto = null;

  @JsonProperty("email")
  private String email = null;

  @JsonProperty("estrangeiro")
  private Boolean estrangeiro = null;

  @JsonProperty("gravidaLactante")
  private Boolean gravidaLactante = null;

  @JsonProperty("idDeficiencia")
  private Long idDeficiencia = null;

  @JsonProperty("idEscolaridade")
  private Long idEscolaridade = null;

  @JsonProperty("idEstadoCivil")
  private Long idEstadoCivil = null;

  @JsonProperty("idMunicipioNascimento")
  private Long idMunicipioNascimento = null;

  @JsonProperty("idNaturezaOcupacao")
  private Long idNaturezaOcupacao = null;

  @JsonProperty("idOcupacao")
  private Long idOcupacao = null;

  @JsonProperty("idPaisNascimento")
  private Long idPaisNascimento = null;

  @JsonProperty("idProfissao")
  private Long idProfissao = null;

  @JsonProperty("interditado")
  private Boolean interditado = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("nomeMae")
  private String nomeMae = null;

  @JsonProperty("nomePai")
  private String nomePai = null;

  @JsonProperty("nomeSocial")
  private String nomeSocial = null;

  /**
   * Sexo. Admite os valores F e M, para feminino e masculino
   */
  public enum SexoEnum {
    F("F"),
    
    M("M");

    private String value;

    SexoEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static SexoEnum fromValue(String text) {
      for (SexoEnum b : SexoEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("sexo")
  private SexoEnum sexo = null;

  public InclusaoAlteracaoPessoaFisicaDTO cpf(String cpf) {
    this.cpf = cpf;
    return this;
  }

  /**
   * Número do Cadastro de Pessoas Físicas da Receita Federal
   * @return cpf
  **/
  @ApiModelProperty(value = "Número do Cadastro de Pessoas Físicas da Receita Federal")


  public String getCpf() {
    return cpf;
  }

  public void setCpf(String cpf) {
    this.cpf = cpf;
  }

  public InclusaoAlteracaoPessoaFisicaDTO dataNascimento(String dataNascimento) {
    this.dataNascimento = dataNascimento;
    return this;
  }

  /**
   * Data de nascimento
   * @return dataNascimento
  **/
  @ApiModelProperty(value = "Data de nascimento")


  public String getDataNascimento() {
    return dataNascimento;
  }

  public void setDataNascimento(String dataNascimento) {
    this.dataNascimento = dataNascimento;
  }

  public InclusaoAlteracaoPessoaFisicaDTO dataObito(String dataObito) {
    this.dataObito = dataObito;
    return this;
  }

  /**
   * Data de falecimento
   * @return dataObito
  **/
  @ApiModelProperty(value = "Data de falecimento")


  public String getDataObito() {
    return dataObito;
  }

  public void setDataObito(String dataObito) {
    this.dataObito = dataObito;
  }

  public InclusaoAlteracaoPessoaFisicaDTO dataProvavelParto(OffsetDateTime dataProvavelParto) {
    this.dataProvavelParto = dataProvavelParto;
    return this;
  }

  /**
   * Data provável do parto
   * @return dataProvavelParto
  **/
  @ApiModelProperty(value = "Data provável do parto")

  @Valid

  public OffsetDateTime getDataProvavelParto() {
    return dataProvavelParto;
  }

  public void setDataProvavelParto(OffsetDateTime dataProvavelParto) {
    this.dataProvavelParto = dataProvavelParto;
  }

  public InclusaoAlteracaoPessoaFisicaDTO email(String email) {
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

  public InclusaoAlteracaoPessoaFisicaDTO estrangeiro(Boolean estrangeiro) {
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

  public InclusaoAlteracaoPessoaFisicaDTO gravidaLactante(Boolean gravidaLactante) {
    this.gravidaLactante = gravidaLactante;
    return this;
  }

  /**
   * Se mulher grávida ou lactante
   * @return gravidaLactante
  **/
  @ApiModelProperty(value = "Se mulher grávida ou lactante")


  public Boolean isGravidaLactante() {
    return gravidaLactante;
  }

  public void setGravidaLactante(Boolean gravidaLactante) {
    this.gravidaLactante = gravidaLactante;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idDeficiencia(Long idDeficiencia) {
    this.idDeficiencia = idDeficiencia;
    return this;
  }

  /**
   * Id do tipo de deficiência
   * @return idDeficiencia
  **/
  @ApiModelProperty(value = "Id do tipo de deficiência")


  public Long getIdDeficiencia() {
    return idDeficiencia;
  }

  public void setIdDeficiencia(Long idDeficiencia) {
    this.idDeficiencia = idDeficiencia;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idEscolaridade(Long idEscolaridade) {
    this.idEscolaridade = idEscolaridade;
    return this;
  }

  /**
   * Id da escolaridade da pessoa física
   * @return idEscolaridade
  **/
  @ApiModelProperty(value = "Id da escolaridade da pessoa física")


  public Long getIdEscolaridade() {
    return idEscolaridade;
  }

  public void setIdEscolaridade(Long idEscolaridade) {
    this.idEscolaridade = idEscolaridade;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idEstadoCivil(Long idEstadoCivil) {
    this.idEstadoCivil = idEstadoCivil;
    return this;
  }

  /**
   * Id do estado civil da pessoa física
   * @return idEstadoCivil
  **/
  @ApiModelProperty(value = "Id do estado civil da pessoa física")


  public Long getIdEstadoCivil() {
    return idEstadoCivil;
  }

  public void setIdEstadoCivil(Long idEstadoCivil) {
    this.idEstadoCivil = idEstadoCivil;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idMunicipioNascimento(Long idMunicipioNascimento) {
    this.idMunicipioNascimento = idMunicipioNascimento;
    return this;
  }

  /**
   * Id do município de nascimento
   * @return idMunicipioNascimento
  **/
  @ApiModelProperty(value = "Id do município de nascimento")


  public Long getIdMunicipioNascimento() {
    return idMunicipioNascimento;
  }

  public void setIdMunicipioNascimento(Long idMunicipioNascimento) {
    this.idMunicipioNascimento = idMunicipioNascimento;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idNaturezaOcupacao(Long idNaturezaOcupacao) {
    this.idNaturezaOcupacao = idNaturezaOcupacao;
    return this;
  }

  /**
   * Id da natureza da ocupação segundo a Receita Federal
   * @return idNaturezaOcupacao
  **/
  @ApiModelProperty(value = "Id da natureza da ocupação segundo a Receita Federal")


  public Long getIdNaturezaOcupacao() {
    return idNaturezaOcupacao;
  }

  public void setIdNaturezaOcupacao(Long idNaturezaOcupacao) {
    this.idNaturezaOcupacao = idNaturezaOcupacao;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idOcupacao(Long idOcupacao) {
    this.idOcupacao = idOcupacao;
    return this;
  }

  /**
   * Id da ocupação segundo a Receita Federal
   * @return idOcupacao
  **/
  @ApiModelProperty(value = "Id da ocupação segundo a Receita Federal")


  public Long getIdOcupacao() {
    return idOcupacao;
  }

  public void setIdOcupacao(Long idOcupacao) {
    this.idOcupacao = idOcupacao;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idPaisNascimento(Long idPaisNascimento) {
    this.idPaisNascimento = idPaisNascimento;
    return this;
  }

  /**
   * Id do país de nascimento. Se vazio, ou se preenchido o campo município de nascimento, presume-se Brasil.
   * @return idPaisNascimento
  **/
  @ApiModelProperty(value = "Id do país de nascimento. Se vazio, ou se preenchido o campo município de nascimento, presume-se Brasil.")


  public Long getIdPaisNascimento() {
    return idPaisNascimento;
  }

  public void setIdPaisNascimento(Long idPaisNascimento) {
    this.idPaisNascimento = idPaisNascimento;
  }

  public InclusaoAlteracaoPessoaFisicaDTO idProfissao(Long idProfissao) {
    this.idProfissao = idProfissao;
    return this;
  }

  /**
   * Id da profissão da pessoa física
   * @return idProfissao
  **/
  @ApiModelProperty(value = "Id da profissão da pessoa física")


  public Long getIdProfissao() {
    return idProfissao;
  }

  public void setIdProfissao(Long idProfissao) {
    this.idProfissao = idProfissao;
  }

  public InclusaoAlteracaoPessoaFisicaDTO interditado(Boolean interditado) {
    this.interditado = interditado;
    return this;
  }

  /**
   * Se interditado ou não
   * @return interditado
  **/
  @ApiModelProperty(value = "Se interditado ou não")


  public Boolean isInterditado() {
    return interditado;
  }

  public void setInterditado(Boolean interditado) {
    this.interditado = interditado;
  }

  public InclusaoAlteracaoPessoaFisicaDTO nome(String nome) {
    this.nome = nome;
    return this;
  }

  /**
   * Nome da pessoa física
   * @return nome
  **/
  @ApiModelProperty(required = true, value = "Nome da pessoa física")
  @NotNull


  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public InclusaoAlteracaoPessoaFisicaDTO nomeMae(String nomeMae) {
    this.nomeMae = nomeMae;
    return this;
  }

  /**
   * Nome da mãe
   * @return nomeMae
  **/
  @ApiModelProperty(value = "Nome da mãe")


  public String getNomeMae() {
    return nomeMae;
  }

  public void setNomeMae(String nomeMae) {
    this.nomeMae = nomeMae;
  }

  public InclusaoAlteracaoPessoaFisicaDTO nomePai(String nomePai) {
    this.nomePai = nomePai;
    return this;
  }

  /**
   * Nome do pai
   * @return nomePai
  **/
  @ApiModelProperty(value = "Nome do pai")


  public String getNomePai() {
    return nomePai;
  }

  public void setNomePai(String nomePai) {
    this.nomePai = nomePai;
  }

  public InclusaoAlteracaoPessoaFisicaDTO nomeSocial(String nomeSocial) {
    this.nomeSocial = nomeSocial;
    return this;
  }

  /**
   * Nome social da pessoa física, nos termos da Resolução nº 270/2018 do CNJ
   * @return nomeSocial
  **/
  @ApiModelProperty(value = "Nome social da pessoa física, nos termos da Resolução nº 270/2018 do CNJ")


  public String getNomeSocial() {
    return nomeSocial;
  }

  public void setNomeSocial(String nomeSocial) {
    this.nomeSocial = nomeSocial;
  }

  public InclusaoAlteracaoPessoaFisicaDTO sexo(SexoEnum sexo) {
    this.sexo = sexo;
    return this;
  }

  /**
   * Sexo. Admite os valores F e M, para feminino e masculino
   * @return sexo
  **/
  @ApiModelProperty(value = "Sexo. Admite os valores F e M, para feminino e masculino")


  public SexoEnum getSexo() {
    return sexo;
  }

  public void setSexo(SexoEnum sexo) {
    this.sexo = sexo;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InclusaoAlteracaoPessoaFisicaDTO inclusaoAlteracaoPessoaFisicaDTO = (InclusaoAlteracaoPessoaFisicaDTO) o;
    return Objects.equals(this.cpf, inclusaoAlteracaoPessoaFisicaDTO.cpf) &&
        Objects.equals(this.dataNascimento, inclusaoAlteracaoPessoaFisicaDTO.dataNascimento) &&
        Objects.equals(this.dataObito, inclusaoAlteracaoPessoaFisicaDTO.dataObito) &&
        Objects.equals(this.dataProvavelParto, inclusaoAlteracaoPessoaFisicaDTO.dataProvavelParto) &&
        Objects.equals(this.email, inclusaoAlteracaoPessoaFisicaDTO.email) &&
        Objects.equals(this.estrangeiro, inclusaoAlteracaoPessoaFisicaDTO.estrangeiro) &&
        Objects.equals(this.gravidaLactante, inclusaoAlteracaoPessoaFisicaDTO.gravidaLactante) &&
        Objects.equals(this.idDeficiencia, inclusaoAlteracaoPessoaFisicaDTO.idDeficiencia) &&
        Objects.equals(this.idEscolaridade, inclusaoAlteracaoPessoaFisicaDTO.idEscolaridade) &&
        Objects.equals(this.idEstadoCivil, inclusaoAlteracaoPessoaFisicaDTO.idEstadoCivil) &&
        Objects.equals(this.idMunicipioNascimento, inclusaoAlteracaoPessoaFisicaDTO.idMunicipioNascimento) &&
        Objects.equals(this.idNaturezaOcupacao, inclusaoAlteracaoPessoaFisicaDTO.idNaturezaOcupacao) &&
        Objects.equals(this.idOcupacao, inclusaoAlteracaoPessoaFisicaDTO.idOcupacao) &&
        Objects.equals(this.idPaisNascimento, inclusaoAlteracaoPessoaFisicaDTO.idPaisNascimento) &&
        Objects.equals(this.idProfissao, inclusaoAlteracaoPessoaFisicaDTO.idProfissao) &&
        Objects.equals(this.interditado, inclusaoAlteracaoPessoaFisicaDTO.interditado) &&
        Objects.equals(this.nome, inclusaoAlteracaoPessoaFisicaDTO.nome) &&
        Objects.equals(this.nomeMae, inclusaoAlteracaoPessoaFisicaDTO.nomeMae) &&
        Objects.equals(this.nomePai, inclusaoAlteracaoPessoaFisicaDTO.nomePai) &&
        Objects.equals(this.nomeSocial, inclusaoAlteracaoPessoaFisicaDTO.nomeSocial) &&
        Objects.equals(this.sexo, inclusaoAlteracaoPessoaFisicaDTO.sexo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cpf, dataNascimento, dataObito, dataProvavelParto, email, estrangeiro, gravidaLactante, idDeficiencia, idEscolaridade, idEstadoCivil, idMunicipioNascimento, idNaturezaOcupacao, idOcupacao, idPaisNascimento, idProfissao, interditado, nome, nomeMae, nomePai, nomeSocial, sexo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InclusaoAlteracaoPessoaFisicaDTO {\n");
    
    sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
    sb.append("    dataNascimento: ").append(toIndentedString(dataNascimento)).append("\n");
    sb.append("    dataObito: ").append(toIndentedString(dataObito)).append("\n");
    sb.append("    dataProvavelParto: ").append(toIndentedString(dataProvavelParto)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    estrangeiro: ").append(toIndentedString(estrangeiro)).append("\n");
    sb.append("    gravidaLactante: ").append(toIndentedString(gravidaLactante)).append("\n");
    sb.append("    idDeficiencia: ").append(toIndentedString(idDeficiencia)).append("\n");
    sb.append("    idEscolaridade: ").append(toIndentedString(idEscolaridade)).append("\n");
    sb.append("    idEstadoCivil: ").append(toIndentedString(idEstadoCivil)).append("\n");
    sb.append("    idMunicipioNascimento: ").append(toIndentedString(idMunicipioNascimento)).append("\n");
    sb.append("    idNaturezaOcupacao: ").append(toIndentedString(idNaturezaOcupacao)).append("\n");
    sb.append("    idOcupacao: ").append(toIndentedString(idOcupacao)).append("\n");
    sb.append("    idPaisNascimento: ").append(toIndentedString(idPaisNascimento)).append("\n");
    sb.append("    idProfissao: ").append(toIndentedString(idProfissao)).append("\n");
    sb.append("    interditado: ").append(toIndentedString(interditado)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    nomeMae: ").append(toIndentedString(nomeMae)).append("\n");
    sb.append("    nomePai: ").append(toIndentedString(nomePai)).append("\n");
    sb.append("    nomeSocial: ").append(toIndentedString(nomeSocial)).append("\n");
    sb.append("    sexo: ").append(toIndentedString(sexo)).append("\n");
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

