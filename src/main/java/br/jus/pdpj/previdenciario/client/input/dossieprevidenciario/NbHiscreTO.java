package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.MensagemTO;
import io.swagger.annotations.ApiModelProperty;

public class NbHiscreTO   {
  @JsonProperty("nb")
  private Long nb = null;

  @JsonProperty("apsConcessao")
  private UnidadeOrganicaINSSTO apsConcessao = null;

  @JsonProperty("apsManutencao")
  private UnidadeOrganicaINSSTO apsManutencao = null;

  @JsonProperty("especieBeneficio")
  private Integer especieBeneficio = null;

  @JsonProperty("nomeEspecieBeneficio")
  private String nomeEspecieBeneficio = null;

  @JsonProperty("mensagemTO")
  private MensagemTO mensagemTO = null;

  public NbHiscreTO nb(Long nb) {
    this.nb = nb;
    return this;
  }

  /**
   * Get nb
   * @return nb
  **/
  @ApiModelProperty(value = "")


  public Long getNb() {
    return nb;
  }

  public void setNb(Long nb) {
    this.nb = nb;
  }

  public NbHiscreTO apsConcessao(UnidadeOrganicaINSSTO apsConcessao) {
    this.apsConcessao = apsConcessao;
    return this;
  }

  /**
	 * Get apsConcessao
	 * 
	 * @return apsConcessao
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public String obterCodigoDescricaoApsConcessao() {
		return apsConcessao != null ? apsConcessao.obterUnidade() : "";
	}

	public String obterCodigoDescricaoApsManutencao() {
		return apsManutencao != null ? apsManutencao.obterUnidade() : "";
	}

	public UnidadeOrganicaINSSTO getApsConcessao() {
		return apsConcessao;
	}

	public void setApsConcessao(UnidadeOrganicaINSSTO apsConcessao) {
		this.apsConcessao = apsConcessao;
	}

	public NbHiscreTO apsManutencao(UnidadeOrganicaINSSTO apsManutencao) {
		this.apsManutencao = apsManutencao;
		return this;
	}

	/**
	 * Get apsManutencao
	 * 
	 * @return apsManutencao
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public UnidadeOrganicaINSSTO getApsManutencao() {
		return apsManutencao;
	}

	public void setApsManutencao(UnidadeOrganicaINSSTO apsManutencao) {
		this.apsManutencao = apsManutencao;
	}

	public NbHiscreTO especieBeneficio(Integer especieBeneficio) {
		this.especieBeneficio = especieBeneficio;
		return this;
	}

	/**
	 * Get especieBeneficio
	 * 
	 * @return especieBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String obterCodigoDescricaoEspecieBeneficio() {
		return (especieBeneficio != null ? especieBeneficio + " - " : "") + nomeEspecieBeneficio;
	}

	public Integer getEspecieBeneficio() {
		return especieBeneficio;
	}

	public void setEspecieBeneficio(Integer especieBeneficio) {
		this.especieBeneficio = especieBeneficio;
	}

	public NbHiscreTO nomeEspecieBeneficio(String nomeEspecieBeneficio) {
		this.nomeEspecieBeneficio = nomeEspecieBeneficio;
		return this;
	}


  /**
   * Get nomeEspecieBeneficio
   * @return nomeEspecieBeneficio
  **/
  @ApiModelProperty(value = "")


  public String getNomeEspecieBeneficio() {
    return nomeEspecieBeneficio;
  }

  public void setNomeEspecieBeneficio(String nomeEspecieBeneficio) {
    this.nomeEspecieBeneficio = nomeEspecieBeneficio;
  }

  public NbHiscreTO mensagemTO(MensagemTO mensagemTO) {
    this.mensagemTO = mensagemTO;
    return this;
  }

  /**
   * Get mensagemTO
   * @return mensagemTO
  **/
  @ApiModelProperty(value = "")

  @Valid

  public MensagemTO getMensagemTO() {
    return mensagemTO;
  }

  public void setMensagemTO(MensagemTO mensagemTO) {
    this.mensagemTO = mensagemTO;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NbHiscreTO nbHiscreTO = (NbHiscreTO) o;
    return Objects.equals(this.nb, nbHiscreTO.nb) &&
        Objects.equals(this.apsConcessao, nbHiscreTO.apsConcessao) &&
        Objects.equals(this.apsManutencao, nbHiscreTO.apsManutencao) &&
        Objects.equals(this.especieBeneficio, nbHiscreTO.especieBeneficio) &&
        Objects.equals(this.nomeEspecieBeneficio, nbHiscreTO.nomeEspecieBeneficio) &&
        Objects.equals(this.mensagemTO, nbHiscreTO.mensagemTO);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nb, apsConcessao, apsManutencao, especieBeneficio, nomeEspecieBeneficio, mensagemTO);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NbHiscreTO {\n");
    
    sb.append("    nb: ").append(toIndentedString(nb)).append("\n");
    sb.append("    apsConcessao: ").append(toIndentedString(apsConcessao)).append("\n");
    sb.append("    apsManutencao: ").append(toIndentedString(apsManutencao)).append("\n");
    sb.append("    especieBeneficio: ").append(toIndentedString(especieBeneficio)).append("\n");
    sb.append("    nomeEspecieBeneficio: ").append(toIndentedString(nomeEspecieBeneficio)).append("\n");
    sb.append("    mensagemTO: ").append(toIndentedString(mensagemTO)).append("\n");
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
