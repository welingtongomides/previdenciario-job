package br.gov.dataprev.centralservice.sub.to;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.to.ws.MensagemTO;

@XmlRootElement(name = "declaracaoBeneficio")
@XmlAccessorType(XmlAccessType.FIELD)
public class DeclaracaoBeneficio extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private String nomeCompleto;
	private String rg;
	private String cpfFormatado;
	private String dataNascimento;
	private List<DetalheBeneficio> listaBeneficios;
	private MensagemTO mensagemTO;

	public DeclaracaoBeneficio() {
		setListaBeneficios(new ArrayList<DetalheBeneficio>());
	}

	public String getNomeCompleto() {
		return nomeCompleto;
	}

	public void setNomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
	}

	public String getRg() {
		return rg;
	}

	public void setRg(String rg) {
		this.rg = rg;
	}

	public String getCpfFormatado() {
		return cpfFormatado;
	}

	public void setCpfFormatado(String cpfFormatado) {
		this.cpfFormatado = cpfFormatado;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public List<DetalheBeneficio> getListaBeneficios() {
		return listaBeneficios;
	}

	public void setListaBeneficios(List<DetalheBeneficio> listaBeneficios) {
		this.listaBeneficios = listaBeneficios;
	}

	public MensagemTO getMensagemTO() {
		return mensagemTO;
	}

	public void setMensagemTO(MensagemTO mensagemTO) {
		this.mensagemTO = mensagemTO;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((dataNascimento == null) ? 0 : dataNascimento.hashCode());
		result = prime * result + ((nomeCompleto == null) ? 0 : nomeCompleto.hashCode());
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
		DeclaracaoBeneficio other = (DeclaracaoBeneficio) obj;
		if (dataNascimento == null) {
			if (other.dataNascimento != null) {
				return false;
			}
		} else if (!dataNascimento.equals(other.dataNascimento)) {
			return false;
		}
		if (nomeCompleto == null) {
			if (other.nomeCompleto != null) {
				return false;
			}
		} else if (!nomeCompleto.equals(other.nomeCompleto)) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "DeclaracaoBeneficio [nomeCompleto=" + nomeCompleto + "]";
	}

}
