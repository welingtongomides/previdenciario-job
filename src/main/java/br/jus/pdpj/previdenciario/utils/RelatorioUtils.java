package br.jus.pdpj.previdenciario.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;

import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.ContribuicaoConsolidadaTO;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.ContribuicaoImpressaoTO;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.IndicadorImpressaoTO;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.IndicadorTO;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RemuneracaoImpressaoTO;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RemuneracaoOcupacaoImpressaoTO;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RemuneracaoOcupacaoTO;
import br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.RemuneracaoTO;

/**
 * Classe com métodos utilitários que manipulam e formatam dados para exibição
 * em relatórios.
 */
public class RelatorioUtils {

	/**
	 * Método que retorna uma lista de remunerações para serem impressas em três
	 * colunas.
	 * 
	 * @param listaRemuneracaoTO - a lista de remunerações original.
	 * @return RemuneracaoImpressaoTO - a lista de remunerações de três colunas.
	 */
	public static List<RemuneracaoImpressaoTO> obterListaRemuneracaoImpressaoTO(
			List<RemuneracaoTO> listaRemuneracaoTO) {
		if (CollectionUtils.isEmpty(listaRemuneracaoTO)) {
			return null;
		}
		final byte QTDE_COLUNAS_REMUNERACOES = 3;
		
		List<RemuneracaoTO> distinctElements = listaRemuneracaoTO.stream().distinct().collect(Collectors.toList());
		List<RemuneracaoImpressaoTO> listaRemuneracaoImpressaoTO = new ArrayList<RemuneracaoImpressaoTO>();
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_REMUNERACOES) {
			int pos = i + QTDE_COLUNAS_REMUNERACOES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			listaRemuneracaoImpressaoTO.add(new RemuneracaoImpressaoTO(distinctElements.subList(i, toIndex)));
		}
		return listaRemuneracaoImpressaoTO;
	}

	/**
	 * Método que retorna uma lista de remunerações para serem impressas em três
	 * colunas.
	 * 
	 * @param listaRemuneracaoTO      - a lista de remunerações original.
	 * @param vinculoSeguradoEspecial - informa se o vínculo referente a estas
	 *                                remunerações é de segurado especial.
	 * @return RemuneracaoImpressaoTO - a lista de remunerações de três colunas.
	 */
	public static List<RemuneracaoImpressaoTO> obterListaRemuneracaoImpressaoTOV2(
			List<RemuneracaoTO> listaRemuneracaoTO, Boolean vinculoSeguradoEspecial) {
		if (CollectionUtils.isEmpty(listaRemuneracaoTO)) {
			return null;
		}
	
		final byte QTDE_COLUNAS_REMUNERACOES = 3;

		List<RemuneracaoTO> distinctElements = listaRemuneracaoTO.stream().distinct().collect(Collectors.toList());
		List<RemuneracaoImpressaoTO> listaRemuneracaoImpressaoTO = new ArrayList<RemuneracaoImpressaoTO>();
		
		//List<ContribuicaoImpressaoTO> listaLimpa = listaRemuneracaoImpressaoTO.stream().distinct().collect(Collectors.toList());
		
		//listaRemuneracaoTO.stream().distinct().forEach(System.out::print);
			
		
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_REMUNERACOES) {
			
			int pos = i + QTDE_COLUNAS_REMUNERACOES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			// MURILLO
//			listaRemuneracaoImpressaoTO
//					.add(new RemuneracaoImpressaoTO(
//							listaRemuneracaoTO.subList(i, toIndex), vinculoSeguradoEspecial));
			listaRemuneracaoImpressaoTO.add(new RemuneracaoImpressaoTO(distinctElements.subList(i, toIndex)));
		}
		return listaRemuneracaoImpressaoTO;

	}

	/**
	 * Método que retorna uma lista de remunerações e ocupações para serem impressas
	 * em três colunas.
	 * 
	 * @param listaRemuneracaoOcupacaoTO - a lista de remunerações e ocupações
	 *                                   original.
	 * @return RemuneracaoOcupacaoImpressaoTO - a lista de remunerações e ocupações
	 *         de três colunas.
	 */
	public static List<RemuneracaoOcupacaoImpressaoTO> obterListaRemuneracaoOcupacaoImpressaoTO(
			List<RemuneracaoOcupacaoTO> listaRemuneracaoOcupacaoTO) {

		if (CollectionUtils.isEmpty(listaRemuneracaoOcupacaoTO)) {
			return null;
		}
		final byte QTDE_COLUNAS_REMUNERACOES = 3;
		
		
		List<RemuneracaoOcupacaoTO> distinctElements = listaRemuneracaoOcupacaoTO.stream().distinct().collect(Collectors.toList());
	
		List<RemuneracaoOcupacaoImpressaoTO> listaRemuneracaoImpressaoTO = new ArrayList<RemuneracaoOcupacaoImpressaoTO>();
		
		
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_REMUNERACOES) {
			int pos = i + QTDE_COLUNAS_REMUNERACOES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			listaRemuneracaoImpressaoTO
					.add(new RemuneracaoOcupacaoImpressaoTO(distinctElements.subList(i, toIndex)));
		}
		return listaRemuneracaoImpressaoTO;

	}

	/**
	 * Método que retorna uma lista de remunerações e ocupações para serem impressas
	 * em três colunas.
	 * 
	 * @param listaRemuneracaoOcupacaoTO - a lista de remunerações e ocupações
	 *                                   original.
	 * @param vinculoSeguradoEspecial    - informa se o vínculo referente a estas
	 *                                   remunerações é de segurado especial.
	 * @return RemuneracaoOcupacaoImpressaoTO - a lista de remunerações e ocupações
	 *         de três colunas.
	 */
	public static List<RemuneracaoOcupacaoImpressaoTO> obterListaRemuneracaoOcupacaoImpressaoTOV2(
			List<RemuneracaoOcupacaoTO> listaRemuneracaoOcupacaoTO, Boolean vinculoSeguradoEspecial) {

		if (CollectionUtils.isEmpty(listaRemuneracaoOcupacaoTO)) {
			return null;
		}
		final byte QTDE_COLUNAS_REMUNERACOES = 3;
		
		List<RemuneracaoOcupacaoImpressaoTO> listaRemuneracaoImpressaoTO = new ArrayList<RemuneracaoOcupacaoImpressaoTO>();
		
		List<RemuneracaoOcupacaoTO> distinctElements = listaRemuneracaoOcupacaoTO.stream().distinct().collect(Collectors.toList());
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_REMUNERACOES) {
			int pos = i + QTDE_COLUNAS_REMUNERACOES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			// MURILLO.MARINHO
//			listaRemuneracaoImpressaoTO
//					.add(new RemuneracaoOcupacaoImpressaoTO(
//							listaRemuneracaoOcupacaoTO.subList(i, toIndex), vinculoSeguradoEspecial));
			listaRemuneracaoImpressaoTO
					.add(new RemuneracaoOcupacaoImpressaoTO(distinctElements.subList(i, toIndex)));

		}
		return listaRemuneracaoImpressaoTO;

	}

	/**
	 * Método que retorna uma lista de contribuições para serem impressas em duas
	 * colunas.
	 * 
	 * @param listaContribuicaoConsolidadaTO - a lista de contribuições original.
	 * @return ContribuicaoImpressaoTO - a lista de contribuições de duas colunas.
	 */
	public static List<ContribuicaoImpressaoTO> obterListaContribuicaoImpressaoTO(
			List<ContribuicaoConsolidadaTO> listaContribuicaoConsolidadaTO) {

		if (CollectionUtils.isEmpty(listaContribuicaoConsolidadaTO)) {
			return null;
		}
		final byte QTDE_COLUNAS_CONTRIBUICOES = 2;
		
		
		List<ContribuicaoConsolidadaTO> distinctElements = listaContribuicaoConsolidadaTO.stream().distinct().collect(Collectors.toList());
		List<ContribuicaoImpressaoTO> listaContribuicaoImpressaoTO = new ArrayList<ContribuicaoImpressaoTO>();
		
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_CONTRIBUICOES) {
			int pos = i + QTDE_COLUNAS_CONTRIBUICOES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			listaContribuicaoImpressaoTO
					.add(new ContribuicaoImpressaoTO(distinctElements.subList(i, toIndex)));
		}
		return listaContribuicaoImpressaoTO;
	}

	/**
	 * Método que retorna uma lista de contribuições para serem impressas em duas
	 * colunas.
	 * 
	 * @param listaContribuicaoConsolidadaTO - a lista de contribuições original.
	 * @param vinculoSeguradoEspecial        - informa se o vínculo referente a
	 *                                       estas remunerações é de segurado
	 *                                       especial.
	 * @return ContribuicaoImpressaoTO - a lista de contribuições de duas colunas.
	 */
	public static List<ContribuicaoImpressaoTO> obterListaContribuicaoImpressaoTOV2(
			List<ContribuicaoConsolidadaTO> listaContribuicaoConsolidadaTO, Boolean vinculoSeguradoEspecial) {

		if (CollectionUtils.isEmpty(listaContribuicaoConsolidadaTO)) {
			return null;
		}
		final byte QTDE_COLUNAS_CONTRIBUICOES = 2;
		
		List<ContribuicaoConsolidadaTO> distinctElements = listaContribuicaoConsolidadaTO.stream().distinct().collect(Collectors.toList());
		List<ContribuicaoImpressaoTO> listaContribuicaoImpressaoTO = new ArrayList<ContribuicaoImpressaoTO>();
		
		
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_CONTRIBUICOES) {
			int pos = i + QTDE_COLUNAS_CONTRIBUICOES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			// MURILLO.MARINHO
//			listaContribuicaoImpressaoTO.add(new ContribuicaoImpressaoTO(
//					listaContribuicaoConsolidadaTO.subList(i, toIndex), vinculoSeguradoEspecial));
			listaContribuicaoImpressaoTO
					.add(new ContribuicaoImpressaoTO(distinctElements.subList(i, toIndex)));
		}
		return listaContribuicaoImpressaoTO;
	}

	/**
	 * Método que retorna uma lista de indicadores para serem impressos em duas
	 * colunas.
	 * 
	 * @param listaIndicadorTO - a lista de indicadores original.
	 * @return IndicadorImpressaoTO - a lista de indicadores de duas colunas.
	 */
	public static List<IndicadorImpressaoTO> obterListaIndicadorImpressaoTO(List<IndicadorTO> listaIndicadorTO) {
		if (CollectionUtils.isEmpty(listaIndicadorTO)) {
			return null;
		}
		final byte QTDE_COLUNAS_INDICADORES = 2;
		
		List<IndicadorTO> distinctElements = listaIndicadorTO.stream().distinct().collect(Collectors.toList());
		List<IndicadorImpressaoTO> listaIndicadorImpressaoTO = new ArrayList<IndicadorImpressaoTO>();
		
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_INDICADORES) {
			int pos = i + QTDE_COLUNAS_INDICADORES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			listaIndicadorImpressaoTO.add(new IndicadorImpressaoTO(distinctElements.subList(i, toIndex)));
		}
		return listaIndicadorImpressaoTO;
	}

	/**
	 * Método que retorna uma lista de indicadores para serem impressos em duas
	 * colunas.
	 * 
	 * @param listaIndicadorTO - a lista de indicadores original.
	 * @return IndicadorImpressaoTO - a lista de indicadores de duas colunas.
	 */
	public static List<br.jus.pdpj.previdenciario.client.input.dossieprevidenciario.IndicadorImpressaoTO> obterListaIndicadorImpressaoTOV2(
			List<IndicadorTO> listaIndicadorTO) {
		if (CollectionUtils.isEmpty(listaIndicadorTO)) {
			return null;
		}
		final byte QTDE_COLUNAS_INDICADORES = 2;
		
		List<IndicadorTO> distinctElements = listaIndicadorTO.stream().distinct().collect(Collectors.toList());
		List<IndicadorImpressaoTO> listaIndicadorImpressaoTO = new ArrayList<IndicadorImpressaoTO>();
		
		for (int i = 0; i < distinctElements.size(); i += QTDE_COLUNAS_INDICADORES) {
			int pos = i + QTDE_COLUNAS_INDICADORES;
			int toIndex = distinctElements.size() >= pos ? pos : distinctElements.size();
			listaIndicadorImpressaoTO.add(new IndicadorImpressaoTO(distinctElements.subList(i, toIndex)));
		}
		return listaIndicadorImpressaoTO;
	}

}
