package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * EnderecoTO
 */
@Validated

public class EnderecoTO {
	@JsonProperty("tipoLogradouro")
	private String tipoLogradouro = null;

	@JsonProperty("csTipoLogradouro")
	private Integer csTipoLogradouro = null;

	@JsonProperty("logradouro")
	private String logradouro = null;

	@JsonProperty("numero")
	private String numero = null;

	@JsonProperty("complemento")
	private String complemento = null;

	@JsonProperty("bairro")
	private String bairro = null;

	@JsonProperty("cep")
	private Integer cep = null;

	@JsonProperty("municipio")
	private String municipio = null;

	@JsonProperty("uf")
	private String uf = null;

	@JsonProperty("codigoUf")
	private String codigoUf = null;

	@JsonProperty("siglaUf")
	private String siglaUf = null;

	@JsonProperty("pais")
	private String pais = null;

	@JsonProperty("codigoPais")
	private Integer codigoPais = null;

	@JsonProperty("codigoMunicipio")
	private Integer codigoMunicipio = null;

	@JsonProperty("nuMunicipioIBGE")
	private Integer nuMunicipioIBGE = null;

	@JsonProperty("enderecoAsString")
	private String enderecoAsString = null;

	public EnderecoTO tipoLogradouro(String tipoLogradouro) {
		this.tipoLogradouro = tipoLogradouro;
		return this;
	}

	/**
	 * Get tipoLogradouro
	 * 
	 * @return tipoLogradouro
	 **/
	@ApiModelProperty(value = "")

	public String getTipoLogradouro() {
		return tipoLogradouro;
	}

	public void setTipoLogradouro(String tipoLogradouro) {
		this.tipoLogradouro = tipoLogradouro;
	}

	public EnderecoTO csTipoLogradouro(Integer csTipoLogradouro) {
		this.csTipoLogradouro = csTipoLogradouro;
		return this;
	}

	/**
	 * Get csTipoLogradouro
	 * 
	 * @return csTipoLogradouro
	 **/
	@ApiModelProperty(value = "")

	public Integer getCsTipoLogradouro() {
		return csTipoLogradouro;
	}

	public void setCsTipoLogradouro(Integer csTipoLogradouro) {
		this.csTipoLogradouro = csTipoLogradouro;
	}

	public EnderecoTO logradouro(String logradouro) {
		this.logradouro = logradouro;
		return this;
	}

