package br.jus.pdpj.previdenciario.client.input.dossiemedico;

import java.io.Serializable;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * 
 * @author Murillo Pontes
 *
 */
@Validated
public class InputDossieMedicoDataPrev implements Serializable {

	private static final long serialVersionUID = 1L;

	@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.")
	@Positive
	private String cpf;

	@JsonProperty("nomeCliente")
	private String nomeCliente;

	public InputDossieMedicoDataPrev() {
		super();
	}

	public InputDossieMedicoDataPrev(
			@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.") @Positive String cpf,
			String nomeCliente) {
		super();
		this.cpf = cpf;
		this.nomeCliente = nomeCliente;		
	}

//	@JsonIgnore
//	public boolean isDataValid() throws IllegalArgumentException {
//		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
//		Validator validator = factory.getValidator();
//		Set<ConstraintViolation<InputDossieMedicoDataPrev>> validate = validator.validate(this);
//
//		if (/*ValidateCpfCnpj.isNullOrZero(getCpf()) ||*/ !ValidateCpfCnpj.isValidCpfCnpj(getCpf()))
//			throw new IllegalArgumentException("O documento informado [CPF] é inválido");
//
//		if (!validate.isEmpty())
//			throw new IllegalArgumentException(validate.stream()
//					.map(constraintViolation -> String.format("%s value '%s' %s", constraintViolation.getPropertyPath(),
//							constraintViolation.getInvalidValue(), constraintViolation.getMessage()))
//					.collect(Collectors.toList()).toString());
//
//		return validate.isEmpty();
//	}

	@ApiModelProperty(example = "'83428542720'", required = true, value = "Número do Cadastro de Pessoas Físicas da Receita Federal")
	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

}
