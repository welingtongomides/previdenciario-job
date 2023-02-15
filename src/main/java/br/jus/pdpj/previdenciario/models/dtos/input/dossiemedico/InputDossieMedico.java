package br.jus.pdpj.previdenciario.models.dtos.input.dossiemedico;

import java.io.Serializable;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.commons.annotations.NumeroProcessoValido;
import br.jus.pdpj.previdenciario.annotations.CpfCnpjValido;
import io.swagger.annotations.ApiModelProperty;

/**
 * 
 * @author Murillo Pontes
 *
 */
@Validated
public class InputDossieMedico implements Serializable {

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(example = "'44586337753'", required = true, value = "Número do Cadastro de Pessoas Físicas da Receita Federal")
	@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.")
	@CpfCnpjValido(error="CPF invalido: ${validatedValue}.", type="CPF")
	private String cpf;

	@ApiModelProperty(example = "Tribunal de Justiça do Distrito Federal", required = true, value = "Tribunal de Justiça do Distrito Federal")
	@JsonProperty("nomeCliente")
	@NotBlank(message = "Nome do cliente não pode ser nulo ou vazio.")
	private String nomeCliente;

	@ApiModelProperty(example = "'0013367-97.2015.8.07.0001'", required = true, value = "Número do Processo")
	//@NotBlank(message = "Número do Processo não pode ser nulo ou vazio.")
	@NumeroProcessoValido
	private String numeroProcesso;


	public InputDossieMedico() {
		super();
	}

	public InputDossieMedico(
			@NotNull(message = "Número do CPF a ser consultado não pode ser nulo ou vazio.") @Positive String cpf,
			String nomeCliente,
			@NotNull(message = "Número do Processo não pode ser nulo ou vazio.") String numeroProcesso) {
		super();
		this.cpf = cpf;
		this.nomeCliente = nomeCliente;
		this.numeroProcesso = numeroProcesso;
	}

//	@JsonIgnore
//	public boolean isDataValid() throws IllegalArgumentException {
//		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
//		Validator validator = factory.getValidator();
//		Set<ConstraintViolation<InputDossieMedico>> validate = validator.validate(this);
//
////		if (ValidateCpfCnpj.isNullOrZero(getCpf()) || !ValidateCpfCnpj.isValidCpfCnpj(getCpf()))
////			throw new IllegalArgumentException("O documento informado [CPF] é inválido");
//
//		if (StringUtils.isBlank(getNumeroProcesso()))
//			throw new IllegalArgumentException("Número do Processo não pode ser null ou vazio.");
//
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

	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

}
