package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.time.OffsetDateTime;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

import io.swagger.annotations.ApiModelProperty;

/**
 * RelacionamentoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class RelacionamentoDTO   {
  @JsonProperty("dataFim")
  private OffsetDateTime dataFim = null;

  @JsonProperty("dataInicio")
  private OffsetDateTime dataInicio = null;

  @JsonProperty("id")
  private Long id = null;

  @JsonProperty("numeroProcesso")
  private String numeroProcesso = null;

  @JsonProperty("pessoaPrincipal")
  private PessoaConsultaDTO pessoaPrincipal = null;

  @JsonProperty("pessoaRelacionada")
  private PessoaConsultaDTO pessoaRelacionada = null;

  /**
   * Tipo do relacionamento
   */
  public enum TipoRelacionamentoEnum {
    SOCIEDADE_SOCIO("SOCIEDADE_SOCIO"),
    
    SOCIEDADE_SOCIO_ADMINISTRADOR("SOCIEDADE_SOCIO_ADMINISTRADOR"),
    
    EMPRESA_ADMINISTRADOR("EMPRESA_ADMINISTRADOR"),
    
    EMPRESA_INDIVIDUAL_EMPRESARIO("EMPRESA_INDIVIDUAL_EMPRESARIO"),
    
    ORGAO_PUBLICO_ADMINISTRADOR("ORGAO_PUBLICO_ADMINISTRADOR"),
    
    ORGAO_PUBLICO_SERVIDOR("ORGAO_PUBLICO_SERVIDOR"),
    
    PESSOA_ADVOGADO("PESSOA_ADVOGADO"),
    
    PESSOA_PROCURADOR("PESSOA_PROCURADOR"),
    
    PAI_FILHO("PAI_FILHO"),
    
    MAE_FILHO("MAE_FILHO"),
    
    PESSOA_FISICA_CURADOR("PESSOA_FISICA_CURADOR"),
    
    PESSOA_FISICA_TUTOR("PESSOA_FISICA_TUTOR"),
    
    CRIANCA_ADOLESCENTE_GUARDIAO("CRIANCA_ADOLESCENTE_GUARDIAO"),
    
    PESSOA_JURIDICA_RESPONSAVEL_RECEITA("PESSOA_JURIDICA_RESPONSAVEL_RECEITA"),
    
    PESSOA_JURIDICA_CONTADOR_RECEITA("PESSOA_JURIDICA_CONTADOR_RECEITA"),
    
    PAI_SOCIOAFETIVO_FILHO("PAI_SOCIOAFETIVO_FILHO"),
    
    MAE_SOCIOAFETIVA_FILHO("MAE_SOCIOAFETIVA_FILHO");

    private String value;

    TipoRelacionamentoEnum(String value) {
      this.value = value;
    }

    @Override
    @JsonValue
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static TipoRelacionamentoEnum fromValue(String text) {
      for (TipoRelacionamentoEnum b : TipoRelacionamentoEnum.values()) {
        if (String.valueOf(b.value).equals(text)) {
          return b;
        }
      }
      return null;
    }
  }

  @JsonProperty("tipoRelacionamento")
  private TipoRelacionamentoEnum tipoRelacionamento = null;

  public RelacionamentoDTO dataFim(OffsetDateTime dataFim) {
    this.dataFim = dataFim;
    return this;
  }

  /**
   * Data do fim do relacionamento
   * @return dataFim
  **/
  @ApiModelProperty(value = "Data do fim do relacionamento")

  @Valid

  public OffsetDateTime getDataFim() {
    return dataFim;
  }

  public void setDataFim(OffsetDateTime dataFim) {
    this.dataFim = dataFim;
  }

  public RelacionamentoDTO dataInicio(OffsetDateTime dataInicio) {
    this.dataInicio = dataInicio;
    return this;
  }

  /**
   * Data do início do relacionamento
   * @return dataInicio
  **/
  @ApiModelProperty(value = "Data do início do relacionamento")

  @Valid

  public OffsetDateTime getDataInicio() {
    return dataInicio;
  }

  public void setDataInicio(OffsetDateTime dataInicio) {
    this.dataInicio = dataInicio;
  }

  public RelacionamentoDTO id(Long id) {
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

  public RelacionamentoDTO numeroProcesso(String numeroProcesso) {
    this.numeroProcesso = numeroProcesso;
    return this;
  }

  /**
   * Se for aplicável, o número do processo deste relacionamento
   * @return numeroProcesso
  **/
  @ApiModelProperty(value = "Se for aplicável, o número do processo deste relacionamento")


  public String getNumeroProcesso() {
    return numeroProcesso;
  }

  public void setNumeroProcesso(String numeroProcesso) {
    this.numeroProcesso = numeroProcesso;
  }

  public RelacionamentoDTO pessoaPrincipal(PessoaConsultaDTO pessoaPrincipal) {
    this.pessoaPrincipal = pessoaPrincipal;
    return this;
  }

  /**
   * Pessoa principal do relacionamento
   * @return pessoaPrincipal
  **/
  @ApiModelProperty(value = "Pessoa principal do relacionamento")

  @Valid

  public PessoaConsultaDTO getPessoaPrincipal() {
    return pessoaPrincipal;
  }

  public void setPessoaPrincipal(PessoaConsultaDTO pessoaPrincipal) {
    this.pessoaPrincipal = pessoaPrincipal;
  }

  public RelacionamentoDTO pessoaRelacionada(PessoaConsultaDTO pessoaRelacionada) {
    this.pessoaRelacionada = pessoaRelacionada;
    return this;
  }

  /**
   * Pessoa a quem a pessoa principal se relaciona
   * @return pessoaRelacionada
  **/
  @ApiModelProperty(value = "Pessoa a quem a pessoa principal se relaciona")

  @Valid

  public PessoaConsultaDTO getPessoaRelacionada() {
    return pessoaRelacionada;
  }

  public void setPessoaRelacionada(PessoaConsultaDTO pessoaRelacionada) {
    this.pessoaRelacionada = pessoaRelacionada;
  }

  public RelacionamentoDTO tipoRelacionamento(TipoRelacionamentoEnum tipoRelacionamento) {
    this.tipoRelacionamento = tipoRelacionamento;
    return this;
  }

  /**
   * Tipo do relacionamento
   * @return tipoRelacionamento
  **/
  @ApiModelProperty(value = "Tipo do relacionamento")


  public TipoRelacionamentoEnum getTipoRelacionamento() {
    return tipoRelacionamento;
  }

  public void setTipoRelacionamento(TipoRelacionamentoEnum tipoRelacionamento) {
    this.tipoRelacionamento = tipoRelacionamento;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RelacionamentoDTO relacionamentoDTO = (RelacionamentoDTO) o;
    return Objects.equals(this.dataFim, relacionamentoDTO.dataFim) &&
        Objects.equals(this.dataInicio, relacionamentoDTO.dataInicio) &&
        Objects.equals(this.id, relacionamentoDTO.id) &&
        Objects.equals(this.numeroProcesso, relacionamentoDTO.numeroProcesso) &&
        Objects.equals(this.pessoaPrincipal, relacionamentoDTO.pessoaPrincipal) &&
        Objects.equals(this.pessoaRelacionada, relacionamentoDTO.pessoaRelacionada) &&
        Objects.equals(this.tipoRelacionamento, relacionamentoDTO.tipoRelacionamento);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataFim, dataInicio, id, numeroProcesso, pessoaPrincipal, pessoaRelacionada, tipoRelacionamento);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RelacionamentoDTO {\n");
    
    sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    numeroProcesso: ").append(toIndentedString(numeroProcesso)).append("\n");
    sb.append("    pessoaPrincipal: ").append(toIndentedString(pessoaPrincipal)).append("\n");
    sb.append("    pessoaRelacionada: ").append(toIndentedString(pessoaRelacionada)).append("\n");
    sb.append("    tipoRelacionamento: ").append(toIndentedString(tipoRelacionamento)).append("\n");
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

