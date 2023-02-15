package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "periodoEstabelecimentoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class PeriodoEstabelecimentoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Date dataInicio;
	private Date dataFim;
	private EmpregadorTO estabelecimento;
	private List<RemuneracaoParcelaTO> listaRemuneracaoParcelaTO;
	private String tipoFonteInformacao;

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

	public EmpregadorTO getEstabelecimento() {
		return estabelecimento;
	}

	public void setEstabelecimento(EmpregadorTO estabelecimento) {
		this.estabelecimento = estabelecimento;
	}

	public List<RemuneracaoParcelaTO> getListaRemuneracaoParcelaTO() {
		return listaRemuneracaoParcelaTO;
	}

	public void setListaRemuneracaoParcelaTO(List<RemuneracaoParcelaTO> listaRemuneracaoParcelaTO) {
		this.listaRemuneracaoParcelaTO = listaRemuneracaoParcelaTO;
	}

	public String getTipoFonteInformacao() {
		return tipoFonteInformacao;
	}

	public void setTipoFonteInformacao(String tipoFonteInformacao) {
		this.tipoFonteInformacao = tipoFonteInformacao;
	}

}
