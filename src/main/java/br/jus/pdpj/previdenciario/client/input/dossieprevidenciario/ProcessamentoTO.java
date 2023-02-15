package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ProcessamentoTO
 */
@Validated

public class ProcessamentoTO {
	@JsonProperty("consultasRealizadas")
	private Integer consultasRealizadas = null;

	@JsonProperty("tempoProcessamento")
	private Long tempoProcessamento = null;

	@JsonProperty("volumeRetorno")
	private Long volumeRetorno = null;

	public ProcessamentoTO consultasRealizadas(Integer consultasRealizadas) {
		this.consultasRealizadas = consultasRealizadas;
		return this;
	}

	/**
	 * Get consultasRealizadas
	 * 
	 * @return consultasRealizadas
	 **/
	@ApiModelProperty(value = "")

	public Integer getConsultasRealizadas() {
		return consultasRealizadas;
	}

	public void setConsultasRealizadas(Integer consultasRealizadas) {
		this.consultasRealizadas = consultasRealizadas;
	}

	public ProcessamentoTO tempoProcessamento(Long tempoProcessamento) {
		this.tempoProcessamento = tempoProcessamento;
		return this;
	}

	/**
	 * Get tempoProcessamento
	 * 
	 * @return tempoProcessamento
	 **/
	@ApiModelProperty(value = "")

	public Long getTempoProcessamento() {
		return tempoProcessamento;
	}

	public void setTempoProcessamento(Long tempoProcessamento) {
		this.tempoProcessamento = tempoProcessamento;
	}

	public ProcessamentoTO volumeRetorno(Long volumeRetorno) {
		this.volumeRetorno = volumeRetorno;
		return this;
	}

	/**
	 * Get volumeRetorno
	 * 
	 * @return volumeRetorno
	 **/
	@ApiModelProperty(value = "")

	public Long getVolumeRetorno() {
		return volumeRetorno;
	}

	public void setVolumeRetorno(Long volumeRetorno) {
		this.volumeRetorno = volumeRetorno;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ProcessamentoTO processamentoTO = (ProcessamentoTO) o;
		return Objects.equals(this.consultasRealizadas, processamentoTO.consultasRealizadas)
				&& Objects.equals(this.tempoProcessamento, processamentoTO.tempoProcessamento)
				&& Objects.equals(this.volumeRetorno, processamentoTO.volumeRetorno);
	}

	@Override
	public int hashCode() {
		return Objects.hash(consultasRealizadas, tempoProcessamento, volumeRetorno);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProcessamentoTO {\n");

		sb.append("    consultasRealizadas: ").append(toIndentedString(consultasRealizadas)).append("\n");
		sb.append("    tempoProcessamento: ").append(toIndentedString(tempoProcessamento)).append("\n");
		sb.append("    volumeRetorno: ").append(toIndentedString(volumeRetorno)).append("\n");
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
