package br.jus.pdpj.previdenciario.client.input.dossiemedico;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;

/**
 * LaudoSabiTO
 */
@Validated

public class LaudoSabiTO {

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtRealizExame")
	private Date dtRealizExame = null;

	@JsonProperty("cdRequerimento")
	private Long cdRequerimento = null;

	@JsonProperty("cdBeneficio")
	private Long cdBeneficio = null;

	@JsonProperty("cdLaudo")
	private Long cdLaudo = null;

	@JsonProperty("cdOrdem")
	private Long cdOrdem = null;

	@JsonProperty("cdProtocolo")
	private String cdProtocolo = null;

	@JsonProperty("dsProtocolo")
	private String dsProtocolo = null;

	@JsonProperty("dsHistoria")
	private String dsHistoria = null;

	@JsonProperty("dsExameFisico")
	private String dsExameFisico = null;

	@JsonProperty("dsConsideracoes")
	private String dsConsideracoes = null;

	@JsonProperty("dsJustNTEP")
	private String dsJustNTEP = null;

	@JsonProperty("dsResultadoIncapacidade")
	private String dsResultadoIncapacidade = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtInicioDoencaDID")
	private Date dtInicioDoencaDID = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtInicioIncapacidadeDII")
	private Date dtInicioIncapacidadeDII = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dtCessacaoBeneficio")
	private Date dtCessacaoBeneficio = null;

	@JsonProperty("dsAcidenteTrabalho")
	private String dsAcidenteTrabalho = null;

	@JsonProperty("dsInvalidez")
	private String dsInvalidez = null;

	@JsonProperty("dsIsencaoCarencia")
	private String dsIsencaoCarencia = null;

	@JsonProperty("dsAuxilioAcidente")
	private String dsAuxilioAcidente = null;

	@JsonProperty("dsRP")
	private String dsRP = null;
	
	@JsonProperty("cdCadMed")
	private Long cdCadMed = null;

	@JsonProperty("requerimentoSABITO")
	private RequerimentoSABITO requerimentoSABITO = null;

	@JsonProperty("medicoSABITO")
	private MedicoSabiTO medicoSABITO = null;

	@JsonProperty("origemCadastro")
	private Integer origemCadastro = null;

	public LaudoSabiTO dtRealizExame(Date dtRealizExame) {
		this.dtRealizExame = dtRealizExame;
		return this;
	}

	/**
	 * Get dtRealizExame
	 * 
	 * @return dtRealizExame
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Date getDtRealizExame() {
		return dtRealizExame;
	}

	public void setDtRealizExame(Date dtRealizExame) {
		this.dtRealizExame = dtRealizExame;
	}

	public LaudoSabiTO cdRequerimento(Long cdRequerimento) {
		this.cdRequerimento = cdRequerimento;
		return this;
	}

	/**
	 * Get cdRequerimento
	 * 
	 * @return cdRequerimento
	 **/
	@ApiModelProperty(value = "")
	public Long getCdRequerimento() {
		return cdRequerimento;
	}

	public void setCdRequerimento(Long cdRequerimento) {
		this.cdRequerimento = cdRequerimento;
	}

	public LaudoSabiTO cdBeneficio(Long cdBeneficio) {
		this.cdBeneficio = cdBeneficio;
		return this;
	}

	/**
	 * Get cdBeneficio
	 * 
	 * @return cdBeneficio
	 **/
	@ApiModelProperty(value = "")
	public Long getCdBeneficio() {
		return cdBeneficio;
	}

	public void setCdBeneficio(Long cdBeneficio) {
		this.cdBeneficio = cdBeneficio;
	}

	public LaudoSabiTO cdLaudo(Long cdLaudo) {
		this.cdLaudo = cdLaudo;
		return this;
	}

	/**
	 * Get cdLaudo
	 * 
	 * @return cdLaudo
	 **/
	@ApiModelProperty(value = "")
	public Long getCdLaudo() {
		return cdLaudo;
	}

