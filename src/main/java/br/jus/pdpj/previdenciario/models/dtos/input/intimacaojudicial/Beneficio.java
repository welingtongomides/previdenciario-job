package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.OptBoolean;

import br.jus.pdpj.previdenciario.enums.ImplantacaoPadraoEnum;
import br.jus.pdpj.previdenciario.enums.SeguradoEspecialEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Benefício previdênciário
 */
@ApiModel(description = "Benefício previdênciário")
@Validated
public class Beneficio {

	@JsonProperty("nb")
	private String nb = null;

	@JsonProperty("especie")
	private Integer especie = null;

	@JsonProperty("dataInicio")
	private Date dataInicio = null;

	@JsonProperty("dataInicioPagamento")
	private Date dataInicioPagamento = null;

	@JsonProperty("dataCessacao")
	private Date dataCessacao = null;

	@JsonProperty("rendaMensalInicial")
	private String rendaMensalInicial = null;

	@JsonProperty("implantacaoPadrao")
	private ImplantacaoPadraoEnum implantacaoPadrao = null;

	@JsonProperty("dataInicioIncapacidade")
	private Date dataInicioIncapacidade = null;

	@JsonProperty("cid")
	private String cid = null;

	//	/**
	//	 * Indicador de implantação padronizada do benefício. Se o valor for NAO,
	//	 * indicará que a implantação tem peculiaridades que exigem análise
	//	 * individualizada.
	//	 */
	//	public enum ImplantacaoPadraoEnum {
	//		SIM("SIM"),
	//
	//		NAO("NAO");
	//
	//		private String value;
	//
	//		ImplantacaoPadraoEnum(String value) {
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
	//		public static ImplantacaoPadraoEnum fromValue(String text) {
	//			for (ImplantacaoPadraoEnum b : ImplantacaoPadraoEnum.values()) {
	//				if (String.valueOf(b.value).equals(text)) {
	//					return b;
	//				}
	//			}
	//			return null;
	//		}
	//	}

	//	/**
	//	 * Indica que se trata de um segurado especial.
	//	 */
	//	public enum SeguradoEspecialEnum {
	//		SIM("SIM"),
	//
	//		NAO("NAO");
	//
	//		private String value;
	//
	//		SeguradoEspecialEnum(String value) {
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
	//		public static SeguradoEspecialEnum fromValue(String text) {
	//			for (SeguradoEspecialEnum b : SeguradoEspecialEnum.values()) {
	//				if (String.valueOf(b.value).equals(text)) {
	//					return b;
	//				}
	//			}
	//			return null;
	//		}
	//	}

	@JsonProperty("seguradoEspecial")
	private SeguradoEspecialEnum seguradoEspecial = null;

	public Beneficio nb(String nb) {
		this.nb = nb;
		return this;
	}

	/**
	 * Número do benefício.
	 * 
	 * @return nb
	 **/
	@ApiModelProperty(example = "7038354672", value = "Número do benefício.")
	public String getNb() {
		return nb;
	}

	public void setNb(String nb) {
		this.nb = nb;
	}

	public Beneficio especie(Integer especie) {
		this.especie = especie;
		return this;
	}

	/**
	 * Número da espécie do benefício.
	 * 
	 * @return especie
	 **/
	public Integer getEspecie() {
		return especie;
	}

	public void setEspecie(Integer especie) {
		this.especie = especie;
	}

