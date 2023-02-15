package br.jus.pdpj.previdenciario.models.entities.intimacaojudicial;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 * Titular do processo judicial
 */
@Entity
@Table(name = Titular.TABLE_NAME, schema = "previdenciario")
public class Titular implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String TABLE_NAME = "titular";

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_" + TABLE_NAME)
	@SequenceGenerator(name = "gen_" + TABLE_NAME, sequenceName = "sq_" + TABLE_NAME, schema = "previdenciario", allocationSize = 1)
	private Long id;

	@Column(name = "cpf")
	private String cpf = null;

	@Column(name = "cnpj")
	private String cnpj = null;

	@Column(name = "nome")
	private String nome = null;

	@Column(name = "nomeFantasia")
	private String nomeFantasia = null;

	@Column(name = "razaoSocial")
	private String razaoSocial = null;

	@Column(name = "endereco")
	private String endereco = null;

	@Column(name = "cep")
	private String cep = null;

	@Column(name = "codigoIbgeMunicipio")
	private Long codigoIbgeMunicipio = null;

	@Column(name = "municipio")
	private String municipio = null;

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

	public Titular cpf(String cpf) {
		this.cpf = cpf;
		return this;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Titular cnpj(String cnpj) {
		this.cnpj = cnpj;
		return this;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public Titular nome(String nome) {
		this.nome = nome;
		return this;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Titular nomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
		return this;
	}

	public String getNomeFantasia() {
		return nomeFantasia;
	}

	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public Titular razaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
		return this;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public Titular endereco(String endereco) {
		this.endereco = endereco;
		return this;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public Titular cep(String cep) {
		this.cep = cep;
		return this;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public Titular codigoIbgeMunicipio(Long codigoIbgeMunicipio) {
		this.codigoIbgeMunicipio = codigoIbgeMunicipio;
		return this;
	}

	public Long getCodigoIbgeMunicipio() {
		return codigoIbgeMunicipio;
	}

	public void setCodigoIbgeMunicipio(Long codigoIbgeMunicipio) {
		this.codigoIbgeMunicipio = codigoIbgeMunicipio;
	}

	public Titular municipio(String municipio) {
		this.municipio = municipio;
		return this;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Titular titular = (Titular) o;
		return Objects.equals(this.cpf, titular.cpf) && Objects.equals(this.cnpj, titular.cnpj)
				&& Objects.equals(this.nome, titular.nome) && Objects.equals(this.nomeFantasia, titular.nomeFantasia)
				&& Objects.equals(this.razaoSocial, titular.razaoSocial)
				&& Objects.equals(this.endereco, titular.endereco) && Objects.equals(this.cep, titular.cep)
				&& Objects.equals(this.codigoIbgeMunicipio, titular.codigoIbgeMunicipio)
				&& Objects.equals(this.municipio, titular.municipio);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cpf, cnpj, nome, nomeFantasia, razaoSocial, endereco, cep, codigoIbgeMunicipio, municipio);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Titular {\n");
		sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
		sb.append("    cnpj: ").append(toIndentedString(cnpj)).append("\n");
		sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
		sb.append("    nomeFantasia: ").append(toIndentedString(nomeFantasia)).append("\n");
		sb.append("    razaoSocial: ").append(toIndentedString(razaoSocial)).append("\n");
		sb.append("    endereco: ").append(toIndentedString(endereco)).append("\n");
		sb.append("    cep: ").append(toIndentedString(cep)).append("\n");
		sb.append("    codigoIbgeMunicipio: ").append(toIndentedString(codigoIbgeMunicipio)).append("\n");
		sb.append("    municipio: ").append(toIndentedString(municipio)).append("\n");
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
