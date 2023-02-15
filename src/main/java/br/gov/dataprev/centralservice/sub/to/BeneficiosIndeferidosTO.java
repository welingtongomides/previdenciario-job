package br.gov.dataprev.centralservice.sub.to;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.FormatUtils;

@XmlRootElement(name = "beneficiosIndeferidosTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class BeneficiosIndeferidosTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;
	private String nomeCompleto;
	private String rg;
	private Long cpf;
	private String dataNascimento;

	private List<DetalheBeneficioIndeferidoTO> listaBeneficiosIndeferidos;

	public BeneficiosIndeferidosTO() {
		setListaBeneficiosIndeferidos(new ArrayList<DetalheBeneficioIndeferidoTO>());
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

	public Long getCpf() {
		return cpf;
	}

	public String obterCpfFormatado() {
		return (this.cpf != null ? FormatUtils.getCpfFormatado(this.cpf) : null);
	}

	public void setCpf(Long cpf) {
		this.cpf = cpf;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public List<DetalheBeneficioIndeferidoTO> getListaBeneficiosIndeferidos() {
		return listaBeneficiosIndeferidos;
	}

	public void setListaBeneficiosIndeferidos(List<DetalheBeneficioIndeferidoTO> listaBeneficiosIndeferidos) {
		this.listaBeneficiosIndeferidos = listaBeneficiosIndeferidos;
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
		BeneficiosIndeferidosTO other = (BeneficiosIndeferidosTO) obj;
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

}
