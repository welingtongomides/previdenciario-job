package br.jus.pdpj.previdenciario.models.pap;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Requerimento do processo administrativo previdênciário.
 */
@ApiModel(description = "Requerimento do processo administrativo previdênciário.")
@Validated
public class RequerimentoPap {

	@JsonProperty("cpfs")
	@Valid
	private List<String> cpfs = null;

	@JsonProperty("protocoloTarefa")
	private String protocoloTarefa = null;

	public RequerimentoPap cpfs(List<String> cpfs) {
		this.cpfs = cpfs;
		return this;
	}

	public RequerimentoPap addCpfsItem(String cpfsItem) {
		if (this.cpfs == null) {
			this.cpfs = new ArrayList<String>();
		}
		this.cpfs.add(cpfsItem);
		return this;
	}

	/**
	 * Lista de CPFs
	 * 
	 * @return cpfs
	 **/
	@ApiModelProperty(example = "[\"87195054004\",\"95515887034\",\"57738154004\"]", value = "Lista de CPFs")
	public List<String> getCpfs() {
		return cpfs;
	}

	public void setCpfs(List<String> cpfs) {
		this.cpfs = cpfs;
	}

	public RequerimentoPap protocoloTarefa(String protocoloTarefa) {
		this.protocoloTarefa = protocoloTarefa;
		return this;
	}

	/**
	 * Número do protocolo do processo administrativo(tarefa) do INSS.
	 * 
	 * @return protocoloTarefa
	 **/
	@ApiModelProperty(example = "1327217884", value = "Número do protocolo do processo administrativo(tarefa) do INSS.")
	public String getProtocoloTarefa() {
		return protocoloTarefa;
	}

	public void setProtocoloTarefa(String protocoloTarefa) {
		this.protocoloTarefa = protocoloTarefa;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		RequerimentoPap requerimentoPap = (RequerimentoPap) o;
		return Objects.equals(this.cpfs, requerimentoPap.cpfs)
				&& Objects.equals(this.protocoloTarefa, requerimentoPap.protocoloTarefa);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cpfs, protocoloTarefa);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RequerimentoPap {\n");
		sb.append("    cpfs: ").append(toIndentedString(cpfs)).append("\n");
		sb.append("    protocoloTarefa: ").append(toIndentedString(protocoloTarefa)).append("\n");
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