	public void setCdLaudo(Long cdLaudo) {
		this.cdLaudo = cdLaudo;
	}

	public LaudoSabiTO cdOrdem(Long cdOrdem) {
		this.cdOrdem = cdOrdem;
		return this;
	}

	/**
	 * Get cdOrdem
	 * 
	 * @return cdOrdem
	 **/
	@ApiModelProperty(value = "")
	public Long getCdOrdem() {
		return cdOrdem;
	}

	public void setCdOrdem(Long cdOrdem) {
		this.cdOrdem = cdOrdem;
	}

	public LaudoSabiTO cdProtocolo(String cdProtocolo) {
		this.cdProtocolo = cdProtocolo;
		return this;
	}

	/**
	 * Get cdProtocolo
	 * 
	 * @return cdProtocolo
	 **/
	@ApiModelProperty(value = "")
	public String getCdProtocolo() {
		return cdProtocolo;
	}

	public void setCdProtocolo(String cdProtocolo) {
		this.cdProtocolo = cdProtocolo;
	}

	public LaudoSabiTO dsProtocolo(String dsProtocolo) {
		this.dsProtocolo = dsProtocolo;
		return this;
	}

	/**
	 * Get dsProtocolo
	 * 
	 * @return dsProtocolo
	 **/
	@ApiModelProperty(value = "")
	public String getDsProtocolo() {
		return dsProtocolo;
	}

	public void setDsProtocolo(String dsProtocolo) {
		this.dsProtocolo = dsProtocolo;
	}

	public LaudoSabiTO dsHistoria(String dsHistoria) {
		this.dsHistoria = dsHistoria;
		return this;
	}

	/**
	 * Get dsHistoria
	 * 
	 * @return dsHistoria
	 **/
	@ApiModelProperty(value = "")
	public String getDsHistoria() {
		return dsHistoria;
	}

	public void setDsHistoria(String dsHistoria) {
		this.dsHistoria = dsHistoria;
	}

	public LaudoSabiTO dsExameFisico(String dsExameFisico) {
		this.dsExameFisico = dsExameFisico;
		return this;
	}

	/**
	 * Get dsExameFisico
	 * 
	 * @return dsExameFisico
	 **/
	@ApiModelProperty(value = "")
	public String getDsExameFisico() {
		return dsExameFisico;
	}

	public void setDsExameFisico(String dsExameFisico) {
		this.dsExameFisico = dsExameFisico;
	}

	public LaudoSabiTO dsConsideracoes(String dsConsideracoes) {
		this.dsConsideracoes = dsConsideracoes;
		return this;
	}

	/**
	 * Get dsConsideracoes
	 * 
	 * @return dsConsideracoes
	 **/
	@ApiModelProperty(value = "")
	public String getDsConsideracoes() {
		return dsConsideracoes;
	}

	public void setDsConsideracoes(String dsConsideracoes) {
		this.dsConsideracoes = dsConsideracoes;
	}

	public LaudoSabiTO dsJustNTEP(String dsJustNTEP) {
		this.dsJustNTEP = dsJustNTEP;
		return this;
	}

	/**
	 * Get dsJustNTEP
	 * 
	 * @return dsJustNTEP
	 **/
	@ApiModelProperty(value = "")
	public String getDsJustNTEP() {
		return dsJustNTEP;
	}

	public void setDsJustNTEP(String dsJustNTEP) {
		this.dsJustNTEP = dsJustNTEP;
	}

	public LaudoSabiTO dsResultadoIncapacidade(String dsResultadoIncapacidade) {
		this.dsResultadoIncapacidade = dsResultadoIncapacidade;
		return this;
	}

	/**
	 * Get dsResultadoIncapacidade
	 * 
	 * @return dsResultadoIncapacidade
	 **/
	@ApiModelProperty(value = "")
	public String getDsResultadoIncapacidade() {
		return dsResultadoIncapacidade;
	}

