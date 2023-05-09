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
 * PeriodoBeneficioTO
 */
@Validated

public class PeriodoBeneficioTO extends DadosConsultaTO {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@JsonProperty("nomeBeneficio")
	private String nomeBeneficio = null;

	@JsonProperty("numeroBeneficio")
	private String numeroBeneficio = null;

	@JsonProperty("numeroDocumento")
	private Long numeroDocumento = null;

	@JsonProperty("situacaoBeneficio")
	private String situacaoBeneficio = null;

	@JsonProperty("especieBeneficio")
	private String especieBeneficio = null;

	@JsonProperty("listaRemuneracoesTO")
	@Valid
	private List<RemuneracaoTO> listaRemuneracoesTO = null;

	@JsonProperty("codigoBeneficio")
	private Integer codigoBeneficio = null;

	public PeriodoBeneficioTO nomeBeneficio(String nomeBeneficio) {
		this.nomeBeneficio = nomeBeneficio;
		return this;
	}

	/**
	 * Get nomeBeneficio
	 * 
	 * @return nomeBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getNomeBeneficio() {
		return nomeBeneficio;
	}

	public void setNomeBeneficio(String nomeBeneficio) {
		this.nomeBeneficio = nomeBeneficio;
	}

	public PeriodoBeneficioTO numeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
		return this;
	}

	/**
	 * Get numeroBeneficio
	 * 
	 * @return numeroBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroBeneficio() {
		return numeroBeneficio;
	}

	public void setNumeroBeneficio(String numeroBeneficio) {
		this.numeroBeneficio = numeroBeneficio;
	}

	public PeriodoBeneficioTO numeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
		return this;
	}

	/**
	 * Get numeroDocumento
	 * 
	 * @return numeroDocumento
	 **/
	@ApiModelProperty(value = "")

	public Long getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public PeriodoBeneficioTO situacaoBeneficio(String situacaoBeneficio) {
		this.situacaoBeneficio = situacaoBeneficio;
		return this;
	}

	/**
	 * Get situacaoBeneficio
	 * 
	 * @return situacaoBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getSituacaoBeneficio() {
		return situacaoBeneficio;
	}

	public void setSituacaoBeneficio(String situacaoBeneficio) {
		this.situacaoBeneficio = situacaoBeneficio;
	}

	public PeriodoBeneficioTO especieBeneficio(String especieBeneficio) {
		this.especieBeneficio = especieBeneficio;
		return this;
	}

	/**
	 * Get especieBeneficio
	 * 
	 * @return especieBeneficio
	 **/
	@ApiModelProperty(value = "")

	public String getEspecieBeneficio() {
		return especieBeneficio;
	}

	public void setEspecieBeneficio(String especieBeneficio) {
		this.especieBeneficio = especieBeneficio;
	}

	public PeriodoBeneficioTO listaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
		return this;
	}

	public PeriodoBeneficioTO addListaRemuneracoesTOItem(RemuneracaoTO listaRemuneracoesTOItem) {
		if (this.listaRemuneracoesTO == null) {
			this.listaRemuneracoesTO = new ArrayList<RemuneracaoTO>();
		}
		this.listaRemuneracoesTO.add(listaRemuneracoesTOItem);
		return this;
	}

	/**
	 * Get listaRemuneracoesTO
	 * 
	 * @return listaRemuneracoesTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<RemuneracaoTO> getListaRemuneracoesTO() {
		return listaRemuneracoesTO;
	}

	public void setListaRemuneracoesTO(List<RemuneracaoTO> listaRemuneracoesTO) {
		this.listaRemuneracoesTO = listaRemuneracoesTO;
	}

	public PeriodoBeneficioTO codigoBeneficio(Integer codigoBeneficio) {
		this.codigoBeneficio = codigoBeneficio;
		return this;
	}

	/**
	 * Get codigoBeneficio
	 * 
	 * @return codigoBeneficio
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoBeneficio() {
		return codigoBeneficio;
	}

	public void setCodigoBeneficio(Integer codigoBeneficio) {
		this.codigoBeneficio = codigoBeneficio;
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
