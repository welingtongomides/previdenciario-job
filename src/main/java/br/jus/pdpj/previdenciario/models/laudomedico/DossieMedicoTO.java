package br.jus.pdpj.previdenciario.models.laudomedico;

import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * DossieMedicoTO
 */
@Validated
@Deprecated
public class DossieMedicoTO {
	@JsonProperty("laudos")
	private LaudoSabiTOS laudos = null;

	public DossieMedicoTO laudos(LaudoSabiTOS laudos) {
		this.laudos = laudos;
		return this;
	}

	/**
	 * Get laudos
	 * 
	 * @return laudos
	 **/
	@ApiModelProperty(value =  "")

	@Valid

	public LaudoSabiTOS getLaudos() {
		return laudos;
	}

	public void setLaudos(LaudoSabiTOS laudos) {
		this.laudos = laudos;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		DossieMedicoTO dossieMedicoTO = (DossieMedicoTO) o;
		return Objects.equals(this.laudos, dossieMedicoTO.laudos);
	}

	@Override
	public int hashCode() {
		return Objects.hash(laudos);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DossieMedicoTO {\n");

		sb.append("    laudos: ").append(toIndentedString(laudos)).append("\n");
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
