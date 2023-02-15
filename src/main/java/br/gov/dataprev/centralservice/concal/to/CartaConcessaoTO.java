package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.MensagemTO;

/**
 * TO para agrupar cartas de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "cartaConcessaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class CartaConcessaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<RespostaConcalTO> listaRespostaConcalTO;
	private List<MensagemTO> mensagemTO;

	public CartaConcessaoTO() {
		listaRespostaConcalTO = new ArrayList<RespostaConcalTO>();
	}

	public List<RespostaConcalTO> getListaRespostaConcalTO() {
		return listaRespostaConcalTO;
	}

	public void setListaRespostaConcalTO(List<RespostaConcalTO> listaRespostaConcalTO) {
		this.listaRespostaConcalTO = listaRespostaConcalTO;
	}

	public List<MensagemTO> getMensagemTO() {
		if (mensagemTO == null) {
			mensagemTO = new ArrayList<MensagemTO>();
		}
		return mensagemTO;
	}

	public void setMensagemTO(List<MensagemTO> mensagemTO) {
		this.mensagemTO = mensagemTO;
	}
}
