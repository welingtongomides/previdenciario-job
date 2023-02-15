package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.annotations.ConditionalRequired;
import br.jus.pdpj.previdenciario.annotations.EnumPattern;
import br.jus.pdpj.previdenciario.enums.OrigemEnum;
import br.jus.pdpj.previdenciario.enums.ServicoEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Dados para registro da intimação judicial
 */
@ApiModel(description = "Dados para registro da intimação judicial")
@Validated
@ConditionalRequired(
		field="servico",
		conditionalValuesField={"JUDBAI","JUDBAPD", "JUDAD", "JUDAPINV", "JUDADAC","JUDAPINVAC"},
	    fieldsToValidate={"processo.abrangencia", "beneficio"}, 
		required=true)         
public class InputIntimacaoJudicial implements Serializable {

	private static final long serialVersionUID = 1L;

//	@JsonProperty("urlDownloadSentenca")
//	@URL(message = "Favor informar uma URL válida.")
//	private String urlDownloadSentenca = null;

	@JsonProperty("sentencaBase64")
	private String sentencaBase64 = null;

	@JsonProperty("dataTransitadoJulgado")
	private Date dataTransitadoJulgado;

	@JsonProperty("origem")
	@EnumPattern(enumClass = OrigemEnum.class, error = "A Origem informada é inválida.")
	private OrigemEnum origem;

	@JsonProperty("servico")
	@EnumPattern(enumClass = ServicoEnum.class, error = "O Serviço informado é inválido.")
	private ServicoEnum servico;

	@JsonProperty("processo")
	private ProcessoJudicial processo = null;

	@JsonProperty("beneficio")
	private Beneficio beneficio = null;

	@JsonProperty("md5")
	private String md5;

	@JsonProperty("mimetype")
	private String mimetype;

	@JsonProperty("assinatura")
	private String assinatura;

	@JsonProperty("nomeAssinatura")
	private String nomeAssinatura;

	@JsonProperty("certChain")
	private String certChain;

