package br.gov.dataprev.centralservice.to.ws.v1.sibe.hiscre;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class ProcuradoriaTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String idProcuradoria;
	private int csCategoria;
	private String nmProcuradoria;
	private MunicipioTO municipio;
	private String nmLogradouro;
	private String teComplLogradouro;
	private String nmBairro;
	private int nuCEP;
	private int nuDDD;
	private String nuTelefone;
	private String nuFAX;
	private boolean inOficial;
	private boolean inLivro;
	private ProcuradoriaTO procuradoriaLivro;
	private ProcuradoriaTO procuradoriaEndereco;
	private ProcuradoriaTO procuradoriaGD;
	private String dtInicVali;

	@Override
	public int hashCode() {
		int prime = 31;
		int result = 1;
		result = prime * result + ((getIdProcuradoria() == null) ? 0 : getIdProcuradoria().hashCode());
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
		if (!(obj.getClass() == this.getClass())) {
			return false;
		}
		ProcuradoriaTO other = (ProcuradoriaTO) obj;
		if (getIdProcuradoria() == null) {
			if (other.getIdProcuradoria() != null) {
				return false;
			}
		} else if (!(getIdProcuradoria().equals(other.getIdProcuradoria()))) {
			return false;
		}
		return true;
	}

	public void setIdProcuradoria(String idProcuradoria) {
		this.idProcuradoria = idProcuradoria;
	}

	public String getIdProcuradoria() {
		return this.idProcuradoria;
	}

	public int getCsCategoria() {
		return this.csCategoria;
	}

	public void setCsCategoria(int categoria) {
		this.csCategoria = categoria;
	}

	public String getNmProcuradoria() {
		return this.nmProcuradoria;
	}

	public void setNmProcuradoria(String nome) {
		this.nmProcuradoria = nome;
	}

	public MunicipioTO getMunicipio() {
		return this.municipio;
	}

	public void setMunicipio(MunicipioTO municipio) {
		this.municipio = municipio;
	}

	public String getNmLogradouro() {
		return this.nmLogradouro;
	}

	public void setNmLogradouro(String logradouro) {
		this.nmLogradouro = logradouro;
	}

	public String getTeComplLogradouro() {
		return this.teComplLogradouro;
	}

	public void setTeComplLogradouro(String complemento) {
		this.teComplLogradouro = complemento;
	}

	public String getNmBairro() {
		return this.nmBairro;
	}

	public void setNmBairro(String nomeBairro) {
		this.nmBairro = nomeBairro;
	}

	public int getNuCEP() {
		return this.nuCEP;
	}

	public void setNuCEP(int cep) {
		this.nuCEP = cep;
	}

	public int getNuDDD() {
		return this.nuDDD;
	}

	public void setNuDDD(int ddd) {
		this.nuDDD = ddd;
	}

	public String getNuTelefone() {
		return this.nuTelefone;
	}

	public void setNuTelefone(String telefone) {
		this.nuTelefone = telefone;
	}

	public String getNuFAX() {
		return this.nuFAX;
	}

	public void setNuFAX(String fax) {
		this.nuFAX = fax;
	}

	public boolean isInOficial() {
		return this.inOficial;
	}

	public void setInOficial(boolean oficial) {
		this.inOficial = oficial;
	}

	public boolean isInLivro() {
		return this.inLivro;
	}

	public void setInLivro(boolean livro) {
		this.inLivro = livro;
	}

	public ProcuradoriaTO getProcuradoriaLivro() {
		return this.procuradoriaLivro;
	}

	public void setProcuradoriaLivro(ProcuradoriaTO procuradoriaLivro) {
		this.procuradoriaLivro = procuradoriaLivro;
	}

	public ProcuradoriaTO getProcuradoriaEndereco() {
		return this.procuradoriaEndereco;
	}

	public void setProcuradoriaEndereco(ProcuradoriaTO procuradoriaEndereco) {
		this.procuradoriaEndereco = procuradoriaEndereco;
	}

	public ProcuradoriaTO getProcuradoriaGD() {
		return this.procuradoriaGD;
	}

	public void setProcuradoriaGD(ProcuradoriaTO procuradoriaGrandesDevedores) {
		this.procuradoriaGD = procuradoriaGrandesDevedores;
	}

	public String getDtInicVali() {
		return this.dtInicVali;
	}

	public void setDtInicVali(String dataValidade) {
		this.dtInicVali = dataValidade;
	}
}
