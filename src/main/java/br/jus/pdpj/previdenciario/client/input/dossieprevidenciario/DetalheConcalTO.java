package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * DetalheConcalTO
 */
@Validated

public class DetalheConcalTO {
	@JsonProperty("atividadesTO")
	@Valid
	private List<AtividadeConcalTO> atividadesTO = null;

	@JsonProperty("dependentesTO")
	@Valid
	private List<DependenteConcalTO> dependentesTO = null;

	@JsonProperty("descartes")
	@Valid
	private List<DescarteTO> descartes = null;

	@JsonProperty("indices")
	@Valid
	private List<IndiceTO> indices = null;

	@JsonProperty("regras")
	@Valid
	private Map<String, RegraTO> regras = null;

	@JsonProperty("comDescarteTO")
	private ComDescarteTO comDescarteTO = null;

	@JsonProperty("semDescarteTO")
	private SemDescarteTO semDescarteTO = null;

	@JsonProperty("qtDescartes")
	private String qtDescartes = null;

	@JsonProperty("idade")
	private String idade = null;

	@JsonProperty("possuiEC103")
	private Boolean possuiEC103 = null;

	@JsonProperty("possuiADQ")
	private Boolean possuiADQ = null;

	@JsonProperty("dirAdqProporcional")
	private Boolean dirAdqProporcional = null;

	@JsonProperty("indiceAtividadeDireitoAdquirido")
	private Integer indiceAtividadeDireitoAdquirido = null;

	@JsonProperty("indiceAtividadeEC103")
	private Integer indiceAtividadeEC103 = null;

	@JsonProperty("carenciaExigida")
	private String carenciaExigida = null;

	@JsonProperty("tempoCumpridoAposDescartes")
	private String tempoCumpridoAposDescartes = null;

	public DetalheConcalTO atividadesTO(List<AtividadeConcalTO> atividadesTO) {
		this.atividadesTO = atividadesTO;
		return this;
	}

	public DetalheConcalTO addAtividadesTOItem(AtividadeConcalTO atividadesTOItem) {
		if (this.atividadesTO == null) {
			this.atividadesTO = new ArrayList<AtividadeConcalTO>();
		}
		this.atividadesTO.add(atividadesTOItem);
		return this;
	}

	/**
	 * Get atividadesTO
	 * 
	 * @return atividadesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<AtividadeConcalTO> getAtividadesTO() {
		return atividadesTO;
	}

	public void setAtividadesTO(List<AtividadeConcalTO> atividadesTO) {
		this.atividadesTO = atividadesTO;
	}

	public DetalheConcalTO dependentesTO(List<DependenteConcalTO> dependentesTO) {
		this.dependentesTO = dependentesTO;
		return this;
	}

	public DetalheConcalTO addDependentesTOItem(DependenteConcalTO dependentesTOItem) {
		if (this.dependentesTO == null) {
			this.dependentesTO = new ArrayList<DependenteConcalTO>();
		}
		this.dependentesTO.add(dependentesTOItem);
		return this;
	}

	/**
	 * Get dependentesTO
	 * 
	 * @return dependentesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<DependenteConcalTO> getDependentesTO() {
		return dependentesTO;
	}

	public void setDependentesTO(List<DependenteConcalTO> dependentesTO) {
		this.dependentesTO = dependentesTO;
	}

	public DetalheConcalTO descartes(List<DescarteTO> descartes) {
		this.descartes = descartes;
		return this;
	}

	public DetalheConcalTO addDescartesItem(DescarteTO descartesItem) {
		if (this.descartes == null) {
			this.descartes = new ArrayList<DescarteTO>();
		}
		this.descartes.add(descartesItem);
		return this;
	}

	/**
	 * Get descartes
	 * 
	 * @return descartes
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<DescarteTO> getDescartes() {
		return descartes;
	}

	public void setDescartes(List<DescarteTO> descartes) {
		this.descartes = descartes;
	}

	public DetalheConcalTO indices(List<IndiceTO> indices) {
		this.indices = indices;
		return this;
	}

	public DetalheConcalTO addIndicesItem(IndiceTO indicesItem) {
		if (this.indices == null) {
			this.indices = new ArrayList<IndiceTO>();
		}
		this.indices.add(indicesItem);
		return this;
	}

	/**
	 * Get indices
	 * 
	 * @return indices
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<IndiceTO> getIndices() {
		return indices;
	}

	public void setIndices(List<IndiceTO> indices) {
		this.indices = indices;
	}

	public DetalheConcalTO regras(Map<String, RegraTO> regras) {
		this.regras = regras;
		return this;
	}

	public DetalheConcalTO putRegrasItem(String key, RegraTO regrasItem) {
		if (this.regras == null) {
			this.regras = new HashMap<String, RegraTO>();
		}
		this.regras.put(key, regrasItem);
		return this;
	}

	/**
	 * Get regras
	 * 
	 * @return regras
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Map<String, RegraTO> getRegras() {
		return regras;
	}

	public void setRegras(Map<String, RegraTO> regras) {
		this.regras = regras;
	}

	public DetalheConcalTO comDescarteTO(ComDescarteTO comDescarteTO) {
		this.comDescarteTO = comDescarteTO;
		return this;
	}

	/**
	 * Get comDescarteTO
	 * 
	 * @return comDescarteTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ComDescarteTO getComDescarteTO() {
		return comDescarteTO;
	}

	public void setComDescarteTO(ComDescarteTO comDescarteTO) {
		this.comDescarteTO = comDescarteTO;
	}

	public DetalheConcalTO semDescarteTO(SemDescarteTO semDescarteTO) {
		this.semDescarteTO = semDescarteTO;
		return this;
	}

	/**
	 * Get semDescarteTO
	 * 
	 * @return semDescarteTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public SemDescarteTO getSemDescarteTO() {
		return semDescarteTO;
	}

	public void setSemDescarteTO(SemDescarteTO semDescarteTO) {
		this.semDescarteTO = semDescarteTO;
	}

	public DetalheConcalTO qtDescartes(String qtDescartes) {
		this.qtDescartes = qtDescartes;
		return this;
	}

	/**
	 * Get qtDescartes
	 * 
	 * @return qtDescartes
	 **/
	@ApiModelProperty(value = "")

