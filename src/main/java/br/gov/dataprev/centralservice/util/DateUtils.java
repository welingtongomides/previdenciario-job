package br.gov.dataprev.centralservice.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Classe utilitária para criar datas.
 * 
 * @author richard.madureira
 */
public class DateUtils {

	public static final int MINUTOS = 60000;

	public static final int SEGUNDOS = 1000;
	/**
	 * Representa a quantidade de milissegundos de um dia.
	 */
	private static final long DAY_TO_MILLISECONDS = 86400000L;

	private static final String HORA_24_REGEX = "([01][0-9]|2[0-3]):[0-5][0-9]";

	private static final String MSG_PARAMETRO_NAO_PODE_SER_NULO = "Parâmetro não pode ser nulo";

	private static final String MSG_DATAS_INVALIDAS = "Datas inválidas.";

	private static final Logger LOGGER = LoggerFactory.getLogger(DateUtils.class);
	

	/**
	 * Método que cria uma instância de java.util.Date
	 * 
	 * @param data - a data formatada
	 * @param pattern - o padrão utilizado na data formatada
	 * @return a instância de java.util.date
	 * @throws ParseException - exceção lançaca quam impossível realiar o parser da data.
	 */
	public static Date criarData(String data, String pattern) throws ParseException {
		// LOGGER.debug("Criando data no padrão ", pattern, ". Data: ", data);
		if (data == null || pattern == null) {
			LOGGER.error("Erro ao criar data. O(s) parâmetro(s) não pode(m) ser nulo(s)");
			throw new IllegalArgumentException("Parâmetro não pode ser nulo");
		}
		SimpleDateFormat sdf = new SimpleDateFormat(pattern, Constants.DEFAULT_LOCALE);
		sdf.setLenient(false);
		return sdf.parse(data);
	}

	/**
	 * Método que formata uma entrada de data para String usando o padrão do parâmetro
	 */
	public static String formataData(Date data, String pattern) {
		SimpleDateFormat sdf = new SimpleDateFormat(pattern, Constants.DEFAULT_LOCALE);
		return sdf.format(data);
	}

	/**
	 * Método que formata uma entrada de data para String usando o padrão por extenso.
	 * 
	 * @param data a data a ser formatada.
	 * @param dateFormat {@link DateFormat#FULL}, {@link DateFormat#LONG}, etc...
	 * @return a data formatada por extenso.
	 */
	public static String formatarDataPorExtenso(Date data, int dateFormat) {
		DateFormat df = DateFormat.getDateInstance(dateFormat, Constants.DEFAULT_LOCALE);
		return df.format(data);
	}

	/**
	 * Método que faz o parse de uma data representada numa String.
	 * 
	 * @param data a data representada como String.
	 * @param dateFormat {@link DateFormat#FULL}, {@link DateFormat#LONG}, etc...
	 * @return a data
	 * @throws ParseException caso a string não corresponda a uma data válida, de acordo com o dateFormat.
	 */
	public static Date parseDataPorExtenso(String data, int dateFormat) throws ParseException {
		return DateFormat.getDateInstance(dateFormat, Constants.DEFAULT_LOCALE).parse(data);
	}

	/**
	 * Retorna um Date com o dia de hoje com as horas zeradas.
	 * 
	 * @return
	 */
	public static Date hoje() {
		return instanteInicial(new Date());
	}

	/**
	 * Método que retorna a data com as horas zeradas
	 * 
	 * @param data a instância de java.util.Date
	 * @return a data passada no parâmetro, porém, com as horas zeradas
	 */
	public static Date instanteInicial(Date data) {
		// LOGGER.debug("Criando data atual, no formado dd/MM/yyyy (sem horas)");
		return new DateTime(data).withTimeAtStartOfDay().toDate();
	}

	/**
	 * Método que cria uma data com o valor de horas o maior possível
	 * 
	 * @param data - a instância de java.util.Date
	 * @return a instância da data com as horas ajustadas para o maior valor possível
	 */
	public static Date instanteFinal(Date data) {
		// LOGGER.debug("Criando data atual com as horas 23:59:59:999, no formado dd/MM/yyyy (sem horas)");
		return new DateTime(data).withHourOfDay(23).withMinuteOfHour(59).withSecondOfMinute(59).withMillisOfSecond(999)
				.toDate();
	}

