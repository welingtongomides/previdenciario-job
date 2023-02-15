package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.io.Serializable;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.annotations.ApiModelProperty;

/**
 * 
 * @author Murillo Pontes
 *
 */
public class InputDossiePrevidenciarioDataPrev implements Serializable {

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(example = "Tribunal de Justiça do Distrito Federal", required = true, value = "Tribunal de Justiça do Distrito Federal")
	private String nomeCliente;

	@ApiModelProperty(example = "'44586337753'", required = true, value = "Número do Cadastro de Pessoas Físicas da Receita Federal")
	@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.")
	@Positive
	private String cpf;

	public InputDossiePrevidenciarioDataPrev() {
		super();
	}

	public InputDossiePrevidenciarioDataPrev(String nomeCliente,
			@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.") @Positive String cpf) {
		super();
		this.nomeCliente = nomeCliente;
		this.cpf = cpf;
	}

	@JsonIgnore
	public boolean isDataValid() throws IllegalArgumentException {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		Validator validator = factory.getValidator();
		Set<ConstraintViolation<InputDossiePrevidenciarioDataPrev>> validate = validator.validate(this);

//		if (ValidateCpfCnpj.isNullOrZero(getCpf()) || !ValidateCpfCnpj.isValidCpfCnpj(getCpf()))
//			throw new IllegalArgumentException("O documento informado [CPF] é inválido -> " + getCpf());

		if (!validate.isEmpty())
			throw new IllegalArgumentException(validate.stream()
					.map(constraintViolation -> String.format("%s value '%s' %s", constraintViolation.getPropertyPath(),
							constraintViolation.getInvalidValue(), constraintViolation.getMessage()))
					.collect(Collectors.toList()).toString());

		return validate.isEmpty();
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((cpf == null) ? 0 : cpf.hashCode());
		result = prime * result + ((nomeCliente == null) ? 0 : nomeCliente.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		InputDossiePrevidenciarioDataPrev other = (InputDossiePrevidenciarioDataPrev) obj;
		if (cpf == null) {
			if (other.cpf != null)
				return false;
		} else if (!cpf.equals(other.cpf))
			return false;
		if (nomeCliente == null) {
			if (other.nomeCliente != null)
				return false;
		} else if (!nomeCliente.equals(other.nomeCliente))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "InputSolicitacaoDossie [nomeCliente=" + nomeCliente + ", cpf=" + cpf + "]";
	}

}