	/**
	 * Get logradouro
	 * 
	 * @return logradouro
	 **/
	@ApiModelProperty(value = "")

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public EnderecoTO numero(String numero) {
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

	public EnderecoTO complemento(String complemento) {
		this.complemento = complemento;
		return this;
	}

	/**
	 * Get complemento
	 * 
	 * @return complemento
	 **/
	@ApiModelProperty(value = "")

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public EnderecoTO bairro(String bairro) {
		this.bairro = bairro;
		return this;
	}

	/**
	 * Get bairro
	 * 
	 * @return bairro
	 **/
	@ApiModelProperty(value = "")

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public EnderecoTO cep(Integer cep) {
		this.cep = cep;
		return this;
	}

	/**
	 * Get cep
	 * 
	 * @return cep
	 **/
	@ApiModelProperty(value = "")

	public Integer getCep() {
		return cep;
	}

	public void setCep(Integer cep) {
		this.cep = cep;
	}

	public EnderecoTO municipio(String municipio) {
		this.municipio = municipio;
		return this;
	}

	/**
	 * Get municipio
	 * 
	 * @return municipio
	 **/
	@ApiModelProperty(value = "")

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public EnderecoTO uf(String uf) {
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

	public EnderecoTO codigoUf(String codigoUf) {
		this.codigoUf = codigoUf;
		return this;
	}

	/**
	 * Get codigoUf
	 * 
	 * @return codigoUf
	 **/
	@ApiModelProperty(value = "")

	public String getCodigoUf() {
		return codigoUf;
	}

	public void setCodigoUf(String codigoUf) {
		this.codigoUf = codigoUf;
	}

	public EnderecoTO siglaUf(String siglaUf) {
		this.siglaUf = siglaUf;
		return this;
	}

	/**
	 * Get siglaUf
	 * 
	 * @return siglaUf
	 **/
	@ApiModelProperty(value = "")

	public String getSiglaUf() {
		return siglaUf;
	}

	public void setSiglaUf(String siglaUf) {
		this.siglaUf = siglaUf;
	}

	public EnderecoTO pais(String pais) {
		this.pais = pais;
		return this;
	}

	/**
	 * Get pais
	 * 
	 * @return pais
	 **/
	@ApiModelProperty(value = "")

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public EnderecoTO codigoPais(Integer codigoPais) {
		this.codigoPais = codigoPais;
		return this;
	}

	/**
	 * Get codigoPais
	 * 
	 * @return codigoPais
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoPais() {
		return codigoPais;
	}

	public void setCodigoPais(Integer codigoPais) {
		this.codigoPais = codigoPais;
	}

	public EnderecoTO codigoMunicipio(Integer codigoMunicipio) {
		this.codigoMunicipio = codigoMunicipio;
		return this;
	}

	/**
	 * Get codigoMunicipio
	 * 
	 * @return codigoMunicipio
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoMunicipio() {
		return codigoMunicipio;
	}

	public void setCodigoMunicipio(Integer codigoMunicipio) {
		this.codigoMunicipio = codigoMunicipio;
	}

	public EnderecoTO nuMunicipioIBGE(Integer nuMunicipioIBGE) {
		this.nuMunicipioIBGE = nuMunicipioIBGE;
		return this;
	}

	/**
	 * Get nuMunicipioIBGE
	 * 
	 * @return nuMunicipioIBGE
	 **/
	@ApiModelProperty(value = "")

	public Integer getNuMunicipioIBGE() {
		return nuMunicipioIBGE;
	}

	public void setNuMunicipioIBGE(Integer nuMunicipioIBGE) {
		this.nuMunicipioIBGE = nuMunicipioIBGE;
	}

	public EnderecoTO enderecoAsString(String enderecoAsString) {
		this.enderecoAsString = enderecoAsString;
		return this;
	}

	/**
	 * Get enderecoAsString
	 * 
	 * @return enderecoAsString
	 **/
	@ApiModelProperty(value = "")

	public String getEnderecoAsString() {
		return enderecoAsString;
	}

	public void setEnderecoAsString(String enderecoAsString) {
		this.enderecoAsString = enderecoAsString;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		EnderecoTO enderecoTO = (EnderecoTO) o;
		return Objects.equals(this.tipoLogradouro, enderecoTO.tipoLogradouro)
				&& Objects.equals(this.csTipoLogradouro, enderecoTO.csTipoLogradouro)
				&& Objects.equals(this.logradouro, enderecoTO.logradouro)
				&& Objects.equals(this.numero, enderecoTO.numero)
				&& Objects.equals(this.complemento, enderecoTO.complemento)
				&& Objects.equals(this.bairro, enderecoTO.bairro) && Objects.equals(this.cep, enderecoTO.cep)
				&& Objects.equals(this.municipio, enderecoTO.municipio) && Objects.equals(this.uf, enderecoTO.uf)
				&& Objects.equals(this.codigoUf, enderecoTO.codigoUf)
				&& Objects.equals(this.siglaUf, enderecoTO.siglaUf) && Objects.equals(this.pais, enderecoTO.pais)
				&& Objects.equals(this.codigoPais, enderecoTO.codigoPais)
				&& Objects.equals(this.codigoMunicipio, enderecoTO.codigoMunicipio)
				&& Objects.equals(this.nuMunicipioIBGE, enderecoTO.nuMunicipioIBGE)
				&& Objects.equals(this.enderecoAsString, enderecoTO.enderecoAsString);
	}

	@Override
	public int hashCode() {
		return Objects.hash(tipoLogradouro, csTipoLogradouro, logradouro, numero, complemento, bairro, cep, municipio,
				uf, codigoUf, siglaUf, pais, codigoPais, codigoMunicipio, nuMunicipioIBGE, enderecoAsString);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class EnderecoTO {\n");

		sb.append("    tipoLogradouro: ").append(toIndentedString(tipoLogradouro)).append("\n");
		sb.append("    csTipoLogradouro: ").append(toIndentedString(csTipoLogradouro)).append("\n");
		sb.append("    logradouro: ").append(toIndentedString(logradouro)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    complemento: ").append(toIndentedString(complemento)).append("\n");
		sb.append("    bairro: ").append(toIndentedString(bairro)).append("\n");
		sb.append("    cep: ").append(toIndentedString(cep)).append("\n");
		sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
		sb.append("    uf: ").append(toIndentedString(uf)).append("\n");
		sb.append("    codigoUf: ").append(toIndentedString(codigoUf)).append("\n");
		sb.append("    siglaUf: ").append(toIndentedString(siglaUf)).append("\n");
		sb.append("    pais: ").append(toIndentedString(pais)).append("\n");
		sb.append("    codigoPais: ").append(toIndentedString(codigoPais)).append("\n");
		sb.append("    codigoMunicipio: ").append(toIndentedString(codigoMunicipio)).append("\n");
		sb.append("    nuMunicipioIBGE: ").append(toIndentedString(nuMunicipioIBGE)).append("\n");
		sb.append("    enderecoAsString: ").append(toIndentedString(enderecoAsString)).append("\n");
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
