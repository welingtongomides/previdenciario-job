package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.hibernate.validator.constraints.Range;
import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Processo judicial
 */
@ApiModel(description = "Processo judicial")
@Validated
public class ProcessoJudicial {

	// teste git push
	@JsonProperty("ordem")
	private Long ordem = null;

	@JsonProperty("numero")
	private String numero = null;

	@JsonProperty("instancia")
	@Range(min = 1, max = 4, message = "A instancia informada é inválida.")	
	private Integer instancia = null;

	@JsonProperty("titular")
	private Titular titular = null;

	@JsonProperty("representanteLegal")
	private RepresentanteLegal representanteLegal = null;

	@JsonProperty("abrangencia")
	private AbrangenciaProcesso abrangencia = null;

	@JsonProperty("sentenca")
	private Sentenca sentenca = null;

	public ProcessoJudicial ordem(Long ordem) {
		this.ordem = ordem;
		return this;
	}

	/**
	 * Número de ordem do processo judicial.
	 * 
	 * @return ordem
	 **/
	@ApiModelProperty(example = "1", value = "Número de ordem do processo judicial.")
	public Long getOrdem() {
		return ordem;
	}

	public void setOrdem(Long ordem) {
		this.ordem = ordem;
	}

	public ProcessoJudicial numero(String numero) {
		this.numero = numero;
		return this;
	}

	/**
	 * Número do processo judicial.
	 * 
	 * @return numero
	 **/
	@ApiModelProperty(example = "0016023-47.2019.4.03.6301", required = true, value = "Número do processo judicial.")
	@NotNull
	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public ProcessoJudicial instancia(Integer instancia) {
		this.instancia = instancia;
		return this;
	}

	/**
	 * Número da instância do processo. Indica fase em que está o processo judicial.
	 * Informe 1, 2, 3 ou 4
	 * 
	 * @return instancia
	 **/
	@ApiModelProperty(example = "1", value = "Número da instância do processo. Indica fase em que está o processo judicial. Informe 1, 2, 3 ou 4")	
	public Integer getInstancia() {
		return instancia;
	}

	public void setInstancia(Integer instancia) {
		this.instancia = instancia;
	}

	public ProcessoJudicial titular(Titular titular) {
		this.titular = titular;
		return this;
	}

	/**
	 * Get titular
	 * 
	 * @return titular
	 **/
	@ApiModelProperty(required = true, value = "")
	@NotNull
	@Valid
	public Titular getTitular() {
		return titular;
	}

	public void setTitular(Titular titular) {
		this.titular = titular;
	}

	public ProcessoJudicial representanteLegal(RepresentanteLegal representanteLegal) {
		this.representanteLegal = representanteLegal;
		return this;
	}

	/**
	 * Get representanteLegal
	 * 
	 * @return representanteLegal
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public RepresentanteLegal getRepresentanteLegal() {
		return representanteLegal;
	}

	public void setRepresentanteLegal(RepresentanteLegal representanteLegal) {
		this.representanteLegal = representanteLegal;
	}

	public ProcessoJudicial abrangencia(AbrangenciaProcesso abrangencia) {
		this.abrangencia = abrangencia;
		return this;
	}

	/**
	 * Get abrangencia
	 * 
	 * @return abrangencia
	 **/
	@ApiModelProperty(value = "")	
	@Valid
	public AbrangenciaProcesso getAbrangencia() {
		return abrangencia;
	}

	public void setAbrangencia(AbrangenciaProcesso abrangencia) {
		this.abrangencia = abrangencia;
	}

	public ProcessoJudicial sentenca(Sentenca sentenca) {
		this.sentenca = sentenca;
		return this;
	}

	/**
	 * Get sentenca
	 * 
	 * @return sentenca
	 **/
	@ApiModelProperty(required = true, value = "")
	@NotNull
	@Valid
	public Sentenca getSentenca() {
		return sentenca;
	}

	public void setSentenca(Sentenca sentenca) {
		this.sentenca = sentenca;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ProcessoJudicial processoJudicial = (ProcessoJudicial) o;
		return Objects.equals(this.ordem, processoJudicial.ordem)
				&& Objects.equals(this.numero, processoJudicial.numero)
				&& Objects.equals(this.instancia, processoJudicial.instancia)
				&& Objects.equals(this.titular, processoJudicial.titular)
				&& Objects.equals(this.representanteLegal, processoJudicial.representanteLegal)
				&& Objects.equals(this.abrangencia, processoJudicial.abrangencia)
				&& Objects.equals(this.sentenca, processoJudicial.sentenca);
	}

	@Override
	public int hashCode() {
		return Objects.hash(ordem, numero, instancia, titular, representanteLegal, abrangencia, sentenca);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProcessoJudicial {\n");
		sb.append("    ordem: ").append(toIndentedString(ordem)).append("\n");
		sb.append("    numero: ").append(toIndentedString(numero)).append("\n");
		sb.append("    instancia: ").append(toIndentedString(instancia)).append("\n");
		sb.append("    titular: ").append(toIndentedString(titular)).append("\n");
		sb.append("    representanteLegal: ").append(toIndentedString(representanteLegal)).append("\n");
		sb.append("    abrangencia: ").append(toIndentedString(abrangencia)).append("\n");
		sb.append("    sentenca: ").append(toIndentedString(sentenca)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