	public Beneficio dataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
		return this;
	}

	/**
	 * Data de início do benefício (DIB) em formato ISO 8601.
	 * 
	 * @return dataInicio
	 **/
	@ApiModelProperty(example = "2022-02-05T19:41:36.329Z", value = "Data de início do benefício (DIB) em formato ISO 8601.")
	@Valid
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", lenient = OptBoolean.TRUE)
	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Beneficio dataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
		return this;
	}

	/**
	 * Data de início do pagamento do benefício (DIP) em formato ISO 8601.
	 * 
	 * @return dataInicioPagamento
	 **/
	@ApiModelProperty(example = "2022-02-05T19:41:36.329Z", value = "Data de início do pagamento do benefício (DIP) em formato ISO 8601.")
	@Valid
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", lenient = OptBoolean.TRUE)
	public Date getDataInicioPagamento() {
		return dataInicioPagamento;
	}

	public void setDataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
	}

	public Beneficio dataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
		return this;
	}

	/**
	 * Data de cessação do benefício (DCB) em formato ISO 8601.
	 * 
	 * @return dataCessacao
	 **/
	@ApiModelProperty(example = "2022-02-05T19:41:36.329Z", value = "Data de cessação do benefício (DCB) em formato ISO 8601.")
	@Valid
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", lenient = OptBoolean.TRUE)
	public Date getDataCessacao() {
		return dataCessacao;
	}

	public void setDataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
	}

	public Beneficio rendaMensalInicial(String rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
		return this;
	}

	/**
	 * Renda mensal inicial do benefício (RMI).
	 * 
	 * @return rendaMensalInicial
	 **/
	@ApiModelProperty(example = "2400.53", value = "Renda mensal inicial do benefício (RMI).")
	public String getRendaMensalInicial() {
		return rendaMensalInicial;
	}

	public void setRendaMensalInicial(String rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
	}

	public Beneficio implantacaoPadrao(ImplantacaoPadraoEnum implantacaoPadrao) {
		this.implantacaoPadrao = implantacaoPadrao;
		return this;
	}

	/**
	 * Indicador de implantação padronizada do benefício. Se o valor for NAO,
	 * indicará que a implantação tem peculiaridades que exigem análise
	 * individualizada.
	 * 
	 * @return implantacaoPadrao
	 **/
	@ApiModelProperty(example = "SIM", value = "Indicador de implantação padronizada do benefício. Se o valor for NAO, indicará que a implantação tem peculiaridades que exigem análise individualizada.")	
	public ImplantacaoPadraoEnum getImplantacaoPadrao() {
		return implantacaoPadrao;
	}

	public void setImplantacaoPadrao(ImplantacaoPadraoEnum implantacaoPadrao) {
		this.implantacaoPadrao = implantacaoPadrao;
	}

	public Beneficio dataInicioIncapacidade(Date dataInicioIncapacidade) {
		this.dataInicioIncapacidade = dataInicioIncapacidade;
		return this;
	}

	/**
	 * Data de inicio da incapacidade. Deve ser informando quando for um Beneficio
	 * por Incapacidade(BI).
	 * 
	 * @return dataInicioIncapacidade
	 **/
	@ApiModelProperty(example = "2022-02-05T19:41:36.329Z", value = "Data de inicio da incapacidade. Deve ser informando quando for um Beneficio por Incapacidade(BI).")
	@Valid
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", lenient = OptBoolean.TRUE)
	public Date getDataInicioIncapacidade() {
		return dataInicioIncapacidade;
	}

	public void setDataInicioIncapacidade(Date dataInicioIncapacidade) {
		this.dataInicioIncapacidade = dataInicioIncapacidade;
	}

	public Beneficio cid(String cid) {
		this.cid = cid;
		return this;
	}

	/**
	 * Código da Classificação Internacional de Doenças e Problemas Relacionados à
	 * Saúde.
	 * 
	 * @return cid
	 **/
	@ApiModelProperty(example = "A00.0", value = "Código da Classificação Internacional de Doenças e Problemas Relacionados à Saúde.")
	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public Beneficio seguradoEspecial(SeguradoEspecialEnum seguradoEspecial) {
		this.seguradoEspecial = seguradoEspecial;
		return this;
	}

	/**
	 * Indica que se trata de um segurado especial.
	 * 
	 * @return seguradoEspecial
	 **/
	@ApiModelProperty(example = "SIM", value = "Indica que se trata de um segurado especial.")
	public SeguradoEspecialEnum getSeguradoEspecial() {
		return seguradoEspecial;
	}

	public void setSeguradoEspecial(SeguradoEspecialEnum seguradoEspecial) {
		this.seguradoEspecial = seguradoEspecial;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Beneficio beneficio = (Beneficio) o;
		return Objects.equals(this.nb, beneficio.nb) && Objects.equals(this.especie, beneficio.especie)
				&& Objects.equals(this.dataInicio, beneficio.dataInicio)
				&& Objects.equals(this.dataInicioPagamento, beneficio.dataInicioPagamento)
				&& Objects.equals(this.dataCessacao, beneficio.dataCessacao)
				&& Objects.equals(this.rendaMensalInicial, beneficio.rendaMensalInicial)
				&& Objects.equals(this.implantacaoPadrao, beneficio.implantacaoPadrao)
				&& Objects.equals(this.dataInicioIncapacidade, beneficio.dataInicioIncapacidade)
				&& Objects.equals(this.cid, beneficio.cid)
				&& Objects.equals(this.seguradoEspecial, beneficio.seguradoEspecial);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nb, especie, dataInicio, dataInicioPagamento, dataCessacao, rendaMensalInicial,
				implantacaoPadrao, dataInicioIncapacidade, cid, seguradoEspecial);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Beneficio {\n");
		sb.append("    nb: ").append(toIndentedString(nb)).append("\n");
		sb.append("    especie: ").append(toIndentedString(especie)).append("\n");
		sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
		sb.append("    dataInicioPagamento: ").append(toIndentedString(dataInicioPagamento)).append("\n");
		sb.append("    dataCessacao: ").append(toIndentedString(dataCessacao)).append("\n");
		sb.append("    rendaMensalInicial: ").append(toIndentedString(rendaMensalInicial)).append("\n");
		sb.append("    implantacaoPadrao: ").append(toIndentedString(implantacaoPadrao)).append("\n");
		sb.append("    dataInicioIncapacidade: ").append(toIndentedString(dataInicioIncapacidade)).append("\n");
		sb.append("    cid: ").append(toIndentedString(cid)).append("\n");
		sb.append("    seguradoEspecial: ").append(toIndentedString(seguradoEspecial)).append("\n");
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
