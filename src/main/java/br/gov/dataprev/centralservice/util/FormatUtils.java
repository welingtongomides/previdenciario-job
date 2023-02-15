package br.gov.dataprev.centralservice.util;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Classe utilitária para formatação de textos com mascara e retirada de
 * máscaras.
 */
public class FormatUtils {

	private static final Logger LOGGER = LoggerFactory.getLogger(FormatUtils.class);

	private static final String PONTO = ".";
	private static final String HIFEN = "-";
	private static final BigDecimal BIG_DECIMAL_SESSENTA = new BigDecimal("60");
	private static final BigDecimal BIG_DECIMAL_VINTE_E_QUATRO = new BigDecimal("24");
	private static final byte VINTE_E_QUATRO_HORAS = 24;
	private static final int MIL = 1000;
	private static final byte SESSENTA = 60;

	/**
	 * Método que retorna o NIT formatado.
	 * 
	 * @param value o nit a ser formatado
	 * @return o NIT formatado
	 */
	public static String getNitFormatado(Long value) {
		LOGGER.debug("Incluindo máscara no NIT :", value);
		if (value != null) {
			String sTemp = String.valueOf(value);
			sTemp = StringUtils.leftPad(sTemp, 11, "0");
			StringBuilder sb = new StringBuilder();
			sb.append(sTemp.substring(0, 3));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(3, 8));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(8, 10));
			sb.append(Constants.HIFEN);
			sb.append(sTemp.substring(10, 11));
			return sb.toString();
		}
		return null;
	}

	/**
	 * Método que retorna o CPF formatado.
	 * 
	 * @param value o valor do cpf sem a formatação
	 * @return o cpf formatado, ou null
	 */
	public static String getCpfFormatado(Long value) {
		LOGGER.debug("Incluindo máscara no CPF :", value);
		if (value != null) {
			String sTemp = String.valueOf(value);
			sTemp = StringUtils.leftPad(sTemp, 11, "0");
			StringBuilder sb = new StringBuilder();
			sb.append(sTemp.substring(0, 3));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(3, 6));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(6, 9));
			sb.append(Constants.HIFEN);
			sb.append(sTemp.substring(9, 11));
			return sb.toString();
		}
		return null;
	}

	/**
	 * Método que retorna o NB formatado.
	 * 
	 * @param value o valor do NB sem a formatação
	 * @return o NB formatado, ou null
	 */
	public static String getNbFormatado(Long value) {
		LOGGER.debug("Incluindo máscara no NB :", value);
		if (value != null) {
			String sTemp = String.valueOf(value);
			sTemp = StringUtils.leftPad(sTemp, 10, "0");
			StringBuilder sb = new StringBuilder();
			sb.append(sTemp.substring(0, 3));
			sb.append(PONTO);
			sb.append(sTemp.substring(3, 6));
			sb.append(PONTO);
			sb.append(sTemp.substring(6, 9));
			sb.append(HIFEN);
			sb.append(sTemp.substring(9, 10));
			return sb.toString();
		}
		return null;
	}

	/**
	 * Método que retorna o CNPJ formatado.
	 * 
	 * @param value o cnpj a ser formatado
	 * @return o CNPJ formatado
	 */
	public static String getCnpjFormatado(Long value) {
		LOGGER.debug("Incluindo máscara no CNPJ :", value);
		if (value != null) {
			String sTemp = String.valueOf(value);
			sTemp = StringUtils.leftPad(sTemp, 14, "0");
			StringBuilder sb = new StringBuilder();
			sb.append(sTemp.substring(0, 2));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(2, 5));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(5, 8));
			sb.append(Constants.BARRA);
			sb.append(sTemp.substring(8, 12));
			sb.append(Constants.HIFEN);
			sb.append(sTemp.substring(12, 14));
			return sb.toString();
		}
		return null;
	}

	/**
	 * Método que retorna o CNPJ RAIZ formatado.
	 * 
	 * @param value o cnpj raiz a ser formatado
	 * @return o CNPJ RAIZ formatado
	 */
	public static String getCnpjRaizFormatado(Long value) {
		LOGGER.debug("Incluindo máscara no CNPJ :", value);
		if (value != null) {
			String sTemp = String.valueOf(value);
			sTemp = StringUtils.leftPad(sTemp, 8, "0");
			StringBuilder sb = new StringBuilder();
			sb.append(sTemp.substring(0, 2));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(2, 5));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(5, 8));
			return sb.toString();
		}
		return null;
	}

	/**
	 * Método que retorna o CEI formatado.
	 * 
	 * @param value o cei a ser formatado
	 * @return o CEI formatado
	 */
	public static String getCeiFormatado(Long value) {
		LOGGER.debug("Incluindo máscara no CEI :", value);
		if (value != null) {
			String sTemp = String.valueOf(value);
			sTemp = StringUtils.leftPad(sTemp, 12, "0");
			StringBuilder sb = new StringBuilder();
			sb.append(sTemp.substring(0, 2));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(2, 5));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(5, 10));
			sb.append(Constants.BARRA);
			sb.append(sTemp.substring(10, 12));
			return sb.toString();
		}
		return null;
	}

	/**
	 * Método que retorna o CEP formatado.
	 * 
	 * @param value o cep a ser formatado
	 * @return o CEP formatado
	 */
	public static String getCepFormatado(Integer value) {
		LOGGER.debug("Incluindo máscara no CEP :", value);
		if (value != null) {
			String sTemp = String.valueOf(value);
			sTemp = StringUtils.leftPad(sTemp, 8, "0");
			StringBuilder sb = new StringBuilder();
			sb.append(sTemp.substring(0, 2));
			sb.append(Constants.PONTO);
			sb.append(sTemp.substring(2, 5));
			sb.append(Constants.HIFEN);
			sb.append(sTemp.substring(5, 8));
			return sb.toString();
		}
		return null;
	}

	/**
	 * Método que formata o tempo dado em milissegundos.
	 * 
	 * @param milissegundos
	 * @return
	 */
	public static String formatarMilissegundos(Long milissegundos) {
		if (milissegundos == null) {
			return Constants.SEM_HORARIO;
		}

		BigDecimal[] minSec = new BigDecimal(milissegundos / MIL).divideAndRemainder(BIG_DECIMAL_SESSENTA);

		long dias = 0;
		long horas = 0;
		long minutos = minSec[0].longValue();
		long segundos = minSec[1].longValue();

		if (minutos >= SESSENTA) {
			BigDecimal[] horMin = new BigDecimal(minutos).divideAndRemainder(BIG_DECIMAL_SESSENTA);
			horas = horMin[0].longValue();
			minutos = horMin[1].longValue();
			if (horas >= VINTE_E_QUATRO_HORAS) {
				BigDecimal[] diaHor = new BigDecimal(horas).divideAndRemainder(BIG_DECIMAL_VINTE_E_QUATRO);
				dias = diaHor[0].longValue();
				horas = diaHor[1].longValue();
			}
		}

		String tempo = "";
		if (minutos > 0) {
			tempo = getStringTempo("min", minutos, dias == 0 && horas == 0);
		}
		if (horas > 0) {
			tempo = getStringTempo("hora(s)", horas, dias == 0 && minutos == 0).concat(tempo);
		}
		if (dias > 0) {
			tempo = getStringTempo("dia(s)", dias, horas == 0 && minutos == 0).concat(tempo);
		}
		if (tempo.equals("")) {
			String strSegundo = "seg";
			tempo = tempo.concat(String.valueOf(segundos)).concat(" ").concat(strSegundo);
		}

		return tempo;
	}

	private static String getStringTempo(String unidadeDeTempo, long valorUnidade, boolean unidadeDeTempoInteira) {
		if (unidadeDeTempoInteira) {
			return String.valueOf(valorUnidade).concat(" ").concat(unidadeDeTempo);
		}
		return StringUtils.leftPad(String.valueOf(valorUnidade), 2, "0").concat(unidadeDeTempo.substring(0, 1));
	}

}
