package br.gov.dataprev.centralservice.sub.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;

@XmlRootElement(name = "informacaoBeneficioTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class InformacaoBeneficioTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long nb;
	private String especie;
	private Short codigoEspecie;
	private String situacao;

	private String nomeTitular;
	private Long cpfTitular;
	private Long nitTitular;
	private String dtNascimentoTitular;
	private String estadoCivilTitular;
	private String grauInstrucaoTitular;
	private String sexoTitular;
	private String dtObitoTitular;

	private String nomeProcurador;
	private Long nitProcurador;
	private Long cpfProcurador;

	private String idUOAPSRequerimento;
	private String idUOGEXRequerimento;

	private String idUOAPSManutencao;
	private String idUOGEXManutencao;

	private String nomeSolicitante;
	private Long cpfSolicitante;
	private Long nitSolicitante;
	private String dtNascimentoSolicitante;
	private String estadoCivilSolicitante;
	private String grauInstrucaoSolicitante;
	private String sexoSolicitante;

	private String tipoSolicitanteBeneficio;

	private String dib;
	private String dcb;
	private String dataOcorrenciaAcao;
	private Double valorReajusteMesAtual;
	private Integer indicaDcaAtiva;
	private String dip;
	private String dca;
	private Integer conclusao;
	private Integer tipoMotivoSuspensao;
	private Integer tipoOrgaoObitoTitular;
	private String indicaIndeferido;
	private String dataLimite;
	private Integer erro;
	private String tipoIRRF;
	private Double indiceReajusteMediaSuperiorTeto;
	private Double indiceReajusteDez1998;
	private Double indiceReajusteJan2004;
	private Integer tratamento;
	private Double vlRmi;
	private Integer localTrabalho;
	private Integer motivoAcao;
	private String dtRenovSenha;
	private Integer qtTempoDias;
	private String ddb;

	public InformacaoBeneficioTO() {
		// Intencionalmente deixado em branco
	}

	public Long getNb() {
		return nb;
	}

	public void setNb(Long nb) {
		this.nb = nb;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public Short getCodigoEspecie() {
		return codigoEspecie;
	}

	public void setCodigoEspecie(Short codigoEspecie) {
		this.codigoEspecie = codigoEspecie;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public String getNomeTitular() {
		return nomeTitular;
	}

	public void setNomeTitular(String nomeTitular) {
		this.nomeTitular = nomeTitular;
	}

	public Long getCpfTitular() {
		return cpfTitular;
	}

	public void setCpfTitular(Long cpfTitular) {
		this.cpfTitular = cpfTitular;
	}

	public Long getNitTitular() {
		return nitTitular;
	}

	public void setNitTitular(Long nitTitular) {
		this.nitTitular = nitTitular;
	}

	public String getDtNascimentoTitular() {
		return dtNascimentoTitular;
	}

	public void setDtNascimentoTitular(String dtNascimentoTitular) {
		this.dtNascimentoTitular = dtNascimentoTitular;
	}

	public String getEstadoCivilTitular() {
		return estadoCivilTitular;
	}

	public void setEstadoCivilTitular(String estadoCivilTitular) {
		this.estadoCivilTitular = estadoCivilTitular;
	}

	public String getGrauInstrucaoTitular() {
		return grauInstrucaoTitular;
	}

	public void setGrauInstrucaoTitular(String grauInstrucaoTitular) {
		this.grauInstrucaoTitular = grauInstrucaoTitular;
	}

	public String getSexoTitular() {
		return sexoTitular;
	}

	public void setSexoTitular(String sexoTitular) {
		this.sexoTitular = sexoTitular;
	}

	public String getDtObitoTitular() {
		return dtObitoTitular;
	}

	public void setDtObitoTitular(String dataObitoTitular) {
		this.dtObitoTitular = dataObitoTitular;
	}

	public String getNomeProcurador() {
		return nomeProcurador;
	}

	public void setNomeProcurador(String nomeProcurador) {
		this.nomeProcurador = nomeProcurador;
	}

	public Long getNitProcurador() {
		return nitProcurador;
	}

	public void setNitProcurador(Long nitProcurador) {
		this.nitProcurador = nitProcurador;
	}

	public Long getCpfProcurador() {
		return cpfProcurador;
	}

	public void setCpfProcurador(Long cpfProcurador) {
		this.cpfProcurador = cpfProcurador;
	}

	public String getIdUOAPSRequerimento() {
		return idUOAPSRequerimento;
	}

	public void setIdUOAPSRequerimento(String idUOAPSRequerimento) {
		this.idUOAPSRequerimento = idUOAPSRequerimento;
	}

	public String getIdUOGEXRequerimento() {
		return idUOGEXRequerimento;
	}

	public void setIdUOGEXRequerimento(String idUOGEXRequerimento) {
		this.idUOGEXRequerimento = idUOGEXRequerimento;
	}

	public String getIdUOAPSManutencao() {
		return idUOAPSManutencao;
	}

	public void setIdUOAPSManutencao(String idUOAPSManutencao) {
		this.idUOAPSManutencao = idUOAPSManutencao;
	}

	public String getIdUOGEXManutencao() {
		return idUOGEXManutencao;
	}

	public void setIdUOGEXManutencao(String idUOGEXManutencao) {
		this.idUOGEXManutencao = idUOGEXManutencao;
	}

	public String getNomeSolicitante() {
		return nomeSolicitante;
	}

	public void setNomeSolicitante(String nomeSolicitante) {
		this.nomeSolicitante = nomeSolicitante;
	}

	public Long getCpfSolicitante() {
		return cpfSolicitante;
	}

	public void setCpfSolicitante(Long cpfSolicitante) {
		this.cpfSolicitante = cpfSolicitante;
	}

	public Long getNitSolicitante() {
		return nitSolicitante;
	}

	public void setNitSolicitante(Long nitSolicitante) {
		this.nitSolicitante = nitSolicitante;
	}

	public String getDtNascimentoSolicitante() {
		return dtNascimentoSolicitante;
	}

	public void setDtNascimentoSolicitante(String dtNascimentoSolicitante) {
		this.dtNascimentoSolicitante = dtNascimentoSolicitante;
	}

	public String getEstadoCivilSolicitante() {
		return estadoCivilSolicitante;
	}

	public void setEstadoCivilSolicitante(String estadoCivilSolicitante) {
		this.estadoCivilSolicitante = estadoCivilSolicitante;
	}

	public String getGrauInstrucaoSolicitante() {
		return grauInstrucaoSolicitante;
	}

	public void setGrauInstrucaoSolicitante(String grauInstrucaoSolicitante) {
		this.grauInstrucaoSolicitante = grauInstrucaoSolicitante;
	}

	public String getSexoSolicitante() {
		return sexoSolicitante;
	}

	public void setSexoSolicitante(String sexoSolicitante) {
		this.sexoSolicitante = sexoSolicitante;
	}

	public String getTipoSolicitanteBeneficio() {
		return tipoSolicitanteBeneficio;
	}

	public void setTipoSolicitanteBeneficio(String tipoSolicitanteBeneficio) {
		this.tipoSolicitanteBeneficio = tipoSolicitanteBeneficio;
	}

	public String getDib() {
		return dib;
	}

	public void setDib(String dib) {
		this.dib = dib;
	}

	public String getDcb() {
		return dcb;
	}

	public void setDcb(String dcb) {
		this.dcb = dcb;
	}

	public String getDataOcorrenciaAcao() {
		return dataOcorrenciaAcao;
	}

	public void setDataOcorrenciaAcao(String dataOcorrenciaAcao) {
		this.dataOcorrenciaAcao = dataOcorrenciaAcao;
	}

	public Double getValorReajusteMesAtual() {
		return valorReajusteMesAtual;
	}

	public void setValorReajusteMesAtual(Double valorReajusteMesAtual) {
		this.valorReajusteMesAtual = valorReajusteMesAtual;
	}

	public Integer getIndicaDcaAtiva() {
		return indicaDcaAtiva;
	}

	public void setIndicaDcaAtiva(Integer indicaDcaAtiva) {
		this.indicaDcaAtiva = indicaDcaAtiva;
	}

	public String getDip() {
		return dip;
	}

	public void setDip(String dip) {
		this.dip = dip;
	}

	public String getDca() {
		return dca;
	}

	public void setDca(String dca) {
		this.dca = dca;
	}

	public Integer getConclusao() {
		return conclusao;
	}

	public void setConclusao(Integer conclusao) {
		this.conclusao = conclusao;
	}

	public Integer getTipoMotivoSuspensao() {
		return tipoMotivoSuspensao;
	}

	public void setTipoMotivoSuspensao(Integer tipoMotivoSuspensao) {
		this.tipoMotivoSuspensao = tipoMotivoSuspensao;
	}

	public Integer getTipoOrgaoObitoTitular() {
		return tipoOrgaoObitoTitular;
	}

	public void setTipoOrgaoObitoTitular(Integer tipoOrgaoObitoTitular) {
		this.tipoOrgaoObitoTitular = tipoOrgaoObitoTitular;
	}

	public String getIndicaIndeferido() {
		return indicaIndeferido;
	}

	public void setIndicaIndeferido(String indicaIndeferido) {
		this.indicaIndeferido = indicaIndeferido;
	}

	public String getDataLimite() {
		return dataLimite;
	}

	public void setDataLimite(String dataLimite) {
		this.dataLimite = dataLimite;
	}

	public Integer getErro() {
		return erro;
	}

	public void setErro(Integer erro) {
		this.erro = erro;
	}

	public String getTipoIRRF() {
		return tipoIRRF;
	}

	public void setTipoIRRF(String tipoIRRF) {
		this.tipoIRRF = tipoIRRF;
	}

	public Double getIndiceReajusteMediaSuperiorTeto() {
		return indiceReajusteMediaSuperiorTeto;
	}

	public void setIndiceReajusteMediaSuperiorTeto(Double indiceReajusteMediaSuperiorTeto) {
		this.indiceReajusteMediaSuperiorTeto = indiceReajusteMediaSuperiorTeto;
	}

	public Double getIndiceReajusteDez1998() {
		return indiceReajusteDez1998;
	}

	public void setIndiceReajusteDez1998(Double indiceReajusteDez1998) {
		this.indiceReajusteDez1998 = indiceReajusteDez1998;
	}

	public Double getIndiceReajusteJan2004() {
		return indiceReajusteJan2004;
	}

	public void setIndiceReajusteJan2004(Double indiceReajusteJan2004) {
		this.indiceReajusteJan2004 = indiceReajusteJan2004;
	}

	public Integer getTratamento() {
		return tratamento;
	}

	public void setTratamento(Integer tratamento) {
		this.tratamento = tratamento;
	}

	public Double getVlRmi() {
		return vlRmi;
	}

	public void setVlRmi(Double vlRmi) {
		this.vlRmi = vlRmi;
	}

	public Integer getLocalTrabalho() {
		return localTrabalho;
	}

	public void setLocalTrabalho(Integer localTrabalho) {
		this.localTrabalho = localTrabalho;
	}

	public Integer getMotivoAcao() {
		return motivoAcao;
	}

	public void setMotivoAcao(Integer motivoAcao) {
		this.motivoAcao = motivoAcao;
	}

	public String getDtRenovSenha() {
		return dtRenovSenha;
	}

	public void setDtRenovSenha(String dtRenovSenha) {
		this.dtRenovSenha = dtRenovSenha;
	}

	public Integer getQtTempoDias() {
		return qtTempoDias;
	}

	public void setQtTempoDias(Integer qtTempoDias) {
		this.qtTempoDias = qtTempoDias;
	}

	public String getDdb() {
		return ddb;
	}

	public void setDdb(String ddb) {
		this.ddb = ddb;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((nb == null) ? 0 : nb.hashCode());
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
		InformacaoBeneficioTO other = (InformacaoBeneficioTO) obj;
		if (nb == null) {
			if (other.nb != null) {
				return false;
			}
		} else if (!nb.equals(other.nb)) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "InformacoesBeneficio [nb=" + nb + "]";
	}

}