	public String getQtDescartes() {
		return qtDescartes;
	}

	public void setQtDescartes(String qtDescartes) {
		this.qtDescartes = qtDescartes;
	}

	public DetalheConcalTO idade(String idade) {
		this.idade = idade;
		return this;
	}

	/**
	 * Get idade
	 * 
	 * @return idade
	 **/
	@ApiModelProperty(value = "")

	public String getIdade() {
		return idade;
	}

	public void setIdade(String idade) {
		this.idade = idade;
	}

	public DetalheConcalTO possuiEC103(Boolean possuiEC103) {
		this.possuiEC103 = possuiEC103;
		return this;
	}

	/**
	 * Get possuiEC103
	 * 
	 * @return possuiEC103
	 **/
	@ApiModelProperty(value = "")

	public Boolean isPossuiEC103() {
		return possuiEC103;
	}

	public void setPossuiEC103(Boolean possuiEC103) {
		this.possuiEC103 = possuiEC103;
	}
	
	public Boolean getPossuiEC103() {
		return possuiEC103;
	}

	public DetalheConcalTO possuiADQ(Boolean possuiADQ) {
		this.possuiADQ = possuiADQ;
		return this;
	}

	/**
	 * Get possuiADQ
	 * 
	 * @return possuiADQ
	 **/
	@ApiModelProperty(value = "")

	public Boolean isPossuiADQ() {
		return possuiADQ;
	}

	public void setPossuiADQ(Boolean possuiADQ) {
		this.possuiADQ = possuiADQ;
	}

	public Boolean getPossuiADQ() {
		return possuiADQ;
	}

	public DetalheConcalTO dirAdqProporcional(Boolean dirAdqProporcional) {
		this.dirAdqProporcional = dirAdqProporcional;
		return this;
	}

	/**
	 * Get dirAdqProporcional
	 * 
	 * @return dirAdqProporcional
	 **/
	@ApiModelProperty(value = "")

	public Boolean isDirAdqProporcional() {
		return dirAdqProporcional;
	}

	public void setDirAdqProporcional(Boolean dirAdqProporcional) {
		this.dirAdqProporcional = dirAdqProporcional;
	}
	
	public boolean getDirAdqProporcional() {
		return dirAdqProporcional;
	}

	public DetalheConcalTO indiceAtividadeDireitoAdquirido(Integer indiceAtividadeDireitoAdquirido) {
		this.indiceAtividadeDireitoAdquirido = indiceAtividadeDireitoAdquirido;
		return this;
	}

	/**
	 * Get indiceAtividadeDireitoAdquirido
	 * 
	 * @return indiceAtividadeDireitoAdquirido
	 **/
	@ApiModelProperty(value = "")

	public Integer getIndiceAtividadeDireitoAdquirido() {
		return indiceAtividadeDireitoAdquirido;
	}

	public void setIndiceAtividadeDireitoAdquirido(Integer indiceAtividadeDireitoAdquirido) {
		this.indiceAtividadeDireitoAdquirido = indiceAtividadeDireitoAdquirido;
	}

	public DetalheConcalTO indiceAtividadeEC103(Integer indiceAtividadeEC103) {
		this.indiceAtividadeEC103 = indiceAtividadeEC103;
		return this;
	}

	/**
	 * Get indiceAtividadeEC103
	 * 
	 * @return indiceAtividadeEC103
	 **/
	@ApiModelProperty(value = "")

	public Integer getIndiceAtividadeEC103() {
		return indiceAtividadeEC103;
	}

	public void setIndiceAtividadeEC103(Integer indiceAtividadeEC103) {
		this.indiceAtividadeEC103 = indiceAtividadeEC103;
	}