	public void setDsResultadoIncapacidade(String dsResultadoIncapacidade) {
		this.dsResultadoIncapacidade = dsResultadoIncapacidade;
	}

	public LaudoSabiTO dtInicioDoencaDID(Date dtInicioDoencaDID) {
		this.dtInicioDoencaDID = dtInicioDoencaDID;
		return this;
	}

	/**
	 * Get dtInicioDoencaDID
	 * 
	 * @return dtInicioDoencaDID
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Date getDtInicioDoencaDID() {
		return dtInicioDoencaDID;
	}

	public void setDtInicioDoencaDID(Date dtInicioDoencaDID) {
		this.dtInicioDoencaDID = dtInicioDoencaDID;
	}

	public LaudoSabiTO dtInicioIncapacidadeDII(Date dtInicioIncapacidadeDII) {
		this.dtInicioIncapacidadeDII = dtInicioIncapacidadeDII;
		return this;
	}

	/**
	 * Get dtInicioIncapacidadeDII
	 * 
	 * @return dtInicioIncapacidadeDII
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Date getDtInicioIncapacidadeDII() {
		return dtInicioIncapacidadeDII;
	}

	public void setDtInicioIncapacidadeDII(Date dtInicioIncapacidadeDII) {
		this.dtInicioIncapacidadeDII = dtInicioIncapacidadeDII;
	}

	public LaudoSabiTO dtCessacaoBeneficio(Date dtCessacaoBeneficio) {
		this.dtCessacaoBeneficio = dtCessacaoBeneficio;
		return this;
	}

	/**
	 * Get dtCessacaoBeneficio
	 * 
	 * @return dtCessacaoBeneficio
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Date getDtCessacaoBeneficio() {
		return dtCessacaoBeneficio;
	}

	public void setDtCessacaoBeneficio(Date dtCessacaoBeneficio) {
		this.dtCessacaoBeneficio = dtCessacaoBeneficio;
	}

	public LaudoSabiTO dsAcidenteTrabalho(String dsAcidenteTrabalho) {
		this.dsAcidenteTrabalho = dsAcidenteTrabalho;
		return this;
	}

	/**
	 * Get dsAcidenteTrabalho
	 * 
	 * @return dsAcidenteTrabalho
	 **/
	@ApiModelProperty(value = "")
	public String getDsAcidenteTrabalho() {
		return dsAcidenteTrabalho;
	}

	public void setDsAcidenteTrabalho(String dsAcidenteTrabalho) {
		this.dsAcidenteTrabalho = dsAcidenteTrabalho;
	}

	public LaudoSabiTO dsInvalidez(String dsInvalidez) {
		this.dsInvalidez = dsInvalidez;
		return this;
	}

	/**
	 * Get dsInvalidez
	 * 
	 * @return dsInvalidez
	 **/
	@ApiModelProperty(value = "")
	public String getDsInvalidez() {
		return dsInvalidez;
	}

	public void setDsInvalidez(String dsInvalidez) {
		this.dsInvalidez = dsInvalidez;
	}

	public LaudoSabiTO dsIsencaoCarencia(String dsIsencaoCarencia) {
		this.dsIsencaoCarencia = dsIsencaoCarencia;
		return this;
	}

	/**
	 * Get dsIsencaoCarencia
	 * 
	 * @return dsIsencaoCarencia
	 **/
	@ApiModelProperty(value = "")
	public String getDsIsencaoCarencia() {
		return dsIsencaoCarencia;
	}

	public void setDsIsencaoCarencia(String dsIsencaoCarencia) {
		this.dsIsencaoCarencia = dsIsencaoCarencia;
	}

	public LaudoSabiTO dsAuxilioAcidente(String dsAuxilioAcidente) {
		this.dsAuxilioAcidente = dsAuxilioAcidente;
		return this;
	}

	/**
	 * Get dsAuxilioAcidente
	 * 
	 * @return dsAuxilioAcidente
	 **/
	@ApiModelProperty(value = "")
	public String getDsAuxilioAcidente() {
		return dsAuxilioAcidente;
	}

