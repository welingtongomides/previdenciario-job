package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * CertidaoCivilTO
 */
@Validated

public class CertidaoCivilTO {
	
	@JsonProperty("tipo")
	private String tipo = null;

	@JsonProperty("cartorioTO")
	private CartorioTO cartorioTO = null;

	@JsonProperty("folha")
	private String folha = null;

	@JsonProperty("livro")
	private String livro = null;

	@JsonProperty("termo")
	private String termo = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEvento")
	private Date dataEvento = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataRegistro")
	private Date dataRegistro = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissao2via")
	private Date dataEmissao2via = null;

	public CertidaoCivilTO tipo(String tipo) {
		this.tipo = tipo;
		return this;
	}

	/**
	 * Get tipo
	 * 
	 * @return tipo
	 **/
	@ApiModelProperty(value = "")

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public CertidaoCivilTO cartorioTO(CartorioTO cartorioTO) {
		this.cartorioTO = cartorioTO;
		return this;
	}

	/**
	 * Get cartorioTO
	 * 
	 * @return cartorioTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public CartorioTO getCartorioTO() {
		return cartorioTO;
	}

	public void setCartorioTO(CartorioTO cartorioTO) {
		this.cartorioTO = cartorioTO;
	}

	public CertidaoCivilTO folha(String folha) {
		this.folha = folha;
		return this;
	}

	/**
	 * Get folha
	 * 
	 * @return folha
	 **/
	@ApiModelProperty(value = "")

	public String getFolha() {
		return folha;
	}

	public void setFolha(String folha) {
		this.folha = folha;
	}

	public CertidaoCivilTO livro(String livro) {
		this.livro = livro;
		return this;
	}

	/**
	 * Get livro
	 * 
	 * @return livro
	 **/
	@ApiModelProperty(value = "")

	public String getLivro() {
		return livro;
	}

	public void setLivro(String livro) {
		this.livro = livro;
	}

	public CertidaoCivilTO termo(String termo) {
		this.termo = termo;
		return this;
	}

	/**
	 * Get termo
	 * 
	 * @return termo
	 **/
	@ApiModelProperty(value = "")

	public String getTermo() {
		return termo;
	}

	public void setTermo(String termo) {
		this.termo = termo;
	}

	public CertidaoCivilTO dataEvento(Date dataEvento) {
		this.dataEvento = dataEvento;
		return this;
	}

	/**
	 * Get dataEvento
	 * 
	 * @return dataEvento
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataEvento() {
		return dataEvento;
	}

	public void setDataEvento(Date dataEvento) {
		this.dataEvento = dataEvento;
	}

	public CertidaoCivilTO dataRegistro(Date dataRegistro) {
		this.dataRegistro = dataRegistro;
		return this;
	}

	/**
	 * Get dataRegistro
	 * 
	 * @return dataRegistro
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataRegistro() {
		return dataRegistro;
	}

	public void setDataRegistro(Date dataRegistro) {
		this.dataRegistro = dataRegistro;
	}

	public CertidaoCivilTO dataEmissao2via(Date dataEmissao2via) {
		this.dataEmissao2via = dataEmissao2via;
		return this;
	}

	/**
	 * Get dataEmissao2via
	 * 
	 * @return dataEmissao2via
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataEmissao2via() {
		return dataEmissao2via;
	}

	public void setDataEmissao2via(Date dataEmissao2via) {
		this.dataEmissao2via = dataEmissao2via;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		CertidaoCivilTO certidaoCivilTO = (CertidaoCivilTO) o;
		return Objects.equals(this.tipo, certidaoCivilTO.tipo)
				&& Objects.equals(this.cartorioTO, certidaoCivilTO.cartorioTO)
				&& Objects.equals(this.folha, certidaoCivilTO.folha)
				&& Objects.equals(this.livro, certidaoCivilTO.livro)
				&& Objects.equals(this.termo, certidaoCivilTO.termo)
				&& Objects.equals(this.dataEvento, certidaoCivilTO.dataEvento)
				&& Objects.equals(this.dataRegistro, certidaoCivilTO.dataRegistro)
				&& Objects.equals(this.dataEmissao2via, certidaoCivilTO.dataEmissao2via);
	}

	@Override
	public int hashCode() {
		return Objects.hash(tipo, cartorioTO, folha, livro, termo, dataEvento, dataRegistro, dataEmissao2via);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CertidaoCivilTO {\n");

		sb.append("    tipo: ").append(toIndentedString(tipo)).append("\n");
		sb.append("    cartorioTO: ").append(toIndentedString(cartorioTO)).append("\n");
		sb.append("    folha: ").append(toIndentedString(folha)).append("\n");
		sb.append("    livro: ").append(toIndentedString(livro)).append("\n");
		sb.append("    termo: ").append(toIndentedString(termo)).append("\n");
		sb.append("    dataEvento: ").append(toIndentedString(dataEvento)).append("\n");
		sb.append("    dataRegistro: ").append(toIndentedString(dataRegistro)).append("\n");
		sb.append("    dataEmissao2via: ").append(toIndentedString(dataEmissao2via)).append("\n");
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
