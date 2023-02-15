package br.gov.dataprev.centralservice.extratocnis.to;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.collections.CollectionUtils;

public class IndicadorImpressaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private IndicadorTO indicadorTO1;
	private IndicadorTO indicadorTO2;

	public IndicadorImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public IndicadorImpressaoTO(List<IndicadorTO> listaIndicadorTO) {
		if (CollectionUtils.isEmpty(listaIndicadorTO)) {
			return;
		}
		setIndicadorTO1(listaIndicadorTO.get(0));
		if (listaIndicadorTO.size() > 1) {
			setIndicadorTO2(listaIndicadorTO.get(1));
		}
	}

	public IndicadorTO getIndicadorTO1() {
		return indicadorTO1;
	}

	public void setIndicadorTO1(IndicadorTO indicadorTO1) {
		this.indicadorTO1 = indicadorTO1;
	}

	public IndicadorTO getIndicadorTO2() {
		return indicadorTO2;
	}

	public void setIndicadorTO2(IndicadorTO indicadorTO2) {
		this.indicadorTO2 = indicadorTO2;
	}

}
