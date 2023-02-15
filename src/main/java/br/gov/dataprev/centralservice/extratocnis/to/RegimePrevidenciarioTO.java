package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.extratocnis.enums.CsRegimePrevidenciario;
import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "regimePrevidenciarioTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RegimePrevidenciarioTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private CsRegimePrevidenciario csRegimePrevidenciario;
	private String descricao;
	private Date dataInicio;
	private Date dataFim;

	public RegimePrevidenciarioTO() {
		// Intencionalmente deixado em branco
	}

	public CsRegimePrevidenciario getCsRegimePrevidenciario() {
		return csRegimePrevidenciario;
	}

	public void setCsRegimePrevidenciario(CsRegimePrevidenciario csRegimePrevidenciario) {
		this.csRegimePrevidenciario = csRegimePrevidenciario;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataFim() {
		return dataFim;
	}

	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((csRegimePrevidenciario == null) ? 0 : csRegimePrevidenciario.hashCode());
		result = prime * result + ((dataFim == null) ? 0 : dataFim.hashCode());
		result = prime * result + ((dataInicio == null) ? 0 : dataInicio.hashCode());
		result = prime * result + ((descricao == null) ? 0 : descricao.hashCode());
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
		RegimePrevidenciarioTO other = (RegimePrevidenciarioTO) obj;
		if (dataInicio == null) {
			if (other.dataInicio != null) {
				return false;
			}
		} else if (!dataInicio.equals(other.dataInicio)) {
			return false;
		}
		return true;
	}

}