	@JsonProperty("dataAssinatura")
	private Date dataAssinatura;

// Substituido pelo Conditional atribuido a Titular e Representante 		
//	@JsonIgnore
//	public boolean isDataValid() throws BusinessException {
//		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
//		Validator validator = factory.getValidator();
//		Set<ConstraintViolation<InputIntimacaoJudicial>> validate = validator.validate(this);
//
////		if (StringUtils.isBlank(getSentencaBase64()) && StringUtils.isBlank(getUrlDownloadSentenca())) {
////			throw new IllegalArgumentException("A Sentença é obrigatória. informe a Sentença ou a URL.");
////		}
////		
////		if (!StringUtils.isBlank(getSentencaBase64()) && !StringUtils.isBlank(getUrlDownloadSentenca())) {
////			throw new IllegalArgumentException("Informe a Sentença ou a URL.");
////		}
//
//		if (getProcesso() != null && getProcesso().getTitular() != null
//				&& (StringUtils.isNotBlank(getProcesso().getTitular().getCpf())
//						|| StringUtils.isNotBlank(getProcesso().getTitular().getCnpj()))) {
//
//			if (StringUtils.isNotBlank(getProcesso().getTitular().getCpf())
//					&& StringUtils.isBlank(getProcesso().getTitular().getNome())) {
//				throw new BusinessException("O Nome do Titular é obrigatório.");
//			}
//
//			if (StringUtils.isNotBlank(getProcesso().getTitular().getCnpj()) && 
//					StringUtils.isBlank(getProcesso().getTitular().getNomeFantasia())) {
//				throw new BusinessException("O Nome Fantasia é obrigatório.");
//			}
//
//			if (StringUtils.isNotBlank(getProcesso().getTitular().getCnpj()) && 
//					StringUtils.isBlank(getProcesso().getTitular().getRazaoSocial())) {
//				throw new BusinessException("A Razão Social é obrigatório.");
//			}
//
//			if (StringUtils.isBlank(getProcesso().getTitular().getEndereco())) {
//				throw new BusinessException("O Endereço é obrigatório.");
//			}
//
//			if (StringUtils.isBlank(getProcesso().getTitular().getCep())) {
//				throw new BusinessException("O CEP é obrigatório.");
//			}
//
//			if (getProcesso().getTitular().getCodigoIbgeMunicipio() == null) {
//				throw new BusinessException("O Código IBGE é obrigatório.");
//			}
//
//			if (StringUtils.isBlank(getProcesso().getTitular().getMunicipio())) {
//				throw new BusinessException("O Municipio é obrigatório.");
//			}
//
//		}
//		
//		if (getProcesso() != null && getProcesso().getRepresentanteLegal() != null
//				&& (StringUtils.isNotBlank(getProcesso().getRepresentanteLegal().getCpf()))) {
//
//			if (StringUtils.isBlank(getProcesso().getRepresentanteLegal().getNome())) {
//				throw new BusinessException("O Nome do Representante Legal é obrigatório.");
//			}
//			
//			if (getProcesso().getRepresentanteLegal().getTipo() == null) {
//				throw new BusinessException("O Tipo do Representante Legal é obrigatório.");
//			}
//			
//			if (getProcesso().getRepresentanteLegal().getTipoRepresentacao() == null) {
//				throw new BusinessException("O Tipo Representação do Representante Legal é obrigatório.");
//			}
//
//			if (getProcesso().getRepresentanteLegal().getDataInicioRepresentacao() == null) {
//				throw new BusinessException("A Data Do Inicio da Representação do Representante Legal é obrigatório.");
//			}
//
//		}
//
//
////		if (!validate.isEmpty())
////			throw new IllegalArgumentException(validate.stream()
////					.map(constraintViolation -> String.format("%s value '%s' %s", constraintViolation.getPropertyPath(),
////							constraintViolation.getInvalidValue(), constraintViolation.getMessage()))
////					.collect(Collectors.toList()).toString());
//
//		return validate.isEmpty();
//	}

	public InputIntimacaoJudicial origem(OrigemEnum origem) {
		this.origem = origem;
		return this;
	}

	/**
	 * Sigla identificadora da aplicação de origem da intimação judical.
	 * 
	 * @return origem
	 **/
	@ApiModelProperty(example = "PJE", required = true, value = "Sigla identificadora da aplicação de origem da intimação judical.")
	public OrigemEnum getOrigem() {
		return origem;
	}

	public void setOrigem(OrigemEnum origem) {
		this.origem = origem;
	}

	public InputIntimacaoJudicial servico(ServicoEnum servico) {
		this.servico = servico;
		return this;
	}

	/**
	 * Sigla do serviço prestado pelo INSS.
	 * 
	 * @return servico
	 **/
	@ApiModelProperty(example = "JUDBAPD", required = true, value = "Sigla do serviço prestado pelo INSS.")	
	public ServicoEnum getServico() {
		return servico;
	}

	public void setServico(ServicoEnum servico) {
		this.servico = servico;
	}

	public InputIntimacaoJudicial processo(ProcessoJudicial processo) {
		this.processo = processo;
		return this;
	}

	/**
	 * Get processo
	 * 
	 * @return processo
	 **/
	@ApiModelProperty(required = true, value = "")
//	@NotNull
	@Valid
	public ProcessoJudicial getProcesso() {
		return processo;
	}

	public void setProcesso(ProcessoJudicial processo) {
		this.processo = processo;
	}

	public InputIntimacaoJudicial beneficio(Beneficio beneficio) {
		this.beneficio = beneficio;
		return this;
	}

