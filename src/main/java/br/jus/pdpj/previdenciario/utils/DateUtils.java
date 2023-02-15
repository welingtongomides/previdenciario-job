package br.jus.pdpj.previdenciario.utils;

import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;

import br.gov.dataprev.centralservice.util.Constants;

/**
 * Class DateUtils para conversão de datas.
 * 
 * @author leiber.sousa
 */
public class DateUtils {
	
	/**
	 * Formata uma data tipo Date para String usando o padrão do parâmetro
	 */
	public static String formataDataToPattern(Date data, String pattern) {		
		SimpleDateFormat fmt = new SimpleDateFormat(pattern);
		String strDate = null;		
		if (data!=null) strDate = fmt.format(data);	
		return strDate;
	}
	
	/**
	 * Formata uma data tipo OffsetDateTime para Date
	 */
	public static Date dateFromOffsetDateTime(OffsetDateTime data) {		
		if (data!=null)
			return Date.from(data.toLocalDateTime().toInstant(ZoneOffset.of(data.getOffset().getId())));
		else 
			return null;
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

}
