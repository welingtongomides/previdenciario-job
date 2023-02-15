package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
 * HistoricoCreditoCidadaoTO
 */
@Validated

public class HistoricoCreditoCidadaoTO extends DadosConsultaTO {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtInicioCompetencia")
	private Date dtInicioCompetencia = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtFimCompetencia")
	private Date dtFimCompetencia = null;

	@JsonProperty("creditosTO")
	@Valid
	private List<CreditoTO> creditosTO = null;

	@JsonProperty("listaNbHiscreTO")
	@Valid
	private List<NbHiscreTO> listaNbHiscreTO = null;

	@JsonProperty("mensagemTO")
	private MensagemTO mensagemTO = null;

	public HistoricoCreditoCidadaoTO dtInicioCompetencia(Date dtInicioCompetencia) {
		this.dtInicioCompetencia = dtInicioCompetencia;
		return this;
	}

	/**
	 * Get dtInicioCompetencia
	 * 
	 * @return dtInicioCompetencia
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDtInicioCompetencia() {
		return dtInicioCompetencia;
	}

	public void setDtInicioCompetencia(Date dtInicioCompetencia) {
		this.dtInicioCompetencia = dtInicioCompetencia;
	}

	public HistoricoCreditoCidadaoTO dtFimCompetencia(Date dtFimCompetencia) {
		this.dtFimCompetencia = dtFimCompetencia;
		return this;
	}

	/**
	 * Get dtFimCompetencia
	 * 
	 * @return dtFimCompetencia
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDtFimCompetencia() {
		return dtFimCompetencia;
	}

	public void setDtFimCompetencia(Date dtFimCompetencia) {
		this.dtFimCompetencia = dtFimCompetencia;
	}

	public HistoricoCreditoCidadaoTO creditosTO(List<CreditoTO> creditosTO) {
		this.creditosTO = creditosTO;
		return this;
	}

	public HistoricoCreditoCidadaoTO addCreditosTOItem(CreditoTO creditosTOItem) {
		if (this.creditosTO == null) {
			this.creditosTO = new ArrayList<CreditoTO>();
		}
		this.creditosTO.add(creditosTOItem);
		return this;
	}

	/**
	 * Get creditosTO
	 * 
	 * @return creditosTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<CreditoTO> getCreditosTO() {
		return creditosTO;
	}

	public void setCreditosTO(List<CreditoTO> creditosTO) {
		this.creditosTO = creditosTO;
	}

	public HistoricoCreditoCidadaoTO listaNbHiscreTO(List<NbHiscreTO> listaNbHiscreTO) {
		this.listaNbHiscreTO = listaNbHiscreTO;
		return this;
	}

	public HistoricoCreditoCidadaoTO addListaNbHiscreTOItem(NbHiscreTO listaNbHiscreTOItem) {
		if (this.listaNbHiscreTO == null) {
			this.listaNbHiscreTO = new ArrayList<NbHiscreTO>();
		}
		this.listaNbHiscreTO.add(listaNbHiscreTOItem);
		return this;
	}

	/**
	 * Get listaNbHiscreTO
	 * 
	 * @return listaNbHiscreTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<NbHiscreTO> getListaNbHiscreTO() {
		return listaNbHiscreTO;
	}

	public void setListaNbHiscreTO(List<NbHiscreTO> listaNbHiscreTO) {
		this.listaNbHiscreTO = listaNbHiscreTO;
	}

	public HistoricoCreditoCidadaoTO mensagemTO(MensagemTO mensagemTO) {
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

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		HistoricoCreditoCidadaoTO historicoCreditoCidadaoTO = (HistoricoCreditoCidadaoTO) o;
		return Objects.equals(this.dtInicioCompetencia, historicoCreditoCidadaoTO.dtInicioCompetencia)
				&& Objects.equals(this.dtFimCompetencia, historicoCreditoCidadaoTO.dtFimCompetencia)
				&& Objects.equals(this.creditosTO, historicoCreditoCidadaoTO.creditosTO)
				&& Objects.equals(this.listaNbHiscreTO, historicoCreditoCidadaoTO.listaNbHiscreTO)
				&& Objects.equals(this.mensagemTO, historicoCreditoCidadaoTO.mensagemTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(dtInicioCompetencia, dtFimCompetencia, creditosTO, listaNbHiscreTO, mensagemTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class HistoricoCreditoCidadaoTO {\n");

		sb.append("    dtInicioCompetencia: ").append(toIndentedString(dtInicioCompetencia)).append("\n");
		sb.append("    dtFimCompetencia: ").append(toIndentedString(dtFimCompetencia)).append("\n");
		sb.append("    creditosTO: ").append(toIndentedString(creditosTO)).append("\n");
		sb.append("    listaNbHiscreTO: ").append(toIndentedString(listaNbHiscreTO)).append("\n");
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
	
	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	  public void ordenaCreditosCrescente() {
		  
		  if (this.creditosTO!=null) {
			  Collections.sort(this.creditosTO, (Comparator.<CreditoTO>
		      comparingInt(character1 -> character1.getDtInicioPeriodo().length())
		      .thenComparingInt(character2 -> character2.getDtInicioPeriodo().length())));			 
		  }
		  
	  }

}
