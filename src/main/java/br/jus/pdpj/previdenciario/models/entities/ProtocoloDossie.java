package br.jus.pdpj.previdenciario.models.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import br.jus.pdpj.previdenciario.enums.StatusDossieEnum;
import br.jus.pdpj.previdenciario.enums.TipoDossieEnum;
import br.jus.pdpj.previdenciario.models.ProtocoloTO;
import br.jus.pdpj.starter.base.BaseEntity;

@Entity
@Table(name = ProtocoloDossie.TABLE_NAME, schema = "previdenciario")
public class ProtocoloDossie extends BaseEntity<Long> implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "protocolo_dossie";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_"
			+ TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	@JsonIgnore
	@Column(name = "id")
	private Long id;

	@NotNull
	@Column(name = "active")
	@JsonIgnore
	private Boolean active;

	@NotNull
	@Column(name = "creation", nullable = false)
	private Date creation;

	@NotNull
	@Column(name = "xPdpjCpfUsuarioOperado", nullable = false)
	private String xPdpjCpfUsuarioOperado;

	@Column(name = "xPdpjCpfUsuarioAutenticado", nullable = true)
	private String xPdpjCpfUsuarioAutenticado;

	@Column(name = "protocolo")
	private String protocolo;

    @Column(name = "protocolo_dataprev")
    private String protocoloDataprev;

	@Column(name = "status_dossie")
	@Enumerated(EnumType.STRING)
	private StatusDossieEnum statusDossie;

//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
//	@Column(name = "data_solicitacao")
//	private Date dataSolicitacao;

	@Column(name = "tipo_dossie")
	private TipoDossieEnum tipoDossie;

	@Column(name = "parametro")
	private String parametro;

	@Column(name = "tipo_parametro")
	private String tipoParametro;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "pedido_dossie_id")
	@JsonBackReference
	private PedidoDossie pedidoDossie;

	public ProtocoloDossie() {
		super();
	}

	public ProtocoloDossie(ProtocoloTO protocoloTO) {
		this.protocolo = protocoloTO.getProtocolo();
		// this.dataSolicitacao = protocoloTO.getDataSolicitacao();
		this.tipoDossie = TipoDossieEnum.valueOf(protocoloTO.getTipoDossie());
		this.statusDossie = StatusDossieEnum.valueOf(protocoloTO.getStatusDossie());
		this.parametro = protocoloTO.getParametro();
		this.tipoParametro = protocoloTO.getTipoParametro();
	}

	public ProtocoloDossie(Long id, @NotNull Boolean active, @NotNull Date creation, String protocolo,
			StatusDossieEnum statusDossie, Date dataSolicitacao, TipoDossieEnum tipoDossie, String parametro,
			String tipoParametro, String xPdpjCpfUsuarioOperado) {
		super();
		this.id = id;
		this.active = active;
		this.creation = creation;
		this.protocolo = protocolo;
		this.statusDossie = statusDossie;
//		this.dataSolicitacao = dataSolicitacao;
		this.tipoDossie = tipoDossie;
		this.parametro = parametro;
		this.tipoParametro = tipoParametro;
		this.xPdpjCpfUsuarioOperado = xPdpjCpfUsuarioOperado;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Date getCreation() {
		return creation;
	}

	public void setCreation(Date creation) {
		this.creation = creation;
	}

	public String getProtocolo() {
		return protocolo;
	}

	public void setProtocolo(String protocolo) {
		this.protocolo = protocolo;
	}

    public String getProtocoloDataprev() { return protocoloDataprev;}

    public void setProtocoloDataprev(String protocoloDataprev) { this.protocoloDataprev = protocoloDataprev;}

    public StatusDossieEnum getStatusDossie() {
		return statusDossie;
	}

	public void setStatusDossie(StatusDossieEnum statusDossie) {
		this.statusDossie = statusDossie;
	}

//	public Date getDataSolicitacao() {
//		return dataSolicitacao;
//	}
//
//	public void setDataSolicitacao(Date dataSolicitacao) {
//		this.dataSolicitacao = dataSolicitacao;
//	}

	public TipoDossieEnum getTipoDossie() {
		return tipoDossie;
	}

	public void setTipoDossie(TipoDossieEnum tipoDossie) {
		this.tipoDossie = tipoDossie;
	}

	public String getParametro() {
		return parametro;
	}

	public void setParametro(String parametro) {
		this.parametro = parametro;
	}

	public String getTipoParametro() {
		return tipoParametro;
	}

	public void setTipoParametro(String tipoParametro) {
		this.tipoParametro = tipoParametro;
	}

	public PedidoDossie getPedidoDossie() {
		return pedidoDossie;
	}

	public void setPedidoDossie(PedidoDossie pedidoDossie) {
		this.pedidoDossie = pedidoDossie;
	}

	public String getxPdpjCpfUsuarioOperado() {
		return xPdpjCpfUsuarioOperado;
	}

	public void setxPdpjCpfUsuarioOperado(String xPdpjCpfUsuarioOperado) {
		this.xPdpjCpfUsuarioOperado = xPdpjCpfUsuarioOperado;
	}

	public String getxPdpjCpfUsuarioAutenticado() {
		return xPdpjCpfUsuarioAutenticado;
	}

	public void setxPdpjCpfUsuarioAutenticado(String xPdpjCpfUsuarioAutenticado) {
		this.xPdpjCpfUsuarioAutenticado = xPdpjCpfUsuarioAutenticado;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((active == null) ? 0 : active.hashCode());
		result = prime * result + ((creation == null) ? 0 : creation.hashCode());
		// result = prime * result + ((dataSolicitacao == null) ? 0 :
		// dataSolicitacao.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((parametro == null) ? 0 : parametro.hashCode());
		result = prime * result + ((protocolo == null) ? 0 : protocolo.hashCode());
		result = prime * result + ((statusDossie == null) ? 0 : statusDossie.hashCode());
		result = prime * result + ((tipoDossie == null) ? 0 : tipoDossie.hashCode());
		result = prime * result + ((tipoParametro == null) ? 0 : tipoParametro.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProtocoloDossie other = (ProtocoloDossie) obj;
		if (active == null) {
			if (other.active != null)
				return false;
		} else if (!active.equals(other.active))
			return false;
		if (creation == null) {
			if (other.creation != null)
				return false;
		} else if (!creation.equals(other.creation))
			return false;
//		if (dataSolicitacao == null) {
//			if (other.dataSolicitacao != null)
//				return false;
//		} else if (!dataSolicitacao.equals(other.dataSolicitacao))
//			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (parametro == null) {
			if (other.parametro != null)
				return false;
		} else if (!parametro.equals(other.parametro))
			return false;
		if (protocolo == null) {
			if (other.protocolo != null)
				return false;
		} else if (!protocolo.equals(other.protocolo))
			return false;
		if (statusDossie != other.statusDossie)
			return false;
		if (tipoDossie != other.tipoDossie)
			return false;
		if (tipoParametro == null) {
			if (other.tipoParametro != null)
				return false;
		} else if (!tipoParametro.equals(other.tipoParametro))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "ProtocoloDossie [id=" + id + ", active=" + active + ", creation=" + creation
				+ ", xPdpjCpfUsuarioOperado=" + xPdpjCpfUsuarioOperado + ", protocolo=" + protocolo + ", statusDossie="
				+ statusDossie + ", tipoDossie=" + tipoDossie + ", parametro=" + parametro + ", tipoParametro="
				+ tipoParametro + ", pedidoDossie=" + pedidoDossie + "]";
	}

}
