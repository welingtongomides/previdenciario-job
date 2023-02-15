package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModelProperty;

/**
 * PessoaJuridicaLightDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class PessoaJuridicaLightDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("cnpj")
  private String cnpj = null;

  @JsonProperty("dataAbertura")
  private String dataAbertura = null;

  @JsonProperty("dataEncerramento")
  private String dataEncerramento = null;

  @JsonProperty("descricaoNaturezaJuridica")
  private String descricaoNaturezaJuridica = null;

  @JsonProperty("descricaoRamoAtividadePrincipal")
  private String descricaoRamoAtividadePrincipal = null;

  @JsonProperty("email")
  private String email = null;

  @JsonProperty("estrangeiro")
  private Boolean estrangeiro = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("matriz")
  private Boolean matriz = null;

  @JsonProperty("nomeFantasia")
  private String nomeFantasia = null;

  @JsonProperty("opcaoSimples")
  private Boolean opcaoSimples = null;

  @JsonProperty("orgaoPublico")
  private Boolean orgaoPublico = null;

  /**
   * Porte da pessoa jurídica. Admite os valores ME, EPP e Demais
   */
  public enum PorteEnum {
    ME("ME"),
    
    EPP("EPP"),
    
    DEMAIS("DEMAIS");

    private String value;

    PorteEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static PorteEnum fromValue(String text) {
      for (PorteEnum b : PorteEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("porte")
  private PorteEnum porte = null;

  @JsonProperty("razaoSocial")
  private String razaoSocial = null;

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

  public PessoaJuridicaLightDTO ativo(Boolean ativo) {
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

  public PessoaJuridicaLightDTO cnpj(String cnpj) {
    this.cnpj = cnpj;
    return this;
  }

  /**
   * Número do Cadastro Nacional de Pessoas Jurídicas da Receita Federal
   * @return cnpj
  **/
  @ApiModelProperty(value = "Número do Cadastro Nacional de Pessoas Jurídicas da Receita Federal")


  public String getCnpj() {
    return cnpj;
  }

  public void setCnpj(String cnpj) {
    this.cnpj = cnpj;
  }

  public PessoaJuridicaLightDTO dataAbertura(String dataAbertura) {
    this.dataAbertura = dataAbertura;
    return this;
  }

  /**
   * Data de abertura da pessoa jurídica
   * @return dataAbertura
  **/
  @ApiModelProperty(value = "Data de abertura da pessoa jurídica")


  public String getDataAbertura() {
    return dataAbertura;
  }

  public void setDataAbertura(String dataAbertura) {
    this.dataAbertura = dataAbertura;
  }

  public PessoaJuridicaLightDTO dataEncerramento(String dataEncerramento) {
    this.dataEncerramento = dataEncerramento;
    return this;
  }

  /**
   * Data de encerramento da pessoa jurídica
   * @return dataEncerramento
  **/
  @ApiModelProperty(value = "Data de encerramento da pessoa jurídica")


  public String getDataEncerramento() {
    return dataEncerramento;
  }

  public void setDataEncerramento(String dataEncerramento) {
    this.dataEncerramento = dataEncerramento;
  }

  public PessoaJuridicaLightDTO descricaoNaturezaJuridica(String descricaoNaturezaJuridica) {
    this.descricaoNaturezaJuridica = descricaoNaturezaJuridica;
    return this;
  }

  /**
   * Descrição da natureza jurídica da pessoa jurídica, com código e nome
   * @return descricaoNaturezaJuridica
  **/
  @ApiModelProperty(required = true, value = "Descrição da natureza jurídica da pessoa jurídica, com código e nome")
  @NotNull


  public String getDescricaoNaturezaJuridica() {
    return descricaoNaturezaJuridica;
  }

  public void setDescricaoNaturezaJuridica(String descricaoNaturezaJuridica) {
    this.descricaoNaturezaJuridica = descricaoNaturezaJuridica;
  }

  public PessoaJuridicaLightDTO descricaoRamoAtividadePrincipal(String descricaoRamoAtividadePrincipal) {
    this.descricaoRamoAtividadePrincipal = descricaoRamoAtividadePrincipal;
    return this;
  }

  /**
   * Ramo de atividade principal da pessoa jurídica, com código e nome
   * @return descricaoRamoAtividadePrincipal
  **/
  @ApiModelProperty(value = "Ramo de atividade principal da pessoa jurídica, com código e nome")


  public String getDescricaoRamoAtividadePrincipal() {
    return descricaoRamoAtividadePrincipal;
  }

  public void setDescricaoRamoAtividadePrincipal(String descricaoRamoAtividadePrincipal) {
    this.descricaoRamoAtividadePrincipal = descricaoRamoAtividadePrincipal;
  }

  public PessoaJuridicaLightDTO email(String email) {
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

  public PessoaJuridicaLightDTO estrangeiro(Boolean estrangeiro) {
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

  public PessoaJuridicaLightDTO id(Long id) {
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

  public PessoaJuridicaLightDTO matriz(Boolean matriz) {
    this.matriz = matriz;
    return this;
  }

  /**
   * Se é ou não matriz
   * @return matriz
  **/
  @ApiModelProperty(value = "Se é ou não matriz")


  public Boolean isMatriz() {
    return matriz;
  }

  public void setMatriz(Boolean matriz) {
    this.matriz = matriz;
  }

  public PessoaJuridicaLightDTO nomeFantasia(String nomeFantasia) {
    this.nomeFantasia = nomeFantasia;
    return this;
  }

  /**
   * Nome fantasia
   * @return nomeFantasia
  **/
  @ApiModelProperty(required = true, value = "Nome fantasia")
  @NotNull


  public String getNomeFantasia() {
    return nomeFantasia;
  }

  public void setNomeFantasia(String nomeFantasia) {
    this.nomeFantasia = nomeFantasia;
  }

  public PessoaJuridicaLightDTO opcaoSimples(Boolean opcaoSimples) {
    this.opcaoSimples = opcaoSimples;
    return this;
  }

  /**
   * Se a pessoa jurídica optou ou não pelo Simples Nacional
   * @return opcaoSimples
  **/
  @ApiModelProperty(value = "Se a pessoa jurídica optou ou não pelo Simples Nacional")


  public Boolean isOpcaoSimples() {
    return opcaoSimples;
  }

  public void setOpcaoSimples(Boolean opcaoSimples) {
    this.opcaoSimples = opcaoSimples;
  }

  public PessoaJuridicaLightDTO orgaoPublico(Boolean orgaoPublico) {
    this.orgaoPublico = orgaoPublico;
    return this;
  }

  /**
   * Se é ou não um órgão público. Deduz-se a partir da natureza jurídica indicada.
   * @return orgaoPublico
  **/
  @ApiModelProperty(readOnly = true, value = "Se é ou não um órgão público. Deduz-se a partir da natureza jurídica indicada.")


  public Boolean isOrgaoPublico() {
    return orgaoPublico;
  }

  public void setOrgaoPublico(Boolean orgaoPublico) {
    this.orgaoPublico = orgaoPublico;
  }

  public PessoaJuridicaLightDTO porte(PorteEnum porte) {
    this.porte = porte;
    return this;
  }

  /**
   * Porte da pessoa jurídica. Admite os valores ME, EPP e Demais
   * @return porte
  **/
  @ApiModelProperty(value = "Porte da pessoa jurídica. Admite os valores ME, EPP e Demais")


  public PorteEnum getPorte() {
    return porte;
  }

  public void setPorte(PorteEnum porte) {
    this.porte = porte;
  }

  public PessoaJuridicaLightDTO razaoSocial(String razaoSocial) {
    this.razaoSocial = razaoSocial;
    return this;
  }

  /**
   * Razão social
   * @return razaoSocial
  **/
  @ApiModelProperty(value = "Razão social")


  public String getRazaoSocial() {
    return razaoSocial;
  }

  public void setRazaoSocial(String razaoSocial) {
    this.razaoSocial = razaoSocial;
  }

  public PessoaJuridicaLightDTO tipoPessoa(TipoPessoaEnum tipoPessoa) {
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
    PessoaJuridicaLightDTO pessoaJuridicaLightDTO = (PessoaJuridicaLightDTO) o;
    return Objects.equals(this.ativo, pessoaJuridicaLightDTO.ativo) &&
        Objects.equals(this.cnpj, pessoaJuridicaLightDTO.cnpj) &&
        Objects.equals(this.dataAbertura, pessoaJuridicaLightDTO.dataAbertura) &&
        Objects.equals(this.dataEncerramento, pessoaJuridicaLightDTO.dataEncerramento) &&
        Objects.equals(this.descricaoNaturezaJuridica, pessoaJuridicaLightDTO.descricaoNaturezaJuridica) &&
        Objects.equals(this.descricaoRamoAtividadePrincipal, pessoaJuridicaLightDTO.descricaoRamoAtividadePrincipal) &&
        Objects.equals(this.email, pessoaJuridicaLightDTO.email) &&
        Objects.equals(this.estrangeiro, pessoaJuridicaLightDTO.estrangeiro) &&
        Objects.equals(this.id, pessoaJuridicaLightDTO.id) &&
        Objects.equals(this.matriz, pessoaJuridicaLightDTO.matriz) &&
        Objects.equals(this.nomeFantasia, pessoaJuridicaLightDTO.nomeFantasia) &&
        Objects.equals(this.opcaoSimples, pessoaJuridicaLightDTO.opcaoSimples) &&
        Objects.equals(this.orgaoPublico, pessoaJuridicaLightDTO.orgaoPublico) &&
        Objects.equals(this.porte, pessoaJuridicaLightDTO.porte) &&
        Objects.equals(this.razaoSocial, pessoaJuridicaLightDTO.razaoSocial) &&
        Objects.equals(this.tipoPessoa, pessoaJuridicaLightDTO.tipoPessoa);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, cnpj, dataAbertura, dataEncerramento, descricaoNaturezaJuridica, descricaoRamoAtividadePrincipal, email, estrangeiro, id, matriz, nomeFantasia, opcaoSimples, orgaoPublico, porte, razaoSocial, tipoPessoa);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PessoaJuridicaLightDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    cnpj: ").append(toIndentedString(cnpj)).append("\n");
    sb.append("    dataAbertura: ").append(toIndentedString(dataAbertura)).append("\n");
    sb.append("    dataEncerramento: ").append(toIndentedString(dataEncerramento)).append("\n");
    sb.append("    descricaoNaturezaJuridica: ").append(toIndentedString(descricaoNaturezaJuridica)).append("\n");
    sb.append("    descricaoRamoAtividadePrincipal: ").append(toIndentedString(descricaoRamoAtividadePrincipal)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    estrangeiro: ").append(toIndentedString(estrangeiro)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    matriz: ").append(toIndentedString(matriz)).append("\n");
    sb.append("    nomeFantasia: ").append(toIndentedString(nomeFantasia)).append("\n");
    sb.append("    opcaoSimples: ").append(toIndentedString(opcaoSimples)).append("\n");
    sb.append("    orgaoPublico: ").append(toIndentedString(orgaoPublico)).append("\n");
    sb.append("    porte: ").append(toIndentedString(porte)).append("\n");
    sb.append("    razaoSocial: ").append(toIndentedString(razaoSocial)).append("\n");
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

