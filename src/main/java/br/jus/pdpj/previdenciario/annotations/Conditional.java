package br.jus.pdpj.previdenciario.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

import br.jus.pdpj.previdenciario.annotations.validators.ConditionalValidator;

@Repeatable(Conditionals.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {ConditionalValidator.class})
public @interface Conditional {

    String message() default "Campo é obrigatório";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    /*Campo preenchido que aciona o conditional.*/
    String selected();
    
    /*Se selected preenchido e a lista de required (fields) obrigatórios estiver indicadas os mesmos são obrigadorio.*/
    String[] required() default {};
        
    /*Se valor conditionalValue for preenchido ele aciona a validação exigindo a regra required ou empty*/
    String conditionalValue() default "";
    
    /*Se valor acceptableValues for preenchido o valor do required (field) deve ser um dos valores contidos no array*/
    String[] acceptableValues() default {};
    
}
