package br.gov.dataprev.centralservice.extratocnis.to;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.collections.CollectionUtils;

public class ContribuicaoImpressaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private ContribuicaoConsolidadaTO contribuicaoConsolidadaTO1;
	private ContribuicaoConsolidadaTO contribuicaoConsolidadaTO2;

	public ContribuicaoImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public ContribuicaoImpressaoTO(List<ContribuicaoConsolidadaTO> listaContribuicaoConsolidadaTO) {
		if (CollectionUtils.isEmpty(listaContribuicaoConsolidadaTO)) {
			return;
		}
		setContribuicaoConsolidadaTO1(listaContribuicaoConsolidadaTO.get(0));
		if (listaContribuicaoConsolidadaTO.size() > 1) {
			setContribuicaoConsolidadaTO2(listaContribuicaoConsolidadaTO.get(1));
		}
	}

	public ContribuicaoConsolidadaTO getContribuicaoConsolidadaTO1() {
		return contribuicaoConsolidadaTO1;
	}

	public void setContribuicaoConsolidadaTO1(ContribuicaoConsolidadaTO contribuicaoConsolidadaTO1) {
		this.contribuicaoConsolidadaTO1 = contribuicaoConsolidadaTO1;
	}

	public ContribuicaoConsolidadaTO getContribuicaoConsolidadaTO2() {
		return contribuicaoConsolidadaTO2;
	}

	public void setContribuicaoConsolidadaTO2(ContribuicaoConsolidadaTO contribuicaoConsolidadaTO2) {
		this.contribuicaoConsolidadaTO2 = contribuicaoConsolidadaTO2;
	}

}
