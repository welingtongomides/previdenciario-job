package br.gov.dataprev.centralservice.extratocnis.to;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "remuneracaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RemuneracaoTO extends DadosConsultaTO {

	public static final String SIGLA_IREM_INDPEND = "IREM-INDPEND";
	public static final String DESCRICAO_IREM_INDPEND = "Remunerações com indicadores/pendências";

	private static final long serialVersionUID = 1L;

	private String fonteInformacao;
	private Integer codigoFonteInformacao;
	private Long numeroDocumento;
	private BigInteger nuEventoESocial;
	private String competencia;
	private String moeda;
	private BigDecimal valor;
	private BigDecimal valorRetido;
	private String agenteNocivo;
	private String indicadores; // de pendencias para indicadores, pois no relátorio está como
								// indicadores, que também
								// agrupam pendências
	private List<PendenciaTO> listaPendenciasTO;
	private List<IndicadorTO> listaIndicadoresTO;

	public RemuneracaoTO() {
		// Intencionalmente deixado em branco
	}

	public String getFonteInformacao() {
		return fonteInformacao;
	}

	public void setFonteInformacao(String fonteInformacao) {
		this.fonteInformacao = fonteInformacao;
	}

	public Integer getCodigoFonteInformacao() {
		return codigoFonteInformacao;
	}

	public void setCodigoFonteInformacao(Integer codigoFonteInformacao) {
		this.codigoFonteInformacao = codigoFonteInformacao;
	}

	public Long getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public BigInteger getNuEventoESocial() {
		return nuEventoESocial;
	}

	public void setNuEventoESocial(BigInteger nuEventoESocial) {
		this.nuEventoESocial = nuEventoESocial;
	}

	public String getCompetencia() {
		return competencia;
	}

	public void setCompetencia(String competencia) {
		this.competencia = competencia;
	}

	public String getMoeda() {
		return moeda;
	}

	public void setMoeda(String moeda) {
		this.moeda = moeda;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public BigDecimal getValorRetido() {
		return valorRetido;
	}

	public void setValorRetido(BigDecimal valorRetido) {
		this.valorRetido = valorRetido;
	}

	public String getAgenteNocivo() {
		return agenteNocivo;
	}

	public void setAgenteNocivo(String agenteNocivo) {
		this.agenteNocivo = agenteNocivo;
	}

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	// criado para fins de compatibilidade
	// public void setPendencias(String indicadores) {
	// this.indicadores = indicadores;
	// }

	public List<PendenciaTO> getListaPendenciasTO() {
		return listaPendenciasTO;
	}

	public void setListaPendenciasTO(List<PendenciaTO> listaPendenciasTO) {
		this.listaPendenciasTO = listaPendenciasTO;
	}

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

}
