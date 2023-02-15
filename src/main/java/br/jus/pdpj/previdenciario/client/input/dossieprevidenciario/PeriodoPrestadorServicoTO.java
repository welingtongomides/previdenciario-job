package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * PeriodoPrestadorServicoTO
 */
@Validated

public class PeriodoPrestadorServicoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("empregadorTO")
	private EmpregadorTO empregadorTO = null;

	@JsonProperty("listaRemuneracoesOcupacoesTO")
	@Valid
	private List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO = null;

	public PeriodoPrestadorServicoTO empregadorTO(EmpregadorTO empregadorTO) {
		this.empregadorTO = empregadorTO;
		return this;
	}

	/**
	 * Get empregadorTO
	 * 
	 * @return empregadorTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public EmpregadorTO getEmpregadorTO() {
		return empregadorTO;
	}

	public void setEmpregadorTO(EmpregadorTO empregadorTO) {
		this.empregadorTO = empregadorTO;
	}

	public PeriodoPrestadorServicoTO listaRemuneracoesOcupacoesTO(
			List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO) {
		this.listaRemuneracoesOcupacoesTO = listaRemuneracoesOcupacoesTO;
		return this;
	}

	public PeriodoPrestadorServicoTO addListaRemuneracoesOcupacoesTOItem(
			RemuneracaoOcupacaoTO listaRemuneracoesOcupacoesTOItem) {
		if (this.listaRemuneracoesOcupacoesTO == null) {
			this.listaRemuneracoesOcupacoesTO = new ArrayList<RemuneracaoOcupacaoTO>();
		}
		this.listaRemuneracoesOcupacoesTO.add(listaRemuneracoesOcupacoesTOItem);
		return this;
	}

	/**
	 * Get listaRemuneracoesOcupacoesTO
	 * 
	 * @return listaRemuneracoesOcupacoesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<RemuneracaoOcupacaoTO> getListaRemuneracoesOcupacoesTO() {
		return listaRemuneracoesOcupacoesTO;
	}

	public void setListaRemuneracoesOcupacoesTO(List<RemuneracaoOcupacaoTO> listaRemuneracoesOcupacoesTO) {
		this.listaRemuneracoesOcupacoesTO = listaRemuneracoesOcupacoesTO;
	}

	public Boolean possuiRemuneracoesOcupacoes() {
		return getListaRemuneracoesOcupacoesTO() != null && !getListaRemuneracoesOcupacoesTO().isEmpty();
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		PeriodoPrestadorServicoTO periodoPrestadorServicoTO = (PeriodoPrestadorServicoTO) o;
		return Objects.equals(this.empregadorTO, periodoPrestadorServicoTO.empregadorTO) && Objects
				.equals(this.listaRemuneracoesOcupacoesTO, periodoPrestadorServicoTO.listaRemuneracoesOcupacoesTO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(empregadorTO, listaRemuneracoesOcupacoesTO);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PeriodoPrestadorServicoTO {\n");

		sb.append("    empregadorTO: ").append(toIndentedString(empregadorTO)).append("\n");
		sb.append("    listaRemuneracoesOcupacoesTO: ").append(toIndentedString(listaRemuneracoesOcupacoesTO))
				.append("\n");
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
