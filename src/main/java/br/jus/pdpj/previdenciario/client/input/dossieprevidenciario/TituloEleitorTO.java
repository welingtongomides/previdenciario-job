package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * TituloEleitorTO
 */
@Validated

public class TituloEleitorTO {
	@JsonProperty("id")
	private Long id = null;

	@JsonProperty("numero")
	private String numero = null;

	@JsonProperty("serie")
	private String serie = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissao")
	private Date dataEmissao = null;

	@JsonProperty("uf")
	private String uf = null;

	@JsonProperty("csTipoDocumentoCivil")
	private Integer csTipoDocumentoCivil = null;

	@JsonProperty("tituloAsString")
	private String tituloAsString = null;

	public TituloEleitorTO id(Long id) {
		this.id = id;
		return this;
	}

	/**
	 * Get id
	 * 
	 * @return id
	 **/
	@ApiModelProperty(value = "")

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public TituloEleitorTO numero(String numero) {
		this.numero = numero;
		return this;
	}

	/**
	 * Get numero
	 * 
	 * @return numero
	 **/
	@ApiModelProperty(value = "")

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public TituloEleitorTO serie(String serie) {
		this.serie = serie;
		return this;
	}

	/**
	 * Get serie
	 * 
	 * @return serie
	 **/
	@ApiModelProperty(value = "")

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public TituloEleitorTO dataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
		return this;
	}

	/**
	 * Get dataEmissao
	 * 
	 * @return dataEmissao
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataEmissao() {
		return dataEmissao;
	}

	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public TituloEleitorTO uf(String uf) {
		this.uf = uf;
		return this;
	}

	/**
	 * Get uf
	 * 
	 * @return uf
	 **/
	@ApiModelProperty(value = "")

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public TituloEleitorTO csTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
		this.csTipoDocumentoCivil = csTipoDocumentoCivil;
		return this;
	}

	/**
	 * Get csTipoDocumentoCivil
	 * 
	 * @return csTipoDocumentoCivil
	 **/
	@ApiModelProperty(value = "")

	public Integer getCsTipoDocumentoCivil() {
		return csTipoDocumentoCivil;
	}

	public void setCsTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
		this.csTipoDocumentoCivil = csTipoDocumentoCivil;
	}

	public TituloEleitorTO tituloAsString(String tituloAsString) {
		this.tituloAsString = tituloAsString;
		return this;
	}

	/**
	 * Get tituloAsString
	 * 
	 * @return tituloAsString
	 **/
	@ApiModelProperty(value = "")

	public String getTituloAsString() {
		return tituloAsString;
	}

	public void setTituloAsString(String tituloAsString) {
		this.tituloAsString = tituloAsString;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		TituloEleitorTO tituloEleitorTO = (TituloEleitorTO) o;
		return Objects.equals(this.id, tituloEleitorTO.id) && Objects.equals(this.numero, tituloEleitorTO.numero)
				&& Objects.equals(this.serie, tituloEleitorTO.serie)
				&& Objects.equals(this.dataEmissao, tituloEleitorTO.dataEmissao)
				&& Objects.equals(this.uf, tituloEleitorTO.uf)
				&& Objects.equals(this.csTipoDocumentoCivil, tituloEleitorTO.csTipoDocumentoCivil)
				&& Objects.equals(this.tituloAsString, tituloEleitorTO.tituloAsString);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, numero, serie, dataEmissao, uf, csTipoDocumentoCivil, tituloAsString);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class TituloEleitorTO {\n");

		sb.append("    id: ").append(toIndentedString(id)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    serie: ").append(toIndentedString(serie)).append("\n");
		sb.append("    dataEmissao: ").append(toIndentedString(dataEmissao)).append("\n");
		sb.append("    uf: ").append(toIndentedString(uf)).append("\n");
		sb.append("    csTipoDocumentoCivil: ").append(toIndentedString(csTipoDocumentoCivil)).append("\n");
		sb.append("    tituloAsString: ").append(toIndentedString(tituloAsString)).append("\n");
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
