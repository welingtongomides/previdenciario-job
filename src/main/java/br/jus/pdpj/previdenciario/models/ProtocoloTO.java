package br.jus.pdpj.previdenciario.models;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ProtocoloTO
 */
@Validated
public class ProtocoloTO {
	
	@JsonProperty("protocolo")
	private String protocolo = null;

	@JsonProperty("statusDossie")
	private String statusDossie = null;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataSolicitacao")
	private Date dataSolicitacao = null;

	@JsonProperty("tipoDossie")
	private String tipoDossie = null;

	@JsonProperty("parametro")
	private String parametro = null;

	@JsonProperty("tipoParametro")
	private String tipoParametro = null;

	public ProtocoloTO protocolo(String protocolo) {
		this.protocolo = protocolo;
		return this;
	}

	/**
	 * Get protocolo
	 * 
	 * @return protocolo
	 **/
	@ApiModelProperty(value = "")

	public String getProtocolo() {
		return protocolo;
	}

	public void setProtocolo(String protocolo) {
		this.protocolo = protocolo;
	}

	public ProtocoloTO statusDossie(String statusDossie) {
		this.statusDossie = statusDossie;
		return this;
	}

	/**
	 * Get statusDossie
	 * 
	 * @return statusDossie
	 **/
	@ApiModelProperty(value = "")

	public String getStatusDossie() {
		return statusDossie;
	}

	public void setStatusDossie(String statusDossie) {
		this.statusDossie = statusDossie;
	}

	public ProtocoloTO dataSolicitacao(Date dataSolicitacao) {
		this.dataSolicitacao = dataSolicitacao;
		return this;
	}

	/**
	 * Get dataSolicitacao
	 * 
	 * @return dataSolicitacao
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataSolicitacao() {
		return dataSolicitacao;
	}

	public void setDataSolicitacao(Date dataSolicitacao) {
		this.dataSolicitacao = dataSolicitacao;
	}

	public ProtocoloTO tipoDossie(String tipoDossie) {
		this.tipoDossie = tipoDossie;
		return this;
	}

	/**
	 * Get tipoDossie
	 * 
	 * @return tipoDossie
	 **/
	@ApiModelProperty(value = "")

	public String getTipoDossie() {
		return tipoDossie;
	}

	public void setTipoDossie(String tipoDossie) {
		this.tipoDossie = tipoDossie;
	}

	public ProtocoloTO parametro(String parametro) {
		this.parametro = parametro;
		return this;
	}

	/**
	 * Get parametro
	 * 
	 * @return parametro
	 **/
	@ApiModelProperty(value = "")

	public String getParametro() {
		return parametro;
	}

	public void setParametro(String parametro) {
		this.parametro = parametro;
	}

	public ProtocoloTO tipoParametro(String tipoParametro) {
		this.tipoParametro = tipoParametro;
		return this;
	}

	/**
	 * Get tipoParametro
	 * 
	 * @return tipoParametro
	 **/
	@ApiModelProperty(value = "")

	public String getTipoParametro() {
		return tipoParametro;
	}

	public void setTipoParametro(String tipoParametro) {
		this.tipoParametro = tipoParametro;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ProtocoloTO protocoloTO = (ProtocoloTO) o;
		return Objects.equals(this.protocolo, protocoloTO.protocolo)
				&& Objects.equals(this.statusDossie, protocoloTO.statusDossie)
				&& Objects.equals(this.dataSolicitacao, protocoloTO.dataSolicitacao)
				&& Objects.equals(this.tipoDossie, protocoloTO.tipoDossie)
				&& Objects.equals(this.parametro, protocoloTO.parametro)
				&& Objects.equals(this.tipoParametro, protocoloTO.tipoParametro);
	}

	@Override
	public int hashCode() {
		return Objects.hash(protocolo, statusDossie, dataSolicitacao, tipoDossie, parametro, tipoParametro);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProtocoloTO {\n");

		sb.append("    protocolo: ").append(toIndentedString(protocolo)).append("\n");
		sb.append("    statusDossie: ").append(toIndentedString(statusDossie)).append("\n");
		sb.append("    dataSolicitacao: ").append(toIndentedString(dataSolicitacao)).append("\n");
		sb.append("    tipoDossie: ").append(toIndentedString(tipoDossie)).append("\n");
		sb.append("    parametro: ").append(toIndentedString(parametro)).append("\n");
		sb.append("    tipoParametro: ").append(toIndentedString(tipoParametro)).append("\n");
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
