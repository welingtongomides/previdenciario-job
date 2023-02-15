package br.gov.dataprev.centralservice.concal.to;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * TO para o serviço de carta de concessão (CWS).
 * 
 * @author tiago.nonoai
 */
@XmlRootElement(name = "detalheConcalTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class DetalheConcalTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<AtividadeConcalTO> atividadesTO;
	private List<DependenteConcalTO> dependentesTO;
	private List<DescarteTO> descartes;
	private List<IndiceTO> indices;
	private Map<String, RegraTO> regras;
	private ComDescarteTO comDescarteTO;
	private SemDescarteTO semDescarteTO;
	private String qtDescartes;
	private String idade;

	// para espécie 42
	private Boolean possuiEC103;
	private Boolean possuiADQ;
	private boolean dirAdqProporcional;
	private Integer indiceAtividadeDireitoAdquirido;
	private Integer indiceAtividadeEC103;
	private String carenciaExigida;

	public String getTempoCumpridoAposDescartes() {
		if (getRegras() != null && !getRegras().isEmpty()) {
			for (Map.Entry<String, RegraTO> entry : getRegras().entrySet()) {
				if (entry.getValue().getTempoCumprido() != null && !entry.getValue().getTempoCumprido().isEmpty()) {
					return (!entry.getValue().getAnosTempoCumprido().equals("0")
							? entry.getValue().getAnosTempoCumprido() + formatarAno(entry)
							: "")
							+ (!entry.getValue().getMesesTempoCumprido().isEmpty()
									? " " + entry.getValue().getMesesTempoCumprido() + formatarMes(entry)
									: "")
							+ (!entry.getValue().getDiasTempoCumprido().equals("0")
									? " " + entry.getValue().getDiasTempoCumprido() + formatarDia(entry)
									: "");
				}
			}
		}
		return null;
	}

	private String formatarDia(Map.Entry<String, RegraTO> entry) {
		return entry.getValue().getDiasTempoCumprido().equals("1") ? " dia" : " dias";
	}

	private String formatarMes(Map.Entry<String, RegraTO> entry) {
		return entry.getValue().getMesesTempoCumprido().equals("1") ? " mês" : " meses";
	}

	private String formatarAno(Map.Entry<String, RegraTO> entry) {
		return entry.getValue().getAnosTempoCumprido().equals("1") ? " ano" : " anos";
	}

	public List<AtividadeConcalTO> getAtividadesTO() {
		return atividadesTO;
	}

	public void setAtividadesTO(List<AtividadeConcalTO> atividadesTO) {
		this.atividadesTO = atividadesTO;
	}

	public List<DependenteConcalTO> getDependentesTO() {
		return dependentesTO;
	}

	public void setDependentesTO(List<DependenteConcalTO> dependentesTO) {
		this.dependentesTO = dependentesTO;
	}

	public List<DescarteTO> getDescartes() {
		return descartes;
	}

	public void setDescartes(List<DescarteTO> descartes) {
		this.descartes = descartes;
	}

	public List<IndiceTO> getIndices() {
		return indices;
	}

	public void setIndices(List<IndiceTO> indices) {
		this.indices = indices;
	}

	public Map<String, RegraTO> getRegras() {
		return regras;
	}

	public void setRegras(Map<String, RegraTO> regras) {
		this.regras = regras;
	}

	public ComDescarteTO getComDescarteTO() {
		return comDescarteTO;
	}

	public void setComDescarteTO(ComDescarteTO comDescarteTO) {
		this.comDescarteTO = comDescarteTO;
	}

	public SemDescarteTO getSemDescarteTO() {
		return semDescarteTO;
	}

	public void setSemDescarteTO(SemDescarteTO semDescarteTO) {
		this.semDescarteTO = semDescarteTO;
	}

	public String getQtDescartes() {
		return qtDescartes;
	}

	public void setQtDescartes(String qtDescartes) {
		this.qtDescartes = qtDescartes;
	}

	public String getIdade() {
		return idade;
	}

	public void setIdade(String idade) {
		this.idade = idade;
	}

	public Boolean getPossuiEC103() {
		return possuiEC103;
	}

	public void setPossuiEC103(Boolean possuiTpCalculoEC103) {
		this.possuiEC103 = possuiTpCalculoEC103;
	}

	public Boolean getPossuiADQ() {
		return possuiADQ;
	}

	public void setPossuiADQ(Boolean possuiADQ) {
		this.possuiADQ = possuiADQ;
	}

	public Integer getIndiceAtividadeDireitoAdquirido() {
		return indiceAtividadeDireitoAdquirido;
	}

	public void setIndiceAtividadeDireitoAdquirido(Integer indiceAtividadeDireitoAdquirido) {
		this.indiceAtividadeDireitoAdquirido = indiceAtividadeDireitoAdquirido;
	}

	public Integer getIndiceAtividadeEC103() {
		return indiceAtividadeEC103;
	}

	public void setIndiceAtividadeEC103(Integer indiceAtividadeEC103) {
		this.indiceAtividadeEC103 = indiceAtividadeEC103;
	}

	public boolean getDirAdqProporcional() {
		return dirAdqProporcional;
	}

	public void setDirAdqProporcional(boolean dirAdqProporcional) {
		this.dirAdqProporcional = dirAdqProporcional;
	}

	public String getCarenciaExigida() {
		return carenciaExigida;
	}

	public void setCarenciaExigida(String carenciaExigida) {
		this.carenciaExigida = carenciaExigida;
	}

}