	/**
	 * Get beneficio
	 * 
	 * @return beneficio
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Beneficio getBeneficio() {
		return beneficio;
	}

	public void setBeneficio(Beneficio beneficio) {
		this.beneficio = beneficio;
	}

//	public String getUrlDownloadSentenca() {
//		return urlDownloadSentenca;
//	}
//
//	public void setUrlDownloadSentenca(String urlDownloadSentenca) {
//		this.urlDownloadSentenca = urlDownloadSentenca;
//	}

	public String getSentencaBase64() {
		return sentencaBase64;
	}

	public void setSentencaBase64(String sentencaBase64) {
		this.sentencaBase64 = sentencaBase64;
	}

	/**
	 * Data de inicio da incapacidade. Deve ser informando quando for um Beneficio
	 * por Incapacidade(BI).
	 * 
	 * @return dataInicioIncapacidade
	 **/
	@ApiModelProperty(example = "2022-04-07", value = "Data Transitado e Julgado.")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "America/Sao_Paulo")
	public Date getDataTransitadoJulgado() {
		return dataTransitadoJulgado;
	}

	public void setDataTransitadoJulgado(Date dataTransitadoJulgado) {
		this.dataTransitadoJulgado = dataTransitadoJulgado;
	}

	@ApiModelProperty(example = "RSA", required=true, value = "Algoritimo.")
	@NotNull
	@Valid
	public String getMd5() {
		return md5;
	}

	public void setMd5(String md5) {
		this.md5 = md5;
	}

	@ApiModelProperty(example = "application/pdf", required=true, value = "application/pdf")
	@NotNull
	@Valid
	public String getMimetype() {
		return mimetype;
	}

	public void setMimetype(String mimetype) {
		this.mimetype = mimetype;
	}

	@ApiModelProperty(example = "assinatura", required=true, value = "assinatura")
	@NotNull
	@Valid
	public String getAssinatura() {
		return assinatura;
	}

	public void setAssinatura(String assinatura) {
		this.assinatura = assinatura;
	}

	@ApiModelProperty(example = "nomeAssinatura", required=true, value = "nomeAssinatura")
	@NotNull
	@Valid
	public String getNomeAssinatura() {
		return nomeAssinatura;
	}

	public void setNomeAssinatura(String nomeAssinatura) {
		this.nomeAssinatura = nomeAssinatura;
	}

	@ApiModelProperty(example = "Issuer: C=US, ST=DE, L=Wilmington, O=Corporation Service Company, CN=Trusted Secure Certificate Authority 5\r\n"
			+ "			Subject: my subject", required=true, value = "certChain")
	@NotNull
	@Valid
	public String getCertChain() {
		return certChain;
	}

	public void setCertChain(String certChain) {
		this.certChain = certChain;
	}

	@ApiModelProperty(example = "2022-02-05T19:41:36.329Z", required=true, value = "Data Assinatura.")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", timezone = "America/Sao_Paulo")
	@NotNull
	@Valid
	public Date getDataAssinatura() {
		return dataAssinatura;
	}

	public void setDataAssinatura(Date dataAssinatura) {
		this.dataAssinatura = dataAssinatura;
	}

	@Override
	public int hashCode() {
		return Objects.hash(beneficio, dataTransitadoJulgado, origem, processo, sentencaBase64, servico);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		InputIntimacaoJudicial other = (InputIntimacaoJudicial) obj;
		return Objects.equals(beneficio, other.beneficio)
				&& Objects.equals(dataTransitadoJulgado, other.dataTransitadoJulgado) && origem == other.origem
				&& Objects.equals(processo, other.processo) && Objects.equals(sentencaBase64, other.sentencaBase64)
				&& Objects.equals(servico, other.servico);
	}

	@Override
	public String toString() {
		return "InputIntimacaoJudicial [sentencaBase64="
				+ sentencaBase64 + ", dataTransitadoJulgado=" + dataTransitadoJulgado + ", origem=" + origem
				+ ", servico=" + servico + ", processo=" + processo + ", beneficio=" + beneficio + "]";
	}

}
