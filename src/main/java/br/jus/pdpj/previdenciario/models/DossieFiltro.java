package br.jus.pdpj.previdenciario.models;

import java.util.Date;

import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import io.swagger.annotations.ApiModelProperty;

public class DossieFiltro {

	@ApiModelProperty(name = "dataCriacaoInicial", value = "Data Inicial de criação", example = "2022-01-01T23:59:59")
	private Date dataCriacaoInicial;

	@ApiModelProperty(name = "dataCriacaoFinal", value = "Data Final de criação", example = "2022-01-31T23:59:59")
	private Date dataCriacaoFinal;

	@ApiModelProperty(name = "tipoDossie", value = "Tipo Dossiê", example = "PREVIDENCIARIO")
	private TipoDossieEnum tipo;

//	@ApiModelProperty(name = "dataEntregaResposta", value = "Data Entrega da Resposta da Pagina", example = "2022-01-10")
//	private Date dataEntregaResposta;

	@ApiModelProperty(name = "routingKey", value = "Routing Key da Mensagem de Notificação", example = "200.0.previ-srv-id.RealizouEntregaDossiePrevidenciario")
	private String routingKey;

	@ApiModelProperty(name = "statusDossie", value = "Status do Dossiê da Pagina", example = "FINALIZADO")
	private StatusDossieEnum statusDossie;

	@ApiModelProperty(name = "parametro", value = "Parametro utilizado na solicitação de um Dossiê. Geralmente um CPF", example = "ABC93758798412")
	private String parametro;

	public Date getDataCriacaoInicial() {
		return dataCriacaoInicial;
	}

	public void setDataCriacaoInicial(Date dataCriacaoInicial) {
		this.dataCriacaoInicial = dataCriacaoInicial;
	}

	public Date getDataCriacaoFinal() {
		return dataCriacaoFinal;
	}

	public void setDataCriacaoFinal(Date dataCriacaoFinal) {
		this.dataCriacaoFinal = dataCriacaoFinal;
	}

	public TipoDossieEnum getTipo() {
		return tipo;
	}

	public void setTipo(TipoDossieEnum tipo) {
		this.tipo = tipo;
	}

//	public Date getDataEntregaResposta() {
//		return dataEntregaResposta;
//	}
//
//	public void setDataEntregaResposta(Date dataEntregaResposta) {
//		this.dataEntregaResposta = dataEntregaResposta;
//	}

	public String getRoutingKey() {
		return routingKey;
	}

	public void setRoutingKey(String routingKey) {
		this.routingKey = routingKey;
	}

	public StatusDossieEnum getStatusDossie() {
		return statusDossie;
	}

	public void setStatusDossie(StatusDossieEnum statusDossie) {
		this.statusDossie = statusDossie;
	}

	public String getParametro() {
		return parametro;
	}

	public void setParametro(String parametro) {
		this.parametro = parametro;
	}

}
