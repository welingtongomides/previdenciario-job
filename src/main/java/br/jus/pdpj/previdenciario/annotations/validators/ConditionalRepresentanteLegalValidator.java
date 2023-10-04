package br.jus.pdpj.previdenciario.annotations.validators;

import java.lang.reflect.InvocationTargetException;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.StringUtils;

import br.jus.pdpj.previdenciario.annotations.ConditionalRepresentanteLegal;

public class ConditionalRepresentanteLegalValidator implements ConstraintValidator<ConditionalRepresentanteLegal, Object> {

	/*Mensagem de retorno ao usuario*/
    private String message;
    
    public void initialize(ConditionalRepresentanteLegal requiredIfChecked) {
        this.message = requiredIfChecked.message(); 
    }
	
    @Override
    public boolean isValid(Object object, ConstraintValidatorContext context) {

        Boolean validFields = true;
        
        try {
        	        	
        	String tipoRepresentacao = BeanUtils.getProperty(object, "tipoRepresentacao");
        	String tipo = BeanUtils.getProperty(object, "tipo");
        	String dataInicioRepresentacao = BeanUtils.getProperty(object, "dataInicioRepresentacao");
        	
        	String nome = BeanUtils.getProperty(object, "nome");
        	String cpf = BeanUtils.getProperty(object, "cpf");
        	      	
        	        	
            if (StringUtils.isNotBlank(cpf) || 
            	StringUtils.isNotBlank(nome) || 
            	StringUtils.isNotBlank(tipoRepresentacao) || 
            	StringUtils.isNotBlank(tipo) || 
            	StringUtils.isNotBlank(dataInicioRepresentacao)) {
            	
            	if (StringUtils.isBlank(tipoRepresentacao)) {

            		validFields = false;
                    context.disableDefaultConstraintViolation();
            		context.buildConstraintViolationWithTemplate("Tipo Representação é obrigatório.").addPropertyNode("tipoRepresentacao").addConstraintViolation();
            		
            	} 
            	
            	if (String.valueOf("REPRESENTANTE_LEGAL").equalsIgnoreCase(tipoRepresentacao) && StringUtils.isBlank(nome)) {

            		validFields = false;
            		context.disableDefaultConstraintViolation();
            		context.buildConstraintViolationWithTemplate("Nome é obrigatório.").addPropertyNode("nome").addConstraintViolation();	        		

        		}
            	
            	if (String.valueOf("REPRESENTANTE_LEGAL").equalsIgnoreCase(tipoRepresentacao) && StringUtils.isBlank(tipo)) {

            		validFields = false;
            		context.disableDefaultConstraintViolation();
            		context.buildConstraintViolationWithTemplate("Tipo é obrigatório.").addPropertyNode("tipo").addConstraintViolation();	        		

        		} else if (String.valueOf("PROCURADOR").equalsIgnoreCase(tipoRepresentacao) && StringUtils.isNotBlank(tipo)) {
        			
        			validFields = false;
                    context.disableDefaultConstraintViolation();
                    context.buildConstraintViolationWithTemplate("Tipo não deve ser informado.").addPropertyNode("tipo").addConstraintViolation();
        			
        		}
            	
            	
            	if (
            			String.valueOf("REPRESENTANTE_LEGAL").equalsIgnoreCase(tipoRepresentacao) &&	
            			String.valueOf("TUTOR_NATO").equalsIgnoreCase(tipo) &&
            			StringUtils.isNotBlank(dataInicioRepresentacao) 
                		) {
                		
                		validFields = false;
                        context.disableDefaultConstraintViolation();
                        context.buildConstraintViolationWithTemplate("Data inicio da representação não deve ser preenchida.").addPropertyNode("dataInicioRepresentacao").addConstraintViolation();	        		
                		
            	} else if (
                		StringUtils.isNotBlank(tipoRepresentacao) &&	            			
            			StringUtils.isBlank(dataInicioRepresentacao) && 
            			!String.valueOf("TUTOR_NATO").equalsIgnoreCase(tipo)
                		) {

                	validFields = false;
                    context.disableDefaultConstraintViolation();
                    context.buildConstraintViolationWithTemplate("Data inicio da representação é obrigatória.").addPropertyNode("dataInicioRepresentacao").addConstraintViolation();
                	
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