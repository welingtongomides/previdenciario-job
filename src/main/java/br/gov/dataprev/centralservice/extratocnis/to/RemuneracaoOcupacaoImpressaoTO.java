package br.gov.dataprev.centralservice.extratocnis.to;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.collections.CollectionUtils;

public class RemuneracaoOcupacaoImpressaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private RemuneracaoOcupacaoTO remuneracaoOcupacaoTO1;
	private RemuneracaoOcupacaoTO remuneracaoOcupacaoTO2;
	private RemuneracaoOcupacaoTO remuneracaoOcupacaoTO3;

	public RemuneracaoOcupacaoImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public RemuneracaoOcupacaoImpressaoTO(List<RemuneracaoOcupacaoTO> listaRemuneracaoOcupacaoTO) {
		if (CollectionUtils.isEmpty(listaRemuneracaoOcupacaoTO)) {
			return;
		}
		setRemuneracaoOcupacaoTO1(listaRemuneracaoOcupacaoTO.get(0));
		if (listaRemuneracaoOcupacaoTO.size() > 1) {
			setRemuneracaoOcupacaoTO2(listaRemuneracaoOcupacaoTO.get(1));
			if (listaRemuneracaoOcupacaoTO.size() > 2) {
				setRemuneracaoOcupacaoTO3(listaRemuneracaoOcupacaoTO.get(2));
			}
		}
	}

	public RemuneracaoOcupacaoTO getRemuneracaoOcupacaoTO1() {
		return remuneracaoOcupacaoTO1;
	}

	public void setRemuneracaoOcupacaoTO1(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO1) {
		this.remuneracaoOcupacaoTO1 = remuneracaoOcupacaoTO1;
	}

	public RemuneracaoOcupacaoTO getRemuneracaoOcupacaoTO2() {
		return remuneracaoOcupacaoTO2;
	}

	public void setRemuneracaoOcupacaoTO2(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO2) {
		this.remuneracaoOcupacaoTO2 = remuneracaoOcupacaoTO2;
	}

	public RemuneracaoOcupacaoTO getRemuneracaoOcupacaoTO3() {
		return remuneracaoOcupacaoTO3;
	}

	public void setRemuneracaoOcupacaoTO3(RemuneracaoOcupacaoTO remuneracaoOcupacaoTO3) {
		this.remuneracaoOcupacaoTO3 = remuneracaoOcupacaoTO3;
	}

}
