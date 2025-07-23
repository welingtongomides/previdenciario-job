package br.jus.pdpj.previdenciario.client.input.dossiemedico;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * CabecalhoTO
 */
@Validated

public class CabecalhoTO {
	
	@JsonProperty("protocolo")
	private String protocolo = null;

	@JsonProperty("nomeCliente")
	private String nomeCliente = null;

	@JsonProperty("urlRetorno")
	private String urlRetorno = null;

	@JsonProperty("tipoParametro")
	private String tipoParametro = null;

	@JsonProperty("parametro")
	private String parametro = null;

	@JsonProperty("tipoDossie")
	private String tipoDossie = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", 
			  locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataSolicitacao")
	private Date dataSolicitacao = null;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", 
			  locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataUltimaAtualizacaoStatus")
	private Date dataUltimaAtualizacaoStatus = null;

	@JsonProperty("status")
	private String status = null;

	public CabecalhoTO protocolo(String protocolo) {
		this.protocolo = protocolo;
		return this;
	}

	/**
	 * Get protocolo
	 * 
	 * @return protocolo
	 **/
	@ApiModelProperty(value="")

	public String getProtocolo() {
		return protocolo;
	}

	public void setProtocolo(String protocolo) {
		this.protocolo = protocolo;
	}

	public CabecalhoTO nomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
		return this;
	}

	/**
	 * Get nomeCliente
	 * 
	 * @return nomeCliente
	 **/
	@ApiModelProperty(value =  "")

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public CabecalhoTO urlRetorno(String urlRetorno) {
		this.urlRetorno = urlRetorno;
		return this;
	}

	/**
	 * Get urlRetorno
	 * 
	 * @return urlRetorno
	 **/
	@ApiModelProperty(value =  "")

	public String getUrlRetorno() {
		return urlRetorno;
	}

	public void setUrlRetorno(String urlRetorno) {
		this.urlRetorno = urlRetorno;
	}

	public CabecalhoTO tipoParametro(String tipoParametro) {
		this.tipoParametro = tipoParametro;
		return this;
	}

	/**
	 * Get tipoParametro
	 * 
	 * @return tipoParametro
	 **/
	@ApiModelProperty(value =  "")

	public String getTipoParametro() {
		return tipoParametro;
	}

	public void setTipoParametro(String tipoParametro) {
		this.tipoParametro = tipoParametro;
	}

	public CabecalhoTO parametro(String parametro) {
		this.parametro = parametro;
		return this;
	}

	/**
	 * Get parametro
	 * 
	 * @return parametro
	 **/
	@ApiModelProperty(value =  "")

	public String getParametro() {
		return parametro;
	}

	public void setParametro(String parametro) {
		this.parametro = parametro;
	}

	public CabecalhoTO tipoDossie(String tipoDossie) {
		this.tipoDossie = tipoDossie;
		return this;
	}

	/**
	 * Get tipoDossie
	 * 
	 * @return tipoDossie
	 **/
	@ApiModelProperty(value =  "")

	public String getTipoDossie() {
		return tipoDossie;
	}

	public void setTipoDossie(String tipoDossie) {
		this.tipoDossie = tipoDossie;
	}

	public CabecalhoTO dataSolicitacao(Date dataSolicitacao) {
		this.dataSolicitacao = dataSolicitacao;
		return this;
	}

	/**
	 * Get dataSolicitacao
	 * 
	 * @return dataSolicitacao
	 **/
	@ApiModelProperty(value =  "")

	@Valid

	public Date getDataSolicitacao() {
		return dataSolicitacao;
	}

	public void setDataSolicitacao(Date dataSolicitacao) {
		this.dataSolicitacao = dataSolicitacao;
	}

	public CabecalhoTO status(String status) {
		this.status = status;
		return this;
	}

	/**
	 * Get status
	 * 
	 * @return status
	 **/
	@ApiModelProperty(value =  "")

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		CabecalhoTO cabecalhoTO = (CabecalhoTO) o;
		return Objects.equals(this.protocolo, cabecalhoTO.protocolo)
				&& Objects.equals(this.nomeCliente, cabecalhoTO.nomeCliente)
				&& Objects.equals(this.urlRetorno, cabecalhoTO.urlRetorno)
				&& Objects.equals(this.tipoParametro, cabecalhoTO.tipoParametro)
				&& Objects.equals(this.parametro, cabecalhoTO.parametro)
				&& Objects.equals(this.tipoDossie, cabecalhoTO.tipoDossie)
				&& Objects.equals(this.dataSolicitacao, cabecalhoTO.dataSolicitacao)
				&& Objects.equals(this.status, cabecalhoTO.status);
	}

	@Override
	public int hashCode() {
		return Objects.hash(protocolo, nomeCliente, urlRetorno, tipoParametro, parametro, tipoDossie, dataSolicitacao,
				status);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class CabecalhoTO {\n");

		sb.append("    protocolo: ").append(toIndentedString(protocolo)).append("\n");
		sb.append("    nomeCliente: ").append(toIndentedString(nomeCliente)).append("\n");
		sb.append("    urlRetorno: ").append(toIndentedString(urlRetorno)).append("\n");
		sb.append("    tipoParametro: ").append(toIndentedString(tipoParametro)).append("\n");
		sb.append("    parametro: ").append(toIndentedString(parametro)).append("\n");
		sb.append("    tipoDossie: ").append(toIndentedString(tipoDossie)).append("\n");
		sb.append("    dataSolicitacao: ").append(toIndentedString(dataSolicitacao)).append("\n");
		sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

	public Date getDataUltimaAtualizacaoStatus() {
		return dataUltimaAtualizacaoStatus;
	}

	public void setDataUltimaAtualizacaoStatus(Date dataUltimaAtualizacaoStatus) {
		this.dataUltimaAtualizacaoStatus = dataUltimaAtualizacaoStatus;
	}
}
