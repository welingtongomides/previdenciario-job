package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * CtpsTO
 */
@Validated

public class CtpsTO {
	
	@JsonProperty("id")
	private Long id = null;

	@JsonProperty("numero")
	private String numero = null;

	@JsonProperty("serie")
	private String serie = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissao")
	private Date dataEmissao = null;

	@JsonProperty("uf")
	private String uf = null;

	@JsonProperty("idUFPrev")
	private Byte idUFPrev;
	//private String idUFPrev = null;

	@JsonProperty("csTipoDocumentoCivil")
	private Integer csTipoDocumentoCivil = null;

	public CtpsTO id(Long id) {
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

	public CtpsTO numero(String numero) {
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

	public CtpsTO serie(String serie) {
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

	public CtpsTO dataEmissao(Date dataEmissao) {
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

	public CtpsTO uf(String uf) {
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

	public CtpsTO idUFPrev(Byte idUFPrev) {
		this.idUFPrev = idUFPrev;
		return this;
	}

	/**
	 * Get idUFPrev
	 * 
	 * @return idUFPrev
	 **/
	@ApiModelProperty(value = "")

	public Byte getIdUFPrev() {
		return idUFPrev;
	}

	public void setIdUFPrev(Byte idUFPrev) {
		this.idUFPrev = idUFPrev;
	}

	public CtpsTO csTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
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

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		CtpsTO ctpsTO = (CtpsTO) o;
		return Objects.equals(this.id, ctpsTO.id) && Objects.equals(this.numero, ctpsTO.numero)
				&& Objects.equals(this.serie, ctpsTO.serie) && Objects.equals(this.dataEmissao, ctpsTO.dataEmissao)
				&& Objects.equals(this.uf, ctpsTO.uf) && Objects.equals(this.idUFPrev, ctpsTO.idUFPrev)
				&& Objects.equals(this.csTipoDocumentoCivil, ctpsTO.csTipoDocumentoCivil);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, numero, serie, dataEmissao, uf, idUFPrev, csTipoDocumentoCivil);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CtpsTO {\n");

		sb.append("    id: ").append(toIndentedString(id)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    serie: ").append(toIndentedString(serie)).append("\n");
		sb.append("    dataEmissao: ").append(toIndentedString(dataEmissao)).append("\n");
		sb.append("    uf: ").append(toIndentedString(uf)).append("\n");
		sb.append("    idUFPrev: ").append(toIndentedString(idUFPrev)).append("\n");
		sb.append("    csTipoDocumentoCivil: ").append(toIndentedString(csTipoDocumentoCivil)).append("\n");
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
