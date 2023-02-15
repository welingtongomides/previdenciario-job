package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.util.Objects;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * TelefoneDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class TelefoneDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("celular")
  private Boolean celular = null;

  @JsonProperty("ddd")
  private String ddd = null;

  @JsonProperty("ddi")
  private String ddi = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("numero")
  private String numero = null;

  @JsonProperty("obtidoReceitaFederal")
  private Boolean obtidoReceitaFederal = null;

  @JsonProperty("telegram")
  private Boolean telegram = null;

  @JsonProperty("whatsapp")
  private Boolean whatsapp = null;

  public TelefoneDTO ativo(Boolean ativo) {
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

  public TelefoneDTO celular(Boolean celular) {
    this.celular = celular;
    return this;
  }

  /**
   * Se é um número celular ou não
   * @return celular
  **/
  @ApiModelProperty(value = "Se é um número celular ou não")


  public Boolean isCelular() {
    return celular;
  }

  public void setCelular(Boolean celular) {
    this.celular = celular;
  }

  public TelefoneDTO ddd(String ddd) {
    this.ddd = ddd;
    return this;
  }

  /**
   * Código DDD (Discagem Direta à Distância)
   * @return ddd
  **/
  @ApiModelProperty(required = true, value = "Código DDD (Discagem Direta à Distância)")
  @NotNull


  public String getDdd() {
    return ddd;
  }

  public void setDdd(String ddd) {
    this.ddd = ddd;
  }

  public TelefoneDTO ddi(String ddi) {
    this.ddi = ddi;
    return this;
  }

  /**
   * Código DDI (Discagem Direta Internacional)
   * @return ddi
  **/
  @ApiModelProperty(value = "Código DDI (Discagem Direta Internacional)")


  public String getDdi() {
    return ddi;
  }

  public void setDdi(String ddi) {
    this.ddi = ddi;
  }

  public TelefoneDTO id(Long id) {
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

  public TelefoneDTO numero(String numero) {
    this.numero = numero;
    return this;
  }

  /**
   * Número do telefone
   * @return numero
  **/
  @ApiModelProperty(required = true, value = "Número do telefone")
  @NotNull


  public String getNumero() {
    return numero;
  }

  public void setNumero(String numero) {
    this.numero = numero;
  }

  public TelefoneDTO obtidoReceitaFederal(Boolean obtidoReceitaFederal) {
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

  public TelefoneDTO telegram(Boolean telegram) {
    this.telegram = telegram;
    return this;
  }

  /**
   * Se é um número com telegram ou não
   * @return telegram
  **/
  @ApiModelProperty(value = "Se é um número com telegram ou não")


  public Boolean isTelegram() {
    return telegram;
  }

  public void setTelegram(Boolean telegram) {
    this.telegram = telegram;
  }

  public TelefoneDTO whatsapp(Boolean whatsapp) {
    this.whatsapp = whatsapp;
    return this;
  }

  /**
   * Se é um número com whatsapp ou não
   * @return whatsapp
  **/
  @ApiModelProperty(value = "Se é um número com whatsapp ou não")


  public Boolean isWhatsapp() {
    return whatsapp;
  }

  public void setWhatsapp(Boolean whatsapp) {
    this.whatsapp = whatsapp;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TelefoneDTO telefoneDTO = (TelefoneDTO) o;
    return Objects.equals(this.ativo, telefoneDTO.ativo) &&
        Objects.equals(this.celular, telefoneDTO.celular) &&
        Objects.equals(this.ddd, telefoneDTO.ddd) &&
        Objects.equals(this.ddi, telefoneDTO.ddi) &&
        Objects.equals(this.id, telefoneDTO.id) &&
        Objects.equals(this.numero, telefoneDTO.numero) &&
        Objects.equals(this.obtidoReceitaFederal, telefoneDTO.obtidoReceitaFederal) &&
        Objects.equals(this.telegram, telefoneDTO.telegram) &&
        Objects.equals(this.whatsapp, telefoneDTO.whatsapp);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, celular, ddd, ddi, id, numero, obtidoReceitaFederal, telegram, whatsapp);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TelefoneDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    celular: ").append(toIndentedString(celular)).append("\n");
    sb.append("    ddd: ").append(toIndentedString(ddd)).append("\n");
    sb.append("    ddi: ").append(toIndentedString(ddi)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
    sb.append("    obtidoReceitaFederal: ").append(toIndentedString(obtidoReceitaFederal)).append("\n");
    sb.append("    telegram: ").append(toIndentedString(telegram)).append("\n");
    sb.append("    whatsapp: ").append(toIndentedString(whatsapp)).append("\n");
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

