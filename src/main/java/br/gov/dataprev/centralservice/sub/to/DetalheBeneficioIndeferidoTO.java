package br.gov.dataprev.centralservice.sub.to;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

// import br.gov.dataprev.centralservice.util.FormatUtils;

@XmlRootElement(name = "detalheBeneficioIndeferido")
@XmlAccessorType(XmlAccessType.FIELD)
public class DetalheBeneficioIndeferidoTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long nb;
	private String especie;
	private Short codigoEspecie;
	private String situacao;
	private String dataIndeferimento;
	private String motivoIndeferimento;
	private String motivoIndeferimento2;
	private String idUoAPSRequerimento;
	private String dataEntradaRequerimento;
	private String dataInicioDoenca;
	private String dataInicioIncapacidade;

	public DetalheBeneficioIndeferidoTO() {
		// Intencionalmente deixado em branco
	}

	public Long getNb() {
		return nb;
	}

	public String obterNbFormatado() {
		return null; // FormatUtils.getNbFormatado(this.nb);
	}

	public void setNb(Long nb) {
		this.nb = nb;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public Short getCodigoEspecie() {
		return codigoEspecie;
	}

	public void setCodigoEspecie(Short codigoEspecie) {
		this.codigoEspecie = codigoEspecie;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public String getDataIndeferimento() {
		return dataIndeferimento;
	}

	public void setDataIndeferimento(String dataIndeferimento) {
		this.dataIndeferimento = dataIndeferimento;
	}

	public String getMotivoIndeferimento() {
		return motivoIndeferimento;
	}

	public void setMotivoIndeferimento(String motivoIndeferimento) {
		this.motivoIndeferimento = motivoIndeferimento;
	}

	public String getMotivoIndeferimento2() {
		return motivoIndeferimento2;
	}

	public void setMotivoIndeferimento2(String motivoIndeferimento2) {
		this.motivoIndeferimento2 = motivoIndeferimento2;
	}

	public String getIdUoAPSRequerimento() {
		return this.idUoAPSRequerimento;
	}

	public void setIdUoAPSRequerimento(String idUoAPSRequerimento) {
		this.idUoAPSRequerimento = idUoAPSRequerimento;
	}

	public String getDataEntradaRequerimento() {
		return dataEntradaRequerimento;
	}

	public void setDataEntradaRequerimento(String dataEntradaRequerimento) {
		this.dataEntradaRequerimento = dataEntradaRequerimento;
	}

	public String getDataInicioDoenca() {
		return dataInicioDoenca;
	}

	public void setDataInicioDoenca(String dataInicioDoenca) {
		this.dataInicioDoenca = dataInicioDoenca;
	}

	public String getDataInicioIncapacidade() {
		return dataInicioIncapacidade;
	}

	public void setDataInicioIncapacidade(String dataInicioIncapacidade) {
		this.dataInicioIncapacidade = dataInicioIncapacidade;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((nb == null) ? 0 : nb.hashCode());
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
		if (getClass() != obj.getClass()) {
			return false;
		}
		DetalheBeneficioIndeferidoTO other = (DetalheBeneficioIndeferidoTO) obj;
		if (nb == null) {
			if (other.nb != null) {
				return false;
			}
		} else if (!nb.equals(other.nb)) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "DetalheBeneficioIndeferido [numero=" + nb + "]";
	}

}
