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
 * InclusaoAlteracaoRelacionamentoDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class InclusaoAlteracaoRelacionamentoDTO   {
  @JsonProperty("dataFim")
  private OffsetDateTime dataFim = null;

  @JsonProperty("dataInicio")
  private OffsetDateTime dataInicio = null;

  @JsonProperty("idPessoaPrincipal")
  private Long idPessoaPrincipal = null;

  @JsonProperty("idPessoaRelacionada")
  private Long idPessoaRelacionada = null;

  @JsonProperty("numeroProcesso")
  private String numeroProcesso = null;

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

  public InclusaoAlteracaoRelacionamentoDTO dataFim(OffsetDateTime dataFim) {
    this.dataFim = dataFim;
    return this;
  }

  /**
   * Data do fim do relacionamento
   * @return dataFim
  **/
  @ApiModelProperty(example = "31/12/2020", value = "Data do fim do relacionamento")

  @Valid

  public OffsetDateTime getDataFim() {
    return dataFim;
  }

  public void setDataFim(OffsetDateTime dataFim) {
    this.dataFim = dataFim;
  }

  public InclusaoAlteracaoRelacionamentoDTO dataInicio(OffsetDateTime dataInicio) {
    this.dataInicio = dataInicio;
    return this;
  }

  /**
   * Data do início do relacionamento
   * @return dataInicio
  **/
  @ApiModelProperty(example = "01/01/2020", value = "Data do início do relacionamento")

  @Valid

  public OffsetDateTime getDataInicio() {
    return dataInicio;
  }

  public void setDataInicio(OffsetDateTime dataInicio) {
    this.dataInicio = dataInicio;
  }

  public InclusaoAlteracaoRelacionamentoDTO idPessoaPrincipal(Long idPessoaPrincipal) {
    this.idPessoaPrincipal = idPessoaPrincipal;
    return this;
  }

  /**
   * Id da pessoa a quem a pessoa principal se relaciona
   * @return idPessoaPrincipal
  **/
  @ApiModelProperty(readOnly = true, value = "Id da pessoa a quem a pessoa principal se relaciona")


  public Long getIdPessoaPrincipal() {
    return idPessoaPrincipal;
  }

  public void setIdPessoaPrincipal(Long idPessoaPrincipal) {
    this.idPessoaPrincipal = idPessoaPrincipal;
  }

  public InclusaoAlteracaoRelacionamentoDTO idPessoaRelacionada(Long idPessoaRelacionada) {
    this.idPessoaRelacionada = idPessoaRelacionada;
    return this;
  }

  /**
   * Id da pessoa a quem a pessoa principal se relaciona
   * @return idPessoaRelacionada
  **/
  @ApiModelProperty(required = true, value = "Id da pessoa a quem a pessoa principal se relaciona")
  @NotNull


  public Long getIdPessoaRelacionada() {
    return idPessoaRelacionada;
  }

  public void setIdPessoaRelacionada(Long idPessoaRelacionada) {
    this.idPessoaRelacionada = idPessoaRelacionada;
  }

  public InclusaoAlteracaoRelacionamentoDTO numeroProcesso(String numeroProcesso) {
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

  public InclusaoAlteracaoRelacionamentoDTO tipoRelacionamento(TipoRelacionamentoEnum tipoRelacionamento) {
    this.tipoRelacionamento = tipoRelacionamento;
    return this;
  }

  /**
   * Tipo do relacionamento
   * @return tipoRelacionamento
  **/
  @ApiModelProperty(required = true, value = "Tipo do relacionamento")
  @NotNull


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
    InclusaoAlteracaoRelacionamentoDTO inclusaoAlteracaoRelacionamentoDTO = (InclusaoAlteracaoRelacionamentoDTO) o;
    return Objects.equals(this.dataFim, inclusaoAlteracaoRelacionamentoDTO.dataFim) &&
        Objects.equals(this.dataInicio, inclusaoAlteracaoRelacionamentoDTO.dataInicio) &&
        Objects.equals(this.idPessoaPrincipal, inclusaoAlteracaoRelacionamentoDTO.idPessoaPrincipal) &&
        Objects.equals(this.idPessoaRelacionada, inclusaoAlteracaoRelacionamentoDTO.idPessoaRelacionada) &&
        Objects.equals(this.numeroProcesso, inclusaoAlteracaoRelacionamentoDTO.numeroProcesso) &&
        Objects.equals(this.tipoRelacionamento, inclusaoAlteracaoRelacionamentoDTO.tipoRelacionamento);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataFim, dataInicio, idPessoaPrincipal, idPessoaRelacionada, numeroProcesso, tipoRelacionamento);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InclusaoAlteracaoRelacionamentoDTO {\n");
    
    sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    idPessoaPrincipal: ").append(toIndentedString(idPessoaPrincipal)).append("\n");
    sb.append("    idPessoaRelacionada: ").append(toIndentedString(idPessoaRelacionada)).append("\n");
    sb.append("    numeroProcesso: ").append(toIndentedString(numeroProcesso)).append("\n");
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

