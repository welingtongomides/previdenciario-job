package br.jus.pdpj.previdenciario.models.laudomedico;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.MensagemTO;
import br.jus.pdpj.previdenciario.models.entities.PedidoDossie;
import io.swagger.annotations.ApiModelProperty;

/**
 * LaudoSabiTOS
 */
@Validated
@Deprecated
public class LaudoSabiTOS {

	@JsonProperty("listaLaudoSABITO")
	@Valid
	private List<LaudoSabiTO> listaLaudoSABITO = null;

	@JsonProperty("mensagemTO")
	private MensagemTO mensagemTO = null;

	private HistorioPedidosDossie historioPedidosDossie;

	private String relatorioPrevidenciarioB64;

	public LaudoSabiTOS listaLaudoSABITO(List<LaudoSabiTO> listaLaudoSABITO) {
		this.listaLaudoSABITO = listaLaudoSABITO;
		return this;
	}

	public LaudoSabiTOS addListaLaudoSABITOItem(LaudoSabiTO listaLaudoSABITOItem) {
		if (this.listaLaudoSABITO == null) {
			this.listaLaudoSABITO = new ArrayList<LaudoSabiTO>();
		}
		this.listaLaudoSABITO.add(listaLaudoSABITOItem);
		return this;
	}

	public String getRelatorioPrevidenciarioB64() {
		return relatorioPrevidenciarioB64;
	}

	public void setRelatorioPrevidenciarioB64(String relatorioPrevidenciarioB64) {
		this.relatorioPrevidenciarioB64 = relatorioPrevidenciarioB64;
	}

	/**
	 * Get listaLaudoSABITO
	 * 
	 * @return listaLaudoSABITO
	 **/
	@ApiModelProperty(value =  "")
	@Valid
	public List<LaudoSabiTO> getListaLaudoSABITO() {
		return listaLaudoSABITO;
	}

	public void setListaLaudoSABITO(List<LaudoSabiTO> listaLaudoSABITO) {
		this.listaLaudoSABITO = listaLaudoSABITO;
	}

	public LaudoSabiTOS mensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
		return this;
	}

	/**
	 * Get mensagemTO
	 * 
	 * @return mensagemTO
	 **/
	@ApiModelProperty(value =  "")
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
		LaudoSabiTOS laudoSabiTOS = (LaudoSabiTOS) o;
		return Objects.equals(this.listaLaudoSABITO, laudoSabiTOS.listaLaudoSABITO)
				&& Objects.equals(this.mensagemTO, laudoSabiTOS.mensagemTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(listaLaudoSABITO, mensagemTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LaudoSabiTOS {\n");

		sb.append("    listaLaudoSABITO: ").append(toIndentedString(listaLaudoSABITO)).append("\n");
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

	public HistorioPedidosDossie getHistorioPedidosDossie() {
		return historioPedidosDossie;
	}

	public void setHistorioPedidosDossie(HistorioPedidosDossie historioPedidosDossie) {
		this.historioPedidosDossie = historioPedidosDossie;
	}

	public static class HistorioPedidosDossie implements Serializable {

		private static final long serialVersionUID = 1L;

		private List<PedidoDossie> pedidos;

		private Integer totalPedidosRealizados;

		public List<PedidoDossie> getPedidos() {
			return pedidos;
		}

		public void setPedidos(List<PedidoDossie> pedidos) {
			this.pedidos = pedidos;
		}

		public Integer getTotalPedidosRealizados() {
			return totalPedidosRealizados;
		}

		public void setTotalPedidosRealizados(Integer totalPedidosRealizados) {
			this.totalPedidosRealizados = totalPedidosRealizados;
		}

	}
}
