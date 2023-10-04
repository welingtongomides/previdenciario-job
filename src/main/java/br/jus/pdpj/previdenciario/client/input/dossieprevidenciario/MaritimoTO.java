package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * MaritimoTO
 */
@Validated

public class MaritimoTO {
	@JsonProperty("id")
	private Long id = null;

	@JsonProperty("numero")
	private String numero = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissao")
	private Date dataEmissao = null;

	@JsonProperty("uf")
	private String uf = null;

	@JsonProperty("csTipoDocumentoCivil")
	private Integer csTipoDocumentoCivil = null;

	public MaritimoTO id(Long id) {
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

	public MaritimoTO numero(String numero) {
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

	public MaritimoTO dataEmissao(Date dataEmissao) {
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

	public MaritimoTO uf(String uf) {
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

	public MaritimoTO csTipoDocumentoCivil(Integer csTipoDocumentoCivil) {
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
		MaritimoTO maritimoTO = (MaritimoTO) o;
		return Objects.equals(this.id, maritimoTO.id) && Objects.equals(this.numero, maritimoTO.numero)
				&& Objects.equals(this.dataEmissao, maritimoTO.dataEmissao) && Objects.equals(this.uf, maritimoTO.uf)
				&& Objects.equals(this.csTipoDocumentoCivil, maritimoTO.csTipoDocumentoCivil);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, numero, dataEmissao, uf, csTipoDocumentoCivil);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class MaritimoTO {\n");

		sb.append("    id: ").append(toIndentedString(id)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    dataEmissao: ").append(toIndentedString(dataEmissao)).append("\n");
		sb.append("    uf: ").append(toIndentedString(uf)).append("\n");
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
