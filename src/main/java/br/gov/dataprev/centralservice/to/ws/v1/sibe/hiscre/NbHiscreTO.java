package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import br.gov.dataprev.centralservice.to.ws.MensagemTO;

@XmlRootElement(name = "nbHiscreTO")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(Include.NON_NULL)
public class NbHiscreTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long nb;
	private UnidadeOrganicaINSSTO apsConcessao;
	private UnidadeOrganicaINSSTO apsManutencao;
	private Short especieBeneficio;
	private String nomeEspecieBeneficio;
	private MensagemTO mensagemTO;

	public Long getNb() {
		return nb;
	}

	public void setNb(Long nb) {
		this.nb = nb;
	}

	public UnidadeOrganicaINSSTO getApsConcessao() {
		return apsConcessao;
	}

	public void setApsConcessao(UnidadeOrganicaINSSTO apsConcessao) {
		this.apsConcessao = apsConcessao;
	}

	public UnidadeOrganicaINSSTO getApsManutencao() {
		return apsManutencao;
	}

	public void setApsManutencao(UnidadeOrganicaINSSTO apsManutencao) {
		this.apsManutencao = apsManutencao;
	}

	public Short getEspecieBeneficio() {
		return especieBeneficio;
	}

	public void setEspecieBeneficio(Short especieBeneficio) {
		this.especieBeneficio = especieBeneficio;
	}

	public String getNomeEspecieBeneficio() {
		return nomeEspecieBeneficio;
	}

	public void setNomeEspecieBeneficio(String nomeEspecieBeneficio) {
		this.nomeEspecieBeneficio = nomeEspecieBeneficio;
	}

	public String obterCodigoDescricaoEspecieBeneficio() {
		return (especieBeneficio != null ? especieBeneficio + " - " : "") + nomeEspecieBeneficio;
	}

	public String obterCodigoDescricaoApsConcessao() {
		return apsConcessao != null ? apsConcessao.toString() : "";
	}

	public String obterCodigoDescricaoApsManutencao() {
		return apsManutencao != null ? apsManutencao.toString() : "";
	}

	public MensagemTO getMensagemTO() {
		return mensagemTO;
	}

	public void setMensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
	}

}
