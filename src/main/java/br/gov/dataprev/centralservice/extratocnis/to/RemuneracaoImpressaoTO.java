package br.gov.dataprev.centralservice.extratocnis.to;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.collections.CollectionUtils;

public class RemuneracaoImpressaoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private RemuneracaoTO remuneracaoTO1;
	private RemuneracaoTO remuneracaoTO2;
	private RemuneracaoTO remuneracaoTO3;

	public RemuneracaoImpressaoTO() {
		// Intencionalmente deixado em branco
	}

	public RemuneracaoImpressaoTO(List<RemuneracaoTO> listaRemuneracaoTO) {
		if (CollectionUtils.isEmpty(listaRemuneracaoTO)) {
			return;
		}
		setRemuneracaoTO1(listaRemuneracaoTO.get(0));
		if (listaRemuneracaoTO.size() > 1) {
			setRemuneracaoTO2(listaRemuneracaoTO.get(1));
			if (listaRemuneracaoTO.size() > 2) {
				setRemuneracaoTO3(listaRemuneracaoTO.get(2));
			}
		}
	}

	public RemuneracaoTO getRemuneracaoTO1() {
		return remuneracaoTO1;
	}

	public void setRemuneracaoTO1(RemuneracaoTO remuneracao1) {
		this.remuneracaoTO1 = remuneracao1;
	}

	public RemuneracaoTO getRemuneracaoTO2() {
		return remuneracaoTO2;
	}

	public void setRemuneracaoTO2(RemuneracaoTO remuneracao2) {
		this.remuneracaoTO2 = remuneracao2;
	}

	public RemuneracaoTO getRemuneracaoTO3() {
		return remuneracaoTO3;
	}

	public void setRemuneracaoTO3(RemuneracaoTO remuneracao3) {
		this.remuneracaoTO3 = remuneracao3;
	}

}
