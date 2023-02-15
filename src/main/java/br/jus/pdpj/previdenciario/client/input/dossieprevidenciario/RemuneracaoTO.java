package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * RemuneracaoTO
 */
@Validated

public class RemuneracaoTO {
	@JsonProperty("fonteInformacao")
	private String fonteInformacao = null;

	@JsonProperty("codigoFonteInformacao")
	private Integer codigoFonteInformacao = null;

	@JsonProperty("numeroDocumento")
	private Long numeroDocumento = null;

	@JsonProperty("nuEventoESocial")
	private BigInteger nuEventoESocial = null;

	@JsonProperty("competencia")
	private String competencia = null;

	@JsonProperty("moeda")
	private String moeda = null;

	@JsonProperty("valor")
	private Double valor = null;

	@JsonProperty("valorRetido")
	private Double valorRetido = null;

	@JsonProperty("agenteNocivo")
	private String agenteNocivo = null;

	@JsonProperty("indicadores")
	private String indicadores = null;

	@JsonProperty("listaPendenciasTO")
	@Valid
	private List<PendenciaTO> listaPendenciasTO = null;

	@JsonProperty("listaIndicadoresTO")
	@Valid
	private List<IndicadorTO> listaIndicadoresTO = null;

	public RemuneracaoTO fonteInformacao(String fonteInformacao) {
		this.fonteInformacao = fonteInformacao;
		return this;
	}

	/**
	 * Get fonteInformacao
	 * 
	 * @return fonteInformacao
	 **/
	@ApiModelProperty(value = "")

	public String getFonteInformacao() {
		return fonteInformacao;
	}

	public void setFonteInformacao(String fonteInformacao) {
		this.fonteInformacao = fonteInformacao;
	}

	public RemuneracaoTO codigoFonteInformacao(Integer codigoFonteInformacao) {
		this.codigoFonteInformacao = codigoFonteInformacao;
		return this;
	}

	/**
	 * Get codigoFonteInformacao
	 * 
	 * @return codigoFonteInformacao
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoFonteInformacao() {
		return codigoFonteInformacao;
	}

	public void setCodigoFonteInformacao(Integer codigoFonteInformacao) {
		this.codigoFonteInformacao = codigoFonteInformacao;
	}

	public RemuneracaoTO numeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
		return this;
	}

	/**
	 * Get numeroDocumento
	 * 
	 * @return numeroDocumento
	 **/
	@ApiModelProperty(value = "")

	public Long getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public RemuneracaoTO nuEventoESocial(BigInteger nuEventoESocial) {
		this.nuEventoESocial = nuEventoESocial;
		return this;
	}

	/**
	 * Get nuEventoESocial
	 * 
	 * @return nuEventoESocial
	 **/
	@ApiModelProperty(value = "")
	public BigInteger getNuEventoESocial() {
		return nuEventoESocial;
	}

	public void setNuEventoESocial(BigInteger nuEventoESocial) {
		this.nuEventoESocial = nuEventoESocial;
	}

	public RemuneracaoTO competencia(String competencia) {
		this.competencia = competencia;
		return this;
	}

	/**
	 * Get competencia
	 * 
	 * @return competencia
	 **/
	@ApiModelProperty(value = "")

	public String getCompetencia() {
		return competencia;
	}

	public void setCompetencia(String competencia) {
		this.competencia = competencia;
	}

	public RemuneracaoTO moeda(String moeda) {
		this.moeda = moeda;
		return this;
	}

	/**
	 * Get moeda
	 * 
	 * @return moeda
	 **/
	@ApiModelProperty(value = "")

	public String getMoeda() {
		return moeda;
	}

	public void setMoeda(String moeda) {
		this.moeda = moeda;
	}

	public RemuneracaoTO valor(Double valor) {
		this.valor = valor;
		return this;
	}

	/**
	 * Get valor
	 * 
	 * @return valor
	 **/
	@ApiModelProperty(value = "")

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public RemuneracaoTO valorRetido(Double valorRetido) {
		this.valorRetido = valorRetido;
		return this;
	}

	/**
	 * Get valorRetido
	 * 
	 * @return valorRetido
	 **/
	@ApiModelProperty(value = "")

	public Double getValorRetido() {
		return valorRetido;
	}

	public void setValorRetido(Double valorRetido) {
		this.valorRetido = valorRetido;
	}

	public RemuneracaoTO agenteNocivo(String agenteNocivo) {
		this.agenteNocivo = agenteNocivo;
		return this;
	}