	/**
	 * Calcula diferença em minutos entre duas datas. Retorna nulo quando algum parâmetro for nulo, data final maior que
	 * data inicial ou quando resultado não puder ser armazenado em <code>Integer</code>.
	 * 
	 * @param dataInicial
	 * @param dataFinal
	 * @return diferença em minutos entre duas datas
	 */
	public static Integer calcularDiferencaEmMinutos(Date dataInicial, Date dataFinal) {
		return calcularDiferenca(dataInicial, dataFinal, MINUTOS);
	}

	/**
	 * Calcula diferença em segundos entre duas datas. Retorna nulo quando algum parâmetro for nulo, data final maior
	 * que data inicial ou quando resultado não puder ser armazenado em <code>Integer</code>.
	 * 
	 * @param dataInicial
	 * @param dataFinal
	 * @return diferença em segundos entre duas datas
	 */
	public static Integer calcularDiferencaEmSegundos(Date dataInicial, Date dataFinal) {
		return calcularDiferenca(dataInicial, dataFinal, SEGUNDOS);
	}

	/**
	 * Calcula diferença entre duas datas de acordo com o divisor. Retorna nulo quando algum parâmetro for nulo, data
	 * final maior que data inicial ou quando resultado não puder ser armazenado em <code>Integer</code>.
	 * 
	 * @param dataInicial
	 * @param dataFinal
	 * @param divisorEmMillis para retorno em segundos, informe 1000; para em minutos, informe 60000
	 * @return
	 */
	public static Integer calcularDiferenca(Date dataInicial, Date dataFinal, int divisorEmMillis) {
		if (dataInicial == null || dataFinal == null) {
			return null;
		}
		long diff = (dataFinal.getTime() - dataInicial.getTime()) / divisorEmMillis;
		// safely casting
		if (diff < Integer.MAX_VALUE) {
			return (int) diff;
		}
		return null;
	}

	/**
	 * Calcula média em minutos das datas do parâmetro. Descarta no cálculo da média os valores nulos.
	 * 
	 * @param horarios lista de minutos usadas no cálculo da média em minutos
	 * @return média em minutos
	 */
	public static Integer calcularMediaEmMinutos(List<Integer> minutos) {
		if (minutos != null) {
			final Integer zero = Integer.valueOf(0);
			Long somatorioMinutos = 0L;
			Integer minutosCalculados = Integer.valueOf(0);
			Integer media = null;
			for (Integer minuto : minutos) {
				if (minuto != null) {
					somatorioMinutos += minuto;
					minutosCalculados++;
				}
			}
			if (minutosCalculados.intValue() > zero) {
				media = BigDecimal.valueOf(somatorioMinutos)
						.divide(BigDecimal.valueOf(minutosCalculados), RoundingMode.HALF_UP).intValue();
			}
			return media;
		}
		return null;
	}

	/**
	 * Somatório em minutos dos tempos do parâmetro. Descarta no cálculo da média os valores nulos.
	 * 
	 * @param horarios lista de minutos usadas no cálculo do total em minutos
	 * @return total em minutos
	 */
	public static Integer calcularTotalEmMinutos(List<Integer> minutos) {
		if (minutos != null) {
			final Integer zero = Integer.valueOf(0);
			Integer somatorioMinutos = Integer.valueOf(0);
			for (Integer minuto : minutos) {
				if (minuto != null) {
					somatorioMinutos += minuto;
				}
			}
			return (somatorioMinutos.equals(zero) ? null : somatorioMinutos);
		}
		return null;
	}

	/**
	 * Obtém os minutos restantes do dia.
	 * 
	 * @return os minutos restantes.
	 */
	public static Integer calcularMinutosRestantesDoDia() {
		DateTime finalDoDia = new DateTime(DateUtils.hoje()).plusHours(Constants.VINTE_E_TRES_HORAS);
		finalDoDia = finalDoDia.plusMinutes(Constants.CINQUENTA_E_NOVE_MINUTOS);
		finalDoDia = finalDoDia.plusSeconds(Constants.CINQUENTA_E_NOVE_SEGUNDOS);
		return DateUtils.calcularDiferencaEmMinutos(new Date(), finalDoDia.toDate());
	}

	/**
	 * Método que valida se uma hora é válida no padrão 24 horas e no formato HH:mm
	 * 
	 * @param hora - a hora a ser avaliada
	 * @return se a hora é valida
	 */
	public static boolean isHoraValida(String hora) {
		return hora.matches(HORA_24_REGEX);
	}

