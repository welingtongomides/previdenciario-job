package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.MensagemTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * DeclaracaoBeneficio
 */
@Validated

public class DeclaracaoBeneficio {
	
	@JsonProperty("nomeCompleto")
	private String nomeCompleto = null;

	@JsonProperty("rg")
	private String rg = null;

	@JsonProperty("cpfFormatado")
	private String cpfFormatado = null;

	@JsonProperty("dataNascimento")
	private String dataNascimento = null;

	@JsonProperty("listaBeneficios")
	@Valid
	private List<DetalheBeneficio> listaBeneficios = null;

	@JsonProperty("mensagemTO")
	private MensagemTO mensagemTO = null;

	public DeclaracaoBeneficio nomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
		return this;
	}

	/**
	 * Get nomeCompleto
	 * 
	 * @return nomeCompleto
	 **/
	@ApiModelProperty(value = "")

	public String getNomeCompleto() {
		return nomeCompleto;
	}

	public void setNomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
	}

	public DeclaracaoBeneficio rg(String rg) {
		this.rg = rg;
		return this;
	}

	/**
	 * Get rg
	 * 
	 * @return rg
	 **/
	@ApiModelProperty(value = "")

	public String getRg() {
		return rg;
	}

	public void setRg(String rg) {
		this.rg = rg;
	}

	public DeclaracaoBeneficio cpfFormatado(String cpfFormatado) {
		this.cpfFormatado = cpfFormatado;
		return this;
	}

	/**
	 * Get cpfFormatado
	 * 
	 * @return cpfFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getCpfFormatado() {
		return cpfFormatado;
	}

	public void setCpfFormatado(String cpfFormatado) {
		this.cpfFormatado = cpfFormatado;
	}

	public DeclaracaoBeneficio dataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
		return this;
	}

	/**
	 * Get dataNascimento
	 * 
	 * @return dataNascimento
	 **/
	@ApiModelProperty(value = "")

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public DeclaracaoBeneficio listaBeneficios(List<DetalheBeneficio> listaBeneficios) {
		this.listaBeneficios = listaBeneficios;
		return this;
	}

	public DeclaracaoBeneficio addListaBeneficiosItem(DetalheBeneficio listaBeneficiosItem) {
		if (this.listaBeneficios == null) {
			this.listaBeneficios = new ArrayList<DetalheBeneficio>();
		}
		this.listaBeneficios.add(listaBeneficiosItem);
		return this;
	}

	/**
	 * Get listaBeneficios
	 * 
	 * @return listaBeneficios
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<DetalheBeneficio> getListaBeneficios() {
		return listaBeneficios;
	}

	public void setListaBeneficios(List<DetalheBeneficio> listaBeneficios) {
		this.listaBeneficios = listaBeneficios;
	}

	public DeclaracaoBeneficio mensagemTO(MensagemTO mensagemTO) {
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
		DeclaracaoBeneficio declaracaoBeneficio = (DeclaracaoBeneficio) o;
		return Objects.equals(this.nomeCompleto, declaracaoBeneficio.nomeCompleto)
				&& Objects.equals(this.rg, declaracaoBeneficio.rg)
				&& Objects.equals(this.cpfFormatado, declaracaoBeneficio.cpfFormatado)
				&& Objects.equals(this.dataNascimento, declaracaoBeneficio.dataNascimento)
				&& Objects.equals(this.listaBeneficios, declaracaoBeneficio.listaBeneficios)
				&& Objects.equals(this.mensagemTO, declaracaoBeneficio.mensagemTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nomeCompleto, rg, cpfFormatado, dataNascimento, listaBeneficios, mensagemTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DeclaracaoBeneficio {\n");

		sb.append("    nomeCompleto: ").append(toIndentedString(nomeCompleto)).append("\n");
		sb.append("    rg: ").append(toIndentedString(rg)).append("\n");
		sb.append("    cpfFormatado: ").append(toIndentedString(cpfFormatado)).append("\n");
		sb.append("    dataNascimento: ").append(toIndentedString(dataNascimento)).append("\n");
		sb.append("    listaBeneficios: ").append(toIndentedString(listaBeneficios)).append("\n");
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
}
