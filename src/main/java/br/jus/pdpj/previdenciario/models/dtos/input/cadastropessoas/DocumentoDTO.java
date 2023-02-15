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
 * DocumentoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class DocumentoDTO   {
  @JsonProperty("ativo")
  private Boolean ativo = null;

  @JsonProperty("dataExpedicao")
  private OffsetDateTime dataExpedicao = null;

  @JsonProperty("dataValidade")
  private OffsetDateTime dataValidade = null;

  @JsonProperty("id")
  private Long id = null;

  /**
   * Admite os seguintes valores: CI, CNH, TE, CN, CC, PAS, CT, RIC, CMF, PIS_PASEP, CEI, NIT, CP, IF, OAB, RJC, RGE, NB. Vide definição XSD do DATAJUD
   */
  public enum ModalidadeEnum {
    CI("CI"),
    
    CNH("CNH"),
    
    TE("TE"),
    
    CN("CN"),
    
    CC("CC"),
    
    PAS("PAS"),
    
    CT("CT"),
    
    RIC("RIC"),
    
    CMF("CMF"),
    
    PIS_PASEP("PIS_PASEP"),
    
    CEI("CEI"),
    
    NIT("NIT"),
    
    CP("CP"),
    
    IF("IF"),
    
    OAB("OAB"),
    
    RJC("RJC"),
    
    RGE("RGE"),
    
    NB("NB");

    private String value;

    ModalidadeEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ModalidadeEnum fromValue(String text) {
      for (ModalidadeEnum b : ModalidadeEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("modalidade")
  private ModalidadeEnum modalidade = null;

  @JsonProperty("numero")
  private String numero = null;

  @JsonProperty("obtidoReceitaFederal")
  private Boolean obtidoReceitaFederal = null;

  @JsonProperty("orgaoExpedidor")
  private String orgaoExpedidor = null;

  @JsonProperty("ufExpedicao")
  private String ufExpedicao = null;

  public DocumentoDTO ativo(Boolean ativo) {
    this.ativo = ativo;
    return this;
  }

  /**
   * Se este documento está ativo ou não
   * @return ativo
  **/
  @ApiModelProperty(value = "Se este documento está ativo ou não")


  public Boolean isAtivo() {
    return ativo;
  }

  public void setAtivo(Boolean ativo) {
    this.ativo = ativo;
  }

  public DocumentoDTO dataExpedicao(OffsetDateTime dataExpedicao) {
    this.dataExpedicao = dataExpedicao;
    return this;
  }

  /**
   * Data de expedição do documento
   * @return dataExpedicao
  **/
  @ApiModelProperty(example = "01/12/2020", value = "Data de expedição do documento")

  @Valid

  public OffsetDateTime getDataExpedicao() {
    return dataExpedicao;
  }

  public void setDataExpedicao(OffsetDateTime dataExpedicao) {
    this.dataExpedicao = dataExpedicao;
  }

  public DocumentoDTO dataValidade(OffsetDateTime dataValidade) {
    this.dataValidade = dataValidade;
    return this;
  }

  /**
   * Data de validade do documento
   * @return dataValidade
  **/
  @ApiModelProperty(example = "01/12/2021", value = "Data de validade do documento")

  @Valid

  public OffsetDateTime getDataValidade() {
    return dataValidade;
  }

  public void setDataValidade(OffsetDateTime dataValidade) {
    this.dataValidade = dataValidade;
  }

  public DocumentoDTO id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Id
   * @return id
  **/
  @ApiModelProperty(readOnly = true, value = "Id")


  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public DocumentoDTO modalidade(ModalidadeEnum modalidade) {
    this.modalidade = modalidade;
    return this;
  }

  /**
   * Admite os seguintes valores: CI, CNH, TE, CN, CC, PAS, CT, RIC, CMF, PIS_PASEP, CEI, NIT, CP, IF, OAB, RJC, RGE, NB. Vide definição XSD do DATAJUD
   * @return modalidade
  **/
  @ApiModelProperty(required = true, value = "Admite os seguintes valores: CI, CNH, TE, CN, CC, PAS, CT, RIC, CMF, PIS_PASEP, CEI, NIT, CP, IF, OAB, RJC, RGE, NB. Vide definição XSD do DATAJUD")
  @NotNull


  public ModalidadeEnum getModalidade() {
    return modalidade;
  }

  public void setModalidade(ModalidadeEnum modalidade) {
    this.modalidade = modalidade;
  }

  public DocumentoDTO numero(String numero) {
    this.numero = numero;
    return this;
  }

  /**
   * Número do documento de identificação
   * @return numero
  **/
  @ApiModelProperty(example = "1.234.567", required = true, value = "Número do documento de identificação")
  @NotNull


  public String getNumero() {
    return numero;
  }

  public void setNumero(String numero) {
    this.numero = numero;
  }

  public DocumentoDTO obtidoReceitaFederal(Boolean obtidoReceitaFederal) {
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

  public DocumentoDTO orgaoExpedidor(String orgaoExpedidor) {
    this.orgaoExpedidor = orgaoExpedidor;
    return this;
  }

  /**
   * Órgão expedidor do documento
   * @return orgaoExpedidor
  **/
  @ApiModelProperty(example = "SSP", value = "Órgão expedidor do documento")


  public String getOrgaoExpedidor() {
    return orgaoExpedidor;
  }

  public void setOrgaoExpedidor(String orgaoExpedidor) {
    this.orgaoExpedidor = orgaoExpedidor;
  }

  public DocumentoDTO ufExpedicao(String ufExpedicao) {
    this.ufExpedicao = ufExpedicao;
    return this;
  }

  /**
   * UF de expedição do documento
   * @return ufExpedicao
  **/
  @ApiModelProperty(example = "RN", value = "UF de expedição do documento")


  public String getUfExpedicao() {
    return ufExpedicao;
  }

  public void setUfExpedicao(String ufExpedicao) {
    this.ufExpedicao = ufExpedicao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DocumentoDTO documentoDTO = (DocumentoDTO) o;
    return Objects.equals(this.ativo, documentoDTO.ativo) &&
        Objects.equals(this.dataExpedicao, documentoDTO.dataExpedicao) &&
        Objects.equals(this.dataValidade, documentoDTO.dataValidade) &&
        Objects.equals(this.id, documentoDTO.id) &&
        Objects.equals(this.modalidade, documentoDTO.modalidade) &&
        Objects.equals(this.numero, documentoDTO.numero) &&
        Objects.equals(this.obtidoReceitaFederal, documentoDTO.obtidoReceitaFederal) &&
        Objects.equals(this.orgaoExpedidor, documentoDTO.orgaoExpedidor) &&
        Objects.equals(this.ufExpedicao, documentoDTO.ufExpedicao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ativo, dataExpedicao, dataValidade, id, modalidade, numero, obtidoReceitaFederal, orgaoExpedidor, ufExpedicao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DocumentoDTO {\n");
    
    sb.append("    ativo: ").append(toIndentedString(ativo)).append("\n");
    sb.append("    dataExpedicao: ").append(toIndentedString(dataExpedicao)).append("\n");
    sb.append("    dataValidade: ").append(toIndentedString(dataValidade)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    modalidade: ").append(toIndentedString(modalidade)).append("\n");
    sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
    sb.append("    obtidoReceitaFederal: ").append(toIndentedString(obtidoReceitaFederal)).append("\n");
    sb.append("    orgaoExpedidor: ").append(toIndentedString(orgaoExpedidor)).append("\n");
    sb.append("    ufExpedicao: ").append(toIndentedString(ufExpedicao)).append("\n");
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

