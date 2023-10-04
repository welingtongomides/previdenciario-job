package br.jus.pdpj.previdenciario.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

import br.jus.pdpj.previdenciario.annotations.validators.ConditionalRequiredValidator;

@Repeatable(ConditionalsRequired.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {ConditionalRequiredValidator.class})
public @interface ConditionalRequired {

	String message() default "Campo é obrigatório";
	Class<?>[] groups() default {};
	Class<? extends Payload>[] payload() default {};
	
	String field();	
	
	String[] fieldsToValidate();
	String[] conditionalValuesField() default {};
	
	boolean required() default false;
	
}
