package br.jus.pdpj.previdenciario.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

import br.jus.pdpj.previdenciario.annotations.validators.GreaterThanValidator;

@Target({ ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Constraint(validatedBy = GreaterThanValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(GreaterThan.List.class)
public @interface GreaterThan {

	String message() default "${validatedValue} deve ser maior que {value}";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

	double minimo();

	/**
     * Defines several @CarPool annotations on the same element
     * @see (@link CarPool}
     */
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE })
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    @interface List {
    	GreaterThan[] value();
    }
}
