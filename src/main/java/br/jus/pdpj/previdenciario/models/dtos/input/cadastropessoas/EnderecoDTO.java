package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * EnderecoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class EnderecoDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("bairro")
  private String bairro = null;

  @JsonProperty("cep")
  private String cep = null;

  @JsonProperty("complemento")
  private String complemento = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("idEndereco")
  private Long idEndereco = null;

  @JsonProperty("latitude")
  private Double latitude = null;

  @JsonProperty("logradouro")
  private String logradouro = null;

  @JsonProperty("longitude")
  private Double longitude = null;

  @JsonProperty("municipio")
  private MunicipioDTO municipio = null;

  @JsonProperty("numero")
  private String numero = null;

  @JsonProperty("obtidoReceitaFederal")
  private Boolean obtidoReceitaFederal = null;

  @JsonProperty("pais")
  private PaisDTO pais = null;

  @JsonProperty("pontoReferencia")
  private String pontoReferencia = null;

  @JsonProperty("tipoLogradouro")
  private String tipoLogradouro = null;

  public EnderecoDTO ativo(Boolean ativo) {
    this.ativo = ativo;
    return this;
  }

  /**
   * Se ativo ou não
   * @return ativo
  **/
  @ApiModelProperty(value = "Se ativo ou não")


  public Boolean isAtivo() {
    return ativo;
  }

  public void setAtivo(Boolean ativo) {
    this.ativo = ativo;
  }

  public EnderecoDTO bairro(String bairro) {
    this.bairro = bairro;
    return this;
  }

  /**
   * Bairro
   * @return bairro
  **/
  @ApiModelProperty(value = "Bairro")


  public String getBairro() {
    return bairro;
  }

  public void setBairro(String bairro) {
    this.bairro = bairro;
  }

  public EnderecoDTO cep(String cep) {
    this.cep = cep;
    return this;
  }

  /**
   * Número do CEP
   * @return cep
  **/
  @ApiModelProperty(value = "Número do CEP")


  public String getCep() {
    return cep;
  }

  public void setCep(String cep) {
    this.cep = cep;
  }

  public EnderecoDTO complemento(String complemento) {
    this.complemento = complemento;
    return this;
  }

  /**
   * Complemento, se houver
   * @return complemento
  **/
  @ApiModelProperty(value = "Complemento, se houver")


  public String getComplemento() {
    return complemento;
  }

  public void setComplemento(String complemento) {
    this.complemento = complemento;
  }

  public EnderecoDTO id(Long id) {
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

  public EnderecoDTO idEndereco(Long idEndereco) {
    this.idEndereco = idEndereco;
    return this;
  }

  /**
   * ID no Serviço de Endereço
   * @return idEndereco
  **/
  @ApiModelProperty(value = "ID no Serviço de Endereço")


  public Long getIdEndereco() {
    return idEndereco;
  }

  public void setIdEndereco(Long idEndereco) {
    this.idEndereco = idEndereco;
  }

  public EnderecoDTO latitude(Double latitude) {
    this.latitude = latitude;
    return this;
  }

  /**
   * Coordenada de latitude
   * @return latitude
  **/
  @ApiModelProperty(value = "Coordenada de latitude")


  public Double getLatitude() {
    return latitude;
  }

  public void setLatitude(Double latitude) {
    this.latitude = latitude;
  }

  public EnderecoDTO logradouro(String logradouro) {
    this.logradouro = logradouro;
    return this;
  }

  /**
   * Logradouro do endereço
   * @return logradouro
  **/
  @ApiModelProperty(value = "Logradouro do endereço")


  public String getLogradouro() {
    return logradouro;
  }

  public void setLogradouro(String logradouro) {
    this.logradouro = logradouro;
  }

  public EnderecoDTO longitude(Double longitude) {
    this.longitude = longitude;
    return this;
  }

  /**
   * Coordenada de longitude
   * @return longitude
  **/
  @ApiModelProperty(value = "Coordenada de longitude")


  public Double getLongitude() {
    return longitude;
  }

  public void setLongitude(Double longitude) {
    this.longitude = longitude;
  }

  public EnderecoDTO municipio(MunicipioDTO municipio) {
    this.municipio = municipio;
    return this;
  }

  /**
   * Município do endereço
   * @return municipio
  **/
  @ApiModelProperty(value = "Município do endereço")

  @Valid

  public MunicipioDTO getMunicipio() {
    return municipio;
  }

  public void setMunicipio(MunicipioDTO municipio) {
    this.municipio = municipio;
  }

  public EnderecoDTO numero(String numero) {
    this.numero = numero;
    return this;
  }

  /**
   * Número, se houver
   * @return numero
  **/
  @ApiModelProperty(value = "Número, se houver")


  public String getNumero() {
    return numero;
  }

  public void setNumero(String numero) {
    this.numero = numero;
  }

  public EnderecoDTO obtidoReceitaFederal(Boolean obtidoReceitaFederal) {
    this.obtidoReceitaFederal = obtidoReceitaFederal;
    return this;
  }

  /**
   * Se obtido da Receita Federal ou não
   * @return obtidoReceitaFederal
  **/
  @ApiModelProperty(readOnly = true, value = "Se obtido da Receita Federal ou não")


  public Boolean isObtidoReceitaFederal() {
    return obtidoReceitaFederal;
  }

  public void setObtidoReceitaFederal(Boolean obtidoReceitaFederal) {
    this.obtidoReceitaFederal = obtidoReceitaFederal;
  }

  public EnderecoDTO pais(PaisDTO pais) {
    this.pais = pais;
    return this;
  }

  /**
   * País do endereço. Presume-se Brasil se nenhum for informado.
   * @return pais
  **/
  @ApiModelProperty(value = "País do endereço. Presume-se Brasil se nenhum for informado.")

  @Valid

  public PaisDTO getPais() {
    return pais;
  }

  public void setPais(PaisDTO pais) {
    this.pais = pais;
  }

  public EnderecoDTO pontoReferencia(String pontoReferencia) {
    this.pontoReferencia = pontoReferencia;
    return this;
  }

  /**
   * Ponto de referência, se houver
   * @return pontoReferencia
  **/
  @ApiModelProperty(value = "Ponto de referência, se houver")


  public String getPontoReferencia() {
    return pontoReferencia;
  }

  public void setPontoReferencia(String pontoReferencia) {
    this.pontoReferencia = pontoReferencia;
  }

  public EnderecoDTO tipoLogradouro(String tipoLogradouro) {
    this.tipoLogradouro = tipoLogradouro;
    return this;
  }

  /**
   * Tipo do logradouro
   * @return tipoLogradouro
  **/
  @ApiModelProperty(value = "Tipo do logradouro")


  public String getTipoLogradouro() {
    return tipoLogradouro;
  }

  public void setTipoLogradouro(String tipoLogradouro) {
    this.tipoLogradouro = tipoLogradouro;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EnderecoDTO enderecoDTO = (EnderecoDTO) o;
    return Objects.equals(this.ativo, enderecoDTO.ativo) &&
        Objects.equals(this.bairro, enderecoDTO.bairro) &&
        Objects.equals(this.cep, enderecoDTO.cep) &&
        Objects.equals(this.complemento, enderecoDTO.complemento) &&
        Objects.equals(this.id, enderecoDTO.id) &&
        Objects.equals(this.idEndereco, enderecoDTO.idEndereco) &&
        Objects.equals(this.latitude, enderecoDTO.latitude) &&
        Objects.equals(this.logradouro, enderecoDTO.logradouro) &&
        Objects.equals(this.longitude, enderecoDTO.longitude) &&
        Objects.equals(this.municipio, enderecoDTO.municipio) &&
        Objects.equals(this.numero, enderecoDTO.numero) &&
        Objects.equals(this.obtidoReceitaFederal, enderecoDTO.obtidoReceitaFederal) &&
        Objects.equals(this.pais, enderecoDTO.pais) &&
        Objects.equals(this.pontoReferencia, enderecoDTO.pontoReferencia) &&
        Objects.equals(this.tipoLogradouro, enderecoDTO.tipoLogradouro);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, bairro, cep, complemento, id, idEndereco, latitude, logradouro, longitude, municipio, numero, obtidoReceitaFederal, pais, pontoReferencia, tipoLogradouro);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnderecoDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    bairro: ").append(toIndentedString(bairro)).append("\n");
    sb.append("    cep: ").append(toIndentedString(cep)).append("\n");
    sb.append("    complemento: ").append(toIndentedString(complemento)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    idEndereco: ").append(toIndentedString(idEndereco)).append("\n");
    sb.append("    latitude: ").append(toIndentedString(latitude)).append("\n");
    sb.append("    logradouro: ").append(toIndentedString(logradouro)).append("\n");
    sb.append("    longitude: ").append(toIndentedString(longitude)).append("\n");
    sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
    sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
    sb.append("    obtidoReceitaFederal: ").append(toIndentedString(obtidoReceitaFederal)).append("\n");
    sb.append("    pais: ").append(toIndentedString(pais)).append("\n");
    sb.append("    pontoReferencia: ").append(toIndentedString(pontoReferencia)).append("\n");
    sb.append("    tipoLogradouro: ").append(toIndentedString(tipoLogradouro)).append("\n");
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

