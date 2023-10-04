package br.jus.pdpj.previdenciario.annotations.validators;

import static org.springframework.util.StringUtils.isEmpty;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import org.apache.commons.beanutils.BeanUtils;

import br.jus.pdpj.previdenciario.annotations.Conditional;


public class ConditionalValidator implements ConstraintValidator<Conditional, Object> {

    private String selected;
    
    /*Campo Obrigatorio preenchimento*/
    private String[] required;
    
    /*Mensagem de retorno ao usuario*/
    private String message;
    
    /*Condição se utilizado será acionado a validação apenas se o valor contido no SELECTED for igual*/
    private String conditionalValue;
    
    /*Condição para valores aceitaveis no preenchimento do campo REQUIRED*/
    private String[] acceptableValues;
        
    @Override
    public void initialize(Conditional requiredIfChecked) {
        selected = requiredIfChecked.selected();
        required = requiredIfChecked.required();
        message = requiredIfChecked.message(); 
        conditionalValue = requiredIfChecked.conditionalValue();
        acceptableValues = requiredIfChecked.acceptableValues();
    }

    @Override
    public boolean isValid(Object object, ConstraintValidatorContext context) {
       
    	Boolean valid = true;
        Boolean validFields = true;
        
        try {
        	        	
        	Object checkedValue = BeanUtils.getProperty(object, selected);
        	
            if (!isEmpty(checkedValue) && 
            		(isEmpty(conditionalValue) || String.valueOf(checkedValue).equalsIgnoreCase(conditionalValue))) {
            	
                /*
                 * VERIFICANDO CAMPOS QUE DEVEM SER INFORMADOS SE INDICADO NO ANNOTATIONS
                 * 
                 * */            	
                for (String propName : required) {
                	                                   	
                	/* VALOR INFORMADO NO FIELD */
                	Object requiredValue = BeanUtils.getProperty(object, propName);
                	
                	valid = requiredValue != null && !isEmpty(requiredValue);
                	
                	if (acceptableValues.length > 0 && !isEmpty(requiredValue)) {
                		valid = Arrays.stream(acceptableValues).anyMatch(requiredValue::equals);                    		
                	}                 	             
                    
                    /*Caso não tenha passado pela validação enviar mensagem com os campos incorretos*/
                    if (!valid) {
                    	validFields = false;
                        context.disableDefaultConstraintViolation();
                        context.buildConstraintViolationWithTemplate(message).addPropertyNode(propName).addConstraintViolation();
                    }
                }
                
  
            }
            
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return false;
        } catch (InvocationTargetException e) {
            e.printStackTrace();
            return false;
        }
        
        return validFields;
        
    }
}