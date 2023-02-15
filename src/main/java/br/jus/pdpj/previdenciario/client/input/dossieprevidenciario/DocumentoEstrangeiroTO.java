package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * DocumentoEstrangeiroTO
 */
@Validated

public class DocumentoEstrangeiroTO {
	@JsonProperty("id")
	private Long id = null;

	@JsonProperty("numero")
	private String numero = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissao")
	private Date dataEmissao = null;

	@JsonProperty("csTipoDocumentoCivil")
	private Integer csTipoDocumentoCivil = null;

	@JsonProperty("idPais")
	private Integer idPais = null;

	@JsonProperty("docEstrangeiroAsString")
	private String docEstrangeiroAsString = null;

	public DocumentoEstrangeiroTO id(Long id) {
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

	public DocumentoEstrangeiroTO numero(String numero) {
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

	public DocumentoEstrangeiroTO dataEmissao(Date dataEmissao) {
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

	public DocumentoEstrangeiroTO csTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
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

	public DocumentoEstrangeiroTO idPais(Integer idPais) {
		this.idPais = idPais;
		return this;
	}

	/**
	 * Get idPais
	 * 
	 * @return idPais
	 **/
	@ApiModelProperty(value = "")

	public Integer getIdPais() {
		return idPais;
	}

	public void setIdPais(Integer idPais) {
		this.idPais = idPais;
	}

	public DocumentoEstrangeiroTO docEstrangeiroAsString(String docEstrangeiroAsString) {
		this.docEstrangeiroAsString = docEstrangeiroAsString;
		return this;
	}

	/**
	 * Get docEstrangeiroAsString
	 * 
	 * @return docEstrangeiroAsString
	 **/
	@ApiModelProperty(value = "")

	public String getDocEstrangeiroAsString() {
		return docEstrangeiroAsString;
	}

	public void setDocEstrangeiroAsString(String docEstrangeiroAsString) {
		this.docEstrangeiroAsString = docEstrangeiroAsString;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		DocumentoEstrangeiroTO documentoEstrangeiroTO = (DocumentoEstrangeiroTO) o;
		return Objects.equals(this.id, documentoEstrangeiroTO.id)
				&& Objects.equals(this.numero, documentoEstrangeiroTO.numero)
				&& Objects.equals(this.dataEmissao, documentoEstrangeiroTO.dataEmissao)
				&& Objects.equals(this.csTipoDocumentoCivil, documentoEstrangeiroTO.csTipoDocumentoCivil)
				&& Objects.equals(this.idPais, documentoEstrangeiroTO.idPais)
				&& Objects.equals(this.docEstrangeiroAsString, documentoEstrangeiroTO.docEstrangeiroAsString);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, numero, dataEmissao, csTipoDocumentoCivil, idPais, docEstrangeiroAsString);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DocumentoEstrangeiroTO {\n");

		sb.append("    id: ").append(toIndentedString(id)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    dataEmissao: ").append(toIndentedString(dataEmissao)).append("\n");
		sb.append("    csTipoDocumentoCivil: ").append(toIndentedString(csTipoDocumentoCivil)).append("\n");
		sb.append("    idPais: ").append(toIndentedString(idPais)).append("\n");
		sb.append("    docEstrangeiroAsString: ").append(toIndentedString(docEstrangeiroAsString)).append("\n");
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
