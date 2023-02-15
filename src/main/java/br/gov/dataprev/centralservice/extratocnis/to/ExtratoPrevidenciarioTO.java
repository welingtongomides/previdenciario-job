package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.to.ws.MensagemTO;
import br.gov.dataprev.centralservice.util.Constants;

@XmlRootElement(name = "extratoPrevidenciarioTO")
@XmlAccessorType(XmlAccessType.FIELD)
@Deprecated
public class ExtratoPrevidenciarioTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private List<VinculoTO> listaVinculosTO;
	private List<AtividadeTO> listaAtividadesTO;
	private List<MicroFichaTO> listaMicroFichasTO;
	private List<IndicadorTO> listaIndicadoresTO;
	private boolean isOrigemCache;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.DATE_FORMAT_HIFEN_Z, timezone = "America/Sao_Paulo")
	private Date dataExtracaoCnis;
	private Long tempoRespostaConsultaEmMilisegundos;
	private boolean isHabilitadaConsultaCache;
	private boolean isHabilitadaGravacaoCache;
	private MensagemTO mensagemTO;

	public List<VinculoTO> getListaVinculosTO() {
		return listaVinculosTO;
	}

	public void setListaVinculosTO(List<VinculoTO> listaVinculosTO) {
		this.listaVinculosTO = listaVinculosTO;
	}

	public List<AtividadeTO> getListaAtividadesTO() {
		return listaAtividadesTO;
	}

	public void setListaAtividadesTO(List<AtividadeTO> listaAtividadesTO) {
		this.listaAtividadesTO = listaAtividadesTO;
	}

	public List<MicroFichaTO> getListaMicroFichasTO() {
		return listaMicroFichasTO;
	}

	public void setListaMicroFichasTO(List<MicroFichaTO> listaMicroFichasTO) {
		this.listaMicroFichasTO = listaMicroFichasTO;
	}

	public Boolean possuiPeriodoSeguradoEspecial() {
		if (listaVinculosTO != null) {
			for (VinculoTO vinculoTO : listaVinculosTO) {
				if (vinculoTO.isVinculoSeguradoEspecial()) {
					return true;
				}
			}
		}
		return false;
	}

	public List<IndicadorTO> getListaIndicadoresTO() {
		return listaIndicadoresTO;
	}

	public void setListaIndicadoresTO(List<IndicadorTO> listaIndicadoresTO) {
		this.listaIndicadoresTO = listaIndicadoresTO;
	}

	public List<IndicadorImpressaoTO> getListaIndicadorImpressaoTO() {
		return null;
		// murillo.marinho
		//return RelatorioUtils.obterListaIndicadorImpressaoTOV2(getListaIndicadoresTO());
	}

	public boolean isOrigemCache() {
		return isOrigemCache;
	}

	public void setOrigemCache(boolean isOrigemCache) {
		this.isOrigemCache = isOrigemCache;
	}

	public Date getDataExtracaoCnis() {
		return dataExtracaoCnis;
	}

	public void setDataExtracaoCnis(Date dataExtracaoCnis) {
		this.dataExtracaoCnis = dataExtracaoCnis;
	}

	public Long getTempoRespostaConsultaEmMilisegundos() {
		return tempoRespostaConsultaEmMilisegundos;
	}

	public void setTempoRespostaConsultaEmMilisegundos(Long tempoRespostaConsultaEmMilisegundos) {
		this.tempoRespostaConsultaEmMilisegundos = tempoRespostaConsultaEmMilisegundos;
	}

	public boolean isHabilitadaConsultaCache() {
		return isHabilitadaConsultaCache;
	}

	public void setHabilitadaConsultaCache(boolean isHabilitadaConsultaCache) {
		this.isHabilitadaConsultaCache = isHabilitadaConsultaCache;
	}

	public boolean isHabilitadaGravacaoCache() {
		return isHabilitadaGravacaoCache;
	}

	public void setHabilitadaGravacaoCache(boolean isHabilitadaGravacaoCache) {
		this.isHabilitadaGravacaoCache = isHabilitadaGravacaoCache;
	}

	public MensagemTO getMensagemTO() {
		return mensagemTO;
	}

	public void setMensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
	}
}
