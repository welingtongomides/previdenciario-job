package br.gov.dataprev.centralservice.cnis.pf.to;

import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.lang3.StringUtils;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "enderecoTO")
public class EnderecoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String tipoLogradouro;
	private Short csTipoLogradouro;
	private String logradouro;
	private String numero;
	private String complemento;
	private String bairro;
	private Integer cep;
	private String municipio;
	private String uf;
	private Byte codigoUf;
	private String siglaUf;
	private String pais;
	private Short codigoPais;
	private Integer codigoMunicipio;
	private Integer nuMunicipioIBGE;

	public EnderecoTO() {
		// Intencionalmente deixado em branco
	}

	public String getTipoLogradouro() {
		return tipoLogradouro;
	}

	public void setTipoLogradouro(String tipoLogradouro) {
		this.tipoLogradouro = tipoLogradouro;
	}

	public Short getCsTipoLogradouro() {
		return csTipoLogradouro;
	}

	public void setCsTipoLogradouro(Short csTipoLogradouro) {
		this.csTipoLogradouro = csTipoLogradouro;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public Integer getCep() {
		return cep;
	}

	public void setCep(Integer cep) {
		this.cep = cep;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public Short getCodigoPais() {
		return codigoPais;
	}

	public void setCodigoPais(Short codigoPais) {
		this.codigoPais = codigoPais;
	}

	public Byte getCodigoUf() {
		return codigoUf;
	}

	public void setCodigoUf(Byte codigoUf) {
		this.codigoUf = codigoUf;
	}

	public String getSiglaUf() {
		return siglaUf;
	}

	public void setSiglaUf(String siglaUf) {
		this.siglaUf = siglaUf;
	}

	public Integer getCodigoMunicipio() {
		return codigoMunicipio;
	}

	public void setCodigoMunicipio(Integer codigoMunicipio) {
		this.codigoMunicipio = codigoMunicipio;
	}

	public Integer getNuMunicipioIBGE() {
		return nuMunicipioIBGE;
	}

	public void setNuMunicipioIBGE(Integer nuMunicipioIBGE) {
		this.nuMunicipioIBGE = nuMunicipioIBGE;
	}

	public String getEnderecoAsString() {
		String dadosEndereco = "";
		if (tipoLogradouro != null) {
			dadosEndereco = ", Tipo Logradouro: " + tipoLogradouro;
		}
		if (StringUtils.isNotBlank(logradouro)) {
			dadosEndereco = dadosEndereco + ", Logradouro: " + logradouro;
		}
		if (StringUtils.isNotBlank(numero)) {
			dadosEndereco = dadosEndereco + ", Número: " + numero;
		}
		if (StringUtils.isNotBlank(complemento)) {
			dadosEndereco = dadosEndereco + ", Complemento: " + complemento;
		}
		if (StringUtils.isNotBlank(bairro)) {
			dadosEndereco = dadosEndereco + ", Bairro: " + bairro;
		}
		if (StringUtils.isNotBlank(municipio)) {
			dadosEndereco = dadosEndereco + ", " + municipio;
		}
		if (StringUtils.isNotBlank(uf)) {
			dadosEndereco = dadosEndereco + " - " + uf;
		}
		if (StringUtils.isNotBlank(pais)) {
			dadosEndereco = dadosEndereco + ", " + pais;
		}
		if (cep != null) {
			dadosEndereco = dadosEndereco + ", CEP: " + cep;
		}
		if (!dadosEndereco.isEmpty()) {
			final byte beginIndex = 2;
			return dadosEndereco.substring(beginIndex);
		}
		return null;
	}

}
