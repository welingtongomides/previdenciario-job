package br.jus.pdpj.previdenciario.models.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.PrePersist;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;


@Entity
@Table(name = PayloadRequisicao.TABLE_NAME, schema = "previdenciario")
public class PayloadRequisicao {


    public static final String TABLE_NAME = "payload_requisicao";


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
    @SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_"
            + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @NotNull
    @JoinColumn(name = "protocolo_dossie_id", referencedColumnName = "id")
    private ProtocoloDossie protocolo;

    //@Lob
    @Column(name = "payload", columnDefinition = "TEXT", nullable = false)
    private String payload;

    @NotNull
    @Column(name = "creation", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private Date creation;

    @PrePersist
    public void prePersist() {
        if (this.creation == null) {
            this.creation = new Date();
        }
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ProtocoloDossie getProtocolo() {
		return protocolo;
	}

	public void setProtocolo(ProtocoloDossie protocolo) {
		this.protocolo = protocolo;
	}

	public String getPayload() {
		return payload;
	}

	public void setPayload(String payload) {
		this.payload = payload;
	}

	public Date getCreation() {
		return creation;
	}

	public void setCreation(Date creation) {
		this.creation = creation;
	}
}