	public void setDsAuxilioAcidente(String dsAuxilioAcidente) {
		this.dsAuxilioAcidente = dsAuxilioAcidente;
	}

	public LaudoSabiTO dsRP(String dsRP) {
		this.dsRP = dsRP;
		return this;
	}

	/**
	 * Get dsRP
	 * 
	 * @return dsRP
	 **/
	@ApiModelProperty(value = "")
	public String getDsRP() {
		return dsRP;
	}

	public void setDsRP(String dsRP) {
		this.dsRP = dsRP;
	}

	public LaudoSabiTO requerimentoSABITO(RequerimentoSABITO requerimentoSABITO) {
		this.requerimentoSABITO = requerimentoSABITO;
		return this;
	}

	/**
	 * Get requerimentoSABITO
	 * 
	 * @return requerimentoSABITO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public RequerimentoSABITO getRequerimentoSABITO() {
		return requerimentoSABITO;
	}

	public void setRequerimentoSABITO(RequerimentoSABITO requerimentoSABITO) {
		this.requerimentoSABITO = requerimentoSABITO;
	}

	public LaudoSabiTO medicoSABITO(MedicoSabiTO medicoSABITO) {
		this.medicoSABITO = medicoSABITO;
		return this;
	}

	/**
	 * Get medicoSABITO
	 * 
	 * @return medicoSABITO
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public MedicoSabiTO getMedicoSABITO() {
		return medicoSABITO;
	}

	public void setMedicoSABITO(MedicoSabiTO medicoSABITO) {
		this.medicoSABITO = medicoSABITO;
	}

	public LaudoSabiTO origemCadastro(Integer origemCadastro) {
		this.origemCadastro = origemCadastro;
		return this;
	}

	/**
	 * Get origemCadastro
	 * 
	 * @return origemCadastro
	 **/
	@ApiModelProperty(value = "")
	public Integer getOrigemCadastro() {
		return origemCadastro;
	}

	public void setOrigemCadastro(Integer origemCadastro) {
		this.origemCadastro = origemCadastro;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		LaudoSabiTO laudoSabiTO = (LaudoSabiTO) o;
		return Objects.equals(this.dtRealizExame, laudoSabiTO.dtRealizExame)
				&& Objects.equals(this.cdRequerimento, laudoSabiTO.cdRequerimento)
				&& Objects.equals(this.cdBeneficio, laudoSabiTO.cdBeneficio)
				&& Objects.equals(this.cdLaudo, laudoSabiTO.cdLaudo)
				&& Objects.equals(this.cdOrdem, laudoSabiTO.cdOrdem)
				&& Objects.equals(this.cdProtocolo, laudoSabiTO.cdProtocolo)
				&& Objects.equals(this.dsProtocolo, laudoSabiTO.dsProtocolo)
				&& Objects.equals(this.dsHistoria, laudoSabiTO.dsHistoria)
				&& Objects.equals(this.dsExameFisico, laudoSabiTO.dsExameFisico)
				&& Objects.equals(this.dsConsideracoes, laudoSabiTO.dsConsideracoes)
				&& Objects.equals(this.dsJustNTEP, laudoSabiTO.dsJustNTEP)
				&& Objects.equals(this.dsResultadoIncapacidade, laudoSabiTO.dsResultadoIncapacidade)
				&& Objects.equals(this.dtInicioDoencaDID, laudoSabiTO.dtInicioDoencaDID)
				&& Objects.equals(this.dtInicioIncapacidadeDII, laudoSabiTO.dtInicioIncapacidadeDII)
				&& Objects.equals(this.dtCessacaoBeneficio, laudoSabiTO.dtCessacaoBeneficio)
				&& Objects.equals(this.dsAcidenteTrabalho, laudoSabiTO.dsAcidenteTrabalho)
				&& Objects.equals(this.dsInvalidez, laudoSabiTO.dsInvalidez)
				&& Objects.equals(this.dsIsencaoCarencia, laudoSabiTO.dsIsencaoCarencia)
				&& Objects.equals(this.dsAuxilioAcidente, laudoSabiTO.dsAuxilioAcidente)
				&& Objects.equals(this.dsRP, laudoSabiTO.dsRP)
				&& Objects.equals(this.requerimentoSABITO, laudoSabiTO.requerimentoSABITO)
				&& Objects.equals(this.medicoSABITO, laudoSabiTO.medicoSABITO)
				&& Objects.equals(this.origemCadastro, laudoSabiTO.origemCadastro);
	}