	/**
	 * Troca o fuso-horário de uma data, preservando, porém, o horário original.
	 * 
	 * @param data - a data e hora original.
	 * @param idTimeZone - o ID do fuso-horário. Valores disponíveis em DateTimeZone.getAvaliableIDs().
	 * @return - a data com o fuso-horário especificado.
	 */
	public static DateTime trocarFuso(Date data, String idTimeZone) {
		return trocarFuso(data, DateTimeZone.forID(idTimeZone));
	}

	/**
	 * Troca o fuso-horário de uma data, preservando, porém, o horário original.
	 * 
	 * @param data - a data e hora original.
	 * @param dateTimeZone - a região do fuso-horário.
	 * @return - a data com o fuso-horário especificado.
	 */
	public static DateTime trocarFuso(Date data, DateTimeZone dateTimeZone) {
		if (data == null) {
			return null;
		}
		return new DateTime(data.getTime()).withZoneRetainFields(dateTimeZone);
	}

	/**
	 * Troca o fuso-horário de uma data, preservando, porém, o horário original.
	 * 
	 * @param data - a data original.
	 * @param minutos - hora e minutos em minutos da data original.
	 * @param idTimeZone - a região do novo fuso-horário.
	 * @return - a data com o fuso-horário especificado.
	 */
	public static DateTime trocarFuso(Date data, Integer minutos, String idTimeZone) {
		return trocarFuso(data, minutos, DateTimeZone.forID(idTimeZone));
	}

	/**
	 * Troca o fuso-horário de uma data, preservando, porém, o horário original.
	 * 
	 * @param data - a data original.
	 * @param minutos - hora e minutos em minutos da data original.
	 * @param dateTimeZone - a região do fuso-horário.
	 * @return - a data com o fuso-horário especificado.
	 */
	public static DateTime trocarFuso(Date data, Integer minutos, DateTimeZone dateTimeZone) {
		if (data == null || minutos == null) {
			return null;
		}
		return new DateTime(data.getTime()).plusMinutes(minutos).withZoneRetainFields(dateTimeZone);
	}

	/**
	 * Aplica o fuso-horário a uma data, convertendo-a para o valor correspondente à região especificada no parâmetro.
	 * 
	 * @param data - a data original.
	 * @param idTimeZone - a região do fuso-horário.
	 * @return - a data com o fuso-horário especificado.
	 */
	public static DateTime aplicarFuso(Date data, String idTimeZone) {
		return aplicarFuso(data, DateTimeZone.forID(idTimeZone));
	}

	/**
	 * Aplica o fuso-horário a uma data, convertendo-a para o valor correspondente à região especificada no parâmetro.
	 * 
	 * @param data - a data original.
	 * @param dateTimeZone - a região do fuso-horário.
	 * @return - a data com o fuso-horário especificado.
	 */
	public static DateTime aplicarFuso(Date data, DateTimeZone dateTimeZone) {
		if (data == null) {
			return null;
		}
		return new DateTime(data.getTime()).withZone(dateTimeZone);
	}

	/**
	 * Retorna o primeiro dia do mês da data que será criada com o padrão informado.
	 * 
	 * @param String - Data de referência
	 * @param String - Padrão para criação da data
	 * @return Objeto <code>Date</code> que representa o primeiro dia do mês com a hora zerada
	 * @throw IllegalArgumentException - se a data for null
	 */
	public static Date criarDataComPrimeiroDiaDoMes(String date, String mask) throws ParseException {
		Date retorno = DateUtils.criarData(date, mask);
		return DateUtils.primeiroDiaDoMes(retorno);
	}

	/**
	 * Retorna o primeiro dia do mês da data informada.
	 * 
	 * @param date - Data de referência
	 * @return Objeto <code>Date</code> que representa o primeiro dia do mês com a hora zerada
	 * @throw IllegalArgumentException - se a data for null
	 */
	public static Date primeiroDiaDoMes(final Date date) {
		if (date == null) {
			throw new IllegalArgumentException("Data não pode ser null");
		}
		return new DateTime(date).dayOfMonth().withMinimumValue().withTimeAtStartOfDay().toDate();
	}

	/**
	 * Retorna o último dia do mês da data que será criada com o padrão informado.
	 * 
	 * @param String - Data de referência
	 * @param String - Padrão para criação da data
	 * @return Objeto <code>Date</code> que representa o último dia do mês com a hora zerada
	 * @throw IllegalArgumentException - se a data for null
	 */
	public static Date criarDataComUltimoDiaDoMes(String date, String mask) throws ParseException {
		Date retorno = DateUtils.criarData(date, mask);
		return DateUtils.ultimoDiaDoMes(retorno);
	}

