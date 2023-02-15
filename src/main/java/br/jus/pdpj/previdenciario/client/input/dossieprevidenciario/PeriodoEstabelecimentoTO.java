package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoEstabelecimentoTO
 */
@Validated
 


public class PeriodoEstabelecimentoTO   {

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")
  @JsonProperty("dataInicio")
  private Date dataInicio = null;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
		  locale = "pt-BR", timezone = "Brazil/East")  
  @JsonProperty("dataFim")
  private Date dataFim = null;

  @JsonProperty("estabelecimento")
  private EmpregadorTO estabelecimento = null;

  @JsonProperty("listaRemuneracaoParcelaTO")
  @Valid
  private List<RemuneracaoParcelaTO> listaRemuneracaoParcelaTO = null;

  @JsonProperty("tipoFonteInformacao")
  private String tipoFonteInformacao = null;

  public PeriodoEstabelecimentoTO dataInicio(Date dataInicio) {
    this.dataInicio = dataInicio;
    return this;
  }

  /**
   * Get dataInicio
   * @return dataInicio
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataInicio() {
    return dataInicio;
  }

  public void setDataInicio(Date dataInicio) {
    this.dataInicio = dataInicio;
  }

  public PeriodoEstabelecimentoTO dataFim(Date dataFim) {
    this.dataFim = dataFim;
    return this;
  }

  /**
   * Get dataFim
   * @return dataFim
  **/
  @ApiModelProperty(value = "")

  @Valid

  public Date getDataFim() {
    return dataFim;
  }

  public void setDataFim(Date dataFim) {
    this.dataFim = dataFim;
  }

  public PeriodoEstabelecimentoTO estabelecimento(EmpregadorTO estabelecimento) {
    this.estabelecimento = estabelecimento;
    return this;
  }

  /**
   * Get estabelecimento
   * @return estabelecimento
  **/
  @ApiModelProperty(value = "")

  @Valid

  public EmpregadorTO getEstabelecimento() {
    return estabelecimento;
  }

  public void setEstabelecimento(EmpregadorTO estabelecimento) {
    this.estabelecimento = estabelecimento;
  }

  public PeriodoEstabelecimentoTO listaRemuneracaoParcelaTO(List<RemuneracaoParcelaTO> listaRemuneracaoParcelaTO) {
    this.listaRemuneracaoParcelaTO = listaRemuneracaoParcelaTO;
    return this;
  }

  public PeriodoEstabelecimentoTO addListaRemuneracaoParcelaTOItem(RemuneracaoParcelaTO listaRemuneracaoParcelaTOItem) {
    if (this.listaRemuneracaoParcelaTO == null) {
      this.listaRemuneracaoParcelaTO = new ArrayList<RemuneracaoParcelaTO>();
    }
    this.listaRemuneracaoParcelaTO.add(listaRemuneracaoParcelaTOItem);
    return this;
  }

  /**
   * Get listaRemuneracaoParcelaTO
   * @return listaRemuneracaoParcelaTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public List<RemuneracaoParcelaTO> getListaRemuneracaoParcelaTO() {
    return listaRemuneracaoParcelaTO;
  }

  public void setListaRemuneracaoParcelaTO(List<RemuneracaoParcelaTO> listaRemuneracaoParcelaTO) {
    this.listaRemuneracaoParcelaTO = listaRemuneracaoParcelaTO;
  }

  public PeriodoEstabelecimentoTO tipoFonteInformacao(String tipoFonteInformacao) {
    this.tipoFonteInformacao = tipoFonteInformacao;
    return this;
  }

  /**
   * Get tipoFonteInformacao
   * @return tipoFonteInformacao
  **/
  @ApiModelProperty(value = "")


  public String getTipoFonteInformacao() {
    return tipoFonteInformacao;
  }

  public void setTipoFonteInformacao(String tipoFonteInformacao) {
    this.tipoFonteInformacao = tipoFonteInformacao;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PeriodoEstabelecimentoTO periodoEstabelecimentoTO = (PeriodoEstabelecimentoTO) o;
    return Objects.equals(this.dataInicio, periodoEstabelecimentoTO.dataInicio) &&
        Objects.equals(this.dataFim, periodoEstabelecimentoTO.dataFim) &&
        Objects.equals(this.estabelecimento, periodoEstabelecimentoTO.estabelecimento) &&
        Objects.equals(this.listaRemuneracaoParcelaTO, periodoEstabelecimentoTO.listaRemuneracaoParcelaTO) &&
        Objects.equals(this.tipoFonteInformacao, periodoEstabelecimentoTO.tipoFonteInformacao);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataInicio, dataFim, estabelecimento, listaRemuneracaoParcelaTO, tipoFonteInformacao);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodoEstabelecimentoTO {\n");
    
    sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
    sb.append("    dataFim: ").append(toIndentedString(dataFim)).append("\n");
    sb.append("    estabelecimento: ").append(toIndentedString(estabelecimento)).append("\n");
    sb.append("    listaRemuneracaoParcelaTO: ").append(toIndentedString(listaRemuneracaoParcelaTO)).append("\n");
    sb.append("    tipoFonteInformacao: ").append(toIndentedString(tipoFonteInformacao)).append("\n");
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

