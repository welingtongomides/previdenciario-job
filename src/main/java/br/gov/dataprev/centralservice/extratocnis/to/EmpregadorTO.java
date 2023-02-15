package br.gov.dataprev.centralservice.extratocnis.to;

import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.FormatUtils;

@XmlRootElement(name = "empregadorTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class EmpregadorTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private static final String INDETERMINADO = "Indeterminado";
	private static final String IGNORADO = "Ignorado";
	private static final String CPF = "CPF";
	private static final String CNPJ = "CNPJ";
	private static final String CEI = "CEI";
	private static final String CNPJ_RAIZ = "CNPJ_RAIZ"; // novo tipo de empregador
	private static final String CAEPF = "CAEPF";
	private static final String CNO = "CNO";

	private Long codigoEmpregador;
	private String tipoEmpregador;
	private String nomeEmpregador;
	private Date dataInicioAtividades;
	private Date dataEncerramentoAtividades;
	private String situacaoEmpresa;
	private String cnae;
	private Boolean mei;

	public EmpregadorTO() {
		// Intencionalmente deixado em branco
	}

	public Long getCodigoEmpregador() {
		return codigoEmpregador;
	}

	public void setCodigoEmpregador(Long codigoEmpregador) {
		this.codigoEmpregador = codigoEmpregador;
	}

	public String getTipoEmpregador() {
		return tipoEmpregador;
	}

	public void setTipoEmpregador(String tipoEmpregador) {
		this.tipoEmpregador = tipoEmpregador;
	}

	public String getNomeEmpregador() {
		return nomeEmpregador;
	}

	public void setNomeEmpregador(String nomeEmpregador) {
		this.nomeEmpregador = nomeEmpregador;
	}

	public Date getDataInicioAtividades() {
		return dataInicioAtividades;
	}

	public void setDataInicioAtividades(Date dataInicioAtividades) {
		this.dataInicioAtividades = dataInicioAtividades;
	}

	public Date getDataEncerramentoAtividades() {
		return dataEncerramentoAtividades;
	}

	public void setDataEncerramentoAtividades(Date dataEncerramentoAtividades) {
		this.dataEncerramentoAtividades = dataEncerramentoAtividades;
	}

	public String getSituacaoEmpresa() {
		return situacaoEmpresa;
	}

	public void setSituacaoEmpresa(String situacaoEmpresa) {
		this.situacaoEmpresa = situacaoEmpresa;
	}

	public String getCnae() {
		return cnae;
	}

	public void setCnae(String cnae) {
		this.cnae = cnae;
	}

	public Boolean getMei() {
		return mei;
	}

	public void setMei(Boolean mei) {
		this.mei = mei;
	}

	public String getCodigoEmpregadorFormatado() {
		if (getCodigoEmpregador() != null) {
			if (isEmpregadorCPF()) {
				return FormatUtils.getCpfFormatado(getCodigoEmpregador());
			}
			if (isEmpregadorCNPJ()) {
				return FormatUtils.getCnpjFormatado(getCodigoEmpregador());
			}
			if (isEmpregadorCNPJRaiz()) {
				return FormatUtils.getCnpjRaizFormatado(getCodigoEmpregador());
			}
			if (isEmpregadorCEI()) {
				return FormatUtils.getCeiFormatado(getCodigoEmpregador());
			}
			return getCodigoEmpregador().toString();
		}
		if (isEmpregadorIndeterminado()) {
			return INDETERMINADO;
		}
		if (isEmpregadorIgnorado()) {
			return IGNORADO;
		}
		return null;
	}

	public Boolean isEmpregadorCPF() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(CPF);
	}

	public Boolean isEmpregadorCNPJ() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(CNPJ);
	}

	public Boolean isEmpregadorCEI() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(CEI);
	}

	public Boolean isEmpregadorIndeterminado() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(INDETERMINADO);
	}

	public Boolean isEmpregadorIgnorado() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(IGNORADO);
	}

	public Boolean isEmpregadorCAEPF() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(CAEPF);
	}

	public Boolean isEmpregadorCNO() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(CNO);
	}

	public Boolean isEmpregadorCNPJRaiz() {
		return getTipoEmpregador() != null && getTipoEmpregador().equals(CNPJ_RAIZ);
	}

}
