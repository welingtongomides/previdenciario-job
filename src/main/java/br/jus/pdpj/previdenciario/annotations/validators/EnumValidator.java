package br.jus.pdpj.previdenciario.annotations.validators;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import br.jus.pdpj.previdenciario.annotations.EnumPattern;

/**
 * Created by: Fuxing
 */
public class EnumValidator implements ConstraintValidator<EnumPattern, Enum<?>> {

	private List<String> acceptedValues;
	@Override
	public void initialize(EnumPattern annotation)
	{
		acceptedValues = Stream.of(annotation.enumClass().getEnumConstants())
				.map(Enum::name)
				.collect(Collectors.toList());
	}
	public boolean isValid(CharSequence value, ConstraintValidatorContext context)
	{
		if (value == null) {
			return true;
		}
		return acceptedValues.contains(value.toString());
	}


	@Override
	public boolean isValid(Enum<?> value, ConstraintValidatorContext context) {
		if (value == null) return false;
		return !value.toString().equals("null");
	}

}
