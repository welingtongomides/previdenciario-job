package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import br.jus.pdpj.previdenciario.enums.AcordoEnum;
import br.jus.pdpj.previdenciario.enums.TransitadoEmJulgadoEnum;

/**
 * Sentença judicial
 */
@Entity
@Table(name = Sentenca.TABLE_NAME, schema = "previdenciario")
public class Sentenca implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "sentenca";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	private Long id;

	@Column(name = "transitadoEmJulgado")
	@Enumerated(EnumType.STRING)
	private TransitadoEmJulgadoEnum transitadoEmJulgado = null;

	@Column(name = "acordo")
	@Enumerated(EnumType.STRING)
	private AcordoEnum acordo = null;

	@Column(name = "dataInicioPrazo")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataInicioPrazo = null;

	@Column(name = "dataFinalPrazo")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	private Date dataFinalPrazo = null;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "processo_judicial_id", referencedColumnName = "id")
	private ProcessoJudicial processoJudicial;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ProcessoJudicial getProcessoJudicial() {
		return processoJudicial;
	}

	public void setProcessoJudicial(ProcessoJudicial processoJudicial) {
		this.processoJudicial = processoJudicial;
	}

	public Sentenca transitadoEmJulgado(TransitadoEmJulgadoEnum transitadoEmJulgado) {
		this.transitadoEmJulgado = transitadoEmJulgado;
		return this;
	}

	public TransitadoEmJulgadoEnum getTransitadoEmJulgado() {
		return transitadoEmJulgado;
	}

	public void setTransitadoEmJulgado(TransitadoEmJulgadoEnum transitadoEmJulgado) {
		this.transitadoEmJulgado = transitadoEmJulgado;
	}

	public Sentenca acordo(AcordoEnum acordo) {
		this.acordo = acordo;
		return this;
	}

	public AcordoEnum getAcordo() {
		return acordo;
	}

	public void setAcordo(AcordoEnum acordo) {
		this.acordo = acordo;
	}

	public Sentenca dataInicioPrazo(Date dataInicioPrazo) {
		this.dataInicioPrazo = dataInicioPrazo;
		return this;
	}

	public Date getDataInicioPrazo() {
		return dataInicioPrazo;
	}

	public void setDataInicioPrazo(Date dataInicioPrazo) {
		this.dataInicioPrazo = dataInicioPrazo;
	}

	public Sentenca dataFinalPrazo(Date dataFinalPrazo) {
		this.dataFinalPrazo = dataFinalPrazo;
		return this;
	}

	public Date getDataFinalPrazo() {
		return dataFinalPrazo;
	}

	public void setDataFinalPrazo(Date dataFinalPrazo) {
		this.dataFinalPrazo = dataFinalPrazo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Sentenca sentenca = (Sentenca) o;
		return Objects.equals(this.transitadoEmJulgado, sentenca.transitadoEmJulgado)
				&& Objects.equals(this.acordo, sentenca.acordo)
				&& Objects.equals(this.dataInicioPrazo, sentenca.dataInicioPrazo)
				&& Objects.equals(this.dataFinalPrazo, sentenca.dataFinalPrazo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(transitadoEmJulgado, acordo, dataInicioPrazo, dataFinalPrazo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Sentenca {\n");
		sb.append("    transitadoEmJulgado: ").append(toIndentedString(transitadoEmJulgado)).append("\n");
		sb.append("    acordo: ").append(toIndentedString(acordo)).append("\n");
		sb.append("    dataInicioPrazo: ").append(toIndentedString(dataInicioPrazo)).append("\n");
		sb.append("    dataFinalPrazo: ").append(toIndentedString(dataFinalPrazo)).append("\n");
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