	/**
	 * Get agenteNocivo
	 * 
	 * @return agenteNocivo
	 **/
	@ApiModelProperty(value = "")

	public String getAgenteNocivo() {
		return agenteNocivo;
	}

	public void setAgenteNocivo(String agenteNocivo) {
		this.agenteNocivo = agenteNocivo;
	}

	public RemuneracaoTO indicadores(String indicadores) {
		this.indicadores = indicadores;
		return this;
	}

	/**
	 * Get indicadores
	 * 
	 * @return indicadores
	 **/
	@ApiModelProperty(value = "")

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	public RemuneracaoTO listaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
		this.listaPendenciasTO = listaPendenciasTO;
		return this;
	}

	public RemuneracaoTO addListaPendenciasTOItem(PendenciaTO listaPendenciasTOItem) {
		if (this.listaPendenciasTO == null) {
			this.listaPendenciasTO = new ArrayList<PendenciaTO>();
		}
		this.listaPendenciasTO.add(listaPendenciasTOItem);
		return this;
	}

	/**
	 * Get listaPendenciasTO
	 * 
	 * @return listaPendenciasTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<PendenciaTO> getListaPendenciasTO() {
		return listaPendenciasTO;
	}

	public void setListaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
		this.listaPendenciasTO = listaPendenciasTO;
	}

	public RemuneracaoTO listaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
		return this;
	}

	public RemuneracaoTO addListaIndicadoresTOItem(IndicadorTO listaIndicadoresTOItem) {
		if (this.listaIndicadoresTO == null) {
			this.listaIndicadoresTO = new ArrayList<IndicadorTO>();
		}
		this.listaIndicadoresTO.add(listaIndicadoresTOItem);
		return this;
	}

	/**
	 * Get listaIndicadoresTO
	 * 
	 * @return listaIndicadoresTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RemuneracaoTO remuneracaoTO = (RemuneracaoTO) o;
		return Objects.equals(this.fonteInformacao, remuneracaoTO.fonteInformacao)
				&& Objects.equals(this.codigoFonteInformacao, remuneracaoTO.codigoFonteInformacao)
				&& Objects.equals(this.numeroDocumento, remuneracaoTO.numeroDocumento)
				&& Objects.equals(this.nuEventoESocial, remuneracaoTO.nuEventoESocial)
				&& Objects.equals(this.competencia, remuneracaoTO.competencia)
				&& Objects.equals(this.moeda, remuneracaoTO.moeda) && Objects.equals(this.valor, remuneracaoTO.valor)
				&& Objects.equals(this.valorRetido, remuneracaoTO.valorRetido)
				&& Objects.equals(this.agenteNocivo, remuneracaoTO.agenteNocivo)
				&& Objects.equals(this.indicadores, remuneracaoTO.indicadores)
				&& Objects.equals(this.listaPendenciasTO, remuneracaoTO.listaPendenciasTO)
				&& Objects.equals(this.listaIndicadoresTO, remuneracaoTO.listaIndicadoresTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(fonteInformacao, codigoFonteInformacao, numeroDocumento, nuEventoESocial, competencia,
				moeda, valor, valorRetido, agenteNocivo, indicadores, listaPendenciasTO, listaIndicadoresTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RemuneracaoTO {\n");

		sb.append("    fonteInformacao: ").append(toIndentedString(fonteInformacao)).append("\n");
		sb.append("    codigoFonteInformacao: ").append(toIndentedString(codigoFonteInformacao)).append("\n");
		sb.append("    numeroDocumento: ").append(toIndentedString(numeroDocumento)).append("\n");
		sb.append("    nuEventoESocial: ").append(toIndentedString(nuEventoESocial)).append("\n");
		sb.append("    competencia: ").append(toIndentedString(competencia)).append("\n");
		sb.append("    moeda: ").append(toIndentedString(moeda)).append("\n");
		sb.append("    valor: ").append(toIndentedString(valor)).append("\n");
		sb.append("    valorRetido: ").append(toIndentedString(valorRetido)).append("\n");
		sb.append("    agenteNocivo: ").append(toIndentedString(agenteNocivo)).append("\n");
		sb.append("    indicadores: ").append(toIndentedString(indicadores)).append("\n");
		sb.append("    listaPendenciasTO: ").append(toIndentedString(listaPendenciasTO)).append("\n");
		sb.append("    listaIndicadoresTO: ").append(toIndentedString(listaIndicadoresTO)).append("\n");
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