	public DetalheConcalTO carenciaExigida(String carenciaExigida) {
		this.carenciaExigida = carenciaExigida;
		return this;
	}

	/**
	 * Get carenciaExigida
	 * 
	 * @return carenciaExigida
	 **/
	@ApiModelProperty(value = "")

	public String getCarenciaExigida() {
		return carenciaExigida;
	}

	public void setCarenciaExigida(String carenciaExigida) {
		this.carenciaExigida = carenciaExigida;
	}

	public DetalheConcalTO tempoCumpridoAposDescartes(String tempoCumpridoAposDescartes) {
		this.tempoCumpridoAposDescartes = tempoCumpridoAposDescartes;
		return this;
	}

	/**
	 * Get tempoCumpridoAposDescartes
	 * 
	 * @return tempoCumpridoAposDescartes
	 **/
	@ApiModelProperty(value = "")

	public String getTempoCumpridoAposDescartes() {
		return tempoCumpridoAposDescartes;
	}

	public void setTempoCumpridoAposDescartes(String tempoCumpridoAposDescartes) {
		this.tempoCumpridoAposDescartes = tempoCumpridoAposDescartes;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		DetalheConcalTO detalheConcalTO = (DetalheConcalTO) o;
		return Objects.equals(this.atividadesTO, detalheConcalTO.atividadesTO)
				&& Objects.equals(this.dependentesTO, detalheConcalTO.dependentesTO)
				&& Objects.equals(this.descartes, detalheConcalTO.descartes)
				&& Objects.equals(this.indices, detalheConcalTO.indices)
				&& Objects.equals(this.regras, detalheConcalTO.regras)
				&& Objects.equals(this.comDescarteTO, detalheConcalTO.comDescarteTO)
				&& Objects.equals(this.semDescarteTO, detalheConcalTO.semDescarteTO)
				&& Objects.equals(this.qtDescartes, detalheConcalTO.qtDescartes)
				&& Objects.equals(this.idade, detalheConcalTO.idade)
				&& Objects.equals(this.possuiEC103, detalheConcalTO.possuiEC103)
				&& Objects.equals(this.possuiADQ, detalheConcalTO.possuiADQ)
				&& Objects.equals(this.dirAdqProporcional, detalheConcalTO.dirAdqProporcional)
				&& Objects.equals(this.indiceAtividadeDireitoAdquirido, detalheConcalTO.indiceAtividadeDireitoAdquirido)
				&& Objects.equals(this.indiceAtividadeEC103, detalheConcalTO.indiceAtividadeEC103)
				&& Objects.equals(this.carenciaExigida, detalheConcalTO.carenciaExigida)
				&& Objects.equals(this.tempoCumpridoAposDescartes, detalheConcalTO.tempoCumpridoAposDescartes);
	}

	@Override
	public int hashCode() {
		return Objects.hash(atividadesTO, dependentesTO, descartes, indices, regras, comDescarteTO, semDescarteTO,
				qtDescartes, idade, possuiEC103, possuiADQ, dirAdqProporcional, indiceAtividadeDireitoAdquirido,
				indiceAtividadeEC103, carenciaExigida, tempoCumpridoAposDescartes);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class DetalheConcalTO {\n");

		sb.append("    atividadesTO: ").append(toIndentedString(atividadesTO)).append("\n");
		sb.append("    dependentesTO: ").append(toIndentedString(dependentesTO)).append("\n");
		sb.append("    descartes: ").append(toIndentedString(descartes)).append("\n");
		sb.append("    indices: ").append(toIndentedString(indices)).append("\n");
		sb.append("    regras: ").append(toIndentedString(regras)).append("\n");
		sb.append("    comDescarteTO: ").append(toIndentedString(comDescarteTO)).append("\n");
		sb.append("    semDescarteTO: ").append(toIndentedString(semDescarteTO)).append("\n");
		sb.append("    qtDescartes: ").append(toIndentedString(qtDescartes)).append("\n");
		sb.append("    idade: ").append(toIndentedString(idade)).append("\n");
		sb.append("    possuiEC103: ").append(toIndentedString(possuiEC103)).append("\n");
		sb.append("    possuiADQ: ").append(toIndentedString(possuiADQ)).append("\n");
		sb.append("    dirAdqProporcional: ").append(toIndentedString(dirAdqProporcional)).append("\n");
		sb.append("    indiceAtividadeDireitoAdquirido: ").append(toIndentedString(indiceAtividadeDireitoAdquirido))
				.append("\n");
		sb.append("    indiceAtividadeEC103: ").append(toIndentedString(indiceAtividadeEC103)).append("\n");
		sb.append("    carenciaExigida: ").append(toIndentedString(carenciaExigida)).append("\n");
		sb.append("    tempoCumpridoAposDescartes: ").append(toIndentedString(tempoCumpridoAposDescartes)).append("\n");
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
