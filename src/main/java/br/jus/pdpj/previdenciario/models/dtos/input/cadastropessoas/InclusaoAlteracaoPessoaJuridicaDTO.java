package br.jus.pdpj.previdenciario.models.dtos.input.cadastropessoas;

import java.math.BigDecimal;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * InclusaoAlteracaoPessoaJuridicaDTO
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2022-06-29T22:58:31.991Z")


public class InclusaoAlteracaoPessoaJuridicaDTO   {
  @JsonProperty("cnpj")
  private String cnpj = null;

  @JsonProperty("dataEncerramento")
  private String dataEncerramento = null;

  @JsonProperty("email")
  private String email = null;

  @JsonProperty("estrangeiro")
  private Boolean estrangeiro = null;

  @JsonProperty("idPessoaMatriz")
  private Long idPessoaMatriz = null;

  @JsonProperty("matriz")
  private Boolean matriz = null;

  @JsonProperty("valorLimiteRpv")
  private BigDecimal valorLimiteRpv = null;

  public InclusaoAlteracaoPessoaJuridicaDTO cnpj(String cnpj) {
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

  public InclusaoAlteracaoPessoaJuridicaDTO dataEncerramento(String dataEncerramento) {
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

  public InclusaoAlteracaoPessoaJuridicaDTO email(String email) {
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

  public InclusaoAlteracaoPessoaJuridicaDTO estrangeiro(Boolean estrangeiro) {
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

  public InclusaoAlteracaoPessoaJuridicaDTO idPessoaMatriz(Long idPessoaMatriz) {
    this.idPessoaMatriz = idPessoaMatriz;
    return this;
  }

  /**
   * Id da pessoa jurídica matriz
   * @return idPessoaMatriz
  **/
  @ApiModelProperty(value = "Id da pessoa jurídica matriz")


  public Long getIdPessoaMatriz() {
    return idPessoaMatriz;
  }

  public void setIdPessoaMatriz(Long idPessoaMatriz) {
    this.idPessoaMatriz = idPessoaMatriz;
  }

  public InclusaoAlteracaoPessoaJuridicaDTO matriz(Boolean matriz) {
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

  public InclusaoAlteracaoPessoaJuridicaDTO valorLimiteRpv(BigDecimal valorLimiteRpv) {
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
    InclusaoAlteracaoPessoaJuridicaDTO inclusaoAlteracaoPessoaJuridicaDTO = (InclusaoAlteracaoPessoaJuridicaDTO) o;
    return Objects.equals(this.cnpj, inclusaoAlteracaoPessoaJuridicaDTO.cnpj) &&
        Objects.equals(this.dataEncerramento, inclusaoAlteracaoPessoaJuridicaDTO.dataEncerramento) &&
        Objects.equals(this.email, inclusaoAlteracaoPessoaJuridicaDTO.email) &&
        Objects.equals(this.estrangeiro, inclusaoAlteracaoPessoaJuridicaDTO.estrangeiro) &&
        Objects.equals(this.idPessoaMatriz, inclusaoAlteracaoPessoaJuridicaDTO.idPessoaMatriz) &&
        Objects.equals(this.matriz, inclusaoAlteracaoPessoaJuridicaDTO.matriz) &&
        Objects.equals(this.valorLimiteRpv, inclusaoAlteracaoPessoaJuridicaDTO.valorLimiteRpv);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cnpj, dataEncerramento, email, estrangeiro, idPessoaMatriz, matriz, valorLimiteRpv);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InclusaoAlteracaoPessoaJuridicaDTO {\n");
    
    sb.append("    cnpj: ").append(toIndentedString(cnpj)).append("\n");
    sb.append("    dataEncerramento: ").append(toIndentedString(dataEncerramento)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    estrangeiro: ").append(toIndentedString(estrangeiro)).append("\n");
    sb.append("    idPessoaMatriz: ").append(toIndentedString(idPessoaMatriz)).append("\n");
    sb.append("    matriz: ").append(toIndentedString(matriz)).append("\n");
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

