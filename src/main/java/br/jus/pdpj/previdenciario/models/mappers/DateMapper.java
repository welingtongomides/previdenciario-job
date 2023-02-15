package br.jus.pdpj.previdenciario.models.mappers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class DateMapper {

	private final String formato = "dd/MM/yyyy";

	public String asString(Date date) {
		return date != null ? new SimpleDateFormat(formato).format(date) : null;
	}

	public Date asDate(String date) {
		try {
			return date != null ? new SimpleDateFormat(formato).parse(date) : null;
		} catch (ParseException e) {
			throw new RuntimeException(e);
		}
	}
}
