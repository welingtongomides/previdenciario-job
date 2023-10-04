package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import br.jus.pdpj.previdenciario.models.MensagemTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * ExtratoPrevidenciarioTO
 */
@Validated
public class ExtratoPrevidenciarioTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("listaVinculosTO")
	@Valid
	private List<VinculoTO> listaVinculosTO = null;

	@JsonProperty("listaAtividadesTO")
	@Valid
	private List<AtividadeTO> listaAtividadesTO = null;

	@JsonProperty("listaMicroFichasTO")
	@Valid
	private List<MicroFichaTO> listaMicroFichasTO = null;

	@JsonProperty("listaIndicadoresTO")
	@Valid
	private List<IndicadorTO> listaIndicadoresTO = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataExtracaoCnis")
	private Date dataExtracaoCnis = null;

	@JsonProperty("tempoRespostaConsultaEmMilisegundos")
	private Long tempoRespostaConsultaEmMilisegundos = null;

	@JsonProperty("mensagemTO")
	private MensagemTO mensagemTO = null;

	@JsonProperty("habilitadaConsultaCache")
	private Boolean habilitadaConsultaCache = null;

	@JsonProperty("habilitadaGravacaoCache")
	private Boolean habilitadaGravacaoCache = null;

	@JsonProperty("listaIndicadorImpressaoTO")
	@Valid
	private List<IndicadorImpressaoTO> listaIndicadorImpressaoTO = null;

	@JsonProperty("origemCache")
	private Boolean origemCache = null;

	public ExtratoPrevidenciarioTO listaVinculosTO(List<VinculoTO> listaVinculosTO) {
		this.listaVinculosTO = listaVinculosTO;
		return this;
	}

	public ExtratoPrevidenciarioTO addListaVinculosTOItem(VinculoTO listaVinculosTOItem) {
		if (this.listaVinculosTO == null) {
			this.listaVinculosTO = new ArrayList<VinculoTO>();
		}
		this.listaVinculosTO.add(listaVinculosTOItem);
		return this;
	}

	/**
	 * Get listaVinculosTO
	 * 
	 * @return listaVinculosTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<VinculoTO> getListaVinculosTO() {
		return listaVinculosTO;
	}

	public void setListaVinculosTO(List<VinculoTO> listaVinculosTO) {
		this.listaVinculosTO = listaVinculosTO;
	}

	public ExtratoPrevidenciarioTO listaAtividadesTO(List<AtividadeTO> listaAtividadesTO) {
		this.listaAtividadesTO = listaAtividadesTO;
		return this;
	}

	public ExtratoPrevidenciarioTO addListaAtividadesTOItem(AtividadeTO listaAtividadesTOItem) {
		if (this.listaAtividadesTO == null) {
			this.listaAtividadesTO = new ArrayList<AtividadeTO>();
		}
		this.listaAtividadesTO.add(listaAtividadesTOItem);
		return this;
	}

	/**
	 * Get listaAtividadesTO
	 * 
	 * @return listaAtividadesTO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public List<AtividadeTO> getListaAtividadesTO() {
		return listaAtividadesTO;
	}

	public void setListaAtividadesTO(List<AtividadeTO> listaAtividadesTO) {
		this.listaAtividadesTO = listaAtividadesTO;
	}

	public ExtratoPrevidenciarioTO listaMicroFichasTO(List<MicroFichaTO> listaMicroFichasTO) {
		this.listaMicroFichasTO = listaMicroFichasTO;
		return this;
	}

	public ExtratoPrevidenciarioTO addListaMicroFichasTOItem(MicroFichaTO listaMicroFichasTOItem) {
		if (this.listaMicroFichasTO == null) {
			this.listaMicroFichasTO = new ArrayList<MicroFichaTO>();
		}
		this.listaMicroFichasTO.add(listaMicroFichasTOItem);
		return this;
	}

	/**
	 * Get listaMicroFichasTO
	 * 
	 * @return listaMicroFichasTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<MicroFichaTO> getListaMicroFichasTO() {
		return listaMicroFichasTO;
	}

	public void setListaMicroFichasTO(List<MicroFichaTO> listaMicroFichasTO) {
		this.listaMicroFichasTO = listaMicroFichasTO;
	}

	public ExtratoPrevidenciarioTO listaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
		return this;
	}

	public ExtratoPrevidenciarioTO addListaIndicadoresTOItem(IndicadorTO listaIndicadoresTOItem) {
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

	public ExtratoPrevidenciarioTO dataExtracaoCnis(Date dataExtracaoCnis) {
		this.dataExtracaoCnis = dataExtracaoCnis;
		return this;
	}

	/**
	 * Get dataExtracaoCnis
	 * 
	 * @return dataExtracaoCnis
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataExtracaoCnis() {
		return dataExtracaoCnis;
	}

	public void setDataExtracaoCnis(Date dataExtracaoCnis) {
		this.dataExtracaoCnis = dataExtracaoCnis;
	}

	public ExtratoPrevidenciarioTO tempoRespostaConsultaEmMilisegundos(Long tempoRespostaConsultaEmMilisegundos) {
		this.tempoRespostaConsultaEmMilisegundos = tempoRespostaConsultaEmMilisegundos;
		return this;
	}

	/**
	 * Get tempoRespostaConsultaEmMilisegundos
	 * 
	 * @return tempoRespostaConsultaEmMilisegundos
	 **/
	@ApiModelProperty(value = "")

	public Long getTempoRespostaConsultaEmMilisegundos() {
		return tempoRespostaConsultaEmMilisegundos;
	}

	public void setTempoRespostaConsultaEmMilisegundos(Long tempoRespostaConsultaEmMilisegundos) {
		this.tempoRespostaConsultaEmMilisegundos = tempoRespostaConsultaEmMilisegundos;
	}

	public ExtratoPrevidenciarioTO mensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
		return this;
	}

	/**
	 * Get mensagemTO
	 * 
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

	public ExtratoPrevidenciarioTO habilitadaConsultaCache(Boolean habilitadaConsultaCache) {
		this.habilitadaConsultaCache = habilitadaConsultaCache;
		return this;
	}

	/**
	 * Get habilitadaConsultaCache
	 * 
	 * @return habilitadaConsultaCache
	 **/
	@ApiModelProperty(value = "")

	public Boolean isHabilitadaConsultaCache() {
		return habilitadaConsultaCache;
	}

	public void setHabilitadaConsultaCache(Boolean habilitadaConsultaCache) {
		this.habilitadaConsultaCache = habilitadaConsultaCache;
	}

	public ExtratoPrevidenciarioTO habilitadaGravacaoCache(Boolean habilitadaGravacaoCache) {
		this.habilitadaGravacaoCache = habilitadaGravacaoCache;
		return this;
	}

	/**
	 * Get habilitadaGravacaoCache
	 * 
	 * @return habilitadaGravacaoCache
	 **/
	@ApiModelProperty(value = "")

	public Boolean isHabilitadaGravacaoCache() {
		return habilitadaGravacaoCache;
	}

	public void setHabilitadaGravacaoCache(Boolean habilitadaGravacaoCache) {
		this.habilitadaGravacaoCache = habilitadaGravacaoCache;
	}

	public ExtratoPrevidenciarioTO listaIndicadorImpressaoTO(List<IndicadorImpressaoTO> listaIndicadorImpressaoTO) {
		this.listaIndicadorImpressaoTO = listaIndicadorImpressaoTO;
		return this;
	}

	public ExtratoPrevidenciarioTO addListaIndicadorImpressaoTOItem(
			IndicadorImpressaoTO listaIndicadorImpressaoTOItem) {
		if (this.listaIndicadorImpressaoTO == null) {
			this.listaIndicadorImpressaoTO = new ArrayList<IndicadorImpressaoTO>();
		}
		this.listaIndicadorImpressaoTO.add(listaIndicadorImpressaoTOItem);
		return this;
	}

	/**
	 * Get listaIndicadorImpressaoTO
	 * 
	 * @return listaIndicadorImpressaoTO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public List<IndicadorImpressaoTO> getListaIndicadorImpressaoTO() {
		return listaIndicadorImpressaoTO;
	}

	public void setListaIndicadorImpressaoTO(List<IndicadorImpressaoTO> listaIndicadorImpressaoTO) {
		this.listaIndicadorImpressaoTO = listaIndicadorImpressaoTO;
	}

	public ExtratoPrevidenciarioTO origemCache(Boolean origemCache) {
		this.origemCache = origemCache;
		return this;
	}

	/**
	 * Get origemCache
	 * 
	 * @return origemCache
	 **/
	@ApiModelProperty(value = "")

	public Boolean isOrigemCache() {
		return origemCache;
	}

	public void setOrigemCache(Boolean origemCache) {
		this.origemCache = origemCache;
	}

	public Boolean possuiPeriodoSeguradoEspecial() {
		if (listaVinculosTO != null) {
			for (VinculoTO vinculoTO : listaVinculosTO) {
				if (vinculoTO.isVinculoSeguradoEspecial()) {
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ExtratoPrevidenciarioTO extratoPrevidenciarioTO = (ExtratoPrevidenciarioTO) o;
		return Objects.equals(this.listaVinculosTO, extratoPrevidenciarioTO.listaVinculosTO)
				&& Objects.equals(this.listaAtividadesTO, extratoPrevidenciarioTO.listaAtividadesTO)
				&& Objects.equals(this.listaMicroFichasTO, extratoPrevidenciarioTO.listaMicroFichasTO)
				&& Objects.equals(this.listaIndicadoresTO, extratoPrevidenciarioTO.listaIndicadoresTO)
				&& Objects.equals(this.dataExtracaoCnis, extratoPrevidenciarioTO.dataExtracaoCnis)
				&& Objects.equals(this.tempoRespostaConsultaEmMilisegundos,
						extratoPrevidenciarioTO.tempoRespostaConsultaEmMilisegundos)
				&& Objects.equals(this.mensagemTO, extratoPrevidenciarioTO.mensagemTO)
				&& Objects.equals(this.habilitadaConsultaCache, extratoPrevidenciarioTO.habilitadaConsultaCache)
				&& Objects.equals(this.habilitadaGravacaoCache, extratoPrevidenciarioTO.habilitadaGravacaoCache)
				&& Objects.equals(this.listaIndicadorImpressaoTO, extratoPrevidenciarioTO.listaIndicadorImpressaoTO)
				&& Objects.equals(this.origemCache, extratoPrevidenciarioTO.origemCache);
	}

	@Override
	public int hashCode() {
		return Objects.hash(listaVinculosTO, listaAtividadesTO, listaMicroFichasTO, listaIndicadoresTO,
				dataExtracaoCnis, tempoRespostaConsultaEmMilisegundos, mensagemTO, habilitadaConsultaCache,
				habilitadaGravacaoCache, listaIndicadorImpressaoTO, origemCache);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ExtratoPrevidenciarioTO {\n");

		sb.append("    listaVinculosTO: ").append(toIndentedString(listaVinculosTO)).append("\n");
		sb.append("    listaAtividadesTO: ").append(toIndentedString(listaAtividadesTO)).append("\n");
		sb.append("    listaMicroFichasTO: ").append(toIndentedString(listaMicroFichasTO)).append("\n");
		sb.append("    listaIndicadoresTO: ").append(toIndentedString(listaIndicadoresTO)).append("\n");
		sb.append("    dataExtracaoCnis: ").append(toIndentedString(dataExtracaoCnis)).append("\n");
		sb.append("    tempoRespostaConsultaEmMilisegundos: ")
				.append(toIndentedString(tempoRespostaConsultaEmMilisegundos)).append("\n");
		sb.append("    mensagemTO: ").append(toIndentedString(mensagemTO)).append("\n");
		sb.append("    habilitadaConsultaCache: ").append(toIndentedString(habilitadaConsultaCache)).append("\n");
		sb.append("    habilitadaGravacaoCache: ").append(toIndentedString(habilitadaGravacaoCache)).append("\n");
		sb.append("    listaIndicadorImpressaoTO: ").append(toIndentedString(listaIndicadorImpressaoTO)).append("\n");
		sb.append("    origemCache: ").append(toIndentedString(origemCache)).append("\n");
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
