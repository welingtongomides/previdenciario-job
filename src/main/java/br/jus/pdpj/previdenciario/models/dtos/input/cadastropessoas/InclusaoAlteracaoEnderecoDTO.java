package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InclusaoAlteracaoEnderecoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class InclusaoAlteracaoEnderecoDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("bairro")
  private String bairro = null;

  @JsonProperty("cep")
  private String cep = null;

  @JsonProperty("complemento")
  private String complemento = null;

  @JsonProperty("idMunicipio")
  private Long idMunicipio = null;

  @JsonProperty("idPais")
  private Long idPais = null;

  @JsonProperty("logradouro")
  private String logradouro = null;

  @JsonProperty("numero")
  private String numero = null;

  @JsonProperty("pontoReferencia")
  private String pontoReferencia = null;

  @JsonProperty("tipoLogradouro")
  private String tipoLogradouro = null;

  public InclusaoAlteracaoEnderecoDTO ativo(Boolean ativo) {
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

  public InclusaoAlteracaoEnderecoDTO bairro(String bairro) {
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

  public InclusaoAlteracaoEnderecoDTO cep(String cep) {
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

  public InclusaoAlteracaoEnderecoDTO complemento(String complemento) {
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

  public InclusaoAlteracaoEnderecoDTO idMunicipio(Long idMunicipio) {
    this.idMunicipio = idMunicipio;
    return this;
  }

  /**
   * Id do município do endereço
   * @return idMunicipio
  **/
  @ApiModelProperty(value = "Id do município do endereço")


  public Long getIdMunicipio() {
    return idMunicipio;
  }

  public void setIdMunicipio(Long idMunicipio) {
    this.idMunicipio = idMunicipio;
  }

  public InclusaoAlteracaoEnderecoDTO idPais(Long idPais) {
    this.idPais = idPais;
    return this;
  }

  /**
   * País do endereço. Presume-se Brasil se nenhum for informado.
   * @return idPais
  **/
  @ApiModelProperty(value = "País do endereço. Presume-se Brasil se nenhum for informado.")


  public Long getIdPais() {
    return idPais;
  }

  public void setIdPais(Long idPais) {
    this.idPais = idPais;
  }

  public InclusaoAlteracaoEnderecoDTO logradouro(String logradouro) {
    this.logradouro = logradouro;
    return this;
  }

  /**
   * Logradouro do endereço
   * @return logradouro
  **/
  @ApiModelProperty(required = true, value = "Logradouro do endereço")
  @NotNull


  public String getLogradouro() {
    return logradouro;
  }

  public void setLogradouro(String logradouro) {
    this.logradouro = logradouro;
  }

  public InclusaoAlteracaoEnderecoDTO numero(String numero) {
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

  public InclusaoAlteracaoEnderecoDTO pontoReferencia(String pontoReferencia) {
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

  public InclusaoAlteracaoEnderecoDTO tipoLogradouro(String tipoLogradouro) {
    this.tipoLogradouro = tipoLogradouro;
    return this;
  }

  /**
   * Tipo do logradouro
   * @return tipoLogradouro
  **/
  @ApiModelProperty(required = true, value = "Tipo do logradouro")
  @NotNull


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
    InclusaoAlteracaoEnderecoDTO inclusaoAlteracaoEnderecoDTO = (InclusaoAlteracaoEnderecoDTO) o;
    return Objects.equals(this.ativo, inclusaoAlteracaoEnderecoDTO.ativo) &&
        Objects.equals(this.bairro, inclusaoAlteracaoEnderecoDTO.bairro) &&
        Objects.equals(this.cep, inclusaoAlteracaoEnderecoDTO.cep) &&
        Objects.equals(this.complemento, inclusaoAlteracaoEnderecoDTO.complemento) &&
        Objects.equals(this.idMunicipio, inclusaoAlteracaoEnderecoDTO.idMunicipio) &&
        Objects.equals(this.idPais, inclusaoAlteracaoEnderecoDTO.idPais) &&
        Objects.equals(this.logradouro, inclusaoAlteracaoEnderecoDTO.logradouro) &&
        Objects.equals(this.numero, inclusaoAlteracaoEnderecoDTO.numero) &&
        Objects.equals(this.pontoReferencia, inclusaoAlteracaoEnderecoDTO.pontoReferencia) &&
        Objects.equals(this.tipoLogradouro, inclusaoAlteracaoEnderecoDTO.tipoLogradouro);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, bairro, cep, complemento, idMunicipio, idPais, logradouro, numero, pontoReferencia, tipoLogradouro);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InclusaoAlteracaoEnderecoDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    bairro: ").append(toIndentedString(bairro)).append("\n");
    sb.append("    cep: ").append(toIndentedString(cep)).append("\n");
    sb.append("    complemento: ").append(toIndentedString(complemento)).append("\n");
    sb.append("    idMunicipio: ").append(toIndentedString(idMunicipio)).append("\n");
    sb.append("    idPais: ").append(toIndentedString(idPais)).append("\n");
    sb.append("    logradouro: ").append(toIndentedString(logradouro)).append("\n");
    sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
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

