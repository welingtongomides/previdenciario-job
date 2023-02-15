package br.jus.pdpj.previdenciario.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

import br.jus.pdpj.previdenciario.annotations.validators.EnumValidator;

/**
 * <p>
 * O número do CPF ou CNPJ deve ter 11 ou 14 dígitos, com validação e cálculo de
 * dígito verificador (dois últimos dígitos). No caso de envio nulo ou vazio, a
 * validação retornará positiva.
 * </p>
 * 
 * @author thiago.vieira
 *
 */
@Documented
@Constraint(validatedBy = EnumValidator.class)
@Target({ ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface EnumPattern {
	Class<? extends Enum<?>> enumClass();
    String message() default "{error}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String error();
}