	/**
	 * Retorna o último dia do mês da data informada.
	 * 
	 * @param date - Data de referência
	 * @return Objeto <code>Date</code> que representa o último dia do mês com a hora zerada
	 * @throw IllegalArgumentException - se a data for null
	 */
	public static Date ultimoDiaDoMes(final Date date) {
		if (date == null) {
			throw new IllegalArgumentException("Data não pode ser null");
		}
		return new DateTime(date).dayOfMonth().withMaximumValue().withTimeAtStartOfDay().toDate();
	}

	public static boolean isAfter(Date date1, Date date2) {
		if (date1 == null) {
			throw new IllegalArgumentException("Data 1 não pode ser null");
		}

		if (date2 == null) {
			throw new IllegalArgumentException("Data 2 não pode ser null");
		}

		Date d1 = resetHoursToDate(date1);
		Date d2 = resetHoursToDate(date2);

		return d1.after(d2);
	}

	public static boolean isBetween(Date date, Date dateBegin, Date dateEnd) {
		if (date == null) {
			throw new IllegalArgumentException("Data a ser avaliada não pode ser null");
		}

		if (dateBegin == null) {
			throw new IllegalArgumentException("Data inicial não pode ser null");
		}

		if (dateEnd == null) {
			throw new IllegalArgumentException("Data final não pode ser null");
		}

		return ((isAfterOrEquals(date, dateBegin)) && (isBeforeOrEquals(date, dateEnd)));
	}

	public static boolean isAfterOrEquals(Date date1, Date date2) {
		if (date1 == null) {
			throw new IllegalArgumentException("Data 1 não pode ser null");
		}

		if (date2 == null) {
			throw new IllegalArgumentException("Data 2 não pode ser null");
		}

		Date d1 = resetHoursToDate(date1);
		Date d2 = resetHoursToDate(date2);

		return ((d1.after(d2)) || (!(d2.after(d1))));
	}

	public static boolean isBeforeOrEquals(Date date1, Date date2) {
		if (date1 == null) {
			throw new IllegalArgumentException("Data 1 não pode ser null");
		}

		if (date2 == null) {
			throw new IllegalArgumentException("Data 2 não pode ser null");
		}

		Date d1 = resetHoursToDate(date1);
		Date d2 = resetHoursToDate(date2);

		return ((d1.before(d2)) || (!(d2.before(d1))));
	}

	public static Date resetHoursToDate(Date date) {
		if (date == null) {
			throw new IllegalArgumentException("Data não pode ser null");
		}

		Calendar calendar = getCalendar();
		calendar.setTime(date);
		return resetHoursToDate(calendar);
	}

	public static Calendar getCalendar() {
		Calendar calendar = Calendar.getInstance();
		calendar.setLenient(false);
		return calendar;
	}

	/**
	 * Retorna um Calendar iniciado com date.
	 * 
	 * @param date - Intancia de <code>Date</code>.
	 * @return Calendar iniciado com date
	 * @throw IllegalArgumentException - se a Data for null
	 */
	public static Calendar getCalendar(Date date) {
		if (date == null) {
			throw new IllegalArgumentException("Data não pode ser null");
		}
		Calendar calendar = getCalendar();
		calendar.setTime(date);
		return calendar;
	}

	public static Date resetHoursToDate(Calendar calendar) {
		resetHours(calendar);
		return calendar.getTime();
	}

	public static void resetHours(Calendar calendar) {
		if (calendar == null) {
			throw new IllegalArgumentException("Calendário não pode ser null");
		}

		calendar.setLenient(true);
		calendar.set(10, 0);
		calendar.set(11, 0);
		calendar.set(12, 0);
		calendar.set(13, 0);
		calendar.set(14, 0);

		calendar.get(10);
		calendar.setLenient(false);
	}

	/**
	 * Adiciona dias a uma data.
	 * 
	 * @param date - Objeto <code>Date</code> que representa a data
	 * @param days - Dias a serem adicionados na data.
	 * @return Objeto <code>Date</code> que representa a data obtida conforme parâmetros informados.
	 * @throw IllegalArgumentException - se a data for null
	 */
	public static Date addDays(final Date date, final int days) {
		Calendar calendar = getCalendar(date);
		calendar.add(Calendar.DAY_OF_MONTH, days);
		return calendar.getTime();
	}

