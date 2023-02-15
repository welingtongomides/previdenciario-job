package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.to.ws.MensagemTO;

@XmlRootElement(name = "consultaFiliadoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class ConsultaFiliadoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private FiliadoTO filiadoTO;
	private List<EloTO> listaEloTO;
	private MensagemTO mensagemTO;

	public ConsultaFiliadoTO() {
		// Intencionalmente deixado em branco
	}

	public ConsultaFiliadoTO(FiliadoTO filiadoTO, List<EloTO> listaEloTO) {
		this.filiadoTO = filiadoTO;
		this.listaEloTO = listaEloTO;
	}

	public FiliadoTO getFiliadoTO() {
		return filiadoTO;
	}

	public void setFiliadoTO(FiliadoTO filiadoTO) {
		this.filiadoTO = filiadoTO;
	}

	public List<EloTO> getListaEloTO() {
		return listaEloTO;
	}

	public void setListaEloTO(List<EloTO> listaEloTO) {
		this.listaEloTO = listaEloTO;
	}

	public MensagemTO getMensagemTO() {
		return mensagemTO;
	}

	public void setMensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
	}

}
