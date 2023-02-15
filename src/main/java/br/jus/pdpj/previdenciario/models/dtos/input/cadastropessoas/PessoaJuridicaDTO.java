package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.math.BigDecimal;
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
 * PessoaJuridicaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class PessoaJuridicaDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("cnpj")
  private String cnpj = null;

  @JsonProperty("cnpjSucedida")
  private String cnpjSucedida = null;

  @JsonProperty("cnpjSucessora")
  private String cnpjSucessora = null;

  @JsonProperty("contadorResponsavel")
  private PessoaFisicaDTO contadorResponsavel = null;

  @JsonProperty("dataAbertura")
  private String dataAbertura = null;

  @JsonProperty("dataAtualizacaoReceita")
  private String dataAtualizacaoReceita = null;

  @JsonProperty("dataEncerramento")
  private String dataEncerramento = null;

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

  @JsonProperty("matriz")
  private Boolean matriz = null;

  @JsonProperty("naturezaJuridica")
  private NaturezaJuridicaDTO naturezaJuridica = null;

  @JsonProperty("nomeFantasia")
  private String nomeFantasia = null;

  @JsonProperty("opcaoSimples")
  private Boolean opcaoSimples = null;

  @JsonProperty("orgaoPublico")
  private Boolean orgaoPublico = null;

  @JsonProperty("pessoaFisicaResponsavel")
  private PessoaFisicaDTO pessoaFisicaResponsavel = null;

  @JsonProperty("pessoaMatriz")
  private PessoaJuridicaDTO pessoaMatriz = null;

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

  @JsonProperty("ramoAtividadePrincipal")
  private RamoAtividadeDTO ramoAtividadePrincipal = null;

  @JsonProperty("ramosAtividade")
  @Valid
  private List<RamoAtividadeDTO> ramosAtividade = null;

  @JsonProperty("razaoSocial")
  private String razaoSocial = null;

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

  @JsonProperty("valorLimiteRpv")
  private BigDecimal valorLimiteRpv = null;

  public PessoaJuridicaDTO ativo(Boolean ativo) {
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

  public PessoaJuridicaDTO cnpj(String cnpj) {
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

  public PessoaJuridicaDTO cnpjSucedida(String cnpjSucedida) {
    this.cnpjSucedida = cnpjSucedida;
    return this;
  }

  /**
   * CNPJ da pessoa jurídica que foi sucedida por esta pessoa jurídica
   * @return cnpjSucedida
  **/
  @ApiModelProperty(value = "CNPJ da pessoa jurídica que foi sucedida por esta pessoa jurídica")


  public String getCnpjSucedida() {
    return cnpjSucedida;
  }

  public void setCnpjSucedida(String cnpjSucedida) {
    this.cnpjSucedida = cnpjSucedida;
  }

  public PessoaJuridicaDTO cnpjSucessora(String cnpjSucessora) {
    this.cnpjSucessora = cnpjSucessora;
    return this;
  }

  /**
   * CNPJ da pessoa jurídica que sucedeu esta pessoa jurídica
   * @return cnpjSucessora
  **/
  @ApiModelProperty(value = "CNPJ da pessoa jurídica que sucedeu esta pessoa jurídica")


  public String getCnpjSucessora() {
    return cnpjSucessora;
  }

  public void setCnpjSucessora(String cnpjSucessora) {
    this.cnpjSucessora = cnpjSucessora;
  }

  public PessoaJuridicaDTO contadorResponsavel(PessoaFisicaDTO contadorResponsavel) {
    this.contadorResponsavel = contadorResponsavel;
    return this;
  }

  /**
   * Contador responsável
   * @return contadorResponsavel
  **/
  @ApiModelProperty(value = "Contador responsável")

  @Valid

  public PessoaFisicaDTO getContadorResponsavel() {
    return contadorResponsavel;
  }

  public void setContadorResponsavel(PessoaFisicaDTO contadorResponsavel) {
    this.contadorResponsavel = contadorResponsavel;
  }

  public PessoaJuridicaDTO dataAbertura(String dataAbertura) {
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

  public PessoaJuridicaDTO dataAtualizacaoReceita(String dataAtualizacaoReceita) {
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

  public PessoaJuridicaDTO dataEncerramento(String dataEncerramento) {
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

  public PessoaJuridicaDTO documentos(List<DocumentoDTO> documentos) {
    this.documentos = documentos;
    return this;
  }

  public PessoaJuridicaDTO addDocumentosItem(DocumentoDTO documentosItem) {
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

  public PessoaJuridicaDTO email(String email) {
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

  public PessoaJuridicaDTO enderecos(List<EnderecoDTO> enderecos) {
    this.enderecos = enderecos;
    return this;
  }

  public PessoaJuridicaDTO addEnderecosItem(EnderecoDTO enderecosItem) {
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

  public PessoaJuridicaDTO estrangeiro(Boolean estrangeiro) {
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

  public PessoaJuridicaDTO id(Long id) {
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

  public PessoaJuridicaDTO matriz(Boolean matriz) {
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

  public PessoaJuridicaDTO naturezaJuridica(NaturezaJuridicaDTO naturezaJuridica) {
    this.naturezaJuridica = naturezaJuridica;
    return this;
  }

  /**
   * Natureza jurídica da pessoa jurídica
   * @return naturezaJuridica
  **/
  @ApiModelProperty(required = true, value = "Natureza jurídica da pessoa jurídica")
  @NotNull

  @Valid

  public NaturezaJuridicaDTO getNaturezaJuridica() {
    return naturezaJuridica;
  }

  public void setNaturezaJuridica(NaturezaJuridicaDTO naturezaJuridica) {
    this.naturezaJuridica = naturezaJuridica;
  }

  public PessoaJuridicaDTO nomeFantasia(String nomeFantasia) {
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

  public PessoaJuridicaDTO opcaoSimples(Boolean opcaoSimples) {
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

  public PessoaJuridicaDTO orgaoPublico(Boolean orgaoPublico) {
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

  public PessoaJuridicaDTO pessoaFisicaResponsavel(PessoaFisicaDTO pessoaFisicaResponsavel) {
    this.pessoaFisicaResponsavel = pessoaFisicaResponsavel;
    return this;
  }

  /**
   * Pessoa física responsável pela pessoa jurídica
   * @return pessoaFisicaResponsavel
  **/
  @ApiModelProperty(value = "Pessoa física responsável pela pessoa jurídica")

  @Valid

  public PessoaFisicaDTO getPessoaFisicaResponsavel() {
    return pessoaFisicaResponsavel;
  }

  public void setPessoaFisicaResponsavel(PessoaFisicaDTO pessoaFisicaResponsavel) {
    this.pessoaFisicaResponsavel = pessoaFisicaResponsavel;
  }

  public PessoaJuridicaDTO pessoaMatriz(PessoaJuridicaDTO pessoaMatriz) {
    this.pessoaMatriz = pessoaMatriz;
    return this;
  }

  /**
   * Pessoa jurídica matriz
   * @return pessoaMatriz
  **/
  @ApiModelProperty(value = "Pessoa jurídica matriz")

  @Valid

  public PessoaJuridicaDTO getPessoaMatriz() {
    return pessoaMatriz;
  }

  public void setPessoaMatriz(PessoaJuridicaDTO pessoaMatriz) {
    this.pessoaMatriz = pessoaMatriz;
  }

  public PessoaJuridicaDTO porte(PorteEnum porte) {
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

  public PessoaJuridicaDTO ramoAtividadePrincipal(RamoAtividadeDTO ramoAtividadePrincipal) {
    this.ramoAtividadePrincipal = ramoAtividadePrincipal;
    return this;
  }

  /**
   * Ramo de atividade principal da pessoa jurídica
   * @return ramoAtividadePrincipal
  **/
  @ApiModelProperty(value = "Ramo de atividade principal da pessoa jurídica")

  @Valid

  public RamoAtividadeDTO getRamoAtividadePrincipal() {
    return ramoAtividadePrincipal;
  }

  public void setRamoAtividadePrincipal(RamoAtividadeDTO ramoAtividadePrincipal) {
    this.ramoAtividadePrincipal = ramoAtividadePrincipal;
  }

  public PessoaJuridicaDTO ramosAtividade(List<RamoAtividadeDTO> ramosAtividade) {
    this.ramosAtividade = ramosAtividade;
    return this;
  }

  public PessoaJuridicaDTO addRamosAtividadeItem(RamoAtividadeDTO ramosAtividadeItem) {
    if (this.ramosAtividade == null) {
      this.ramosAtividade = new ArrayList<RamoAtividadeDTO>();
    }
    this.ramosAtividade.add(ramosAtividadeItem);
    return this;
  }

  /**
   * Lista de outros ramos de atividade que a pessoa jurídica atua
   * @return ramosAtividade
  **/
  @ApiModelProperty(value = "Lista de outros ramos de atividade que a pessoa jurídica atua")

  @Valid

  public List<RamoAtividadeDTO> getRamosAtividade() {
    return ramosAtividade;
  }

  public void setRamosAtividade(List<RamoAtividadeDTO> ramosAtividade) {
    this.ramosAtividade = ramosAtividade;
  }

  public PessoaJuridicaDTO razaoSocial(String razaoSocial) {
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

  public PessoaJuridicaDTO redesSociais(List<RedeSocialDTO> redesSociais) {
    this.redesSociais = redesSociais;
    return this;
  }

  public PessoaJuridicaDTO addRedesSociaisItem(RedeSocialDTO redesSociaisItem) {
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

  public PessoaJuridicaDTO telefones(List<TelefoneDTO> telefones) {
    this.telefones = telefones;
    return this;
  }

  public PessoaJuridicaDTO addTelefonesItem(TelefoneDTO telefonesItem) {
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

  public PessoaJuridicaDTO tipoPessoa(TipoPessoaEnum tipoPessoa) {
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

  public PessoaJuridicaDTO valorLimiteRpv(BigDecimal valorLimiteRpv) {
    this.valorLimiteRpv = valorLimiteRpv;
    return this;
  }

  /**
   * Valor limite, em reais, para expedião de Requisição de Pequeno Valor. Apenas se aplica a entes públicos.
   * @return valorLimiteRpv
  **/
  @ApiModelProperty(value = "Valor limite, em reais, para expedião de Requisição de Pequeno Valor. Apenas se aplica a entes públicos.")

  @Valid

  public BigDecimal getValorLimiteRpv() {
    return valorLimiteRpv;
  }

  public void setValorLimiteRpv(BigDecimal valorLimiteRpv) {
    this.valorLimiteRpv = valorLimiteRpv;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PessoaJuridicaDTO pessoaJuridicaDTO = (PessoaJuridicaDTO) o;
    return Objects.equals(this.ativo, pessoaJuridicaDTO.ativo) &&
        Objects.equals(this.cnpj, pessoaJuridicaDTO.cnpj) &&
        Objects.equals(this.cnpjSucedida, pessoaJuridicaDTO.cnpjSucedida) &&
        Objects.equals(this.cnpjSucessora, pessoaJuridicaDTO.cnpjSucessora) &&
        Objects.equals(this.contadorResponsavel, pessoaJuridicaDTO.contadorResponsavel) &&
        Objects.equals(this.dataAbertura, pessoaJuridicaDTO.dataAbertura) &&
        Objects.equals(this.dataAtualizacaoReceita, pessoaJuridicaDTO.dataAtualizacaoReceita) &&
        Objects.equals(this.dataEncerramento, pessoaJuridicaDTO.dataEncerramento) &&
        Objects.equals(this.documentos, pessoaJuridicaDTO.documentos) &&
        Objects.equals(this.email, pessoaJuridicaDTO.email) &&
        Objects.equals(this.enderecos, pessoaJuridicaDTO.enderecos) &&
        Objects.equals(this.estrangeiro, pessoaJuridicaDTO.estrangeiro) &&
        Objects.equals(this.id, pessoaJuridicaDTO.id) &&
        Objects.equals(this.matriz, pessoaJuridicaDTO.matriz) &&
        Objects.equals(this.naturezaJuridica, pessoaJuridicaDTO.naturezaJuridica) &&
        Objects.equals(this.nomeFantasia, pessoaJuridicaDTO.nomeFantasia) &&
        Objects.equals(this.opcaoSimples, pessoaJuridicaDTO.opcaoSimples) &&
        Objects.equals(this.orgaoPublico, pessoaJuridicaDTO.orgaoPublico) &&
        Objects.equals(this.pessoaFisicaResponsavel, pessoaJuridicaDTO.pessoaFisicaResponsavel) &&
        Objects.equals(this.pessoaMatriz, pessoaJuridicaDTO.pessoaMatriz) &&
        Objects.equals(this.porte, pessoaJuridicaDTO.porte) &&
        Objects.equals(this.ramoAtividadePrincipal, pessoaJuridicaDTO.ramoAtividadePrincipal) &&
        Objects.equals(this.ramosAtividade, pessoaJuridicaDTO.ramosAtividade) &&
        Objects.equals(this.razaoSocial, pessoaJuridicaDTO.razaoSocial) &&
        Objects.equals(this.redesSociais, pessoaJuridicaDTO.redesSociais) &&
        Objects.equals(this.telefones, pessoaJuridicaDTO.telefones) &&
        Objects.equals(this.tipoPessoa, pessoaJuridicaDTO.tipoPessoa) &&
        Objects.equals(this.valorLimiteRpv, pessoaJuridicaDTO.valorLimiteRpv);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, cnpj, cnpjSucedida, cnpjSucessora, contadorResponsavel, dataAbertura, dataAtualizacaoReceita, dataEncerramento, documentos, email, enderecos, estrangeiro, id, matriz, naturezaJuridica, nomeFantasia, opcaoSimples, orgaoPublico, pessoaFisicaResponsavel, pessoaMatriz, porte, ramoAtividadePrincipal, ramosAtividade, razaoSocial, redesSociais, telefones, tipoPessoa, valorLimiteRpv);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PessoaJuridicaDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    cnpj: ").append(toIndentedString(cnpj)).append("\n");
    sb.append("    cnpjSucedida: ").append(toIndentedString(cnpjSucedida)).append("\n");
    sb.append("    cnpjSucessora: ").append(toIndentedString(cnpjSucessora)).append("\n");
    sb.append("    contadorResponsavel: ").append(toIndentedString(contadorResponsavel)).append("\n");
    sb.append("    dataAbertura: ").append(toIndentedString(dataAbertura)).append("\n");
    sb.append("    dataAtualizacaoReceita: ").append(toIndentedString(dataAtualizacaoReceita)).append("\n");
    sb.append("    dataEncerramento: ").append(toIndentedString(dataEncerramento)).append("\n");
    sb.append("    documentos: ").append(toIndentedString(documentos)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    enderecos: ").append(toIndentedString(enderecos)).append("\n");
    sb.append("    estrangeiro: ").append(toIndentedString(estrangeiro)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    matriz: ").append(toIndentedString(matriz)).append("\n");
    sb.append("    naturezaJuridica: ").append(toIndentedString(naturezaJuridica)).append("\n");
    sb.append("    nomeFantasia: ").append(toIndentedString(nomeFantasia)).append("\n");
    sb.append("    opcaoSimples: ").append(toIndentedString(opcaoSimples)).append("\n");
    sb.append("    orgaoPublico: ").append(toIndentedString(orgaoPublico)).append("\n");
    sb.append("    pessoaFisicaResponsavel: ").append(toIndentedString(pessoaFisicaResponsavel)).append("\n");
    sb.append("    pessoaMatriz: ").append(toIndentedString(pessoaMatriz)).append("\n");
    sb.append("    porte: ").append(toIndentedString(porte)).append("\n");
    sb.append("    ramoAtividadePrincipal: ").append(toIndentedString(ramoAtividadePrincipal)).append("\n");
    sb.append("    ramosAtividade: ").append(toIndentedString(ramosAtividade)).append("\n");
    sb.append("    razaoSocial: ").append(toIndentedString(razaoSocial)).append("\n");
    sb.append("    redesSociais: ").append(toIndentedString(redesSociais)).append("\n");
    sb.append("    telefones: ").append(toIndentedString(telefones)).append("\n");
    sb.append("    tipoPessoa: ").append(toIndentedString(tipoPessoa)).append("\n");
    sb.append("    valorLimiteRpv: ").append(toIndentedString(valorLimiteRpv)).append("\n");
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

