package br.jus.pdpj.previdenciario.annotations.validators;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import br.jus.pdpj.previdenciario.annotations.GreaterThan;

public class GreaterThanValidator implements ConstraintValidator<GreaterThan, String> {

	private double range;

    @Override
    public void initialize(final GreaterThan constraintAnnotation) {
        this.range = constraintAnnotation.minimo();
    }

    @Override
    public boolean isValid(final String value, final ConstraintValidatorContext context) {
        
    	if (value == null) {
            return true;
        }
    	
    	try {
    		return Double.parseDouble(value) > this.range;
    		
    	} catch (Exception e) {
			return false;
		}
    	 


    }

}