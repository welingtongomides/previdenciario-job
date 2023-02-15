package br.gov.dataprev.centralservice.util;

import java.io.IOException;
import java.io.InputStream;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CentralServiceUtil {

	private static final Logger LOG = LoggerFactory.getLogger(CentralServiceUtil.class);

	private static final String FORMULARIOS_DINAMICOS_VERSAO = "formularios.dinamicos.versao";
	private static final String PROJECT_NAME = "project.name";
	private static final String PROJECT_VERSION = "project.version";
	private static final String ARQUIVO_MAIN = "main";
	private static final String ARQUIVO_CTC = "ctc";
	private static final String LOGO_INSS = "images/logotipo.png";
	private static final String LOGO_INSS_HORIZONTAL = "images/logo-inss-horizontal.png";
	private static final String LOGO_INSS_CTC = "images/prev2.gif";
	private static final String ASSINATURA_PRESIDENTE = "images/assinatura-presidente-inss.png";
	private static final String FORMULA_FATOR_PREVIDENCIARIO = "images/formula-fator-previdenciario.gif";
	private static final String FORMULA_SALARIO_BENEFICIO = "images/formula-salario-beneficio.gif";
	private static final String IMAGEM_TEMPO = "images/clock.png";
	private static final String IMAGEM_ALERTA = "images/warning.png";
	private static final String IMAGEM_MULHER = "images/woman.png";
	private static final String IMAGEM_HOMEM = "images/man.png";

	private static ResourceBundle BUNDLE;
	private static ResourceBundle BUNDLECtc;

	public synchronized static ResourceBundle getResourceBundleCentralService() {
		if (BUNDLE == null) {
			BUNDLE = ResourceBundle.getBundle(ARQUIVO_MAIN);
		}
		return BUNDLE;
	}

	public synchronized static ResourceBundle getResourceBundleCtc() {
		if (BUNDLECtc == null) {
			BUNDLECtc = ResourceBundle.getBundle(ARQUIVO_CTC);
		}
		return BUNDLECtc;
	}

	/**
	 * Método que retira todos os espaços no início e fim dos valores de todas as
	 * propriedades para uma string no formato json informada
	 * 
	 * @param json - a string que representa o objeto no formato json
	 * @return a string json sem os espaços iniciais e finais nos atributos
	 */
	public static String trimJson(String json) {
		if (json == null) {
			return null;
		}
		LOG.debug("Retirando  espaços descecessários na string json");
		return json.replaceAll("\"\\s{1,}", "\"").replaceAll("\\s{1,}\"", "\"");
	}

	public static String internacionalizarString(String propertyKey) {
		return getResourceBundleCtc().getString(propertyKey);
	}

	public static String internacionalizarString(String propertyKey, Object[] parametros) throws IOException {
		String str = getResourceBundleCtc().getString(propertyKey);
		return MessageFormat.format(str, parametros);

	}

	public static Integer obterVersaoSatComoNumero() {
		return obterVersaoComoNumero(getVersaoSat());
	}

	public static Integer obterVersaoCentralServiceComoNumero() {
		return obterVersaoComoNumero(getVersaoProjeto());
	}

	public static Integer obterVersaoComoNumero(String versao) {
		if (versao == null) {
			throw new IllegalArgumentException("Versão SAT não informada");
		}

		String erroFormato = "Versão deve ter o seguinte formato: x.x.x sendo x um valor entre 0 e 99";

		if (StringUtils.countMatches(versao, '.') != 2) {
			throw new IllegalArgumentException(erroFormato);
		}

		String[] partes = versao.split("\\.");
		if (partes.length != 3) {
			throw new IllegalArgumentException(erroFormato);
		}

		StringBuilder sb = new StringBuilder();
		for (String parte : partes) {
			parte = somenteDigitos(parte);
			if (parte == null || Integer.valueOf(parte) >= 100) {
				throw new IllegalArgumentException(erroFormato);
			}
			sb.append(StringUtils.leftPad(Integer.valueOf(parte).toString(), 2, '0'));
		}

		return Integer.valueOf(sb.toString());
	}

	public static String somenteDigitos(String texto) {
		StringBuilder sb = new StringBuilder();
		if (texto != null) {
			for (int i = 0; i < texto.length(); i++) {
				if (Character.isDigit(texto.charAt(i))) {
					sb.append(texto.charAt(i));
				}
			}
			if (StringUtils.isNotEmpty(sb.toString())) {
				return sb.toString();
			}
		}
		return null;
	}

	/**
	 * Método que retorna a logo do INSS.
	 * 
	 * @return um stream que contém a logo do INSS.
	 */
	public static InputStream getLogoINSS() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(LOGO_INSS);
	}

	/**
	 * Método que retorna a logo horizontal do INSS.
	 * 
	 * @return um stream que contém a logo do INSS.
	 */
	public static InputStream getLogoINSSHorizontal() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(LOGO_INSS_HORIZONTAL);
	}

	/**
	 * Método que retorna a logo do INSS para o relatório do CTC.
	 * 
	 * @return um stream que contém a logo do INSS para o relatório do CTC.
	 */
	public static InputStream getLogoINSSCtc() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(LOGO_INSS_CTC);
	}

	/**
	 * Método que retorna a assinatura do presidente do INSS.
	 * 
	 * @return um stream que contém a assinatura do presidente do INSS.
	 */
	public static InputStream getAssinaturaPresidente() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(ASSINATURA_PRESIDENTE);
	}

	/**
	 * Retorna a fórmula do fator previdenciário.
	 * 
	 * @return um stream que contém a fórmula do fator previdenciário
	 */
	public static InputStream getFormulaFatorPrevidenciario() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(FORMULA_FATOR_PREVIDENCIARIO);
	}

	/**
	 * Retorna a fórmula do salário benefício.
	 * 
	 * @return um stream que contém a fórmula do fator previdenciário
	 */
	public static InputStream getFormulaSalarioBeneficio() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(FORMULA_SALARIO_BENEFICIO);
	}

	/**
	 * Método que retorna a imagem de tempo.
	 * 
	 * @return um stream que contém a imagem de tempo.
	 */
	public static InputStream getImagemTempo() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(IMAGEM_TEMPO);
	}

	/**
	 * Método que retorna a imagem de alerta.
	 * 
	 * @return um stream que contém a imagem de alerta.
	 */
	public static InputStream getImagemAlerta() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(IMAGEM_ALERTA);
	}

	/**
	 * Método que retorna a imagem da mulher.
	 * 
	 * @return um stream que contém a imagem da mulher.
	 */
	public static InputStream getImagemMulher() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(IMAGEM_MULHER);
	}

	/**
	 * Método que retorna a imagem da homem.
	 * 
	 * @return um stream que contém a imagem da homem.
	 */
	public static InputStream getImagemHomem() {
		return Thread.currentThread().getContextClassLoader().getResourceAsStream(IMAGEM_HOMEM);
	}

	/**
	 * Método que retorna um texto contendo data e hora em brasília para ser
	 * utilizado em documentos.
	 * 
	 * @return Brasília, dd/MM/yyyy
	 */
	public static String getLocalEDataBrasilia() {
		return "Brasília, DF, " + new SimpleDateFormat(Constants.DATE_FORMAT).format(new Date());
	}

	public static String getVersaoSat() {
		return getResourceBundleCentralService().getString(FORMULARIOS_DINAMICOS_VERSAO);
	}

	public static String getNomeProjeto() {
		return getResourceBundleCentralService().getString(PROJECT_NAME);
	}

	public static String getVersaoProjeto() {
		return getResourceBundleCentralService().getString(PROJECT_VERSION);
	}

	public static boolean isNITValido(Long nit) {
//		if (nit != null && nit > 0L) {
//			NIT nitMiusa = new NIT();
//			try {
//				return nitMiusa.validarDV(nit);
//			} catch (Exception e) {
//				LOG.debug("Erro ao validar o NIT:" + nit, e);
//				return false;
//			}
//		}
//		return false;
		return true;
	}

	public static boolean isListaNitsValidos(List<String> listaNits) {
		if (listaNits != null && listaNits.size() > 0) {
			for (String strNit : listaNits) {
				try {
					Long nit = Long.parseLong(strNit);
					if (!isNITValido(nit)) {
						return false;
					}
				} catch (NumberFormatException e) {
					LOG.debug("Erro ao validar o NIT:" + strNit, e);
					return false;
				}
			}
			return true;
		}
		return false;
	}

	public static List<Long> converterListaNitsParaLongEValidar(List<String> listaNits) {
		List<Long> lista = null;
		if (listaNits != null && listaNits.size() > 0) {
			lista = new ArrayList<Long>();
			for (String strNit : listaNits) {
				try {
					Long nit = Long.parseLong(strNit);
					if (isNITValido(nit)) {
						lista.add(nit);
					} else {
						LOG.debug("Erro ao validar o NIT: " + nit);
						return null;
					}
				} catch (NumberFormatException e) {
					LOG.debug("Erro ao obter NIT como LONG: " + strNit, e);
					return null;
				}
			}
		}
		return lista;
	}

	public static boolean isCPFValido(Long cpf) {
//		if (cpf != null && cpf > 0L) {
//			CPF cpfMiusa = new CPF();
//			try {
//				return cpfMiusa.validarDV(cpf);
//			} catch (Exception e) {
//				LOG.debug("Erro ao validar o CPF:" + cpf, e);
//				return false;
//			}
//		}
//		return false;
		return true;
	}

	public static boolean isNBValido(Long nb) {
//		if (nb != null && nb > 0L) {
//			Beneficio nbMiusa = new Beneficio();
//			try {
//				return nbMiusa.validarDV(nb);
//			} catch (Exception e) {
//				LOG.debug("Erro ao validar o NB:" + nb, e);
//				return false;
//			}
//		}
//		return false;
		return true;
	}

	public static boolean isCNPJValido(Long cnpj) {
//		if (cnpj != null && cnpj > 0L) {
//			CNPJ cnpjMiusa = new CNPJ();
//			try {
//				return cnpjMiusa.validarDV(cnpj);
//			} catch (Exception e) {
//				LOG.debug("Erro ao validar o CNPJ:" + cnpj, e);
//				return false;
//			}
//		}
//		return false;
		return true;
	}

	public static boolean isCEIValido(Long cei) {
//		if (cei != null && cei > 0L) {
//			CEI ceiMiusa = new CEI();
//			try {
//				return ceiMiusa.validarDV(cei);
//			} catch (Exception e) {
//				LOG.debug("Erro ao validar o CEI:" + cei, e);
//				return false;
//			}
//		}
//		return false;
		return true;
	}

	/**
	 * Retorna a uri com seus queryParams menos a queryParam de downloadPdf.
	 * 
	 * @param uri
	 * @param queryParams
	 * @return
	 */
	public static String retornarUriSemQueryParamDownload(String uri, String queryParams) {
		StringBuilder uriSemQueryParamDownload = new StringBuilder();

		String queryParamSemDownloadParam = null;

		if (queryParams != null) {
			queryParamSemDownloadParam = StringUtils.removePattern(queryParams,
					"[&?]?downloadPdf=true|[&?]?downloadPdf=false");
		}

		uriSemQueryParamDownload.append(uri);

		if (queryParamSemDownloadParam != null && !queryParamSemDownloadParam.isEmpty()) {
			if (queryParamSemDownloadParam.charAt(0) == '&') {
				queryParamSemDownloadParam = queryParamSemDownloadParam.substring(Constants.UM);
			}
			uriSemQueryParamDownload.append(Constants.INTERROGACAO).append(queryParamSemDownloadParam);
		}

		return uriSemQueryParamDownload.toString();
	}

}