	@Override
	public int hashCode() {
		return Objects.hash(dtRealizExame, cdRequerimento, cdBeneficio, cdLaudo, cdOrdem, cdProtocolo, dsProtocolo,
				dsHistoria, dsExameFisico, dsConsideracoes, dsJustNTEP, dsResultadoIncapacidade, dtInicioDoencaDID,
				dtInicioIncapacidadeDII, dtCessacaoBeneficio, dsAcidenteTrabalho, dsInvalidez, dsIsencaoCarencia,
				dsAuxilioAcidente, dsRP, requerimentoSABITO, medicoSABITO, origemCadastro);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class LaudoSabiTO {\n");

		sb.append("    dtRealizExame: ").append(toIndentedString(dtRealizExame)).append("\n");
		sb.append("    cdRequerimento: ").append(toIndentedString(cdRequerimento)).append("\n");
		sb.append("    cdBeneficio: ").append(toIndentedString(cdBeneficio)).append("\n");
		sb.append("    cdLaudo: ").append(toIndentedString(cdLaudo)).append("\n");
		sb.append("    cdOrdem: ").append(toIndentedString(cdOrdem)).append("\n");
		sb.append("    cdProtocolo: ").append(toIndentedString(cdProtocolo)).append("\n");
		sb.append("    dsProtocolo: ").append(toIndentedString(dsProtocolo)).append("\n");
		sb.append("    dsHistoria: ").append(toIndentedString(dsHistoria)).append("\n");
		sb.append("    dsExameFisico: ").append(toIndentedString(dsExameFisico)).append("\n");
		sb.append("    dsConsideracoes: ").append(toIndentedString(dsConsideracoes)).append("\n");
		sb.append("    dsJustNTEP: ").append(toIndentedString(dsJustNTEP)).append("\n");
		sb.append("    dsResultadoIncapacidade: ").append(toIndentedString(dsResultadoIncapacidade)).append("\n");
		sb.append("    dtInicioDoencaDID: ").append(toIndentedString(dtInicioDoencaDID)).append("\n");
		sb.append("    dtInicioIncapacidadeDII: ").append(toIndentedString(dtInicioIncapacidadeDII)).append("\n");
		sb.append("    dtCessacaoBeneficio: ").append(toIndentedString(dtCessacaoBeneficio)).append("\n");
		sb.append("    dsAcidenteTrabalho: ").append(toIndentedString(dsAcidenteTrabalho)).append("\n");
		sb.append("    dsInvalidez: ").append(toIndentedString(dsInvalidez)).append("\n");
		sb.append("    dsIsencaoCarencia: ").append(toIndentedString(dsIsencaoCarencia)).append("\n");
		sb.append("    dsAuxilioAcidente: ").append(toIndentedString(dsAuxilioAcidente)).append("\n");
		sb.append("    dsRP: ").append(toIndentedString(dsRP)).append("\n");
		sb.append("    requerimentoSABITO: ").append(toIndentedString(requerimentoSABITO)).append("\n");
		sb.append("    medicoSABITO: ").append(toIndentedString(medicoSABITO)).append("\n");
		sb.append("    origemCadastro: ").append(toIndentedString(origemCadastro)).append("\n");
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

	public Long getCdCadMed() {
		return cdCadMed;
	}

	public void setCdCadMed(Long cdCadMed) {
		this.cdCadMed = cdCadMed;
	}
}