	/**
	 * Verifica se uma data pertence a mesma competencia de um periodo.
	 * 
	 * @param date Data a ser comparada com o período
	 * @param dateBegin Data inicial da competência
	 * @param dateEnd Data Final da competência
	 * @return TRUE se pertencer a competência avaliada, caso contrário, retorna FALSE
	 * @throw IllegalArgumentException - se algum parâmetro for null
	 */
	public static boolean isBetweenDataCompetencia(final Date date, final Date dateBegin, final Date dateEnd) {
		if (date == null) {
			throw new IllegalArgumentException("Data a ser avaliada não pode ser null");
		}
		if (dateBegin == null) {
			throw new IllegalArgumentException("Data inicial não pode ser null");
		}
		if (dateEnd == null) {
			throw new IllegalArgumentException("Data final não pode ser null");
		}
		final int ultimoDia = 28;
		Calendar calendar = getCalendar(date);
		calendar.set(Calendar.DATE, 2);
		Calendar calendarBegin = getCalendar(dateBegin);
		calendarBegin.set(Calendar.DATE, 1);
		Calendar calendarEnd = getCalendar(dateEnd);
		calendarEnd.set(Calendar.DATE, ultimoDia);
		if ((calendar.after(calendarBegin)) && (calendar.before(calendarEnd))) {
			return true;
		}
		return false;
	}

	/**
	 * Calcular a diferença em dias entre duas datas considerando o horário.
	 * 
	 * @param date1 - Objeto <code>Date</code> que representa a primeira data
	 * @param date2 - Objeto <code>Date</code> que representa a segunda data
	 * @return Diferença em dias. Caso date2 seja posterior a date1 retorna o valor positivo, caso contrário, retorna o
	 *         valor negativo.
	 * @throw IllegalArgumentException - se algum parâmetro for null
	 */
	public static int diffDaysWithHours(final Date date1, final Date date2) {
		if (date1 == null) {
			throw new IllegalArgumentException("Data 1 não pode ser null");
		}
		if (date2 == null) {
			throw new IllegalArgumentException("Data 2 não pode ser null");
		}
		Calendar calendarBegin = getCalendar(date1);
		Calendar calendarEnd = getCalendar(date2);
		long millisBegin = calendarBegin.getTimeInMillis() + calendarBegin.get(Calendar.DST_OFFSET);
		long millisEnd = calendarEnd.getTimeInMillis() + calendarEnd.get(Calendar.DST_OFFSET);
		long diff = millisEnd - millisBegin;
		int diffDays = (int) (diff / DAY_TO_MILLISECONDS);
		return diffDays;
	}

	/**
	 * Retorna o último dia do mês da data informada.
	 * 
	 * @param date - Data de referência
	 * @return Objeto <code>Date</code> que representa o último dia do mês com a hora zerada
	 * @throw IllegalArgumentException - se a data for null
	 */
	public static Date subtrairMeses(final Date date, Integer meses) {
		if (date == null) {
			throw new IllegalArgumentException("Data não pode ser null");
		}
		if (meses == null) {
			throw new IllegalArgumentException("Quantidade de meses não pode ser null");
		}
		return new DateTime(date).minusMonths(meses).toDate();
	}

	/**
	 * Retorna o ano de uma data passada por parâmetro
	 * 
	 * @param date
	 * @return
	 */
	public static int getYear(Date date) {
		if (date == null) {
			throw new IllegalArgumentException("Data não pode ser null");
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		int year = cal.get(Calendar.YEAR);

		return year;
	}

	public static Date calcularDataInicial(String dtString) throws ParseException {
		String formato = obterFormatoData(dtString);
		String dataComBarra = dtString.replaceAll(Constants.HIFEN, Constants.BARRA);
		return DateUtils.criarDataComPrimeiroDiaDoMes(dataComBarra, formato);
	}

	public static Date calcularDataFinal(String dtString) throws ParseException {
		String formato = obterFormatoData(dtString);
		String dataComBarra = dtString.replaceAll(Constants.HIFEN, Constants.BARRA);
		return DateUtils.criarDataComUltimoDiaDoMes(dataComBarra, formato);
	}

	public static String obterFormatoData(String dtString) throws ParseException {
		if (dtString != null) {
			if (dtString.length() == Constants.DATE_FORMAT_MES_ANO_HIFEN.length()
					|| dtString.length() == Constants.DATE_FORMAT_HIFEN.length()) {
				return (dtString.length() == Constants.DATE_FORMAT_MES_ANO_HIFEN.length() ? Constants.DATE_FORMAT_MES_ANO
						: Constants.DATE_FORMAT);
			}
			throw new ParseException(MSG_DATAS_INVALIDAS, 0);
		}
		throw new IllegalArgumentException(MSG_PARAMETRO_NAO_PODE_SER_NULO);
	}

}
