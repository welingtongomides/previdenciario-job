package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@XmlRootElement(name = "especieBeneficioTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(Include.NON_NULL)
public class EspecieBeneficioTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Short codigo;
	private String nome;
	private Integer elementoContabil;
	private Integer centroCusto;
	private Integer prestacaoUnica;
	private String dataInicioValidade;
	private Integer tipo;
	private Integer mantidoSibe;
	private Integer ativa;
	private List<TratamentoTO> tratamentosTO;
	private Integer elegivelEmpConsignado;

	public Short getCodigo() {
		return this.codigo;
	}

	public void setCodigo(Short codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getElementoContabil() {
		return this.elementoContabil;
	}

	public void setElementoContabil(Integer elementoContabil) {
		this.elementoContabil = elementoContabil;
	}

	public Integer getCentroCusto() {
		return this.centroCusto;
	}

	public void setCentroCusto(Integer centroCusto) {
		this.centroCusto = centroCusto;
	}

	public boolean isPrestacaoUnica() {
		return Integer.valueOf(1).equals(this.prestacaoUnica);
	}

	public void setPrestacaoUnica(boolean prestacaoUnica) {
		this.prestacaoUnica = Integer.valueOf((prestacaoUnica) ? 1 : 0);
	}

	public String getDataInicioValidade() {
		return this.dataInicioValidade;
	}

	public void setDataInicioValidade(String dataInicioValidade) {
		this.dataInicioValidade = dataInicioValidade;
	}

	/*
	 * public TipoEspecieBeneficio getTipo() { return
	 * TipoEspecieBeneficio.obterPeloCodigo(this.tipo); } public void
	 * setTipo(TipoEspecieBeneficio tipo) { this.tipo = ((tipo == null) ? null :
	 * tipo.getCodigo()); }
	 */

	public Integer getTipo() {
		return this.tipo;
	}

	public void setTipo(Integer tipo) {
		this.tipo = tipo;
	}

	public void setMantidoSibe(boolean mantidoSibe) {
		this.mantidoSibe = Integer.valueOf((mantidoSibe) ? 1 : 0);
	}

	public boolean isMantidoSibe() {
		return Integer.valueOf(1).equals(this.mantidoSibe);
	}

	public List<TratamentoTO> getTratamentosTO() {
		return this.tratamentosTO;
	}

	public boolean isElegivelEmpConsignado() {
		return Integer.valueOf(1).equals(this.elegivelEmpConsignado);
	}

	public void setTratamentosTO(List<TratamentoTO> tratamentosTO) {
		this.tratamentosTO = tratamentosTO;
	}

	public void setElegivelEmpConsignado(boolean elegivelEmpConsignado) {
		this.elegivelEmpConsignado = Integer.valueOf((elegivelEmpConsignado) ? 1 : 0);
	}

	public boolean isAtiva() {
		return Integer.valueOf(1).equals(this.ativa);
	}

	public void setAtiva(boolean ativa) {
		this.ativa = Integer.valueOf((ativa) ? 1 : 0);
	}

	public boolean isAuxilioDoenca() {
		return ((this.codigo.shortValue() == 10) || (this.codigo.shortValue() == 13) || (this.codigo.shortValue() == 31)
				|| (this.codigo.shortValue() == 35) || (this.codigo.shortValue() == 50)
				|| (this.codigo.shortValue() == 91));
	}

	public boolean isExtinta() {
		return false;
	}

	public boolean isNaturezaIsenta() {
		return ((this.codigo.shortValue() == 31) || (this.codigo.shortValue() == 36) || (this.codigo.shortValue() == 56)
				|| (this.codigo.shortValue() == 58) || (this.codigo.shortValue() == 91)
				|| (this.codigo.shortValue() == 92) || (this.codigo.shortValue() == 94)
				|| (this.codigo.shortValue() == 95) || (this.codigo.shortValue() == 96));
	}

	@Override
	public String toString() {
		return "EspecieBeneficio (codigo = " + this.codigo + ", nome = " + this.nome + ")";
	}

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + ((this.codigo == null) ? 0 : this.codigo.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (super.getClass() != obj.getClass()) {
			return false;
		}
		EspecieBeneficioTO other = (EspecieBeneficioTO) obj;
		if (this.codigo == null) {
			if (other.codigo != null) {
				return false;
			}
		} else if (!this.codigo.equals(other.codigo)) {
			return false;
		}
		return true;
	}
}
