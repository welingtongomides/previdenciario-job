package br.gov.dataprev.centralservice.cnis.pf.to;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

@XmlRootElement(name = "cidadaoTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class CidadaoTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private String nome;
	private String nomeMae;
	private String dataNascimento;
	private String dataObito;
	private String nomeSocial;
	private Long cpf;
	// @SerializedName(value = "nit", alternate = { "nitPrevalente" })
	@JsonProperty(value = "nit")
	@JsonAlias(value = "nitPrevalente")
	private Long nit;
	private List<Long> elos;

	private List<String> identidades;

	public CidadaoTO() {
		// Intencionalmente deixado em branco
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}

	public String getNomeSocial() {
		return nomeSocial;
	}

	public void setNomeSocial(String nomeSocial) {
		this.nomeSocial = nomeSocial;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getDataObito() {
		return dataObito;
	}

	public void setDataObito(String dataObito) {
		this.dataObito = dataObito;
	}

	public Long getCpf() {
		return cpf;
	}

	public void setCpf(Long cpf) {
		this.cpf = cpf;
	}

	public Long getNitPrevalente() {
		return nit;
	}

	public void setNitPrevalente(Long nitPrevalente) {
		// para fins de compatibilidade
		this.nit = nitPrevalente;
	}

	public Long getNit() {
		return nit;
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	public List<Long> getElos() {
		if (elos == null) {
			return new ArrayList<Long>();
		}
		return elos;
	}

	public void setElos(List<Long> elos) {
		this.elos = elos;
	}

	public List<String> getIdentidades() {
		return identidades;
	}

	public void setIdentidades(List<String> identidades) {
		this.identidades = identidades;
	}
}
