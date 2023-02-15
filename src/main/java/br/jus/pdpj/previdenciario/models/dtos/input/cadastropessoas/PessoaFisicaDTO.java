package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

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
 * PessoaFisicaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class PessoaFisicaDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("cpf")
  private String cpf = null;

  @JsonProperty("dataAtualizacaoReceita")
  private String dataAtualizacaoReceita = null;

  @JsonProperty("dataNascimento")
  private String dataNascimento = null;

  @JsonProperty("dataObito")
  private String dataObito = null;

  @JsonProperty("dataProvavelParto")
  private String dataProvavelParto = null;

  @JsonProperty("deficiencia")
  private DeficienciaDTO deficiencia = null;

  @JsonProperty("documentos")
  @Valid
  private List<DocumentoDTO> documentos = null;

  @JsonProperty("email")
  private String email = null;

  @JsonProperty("enderecos")
  @Valid
  private List<EnderecoDTO> enderecos = null;

  @JsonProperty("escolaridade")
  private EscolaridadeDTO escolaridade = null;

  @JsonProperty("estadoCivil")
  private EstadoCivilDTO estadoCivil = null;

  @JsonProperty("estrangeiro")
  private Boolean estrangeiro = null;

  @JsonProperty("gravidaLactante")
  private Boolean gravidaLactante = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("idMunicipioNascimento")
  private Long idMunicipioNascimento = null;

  @JsonProperty("idPaisNascimento")
  private Long idPaisNascimento = null;

  @JsonProperty("interditado")
  private Boolean interditado = null;

  @JsonProperty("naturezaOcupacao")
  private NaturezaOcupacaoDTO naturezaOcupacao = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("nomeMae")
  private String nomeMae = null;

  @JsonProperty("nomePai")
  private String nomePai = null;

  @JsonProperty("nomeSocial")
  private String nomeSocial = null;

  @JsonProperty("ocupacao")
  private OcupacaoDTO ocupacao = null;

  @JsonProperty("outrasFiliacoes")
  @Valid
  private List<RelacionamentoDTO> outrasFiliacoes = null;

  @JsonProperty("pessoaDeficiencia")
  private Boolean pessoaDeficiencia = null;

  @JsonProperty("profissao")
  private ProfissaoDTO profissao = null;

  @JsonProperty("redesSociais")
  @Valid
  private List<RedeSocialDTO> redesSociais = null;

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

  @JsonProperty("telefones")
  @Valid
  private List<TelefoneDTO> telefones = null;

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

  public PessoaFisicaDTO ativo(Boolean ativo) {
    this.ativo = ativo;
    return this;
  }

  /**
   * Se ativou ou não
   * @return ativo
  **/
  @ApiModelProperty(value = "Se ativou ou não")


  public Boolean isAtivo() {
    return ativo;
  }

  public void setAtivo(Boolean ativo) {
    this.ativo = ativo;
  }

  public PessoaFisicaDTO cpf(String cpf) {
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

  public PessoaFisicaDTO dataAtualizacaoReceita(String dataAtualizacaoReceita) {
    this.dataAtualizacaoReceita = dataAtualizacaoReceita;
    return this;
  }

  /**
   * Data da última atualização na base de dados da Receita Federal
   * @return dataAtualizacaoReceita
  **/
  @ApiModelProperty(readOnly = true, value = "Data da última atualização na base de dados da Receita Federal")


  public String getDataAtualizacaoReceita() {
    return dataAtualizacaoReceita;
  }

  public void setDataAtualizacaoReceita(String dataAtualizacaoReceita) {
    this.dataAtualizacaoReceita = dataAtualizacaoReceita;
  }

  public PessoaFisicaDTO dataNascimento(String dataNascimento) {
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

  public PessoaFisicaDTO dataObito(String dataObito) {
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

  public PessoaFisicaDTO dataProvavelParto(String dataProvavelParto) {
    this.dataProvavelParto = dataProvavelParto;
    return this;
  }

  /**
   * Data provável do parto
   * @return dataProvavelParto
  **/
  @ApiModelProperty(value = "Data provável do parto")


  public String getDataProvavelParto() {
    return dataProvavelParto;
  }

  public void setDataProvavelParto(String dataProvavelParto) {
    this.dataProvavelParto = dataProvavelParto;
  }

  public PessoaFisicaDTO deficiencia(DeficienciaDTO deficiencia) {
    this.deficiencia = deficiencia;
    return this;
  }

  /**
   * Tipo de deficiência
   * @return deficiencia
  **/
  @ApiModelProperty(value = "Tipo de deficiência")

  @Valid

  public DeficienciaDTO getDeficiencia() {
    return deficiencia;
  }

  public void setDeficiencia(DeficienciaDTO deficiencia) {
    this.deficiencia = deficiencia;
  }

  public PessoaFisicaDTO documentos(List<DocumentoDTO> documentos) {
    this.documentos = documentos;
    return this;
  }

  public PessoaFisicaDTO addDocumentosItem(DocumentoDTO documentosItem) {
    if (this.documentos == null) {
      this.documentos = new ArrayList<DocumentoDTO>();
    }
    this.documentos.add(documentosItem);
    return this;
  }

  /**
   * Lista de documentos da pessoa
   * @return documentos
  **/
  @ApiModelProperty(value = "Lista de documentos da pessoa")

  @Valid

  public List<DocumentoDTO> getDocumentos() {
    return documentos;
  }

  public void setDocumentos(List<DocumentoDTO> documentos) {
    this.documentos = documentos;
  }

  public PessoaFisicaDTO email(String email) {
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

  public PessoaFisicaDTO enderecos(List<EnderecoDTO> enderecos) {
    this.enderecos = enderecos;
    return this;
  }

  public PessoaFisicaDTO addEnderecosItem(EnderecoDTO enderecosItem) {
    if (this.enderecos == null) {
      this.enderecos = new ArrayList<EnderecoDTO>();
    }
    this.enderecos.add(enderecosItem);
    return this;
  }

  /**
   * Lista de endereços da pessoa
   * @return enderecos
  **/
  @ApiModelProperty(value = "Lista de endereços da pessoa")

  @Valid

  public List<EnderecoDTO> getEnderecos() {
    return enderecos;
  }

  public void setEnderecos(List<EnderecoDTO> enderecos) {
    this.enderecos = enderecos;
  }

  public PessoaFisicaDTO escolaridade(EscolaridadeDTO escolaridade) {
    this.escolaridade = escolaridade;
    return this;
  }

  /**
   * Escolaridade da pessoa física
   * @return escolaridade
  **/
  @ApiModelProperty(value = "Escolaridade da pessoa física")

  @Valid

  public EscolaridadeDTO getEscolaridade() {
    return escolaridade;
  }

  public void setEscolaridade(EscolaridadeDTO escolaridade) {
    this.escolaridade = escolaridade;
  }

  public PessoaFisicaDTO estadoCivil(EstadoCivilDTO estadoCivil) {
    this.estadoCivil = estadoCivil;
    return this;
  }

  /**
   * Estado civil da pessoa física
   * @return estadoCivil
  **/
  @ApiModelProperty(value = "Estado civil da pessoa física")

  @Valid

  public EstadoCivilDTO getEstadoCivil() {
    return estadoCivil;
  }

  public void setEstadoCivil(EstadoCivilDTO estadoCivil) {
    this.estadoCivil = estadoCivil;
  }

  public PessoaFisicaDTO estrangeiro(Boolean estrangeiro) {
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

  public PessoaFisicaDTO gravidaLactante(Boolean gravidaLactante) {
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

  public PessoaFisicaDTO id(Long id) {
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

  public PessoaFisicaDTO idMunicipioNascimento(Long idMunicipioNascimento) {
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

  public PessoaFisicaDTO idPaisNascimento(Long idPaisNascimento) {
    this.idPaisNascimento = idPaisNascimento;
    return this;
  }

  /**
   * Id do país de nascimento
   * @return idPaisNascimento
  **/
  @ApiModelProperty(value = "Id do país de nascimento")


  public Long getIdPaisNascimento() {
    return idPaisNascimento;
  }

  public void setIdPaisNascimento(Long idPaisNascimento) {
    this.idPaisNascimento = idPaisNascimento;
  }

  public PessoaFisicaDTO interditado(Boolean interditado) {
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

  public PessoaFisicaDTO naturezaOcupacao(NaturezaOcupacaoDTO naturezaOcupacao) {
    this.naturezaOcupacao = naturezaOcupacao;
    return this;
  }

  /**
   * Natureza da ocupação segundo a Receita Federal
   * @return naturezaOcupacao
  **/
  @ApiModelProperty(value = "Natureza da ocupação segundo a Receita Federal")

  @Valid

  public NaturezaOcupacaoDTO getNaturezaOcupacao() {
    return naturezaOcupacao;
  }

  public void setNaturezaOcupacao(NaturezaOcupacaoDTO naturezaOcupacao) {
    this.naturezaOcupacao = naturezaOcupacao;
  }

  public PessoaFisicaDTO nome(String nome) {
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

  public PessoaFisicaDTO nomeMae(String nomeMae) {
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

  public PessoaFisicaDTO nomePai(String nomePai) {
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

  public PessoaFisicaDTO nomeSocial(String nomeSocial) {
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

  public PessoaFisicaDTO ocupacao(OcupacaoDTO ocupacao) {
    this.ocupacao = ocupacao;
    return this;
  }

  /**
   * Ocupação segundo a Receita Federal
   * @return ocupacao
  **/
  @ApiModelProperty(value = "Ocupação segundo a Receita Federal")

  @Valid

  public OcupacaoDTO getOcupacao() {
    return ocupacao;
  }

  public void setOcupacao(OcupacaoDTO ocupacao) {
    this.ocupacao = ocupacao;
  }

  public PessoaFisicaDTO outrasFiliacoes(List<RelacionamentoDTO> outrasFiliacoes) {
    this.outrasFiliacoes = outrasFiliacoes;
    return this;
  }

  public PessoaFisicaDTO addOutrasFiliacoesItem(RelacionamentoDTO outrasFiliacoesItem) {
    if (this.outrasFiliacoes == null) {
      this.outrasFiliacoes = new ArrayList<RelacionamentoDTO>();
    }
    this.outrasFiliacoes.add(outrasFiliacoesItem);
    return this;
  }

  /**
   * Lista com outras filiações da pessoa (Multiparentalidade)
   * @return outrasFiliacoes
  **/
  @ApiModelProperty(value = "Lista com outras filiações da pessoa (Multiparentalidade)")

  @Valid

  public List<RelacionamentoDTO> getOutrasFiliacoes() {
    return outrasFiliacoes;
  }

  public void setOutrasFiliacoes(List<RelacionamentoDTO> outrasFiliacoes) {
    this.outrasFiliacoes = outrasFiliacoes;
  }

  public PessoaFisicaDTO pessoaDeficiencia(Boolean pessoaDeficiencia) {
    this.pessoaDeficiencia = pessoaDeficiencia;
    return this;
  }

  /**
   * Se pessoa com deficiência ou não
   * @return pessoaDeficiencia
  **/
  @ApiModelProperty(value = "Se pessoa com deficiência ou não")


  public Boolean isPessoaDeficiencia() {
    return pessoaDeficiencia;
  }

  public void setPessoaDeficiencia(Boolean pessoaDeficiencia) {
    this.pessoaDeficiencia = pessoaDeficiencia;
  }

  public PessoaFisicaDTO profissao(ProfissaoDTO profissao) {
    this.profissao = profissao;
    return this;
  }

  /**
   * Profissão da pessoa física
   * @return profissao
  **/
  @ApiModelProperty(value = "Profissão da pessoa física")

  @Valid

  public ProfissaoDTO getProfissao() {
    return profissao;
  }

  public void setProfissao(ProfissaoDTO profissao) {
    this.profissao = profissao;
  }

  public PessoaFisicaDTO redesSociais(List<RedeSocialDTO> redesSociais) {
    this.redesSociais = redesSociais;
    return this;
  }

  public PessoaFisicaDTO addRedesSociaisItem(RedeSocialDTO redesSociaisItem) {
    if (this.redesSociais == null) {
      this.redesSociais = new ArrayList<RedeSocialDTO>();
    }
    this.redesSociais.add(redesSociaisItem);
    return this;
  }

  /**
   * Lista de redes sociais da pessoa
   * @return redesSociais
  **/
  @ApiModelProperty(value = "Lista de redes sociais da pessoa")

  @Valid

  public List<RedeSocialDTO> getRedesSociais() {
    return redesSociais;
  }

  public void setRedesSociais(List<RedeSocialDTO> redesSociais) {
    this.redesSociais = redesSociais;
  }

  public PessoaFisicaDTO sexo(SexoEnum sexo) {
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

  public PessoaFisicaDTO telefones(List<TelefoneDTO> telefones) {
    this.telefones = telefones;
    return this;
  }

  public PessoaFisicaDTO addTelefonesItem(TelefoneDTO telefonesItem) {
    if (this.telefones == null) {
      this.telefones = new ArrayList<TelefoneDTO>();
    }
    this.telefones.add(telefonesItem);
    return this;
  }

  /**
   * Lista de telefones da pessoa
   * @return telefones
  **/
  @ApiModelProperty(value = "Lista de telefones da pessoa")

  @Valid

  public List<TelefoneDTO> getTelefones() {
    return telefones;
  }

  public void setTelefones(List<TelefoneDTO> telefones) {
    this.telefones = telefones;
  }

  public PessoaFisicaDTO tipoPessoa(TipoPessoaEnum tipoPessoa) {
    this.tipoPessoa = tipoPessoa;
    return this;
  }

  /**
   * Tipo da pessoa. Admite os valores F, J e E, para pessoa física, jurídica e ente despersonalizado, respectivamente.
   * @return tipoPessoa
  **/
  @ApiModelProperty(readOnly = true, value = "Tipo da pessoa. Admite os valores F, J e E, para pessoa física, jurídica e ente despersonalizado, respectivamente.")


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
    PessoaFisicaDTO pessoaFisicaDTO = (PessoaFisicaDTO) o;
    return Objects.equals(this.ativo, pessoaFisicaDTO.ativo) &&
        Objects.equals(this.cpf, pessoaFisicaDTO.cpf) &&
        Objects.equals(this.dataAtualizacaoReceita, pessoaFisicaDTO.dataAtualizacaoReceita) &&
        Objects.equals(this.dataNascimento, pessoaFisicaDTO.dataNascimento) &&
        Objects.equals(this.dataObito, pessoaFisicaDTO.dataObito) &&
        Objects.equals(this.dataProvavelParto, pessoaFisicaDTO.dataProvavelParto) &&
        Objects.equals(this.deficiencia, pessoaFisicaDTO.deficiencia) &&
        Objects.equals(this.documentos, pessoaFisicaDTO.documentos) &&
        Objects.equals(this.email, pessoaFisicaDTO.email) &&
        Objects.equals(this.enderecos, pessoaFisicaDTO.enderecos) &&
        Objects.equals(this.escolaridade, pessoaFisicaDTO.escolaridade) &&
        Objects.equals(this.estadoCivil, pessoaFisicaDTO.estadoCivil) &&
        Objects.equals(this.estrangeiro, pessoaFisicaDTO.estrangeiro) &&
        Objects.equals(this.gravidaLactante, pessoaFisicaDTO.gravidaLactante) &&
        Objects.equals(this.id, pessoaFisicaDTO.id) &&
        Objects.equals(this.idMunicipioNascimento, pessoaFisicaDTO.idMunicipioNascimento) &&
        Objects.equals(this.idPaisNascimento, pessoaFisicaDTO.idPaisNascimento) &&
        Objects.equals(this.interditado, pessoaFisicaDTO.interditado) &&
        Objects.equals(this.naturezaOcupacao, pessoaFisicaDTO.naturezaOcupacao) &&
        Objects.equals(this.nome, pessoaFisicaDTO.nome) &&
        Objects.equals(this.nomeMae, pessoaFisicaDTO.nomeMae) &&
        Objects.equals(this.nomePai, pessoaFisicaDTO.nomePai) &&
        Objects.equals(this.nomeSocial, pessoaFisicaDTO.nomeSocial) &&
        Objects.equals(this.ocupacao, pessoaFisicaDTO.ocupacao) &&
        Objects.equals(this.outrasFiliacoes, pessoaFisicaDTO.outrasFiliacoes) &&
        Objects.equals(this.pessoaDeficiencia, pessoaFisicaDTO.pessoaDeficiencia) &&
        Objects.equals(this.profissao, pessoaFisicaDTO.profissao) &&
        Objects.equals(this.redesSociais, pessoaFisicaDTO.redesSociais) &&
        Objects.equals(this.sexo, pessoaFisicaDTO.sexo) &&
        Objects.equals(this.telefones, pessoaFisicaDTO.telefones) &&
        Objects.equals(this.tipoPessoa, pessoaFisicaDTO.tipoPessoa);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, cpf, dataAtualizacaoReceita, dataNascimento, dataObito, dataProvavelParto, deficiencia, documentos, email, enderecos, escolaridade, estadoCivil, estrangeiro, gravidaLactante, id, idMunicipioNascimento, idPaisNascimento, interditado, naturezaOcupacao, nome, nomeMae, nomePai, nomeSocial, ocupacao, outrasFiliacoes, pessoaDeficiencia, profissao, redesSociais, sexo, telefones, tipoPessoa);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PessoaFisicaDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
    sb.append("    dataAtualizacaoReceita: ").append(toIndentedString(dataAtualizacaoReceita)).append("\n");
    sb.append("    dataNascimento: ").append(toIndentedString(dataNascimento)).append("\n");
    sb.append("    dataObito: ").append(toIndentedString(dataObito)).append("\n");
    sb.append("    dataProvavelParto: ").append(toIndentedString(dataProvavelParto)).append("\n");
    sb.append("    deficiencia: ").append(toIndentedString(deficiencia)).append("\n");
    sb.append("    documentos: ").append(toIndentedString(documentos)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    enderecos: ").append(toIndentedString(enderecos)).append("\n");
    sb.append("    escolaridade: ").append(toIndentedString(escolaridade)).append("\n");
    sb.append("    estadoCivil: ").append(toIndentedString(estadoCivil)).append("\n");
    sb.append("    estrangeiro: ").append(toIndentedString(estrangeiro)).append("\n");
    sb.append("    gravidaLactante: ").append(toIndentedString(gravidaLactante)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    idMunicipioNascimento: ").append(toIndentedString(idMunicipioNascimento)).append("\n");
    sb.append("    idPaisNascimento: ").append(toIndentedString(idPaisNascimento)).append("\n");
    sb.append("    interditado: ").append(toIndentedString(interditado)).append("\n");
    sb.append("    naturezaOcupacao: ").append(toIndentedString(naturezaOcupacao)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    nomeMae: ").append(toIndentedString(nomeMae)).append("\n");
    sb.append("    nomePai: ").append(toIndentedString(nomePai)).append("\n");
    sb.append("    nomeSocial: ").append(toIndentedString(nomeSocial)).append("\n");
    sb.append("    ocupacao: ").append(toIndentedString(ocupacao)).append("\n");
    sb.append("    outrasFiliacoes: ").append(toIndentedString(outrasFiliacoes)).append("\n");
    sb.append("    pessoaDeficiencia: ").append(toIndentedString(pessoaDeficiencia)).append("\n");
    sb.append("    profissao: ").append(toIndentedString(profissao)).append("\n");
    sb.append("    redesSociais: ").append(toIndentedString(redesSociais)).append("\n");
    sb.append("    sexo: ").append(toIndentedString(sexo)).append("\n");
    sb.append("    telefones: ").append(toIndentedString(telefones)).append("\n");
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

