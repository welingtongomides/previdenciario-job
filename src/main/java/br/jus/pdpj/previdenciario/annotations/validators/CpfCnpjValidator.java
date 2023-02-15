package br.jus.pdpj.previdenciario.annotations.validators;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import org.apache.commons.lang.StringUtils;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import br.jus.pdpj.previdenciario.annotations.CpfCnpjValido;

public class CpfCnpjValidator implements ConstraintValidator<CpfCnpjValido, Object> {
	
	private String REGEX = ValidacaoEnum.CPF.value;
	private int SIZE = 11;
	//private boolean REQUIRED = true;
	
	public enum ValidacaoEnum {

		CPF(11, "(^\\d{1,11})"),

		CNPJ(14, "(^\\d{1,14})");

		private String value;
		private int size;

		ValidacaoEnum(int size, String value) {
			this.value = value;
			this.size = size;
		}

		@Override
		@JsonValue
		public String toString() {
			return String.valueOf(value);
		}

		@JsonCreator
		public static ValidacaoEnum fromValue(String text) {
			for (ValidacaoEnum b : ValidacaoEnum.values()) {
				if (String.valueOf(b.value).equals(text)) {
					return b;
				}
			}
			return null;
		}
	}		
	
	public void initialize(CpfCnpjValido cpfCnpjAnnotation) {
        this.REGEX = ValidacaoEnum.valueOf(cpfCnpjAnnotation.type()).value;
        this.SIZE = ValidacaoEnum.valueOf(cpfCnpjAnnotation.type()).size;
      //  this.REQUIRED = cpfCnpjAnnotation.required();
    }
	
	@Override
	public boolean isValid(Object value, ConstraintValidatorContext context) {
		
		if (value!=null)
			return validarCpfCnpj(value);
		return true;
	}

	public boolean validarCpfCnpj(Object cpfOrCnpj) {
		
		String cpfCnpj = StringUtils.leftPad(cpfOrCnpj.toString(), SIZE, "0");				
		
		if (!cpfCnpj.matches(REGEX)) {
			return false;
		}				
			
		if (cpfOrCnpj==null || StringUtils.isEmpty(cpfCnpj)) {
			return false;
		}

		String n = retiraMascara(cpfCnpj);
		
		boolean isCpforCNPJ = n.length() == SIZE;

		if (!isCpforCNPJ) {
			return false;
		}

		int i;
		int j; // just count
		int digit; // A number digit
		int coeficient; // A coeficient
		int sum; // The sum of (Digit * Coeficient)
		int[] foundDv = { 0, 0 }; // The found Dv1 and Dv2
		int dv1 = Integer.parseInt(String.valueOf(n.charAt(n.length() - 2)));
		int dv2 = Integer.parseInt(String.valueOf(n.charAt(n.length() - 1)));
		for (j = 0; j < 2; j++) {
			sum = 0;
			coeficient = 2;
			for (i = n.length() - 3 + j; i >= 0; i--) {
				digit = Integer.parseInt(String.valueOf(n.charAt(i)));
				sum += digit * coeficient;
				coeficient++;
				if (coeficient > 9 && (SIZE==14))
					coeficient = 2;
			}
			foundDv[j] = 11 - sum % 11;
			if (foundDv[j] >= 10)
				foundDv[j] = 0;
		}
		
		return dv1 == foundDv[0] && dv2 == foundDv[1];
	}

	private String retiraMascara(String cpfOrCnpj) {
		return cpfOrCnpj.replaceAll("[^0-9]*", "");
	}

}
