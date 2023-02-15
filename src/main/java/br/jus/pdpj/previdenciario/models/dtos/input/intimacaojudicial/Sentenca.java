package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.enums.AcordoEnum;
import br.jus.pdpj.previdenciario.enums.TransitadoEmJulgadoEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Sentença judicial
 */
@ApiModel(description = "Sentença judicial")
@Validated
public class Sentenca {

	@JsonProperty("acordo")
	private AcordoEnum acordo = null;

	@JsonProperty("dataInicioPrazo")
	private Date dataInicioPrazo = null;

	@JsonProperty("dataFinalPrazo")
	private Date dataFinalPrazo = null;

//	/**
//	 * Indicador se processo transitado em julgado.
//	 */
//	public enum TransitadoEmJulgadoEnum {
//		SIM("SIM"),
//
//		NAO("NAO");
//
//		private String value;
//
//		TransitadoEmJulgadoEnum(String value) {
//			this.value = value;
//		}
//
//		@Override
//		@JsonValue
//		public String toString() {
//			return String.valueOf(value);
//		}
//
//		@JsonCreator
//		public static TransitadoEmJulgadoEnum fromValue(String text) {
//			for (TransitadoEmJulgadoEnum b : TransitadoEmJulgadoEnum.values()) {
//				if (String.valueOf(b.value).equals(text)) {
//					return b;
//				}
//			}
//			return null;
//		}
//	}

	@JsonProperty("transitadoEmJulgado")
	private TransitadoEmJulgadoEnum transitadoEmJulgado = null;

//	/**
//	 * Indica se processo referente a acordo judicial.
//	 */
//	public enum AcordoEnum {
//		SIM("SIM"),
//
//		NAO("NAO");
//
//		private String value;
//
//		AcordoEnum(String value) {
//			this.value = value;
//		}
//
//		@Override
//		@JsonValue
//		public String toString() {
//			return String.valueOf(value);
//		}
//
//		@JsonCreator
//		public static AcordoEnum fromValue(String text) {
//			for (AcordoEnum b : AcordoEnum.values()) {
//				if (String.valueOf(b.value).equals(text)) {
//					return b;
//				}
//			}
//			return null;
//		}
//	}

	public Sentenca transitadoEmJulgado(TransitadoEmJulgadoEnum transitadoEmJulgado) {
		this.transitadoEmJulgado = transitadoEmJulgado;
		return this;
	}

	/**
	 * Indicador se processo transitado em julgado.
	 * 
	 * @return transitadoEmJulgado
	 **/
	@ApiModelProperty(example = "SIM", required = true, value = "Indicador se processo transitado em julgado.")
	public TransitadoEmJulgadoEnum getTransitadoEmJulgado() {
		return transitadoEmJulgado;
	}

	public void setTransitadoEmJulgado(TransitadoEmJulgadoEnum transitadoEmJulgado) {
		this.transitadoEmJulgado = transitadoEmJulgado;
	}

	public Sentenca acordo(AcordoEnum acordo) {
		this.acordo = acordo;
		return this;
	}

	/**
	 * Indica se processo referente a acordo judicial.
	 * 
	 * @return acordo
	 **/
	@ApiModelProperty(example = "SIM", required = true, value = "Indica se processo referente a acordo judicial.")
	public AcordoEnum getAcordo() {
		return acordo;
	}

	public void setAcordo(AcordoEnum acordo) {
		this.acordo = acordo;
	}

	public Sentenca dataInicioPrazo(Date dataInicioPrazo) {
		this.dataInicioPrazo = dataInicioPrazo;
		return this;
	}

	/**
	 * Data de inicio da contagem do prazo para cumprimento da setença judicial em
	 * formato ISO 8601.
	 * 
	 * @return dataInicioPrazo
	 **/
	@ApiModelProperty(required = true, example = "2022-02-05T19:41:36.329Z", value = "Data de inicio da contagem do prazo para cumprimento da setença judicial em formato ISO 8601.")
	@NotNull
	@Valid
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	public Date getDataInicioPrazo() {
		return dataInicioPrazo;
	}

	public void setDataInicioPrazo(Date dataInicioPrazo) {
		this.dataInicioPrazo = dataInicioPrazo;
	}

	public Sentenca dataFinalPrazo(Date dataFinalPrazo) {
		this.dataFinalPrazo = dataFinalPrazo;
		return this;
	}

	/**
	 * Data final do prazo de cumprimento da sentença judicial em formato ISO 8601.
	 * 
	 * @return dataFinalPrazo
	 **/
	@ApiModelProperty(required = true, example = "2022-02-05T19:41:36.329Z", value = "Data final do prazo de cumprimento da sentença judicial em formato ISO 8601.")
	@NotNull
	@Valid
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	public Date getDataFinalPrazo() {
		return dataFinalPrazo;
	}

	public void setDataFinalPrazo(Date dataFinalPrazo) {
		this.dataFinalPrazo = dataFinalPrazo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Sentenca sentenca = (Sentenca) o;
		return Objects.equals(this.transitadoEmJulgado, sentenca.transitadoEmJulgado)
				&& Objects.equals(this.acordo, sentenca.acordo)
				&& Objects.equals(this.dataInicioPrazo, sentenca.dataInicioPrazo)
				&& Objects.equals(this.dataFinalPrazo, sentenca.dataFinalPrazo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(transitadoEmJulgado, acordo, dataInicioPrazo, dataFinalPrazo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Sentenca {\n");
		sb.append("    transitadoEmJulgado: ").append(toIndentedString(transitadoEmJulgado)).append("\n");
		sb.append("    acordo: ").append(toIndentedString(acordo)).append("\n");
		sb.append("    dataInicioPrazo: ").append(toIndentedString(dataInicioPrazo)).append("\n");
		sb.append("    dataFinalPrazo: ").append(toIndentedString(dataFinalPrazo)).append("\n");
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
