package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.Objects;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * ContribuicaoSequenciaTO
 */
@Validated

public class ContribuicaoSequenciaTO {
	@JsonProperty("numSequencia")
	private String numSequencia = null;

	@JsonProperty("data")
	private String data = null;

	@JsonProperty("salario")
	private String salario = null;

	@JsonProperty("indice")
	private String indice = null;

	@JsonProperty("salCor")
	private String salCor = null;

	@JsonProperty("obs")
	private String obs = null;

	@JsonProperty("carencia")
	private String carencia = null;

	@JsonProperty("t1")
	private String t1 = null;

	@JsonProperty("t2")
	private String t2 = null;

	@JsonProperty("t3")
	private String t3 = null;

	public ContribuicaoSequenciaTO numSequencia(String numSequencia) {
		this.numSequencia = numSequencia;
		return this;
	}

	/**
	 * Get numSequencia
	 * 
	 * @return numSequencia
	 **/
	@ApiModelProperty(value = "")

	public String getNumSequencia() {
		return numSequencia;
	}

	public void setNumSequencia(String numSequencia) {
		this.numSequencia = numSequencia;
	}

	public ContribuicaoSequenciaTO data(String data) {
		this.data = data;
		return this;
	}

	/**
	 * Get data
	 * 
	 * @return data
	 **/
	@ApiModelProperty(value = "")

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public ContribuicaoSequenciaTO salario(String salario) {
		this.salario = salario;
		return this;
	}

	/**
	 * Get salario
	 * 
	 * @return salario
	 **/
	@ApiModelProperty(value = "")

	public String getSalario() {
		return salario;
	}

	public void setSalario(String salario) {
		this.salario = salario;
	}

	public ContribuicaoSequenciaTO indice(String indice) {
		this.indice = indice;
		return this;
	}

	/**
	 * Get indice
	 * 
	 * @return indice
	 **/
	@ApiModelProperty(value = "")

	public String getIndice() {
		return indice;
	}

	public void setIndice(String indice) {
		this.indice = indice;
	}

	public ContribuicaoSequenciaTO salCor(String salCor) {
		this.salCor = salCor;
		return this;
	}

	/**
	 * Get salCor
	 * 
	 * @return salCor
	 **/
	@ApiModelProperty(value = "")

	public String getSalCor() {
		return salCor;
	}

	public void setSalCor(String salCor) {
		this.salCor = salCor;
	}

	public ContribuicaoSequenciaTO obs(String obs) {
		this.obs = obs;
		return this;
	}

	/**
	 * Get obs
	 * 
	 * @return obs
	 **/
	@ApiModelProperty(value = "")

	public String getObs() {
		return obs;
	}

	public void setObs(String obs) {
		this.obs = obs;
	}

	public ContribuicaoSequenciaTO carencia(String carencia) {
		this.carencia = carencia;
		return this;
	}

	/**
	 * Get carencia
	 * 
	 * @return carencia
	 **/
	@ApiModelProperty(value = "")

	public String getCarencia() {
		return carencia;
	}

	public void setCarencia(String carencia) {
		this.carencia = carencia;
	}

	public ContribuicaoSequenciaTO t1(String t1) {
		this.t1 = t1;
		return this;
	}

	/**
	 * Get t1
	 * 
	 * @return t1
	 **/
	@ApiModelProperty(value = "")

	public String getT1() {
		return t1;
	}

	public void setT1(String t1) {
		this.t1 = t1;
	}

	public ContribuicaoSequenciaTO t2(String t2) {
		this.t2 = t2;
		return this;
	}

	/**
	 * Get t2
	 * 
	 * @return t2
	 **/
	@ApiModelProperty(value = "")

	public String getT2() {
		return t2;
	}

	public void setT2(String t2) {
		this.t2 = t2;
	}

	public ContribuicaoSequenciaTO t3(String t3) {
		this.t3 = t3;
		return this;
	}

	/**
	 * Get t3
	 * 
	 * @return t3
	 **/
	@ApiModelProperty(value = "")

	public String getT3() {
		return t3;
	}

	public void setT3(String t3) {
		this.t3 = t3;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ContribuicaoSequenciaTO contribuicaoSequenciaTO = (ContribuicaoSequenciaTO) o;
		return Objects.equals(this.numSequencia, contribuicaoSequenciaTO.numSequencia)
				&& Objects.equals(this.data, contribuicaoSequenciaTO.data)
				&& Objects.equals(this.salario, contribuicaoSequenciaTO.salario)
				&& Objects.equals(this.indice, contribuicaoSequenciaTO.indice)
				&& Objects.equals(this.salCor, contribuicaoSequenciaTO.salCor)
				&& Objects.equals(this.obs, contribuicaoSequenciaTO.obs)
				&& Objects.equals(this.carencia, contribuicaoSequenciaTO.carencia)
				&& Objects.equals(this.t1, contribuicaoSequenciaTO.t1)
				&& Objects.equals(this.t2, contribuicaoSequenciaTO.t2)
				&& Objects.equals(this.t3, contribuicaoSequenciaTO.t3);
	}

	@Override
	public int hashCode() {
		return Objects.hash(numSequencia, data, salario, indice, salCor, obs, carencia, t1, t2, t3);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ContribuicaoSequenciaTO {\n");

		sb.append("    numSequencia: ").append(toIndentedString(numSequencia)).append("\n");
		sb.append("    data: ").append(toIndentedString(data)).append("\n");
		sb.append("    salario: ").append(toIndentedString(salario)).append("\n");
		sb.append("    indice: ").append(toIndentedString(indice)).append("\n");
		sb.append("    salCor: ").append(toIndentedString(salCor)).append("\n");
		sb.append("    obs: ").append(toIndentedString(obs)).append("\n");
		sb.append("    carencia: ").append(toIndentedString(carencia)).append("\n");
		sb.append("    t1: ").append(toIndentedString(t1)).append("\n");
		sb.append("    t2: ").append(toIndentedString(t2)).append("\n");
		sb.append("    t3: ").append(toIndentedString(t3)).append("\n");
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
