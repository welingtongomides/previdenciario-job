package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * DossiePrevidenciarioTO
 */
@Validated
public class DossiePrevidenciarioTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("consultaFiliadoTO")
	private ConsultaFiliadoTO consultaFiliadoTO = null;

	@JsonProperty("beneficios")
	private DeclaracaoBeneficio beneficios = null;

	@JsonProperty("cartaConcessao")
	private CartaConcessaoTO cartaConcessao = null;

	@JsonProperty("extratoPrevidenciario")
	private ExtratoPrevidenciarioTO extratoPrevidenciario = null;

	@JsonProperty("historicoCreditos")
	private HistoricoCreditoCidadaoTO historicoCreditos = null;

	public DossiePrevidenciarioTO consultaFiliadoTO(ConsultaFiliadoTO consultaFiliadoTO) {
		this.consultaFiliadoTO = consultaFiliadoTO;
		return this;
	}

	/**
	 * Get consultaFiliadoTO
	 * 
	 * @return consultaFiliadoTO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public ConsultaFiliadoTO getConsultaFiliadoTO() {
		return consultaFiliadoTO;
	}

	public void setConsultaFiliadoTO(ConsultaFiliadoTO consultaFiliadoTO) {
		this.consultaFiliadoTO = consultaFiliadoTO;
	}

	public DossiePrevidenciarioTO beneficios(DeclaracaoBeneficio beneficios) {
		this.beneficios = beneficios;
		return this;
	}

	/**
	 * Get beneficios
	 * 
	 * @return beneficios
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public DeclaracaoBeneficio getBeneficios() {
		return beneficios;
	}

	public void setBeneficios(DeclaracaoBeneficio beneficios) {
		this.beneficios = beneficios;
	}

	public DossiePrevidenciarioTO cartaConcessao(CartaConcessaoTO cartaConcessao) {
		this.cartaConcessao = cartaConcessao;
		return this;
	}

	/**
	 * Get cartaConcessao
	 * 
	 * @return cartaConcessao
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public CartaConcessaoTO getCartaConcessao() {
		return cartaConcessao;
	}

	public void setCartaConcessao(CartaConcessaoTO cartaConcessao) {
		this.cartaConcessao = cartaConcessao;
	}

	public DossiePrevidenciarioTO extratoPrevidenciario(ExtratoPrevidenciarioTO extratoPrevidenciario) {
		this.extratoPrevidenciario = extratoPrevidenciario;
		return this;
	}

	/**
	 * Get extratoPrevidenciario
	 * 
	 * @return extratoPrevidenciario
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ExtratoPrevidenciarioTO getExtratoPrevidenciario() {
		return extratoPrevidenciario;
	}

	public void setExtratoPrevidenciario(ExtratoPrevidenciarioTO extratoPrevidenciario) {
		this.extratoPrevidenciario = extratoPrevidenciario;
	}

	public DossiePrevidenciarioTO historicoCreditos(HistoricoCreditoCidadaoTO historicoCreditos) {
		this.historicoCreditos = historicoCreditos;
		return this;
	}

	/**
	 * Get historicoCreditos
	 * 
	 * @return historicoCreditos
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public HistoricoCreditoCidadaoTO getHistoricoCreditos() {
		return historicoCreditos;
	}

	public void setHistoricoCreditos(HistoricoCreditoCidadaoTO historicoCreditos) {
		this.historicoCreditos = historicoCreditos;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		DossiePrevidenciarioTO dossiePrevidenciarioTO = (DossiePrevidenciarioTO) o;
		return Objects.equals(this.consultaFiliadoTO, dossiePrevidenciarioTO.consultaFiliadoTO)
				&& Objects.equals(this.beneficios, dossiePrevidenciarioTO.beneficios)
				&& Objects.equals(this.cartaConcessao, dossiePrevidenciarioTO.cartaConcessao)
				&& Objects.equals(this.extratoPrevidenciario, dossiePrevidenciarioTO.extratoPrevidenciario)
				&& Objects.equals(this.historicoCreditos, dossiePrevidenciarioTO.historicoCreditos);
	}

	@Override
	public int hashCode() {
		return Objects.hash(consultaFiliadoTO, beneficios, cartaConcessao, extratoPrevidenciario, historicoCreditos);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DossiePrevidenciarioTO {\n");

		sb.append("    consultaFiliadoTO: ").append(toIndentedString(consultaFiliadoTO)).append("\n");
		sb.append("    beneficios: ").append(toIndentedString(beneficios)).append("\n");
		sb.append("    cartaConcessao: ").append(toIndentedString(cartaConcessao)).append("\n");
		sb.append("    extratoPrevidenciario: ").append(toIndentedString(extratoPrevidenciario)).append("\n");
		sb.append("    historicoCreditos: ").append(toIndentedString(historicoCreditos)).append("\n");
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
