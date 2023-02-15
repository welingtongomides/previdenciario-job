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
 * EnteDespersonalizadoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class EnteDespersonalizadoDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("dataAtualizacaoReceita")
  private String dataAtualizacaoReceita = null;

  @JsonProperty("documentos")
  @Valid
  private List<DocumentoDTO> documentos = null;

  @JsonProperty("email")
  private String email = null;

  @JsonProperty("enderecos")
  @Valid
  private List<EnderecoDTO> enderecos = null;

  @JsonProperty("estrangeiro")
  private Boolean estrangeiro = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("nome")
  private String nome = null;

  @JsonProperty("pessoaFisicaResponsavel")
  private PessoaFisicaDTO pessoaFisicaResponsavel = null;

  @JsonProperty("redesSociais")
  @Valid
  private List<RedeSocialDTO> redesSociais = null;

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

  public EnteDespersonalizadoDTO ativo(Boolean ativo) {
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

  public EnteDespersonalizadoDTO dataAtualizacaoReceita(String dataAtualizacaoReceita) {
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

  public EnteDespersonalizadoDTO documentos(List<DocumentoDTO> documentos) {
    this.documentos = documentos;
    return this;
  }

  public EnteDespersonalizadoDTO addDocumentosItem(DocumentoDTO documentosItem) {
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

  public EnteDespersonalizadoDTO email(String email) {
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

  public EnteDespersonalizadoDTO enderecos(List<EnderecoDTO> enderecos) {
    this.enderecos = enderecos;
    return this;
  }

  public EnteDespersonalizadoDTO addEnderecosItem(EnderecoDTO enderecosItem) {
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

  public EnteDespersonalizadoDTO estrangeiro(Boolean estrangeiro) {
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

  public EnteDespersonalizadoDTO id(Long id) {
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

  public EnteDespersonalizadoDTO nome(String nome) {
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

  public EnteDespersonalizadoDTO pessoaFisicaResponsavel(PessoaFisicaDTO pessoaFisicaResponsavel) {
    this.pessoaFisicaResponsavel = pessoaFisicaResponsavel;
    return this;
  }

  /**
   * Pessoa física responsável pelo ente
   * @return pessoaFisicaResponsavel
  **/
  @ApiModelProperty(required = true, value = "Pessoa física responsável pelo ente")
  @NotNull

  @Valid

  public PessoaFisicaDTO getPessoaFisicaResponsavel() {
    return pessoaFisicaResponsavel;
  }

  public void setPessoaFisicaResponsavel(PessoaFisicaDTO pessoaFisicaResponsavel) {
    this.pessoaFisicaResponsavel = pessoaFisicaResponsavel;
  }

  public EnteDespersonalizadoDTO redesSociais(List<RedeSocialDTO> redesSociais) {
    this.redesSociais = redesSociais;
    return this;
  }

  public EnteDespersonalizadoDTO addRedesSociaisItem(RedeSocialDTO redesSociaisItem) {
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

  public EnteDespersonalizadoDTO telefones(List<TelefoneDTO> telefones) {
    this.telefones = telefones;
    return this;
  }

  public EnteDespersonalizadoDTO addTelefonesItem(TelefoneDTO telefonesItem) {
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

  public EnteDespersonalizadoDTO tipoPessoa(TipoPessoaEnum tipoPessoa) {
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
    EnteDespersonalizadoDTO enteDespersonalizadoDTO = (EnteDespersonalizadoDTO) o;
    return Objects.equals(this.ativo, enteDespersonalizadoDTO.ativo) &&
        Objects.equals(this.dataAtualizacaoReceita, enteDespersonalizadoDTO.dataAtualizacaoReceita) &&
        Objects.equals(this.documentos, enteDespersonalizadoDTO.documentos) &&
        Objects.equals(this.email, enteDespersonalizadoDTO.email) &&
        Objects.equals(this.enderecos, enteDespersonalizadoDTO.enderecos) &&
        Objects.equals(this.estrangeiro, enteDespersonalizadoDTO.estrangeiro) &&
        Objects.equals(this.id, enteDespersonalizadoDTO.id) &&
        Objects.equals(this.nome, enteDespersonalizadoDTO.nome) &&
        Objects.equals(this.pessoaFisicaResponsavel, enteDespersonalizadoDTO.pessoaFisicaResponsavel) &&
        Objects.equals(this.redesSociais, enteDespersonalizadoDTO.redesSociais) &&
        Objects.equals(this.telefones, enteDespersonalizadoDTO.telefones) &&
        Objects.equals(this.tipoPessoa, enteDespersonalizadoDTO.tipoPessoa);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, dataAtualizacaoReceita, documentos, email, enderecos, estrangeiro, id, nome, pessoaFisicaResponsavel, redesSociais, telefones, tipoPessoa);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnteDespersonalizadoDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    dataAtualizacaoReceita: ").append(toIndentedString(dataAtualizacaoReceita)).append("\n");
    sb.append("    documentos: ").append(toIndentedString(documentos)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    enderecos: ").append(toIndentedString(enderecos)).append("\n");
    sb.append("    estrangeiro: ").append(toIndentedString(estrangeiro)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
    sb.append("    pessoaFisicaResponsavel: ").append(toIndentedString(pessoaFisicaResponsavel)).append("\n");
    sb.append("    redesSociais: ").append(toIndentedString(redesSociais)).append("\n");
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

