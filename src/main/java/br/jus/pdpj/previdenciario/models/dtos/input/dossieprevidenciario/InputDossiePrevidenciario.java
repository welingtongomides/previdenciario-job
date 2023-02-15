package br.jus.pdpj.previdenciario.models.dtos.input.dossieprevidenciario;

import java.io.Serializable;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import org.apache.commons.lang.StringUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.jus.pdpj.commons.annotations.NumeroProcessoValido;
import br.jus.pdpj.previdenciario.annotations.CpfCnpjValido;
import br.jus.pdpj.previdenciario.utils.ValidateCpfCnpj;
import io.swagger.annotations.ApiModelProperty;

/**
 * 
 * @author Murillo Pontes
 *
 */
public class InputDossiePrevidenciario implements Serializable {

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(example = "Tribunal de Justiça do Distrito Federal", required = true, value = "Tribunal de Justiça do Distrito Federal")
	@NotBlank(message = "Nome do cliente não pode ser nulo ou vazio.")
	private String nomeCliente;

	@ApiModelProperty(example = "'44586337753'", required = true, value = "Número do Cadastro de Pessoas Físicas da Receita Federal")
	@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.")
	@CpfCnpjValido(error="CPF invalido: ${validatedValue}.", type="CPF")
	private String cpf;

	@ApiModelProperty(example = "'0013367-97.2015.8.07.0001'", required = true, value = "Número do Processo")
//	@NotBlank(message = "Número do Processo não pode ser vazio.")
//	@NotNull(message = "Número do Processo não pode ser nulo.")
	@NumeroProcessoValido
	private String numeroProcesso;

	public InputDossiePrevidenciario() {
		super();
	}
	
	public InputDossiePrevidenciario(String nomeCliente,
			@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.") @Positive String cpf, 
			@NotNull(message = "Número do Processo não pode ser nulo ou vazio.") String numeroProcesso ) {
		super();
		this.nomeCliente = nomeCliente;
		this.cpf = cpf;
		this.numeroProcesso = numeroProcesso;
	}

	@JsonIgnore
	public boolean isDataValid() throws IllegalArgumentException {
		
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		Validator validator = factory.getValidator();
		Set<ConstraintViolation<InputDossiePrevidenciario>> validate = validator.validate(this);

		if (ValidateCpfCnpj.isNullOrZero(getCpf()) || !ValidateCpfCnpj.isValidCpfCnpj(getCpf()))
			throw new IllegalArgumentException("O documento informado [CPF] é inválido");

		if (StringUtils.isBlank(getNumeroProcesso()))
			throw new IllegalArgumentException("Número do Processo não pode ser null ou vazio.");

		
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

	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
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
		InputDossiePrevidenciario other = (InputDossiePrevidenciario) obj;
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
