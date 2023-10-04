package br.jus.pdpj.previdenciario.annotations.validators;

import static org.springframework.util.StringUtils.isEmpty;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.StringUtils;

import br.jus.pdpj.previdenciario.annotations.ConditionalRequired;

public class ConditionalRequiredValidator implements ConstraintValidator<ConditionalRequired, Object> {

	/*Mensagem de retorno ao usuario*/
	private String message;

	private String field;
	private String[] fieldsToValidate;
	private String[] conditionalValuesField;
	private boolean required;

	private List<String> integers = Arrays.asList("31", "32", "87", "88"); 

	public void initialize(ConditionalRequired requiredIfChecked) {

		/*mensagem para usuario*/
		message = requiredIfChecked.message();

		/*Campo acionador*/    	
		field = requiredIfChecked.field();

		/*Valores do field que acionam a validação*/       	
		conditionalValuesField = requiredIfChecked.conditionalValuesField();

		/*Campos a validar se preenchidos*/    	
		fieldsToValidate = requiredIfChecked.fieldsToValidate();

		/*Tipo de validação se requeridos ou não*/
		required = requiredIfChecked.required(); 

	}
	
	public String getPropertyValue(Object object, String propertyName) {
		 try {
		      return BeanUtils.getProperty(object, propertyName);
		    } catch (Exception e) {
		      return null;
		    }
	}

	@Override
	public boolean isValid(Object object, ConstraintValidatorContext context) {

		Boolean validFields = true;
		Boolean hasConditionalValues = false;

		try {

			String validField = BeanUtils.getProperty(object, field);

			String numeroVara = getPropertyValue(object, "processo.abrangencia.numeroVara");
			String orgaoJulgador = getPropertyValue(object,"processo.abrangencia.orgaoJulgador");								
			String codigoForum = getPropertyValue(object,"processo.abrangencia.codigoForum");
			String especie = getPropertyValue(object, "beneficio.especie");

			if (!isEmpty(validField)) {

				if (conditionalValuesField.length > 0) {

					hasConditionalValues = Arrays.stream(conditionalValuesField).anyMatch(validField::equals);

					if (hasConditionalValues) {

						for (String propName : fieldsToValidate) {

							String validFieldValue = BeanUtils.getProperty(object, propName);

							String implantacaoPadrao = BeanUtils.getProperty(object, "beneficio.implantacaoPadrao");   

							if (StringUtils.equalsAnyIgnoreCase("SIM", implantacaoPadrao)) {

								if (StringUtils.isBlank(validFieldValue) && required) {
									validFields = false;
									context.disableDefaultConstraintViolation();
									context.buildConstraintViolationWithTemplate(propName + " não deve ser nulo.").addPropertyNode(propName).addConstraintViolation();
								} 

								if (StringUtils.isNotBlank(validFieldValue) && !required) {
									validFields = false;
									context.disableDefaultConstraintViolation();
									context.buildConstraintViolationWithTemplate(propName + " não deve ser informado.").addPropertyNode(propName).addConstraintViolation();
								}

								if ((StringUtils.isBlank(numeroVara) ||
										StringUtils.isBlank(orgaoJulgador) ||
										StringUtils.isBlank(codigoForum)
										) && integers.contains(especie)) {									
									validFields = false;
									context.disableDefaultConstraintViolation();
									context.buildConstraintViolationWithTemplate("Os dados da abrangência devem ser informados.").addPropertyNode("processo.abrangencia").addConstraintViolation();
									return validFields;
								}


							} else {

								if ((StringUtils.isNotBlank(numeroVara) || 
										StringUtils.isNotBlank(orgaoJulgador)) && 
										StringUtils.isBlank(codigoForum)) {									
									validFields = false;
									context.disableDefaultConstraintViolation();
									context.buildConstraintViolationWithTemplate("O Código do Forum deve ser informado.").addPropertyNode("processo.abrangencia.codigoForum").addConstraintViolation();
									return validFields;
								}

							}

						}

					}

				} else {

					for (String propName : fieldsToValidate) {

						Object validFieldValue = BeanUtils.getProperty(object, propName);

						if (isEmpty(validFieldValue) && required) {
							validFields = false;
							context.disableDefaultConstraintViolation();
							context.buildConstraintViolationWithTemplate(propName + " não deve ser nulo.").addPropertyNode(propName).addConstraintViolation();
						} 

						if (!isEmpty(validFieldValue) && !required) {
							validFields = false;
							context.disableDefaultConstraintViolation();
							context.buildConstraintViolationWithTemplate(propName + " não deve ser informado.").addPropertyNode(propName).addConstraintViolation();
						}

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