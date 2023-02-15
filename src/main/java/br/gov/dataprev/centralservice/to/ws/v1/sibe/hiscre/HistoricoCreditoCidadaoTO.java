package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.to.ws.MensagemTO;
import br.gov.dataprev.centralservice.util.Constants;

@XmlRootElement(name = "historicoCreditoCidadao")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class HistoricoCreditoCidadaoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.DATE_FORMAT_HIFEN_Z, timezone = "America/Sao_Paulo")
	private Date dtInicioCompetencia;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.DATE_FORMAT_HIFEN_Z, timezone = "America/Sao_Paulo")
	private Date dtFimCompetencia;
	private List<CreditoTO> creditosTO;
	private List<NbHiscreTO> listaNbHiscreTO;
	private MensagemTO mensagemTO;

	public Date getDtInicioCompetencia() {
		return dtInicioCompetencia;
	}

	public void setDtInicioCompetencia(Date dtInicioCompetencia) {
		this.dtInicioCompetencia = dtInicioCompetencia;
	}

	public Date getDtFimCompetencia() {
		return dtFimCompetencia;
	}

	public void setDtFimCompetencia(Date dtFimCompetencia) {
		this.dtFimCompetencia = dtFimCompetencia;
	}

	public List<CreditoTO> getCreditosTO() {
		return creditosTO;
	}

	public void setCreditosTO(List<CreditoTO> creditosTO) {
		this.creditosTO = creditosTO;
	}

	@JsonIgnore
	public Map<Long, UnidadeOrganicaINSSTO> getMapOlConcessao() {
		Map<Long, UnidadeOrganicaINSSTO> mapOlConcessao = new HashMap<Long, UnidadeOrganicaINSSTO>();
		if (listaNbHiscreTO != null) {
			for (NbHiscreTO nbHiscreTO : listaNbHiscreTO) {
				mapOlConcessao.put(nbHiscreTO.getNb(), nbHiscreTO.getApsConcessao());
			}
		}
		return mapOlConcessao;
	}

	@JsonIgnore
	public Map<Long, UnidadeOrganicaINSSTO> getMapOlManutencao() {
		Map<Long, UnidadeOrganicaINSSTO> mapOlManutencao = new HashMap<Long, UnidadeOrganicaINSSTO>();
		if (listaNbHiscreTO != null) {
			for (NbHiscreTO nbHiscreTO : listaNbHiscreTO) {
				mapOlManutencao.put(nbHiscreTO.getNb(), nbHiscreTO.getApsManutencao());
			}
		}
		return mapOlManutencao;
	}

	@JsonIgnore
	public Map<Long, NbHiscreTO> getMapNbHiscreTO() {
		Map<Long, NbHiscreTO> map = new HashMap<Long, NbHiscreTO>();
		if (listaNbHiscreTO != null) {
			for (NbHiscreTO nbHiscreTO : listaNbHiscreTO) {
				map.put(nbHiscreTO.getNb(), nbHiscreTO);
			}
		}
		return map;
	}

	public List<NbHiscreTO> getListaNbHiscreTO() {
		return listaNbHiscreTO;
	}

	public void setListaNbHiscreTO(List<NbHiscreTO> listaNbHiscreTO) {
		this.listaNbHiscreTO = listaNbHiscreTO;
	}

	public MensagemTO getMensagemTO() {
		return mensagemTO;
	}

	public void setMensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
	}

}
