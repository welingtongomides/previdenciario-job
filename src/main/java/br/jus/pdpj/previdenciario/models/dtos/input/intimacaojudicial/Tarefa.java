package br.jus.pdpj.previdenciario.models.dtos.input.intimacaojudicial;

import java.util.Date;
import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.annotations.GreaterThan;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Tarefa do sistema de processo administrativo do INSS (GET)
 */
@ApiModel(description = "Tarefa do sistema de processo administrativo do INSS (GET)")
@Validated
public class Tarefa {

	@JsonProperty("protocolo")
	private String protocolo = null;

	@JsonProperty("dataConclusao")
	private Date dataConclusao = null;

	@JsonProperty("observacao")
	private String observacao = null;

	@JsonProperty("nb")
	private Long nb = null;

	@JsonProperty("especie")
	private Integer especie = null;

	@JsonProperty("rendaMensalInicial")
	private Double rendaMensalInicial = null;

	@JsonProperty("valorAtualBeneficio")
	private Double valorAtualBeneficio = null;

	@JsonProperty("dataInicio")
	private Date dataInicio = null;

	@JsonProperty("dataInicioPagamento")
	private Date dataInicioPagamento = null;

	@JsonProperty("dataInicioPagamentoReativacao")
	private Date dataInicioPagamentoReativacao = null;

	@JsonProperty("dataInicioPagamentoRevisao")
	private Date dataInicioPagamentoRevisao = null;

	@JsonProperty("dataCessacao")
	private Date dataCessacao = null;

	@JsonProperty("protocoloCtc")
	private String protocoloCtc = null;

	@JsonProperty("protocoloAtc")
	private String protocoloAtc = null;

	public Tarefa protocolo(String protocolo) {
		this.protocolo = protocolo;
		return this;
	}

	/**
	 * Número do protocolo da tarefa do sistema de processo administrativo do INSS
	 * (GET)
	 * 
	 * @return protocolo
	 **/
	@ApiModelProperty(example = "94537294", required = true, value = "Número do protocolo da tarefa do sistema de processo administrativo do INSS (GET)")
	@NotBlank(message = "Número do protocolo da tarefa não pode ser vazio.")
    @GreaterThan(minimo = 0, message = "Protocolo não pode ser inferior ou igual a 0.")
	public String getProtocolo() {
		return protocolo;
	}

	public void setProtocolo(String protocolo) {
		this.protocolo = protocolo;
	}

	public Tarefa dataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
		return this;
	}

	/**
	 * Data da conclusão da tarefa do sistema de processo administrativo do INSS
	 * (GET) em formato ISO 8601
	 * 
	 * @return dataConclusao
	 **/
	@ApiModelProperty(required = true, value = "Data da conclusão da tarefa do sistema de processo administrativo do INSS (GET) em formato ISO 8601")
	@NotNull
	@Valid
	public Date getDataConclusao() {
		return dataConclusao;
	}

	public void setDataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
	}

	public Tarefa observacao(String observacao) {
		this.observacao = observacao;
		return this;
	}

	/**
	 * Observação incluida na tarefa do sistema de processo administrativo do INSS
	 * (GET) durante a conclusão.
	 * 
	 * @return observacao
	 **/
	@ApiModelProperty(example = "A tarefa foi parcialmente concluído devido ao motivo XYZ", required = true, value = "Observação incluida na tarefa do sistema de processo administrativo do INSS (GET) durante a conclusão.")
	@NotBlank
	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Tarefa nb(Long nb) {
		this.nb = nb;
		return this;
	}

	/**
	 * Número do benefício (NB)
	 * 
	 * @return nb
	 **/
	@ApiModelProperty(example = "2061388188", required = false, value = "Número do benefício (NB)")
	public Long getNb() {
		return nb;
	}

	public void setNb(Long nb) {
		this.nb = nb;
	}

	public Tarefa especie(Integer especie) {
		this.especie = especie;
		return this;
	}

	/**
	 * Número da espécie do benefício.
	 * 
	 * @return especie
	 **/
	@ApiModelProperty(example = "87", required = false, value = "Número da espécie do benefício.")
	public Integer getEspecie() {
		return especie;
	}

	public void setEspecie(Integer especie) {
		this.especie = especie;
	}

	public Tarefa rendaMensalInicial(Double rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
		return this;
	}

	/**
	 * Renda mensal inicial do benefício (RMI).
	 * 
	 * @return rendaMensalInicial
	 **/
	@ApiModelProperty(example = "2400.53", required = false, value = "Renda mensal inicial do benefício (RMI).")
	public Double getRendaMensalInicial() {
		return rendaMensalInicial;
	}

	public void setRendaMensalInicial(Double rendaMensalInicial) {
		this.rendaMensalInicial = rendaMensalInicial;
	}

	public Tarefa valorAtualBeneficio(Double valorAtualBeneficio) {
		this.valorAtualBeneficio = valorAtualBeneficio;
		return this;
	}

	/**
	 * Renda mensal média do benefício (RMA/MR).
	 * 
	 * @return valorAtualBeneficio
	 **/
	@ApiModelProperty(example = "2412.0", required = false, value = "Renda mensal média do benefício (RMA/MR).")
	public Double getValorAtualBeneficio() {
		return valorAtualBeneficio;
	}

	public void setValorAtualBeneficio(Double valorAtualBeneficio) {
		this.valorAtualBeneficio = valorAtualBeneficio;
	}

	public Tarefa dataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
		return this;
	}

	/**
	 * Data de início do benefício (DIB) em formato ISO 8601.
	 * 
	 * @return dataInicio
	 **/
	@ApiModelProperty(required = false, value = "Data de início do benefício (DIB) em formato ISO 8601.", example = "1644030000000")
	@Valid
	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Tarefa dataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
		return this;
	}

	/**
	 * Data de início do pagamento do benefício (DIP) em formato ISO 8601.
	 * 
	 * @return dataInicioPagamento
	 **/
	@ApiModelProperty(required = false, value = "Data de início do pagamento do benefício (DIP) em formato ISO 8601.")
	@Valid
	public Date getDataInicioPagamento() {
		return dataInicioPagamento;
	}

	public void setDataInicioPagamento(Date dataInicioPagamento) {
		this.dataInicioPagamento = dataInicioPagamento;
	}


	public Tarefa dataInicioPagamentoReativacao(Date dataInicioPagamentoReativacao) {
		this.dataInicioPagamentoReativacao = dataInicioPagamentoReativacao;
		return this;
	}

	/**
	 * Data de início do pagamento de reativação do benefício (DIP reativação) em
	 * formato ISO 8601.
	 * 
	 * @return dataInicioPagamentoReativacao
	 **/
	@ApiModelProperty(required = false, value = "Data de início do pagamento de reativação do benefício (DIP reativação) em formato ISO 8601.")
	@Valid
	public Date getDataInicioPagamentoReativacao() {
		return dataInicioPagamentoReativacao;
	}

	public void setDataInicioPagamentoReativacao(Date dataInicioPagamentoReativacao) {
		this.dataInicioPagamentoReativacao = dataInicioPagamentoReativacao;
	}

	public Tarefa dataInicioPagamentoRevisao(Date dataInicioPagamentoRevisao) {
		this.dataInicioPagamentoRevisao = dataInicioPagamentoRevisao;
		return this;
	}

	/**
	 * Data de início do pagamento de revisão do benefício (DIP revisão) em formato
	 * ISO 8601.
	 * 
	 * @return dataInicioPagamentoRevisao
	 **/
	@ApiModelProperty(required = false, value = "Data de início do pagamento de revisão do benefício (DIP revisão) em formato ISO 8601.")
	@Valid
	public Date getDataInicioPagamentoRevisao() {
		return dataInicioPagamentoRevisao;
	}

	public void setDataInicioPagamentoRevisao(Date dataInicioPagamentoRevisao) {
		this.dataInicioPagamentoRevisao = dataInicioPagamentoRevisao;
	}

	public Tarefa dataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
		return this;
	}

	/**
	 * Data de cessação do benefício (DCB) em formato ISO 8601.
	 * 
	 * @return dataCessacao
	 **/
	@ApiModelProperty(required = false, value = "Data de cessação do benefício (DCB) em formato ISO 8601.")
	@Valid
	public Date getDataCessacao() {
		return dataCessacao;
	}

	public void setDataCessacao(Date dataCessacao) {
		this.dataCessacao = dataCessacao;
	}

	public Tarefa protocoloCtc(String protocoloCtc) {
		this.protocoloCtc = protocoloCtc;
		return this;
	}

	/**
	 * Número de protocolo da Certidão de Tempo de Contribuição (CTC).
	 * 
	 * @return protocoloCtc
	 **/
	@ApiModelProperty(required = false, example = "11023090.1.00020/19-3", value = "Número de protocolo da Certidão de Tempo de Contribuição (CTC).")
	public String getProtocoloCtc() {
		return protocoloCtc;
	}

	public void setProtocoloCtc(String protocoloCtc) {
		this.protocoloCtc = protocoloCtc;
	}

	public Tarefa protocoloAtc(String protocoloAtc) {
		this.protocoloAtc = protocoloAtc;
		return this;
	}

	/**
	 * Número de protocolo da Averbação de Tempo de Contribuição (ATC).
	 * 
	 * @return protocoloAtc
	 **/
	@ApiModelProperty(required = false, example = "11023090.3.00020/19-3", value = "Número de protocolo da Averbação de Tempo de Contribuição (ATC).")
	public String getProtocoloAtc() {
		return protocoloAtc;
	}

	public void setProtocoloAtc(String protocoloAtc) {
		this.protocoloAtc = protocoloAtc;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Tarefa tarefa = (Tarefa) o;
		return Objects.equals(this.protocolo, tarefa.protocolo)
				&& Objects.equals(this.dataConclusao, tarefa.dataConclusao)
				&& Objects.equals(this.observacao, tarefa.observacao) && Objects.equals(this.nb, tarefa.nb)
				&& Objects.equals(this.especie, tarefa.especie)
				&& Objects.equals(this.rendaMensalInicial, tarefa.rendaMensalInicial)
				&& Objects.equals(this.valorAtualBeneficio, tarefa.valorAtualBeneficio)
				&& Objects.equals(this.dataInicio, tarefa.dataInicio)
				&& Objects.equals(this.dataInicioPagamento, tarefa.dataInicioPagamento)
				&& Objects.equals(this.dataInicioPagamentoReativacao, tarefa.dataInicioPagamentoReativacao)
				&& Objects.equals(this.dataInicioPagamentoRevisao, tarefa.dataInicioPagamentoRevisao)
				&& Objects.equals(this.dataCessacao, tarefa.dataCessacao)
				&& Objects.equals(this.protocoloCtc, tarefa.protocoloCtc)
				&& Objects.equals(this.protocoloAtc, tarefa.protocoloAtc);
	}

	@Override
	public int hashCode() {
		return Objects.hash(protocolo, dataConclusao, observacao, nb, especie, rendaMensalInicial, valorAtualBeneficio,
				dataInicio, dataInicioPagamento, dataInicioPagamentoReativacao, dataInicioPagamentoRevisao,
				dataCessacao, protocoloCtc, protocoloAtc);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Tarefa {\n");
		sb.append("    protocolo: ").append(toIndentedString(protocolo)).append("\n");
		sb.append("    dataConclusao: ").append(toIndentedString(dataConclusao)).append("\n");
		sb.append("    observacao: ").append(toIndentedString(observacao)).append("\n");
		sb.append("    nb: ").append(toIndentedString(nb)).append("\n");
		sb.append("    especie: ").append(toIndentedString(especie)).append("\n");
		sb.append("    rendaMensalInicial: ").append(toIndentedString(rendaMensalInicial)).append("\n");
		sb.append("    valorAtualBeneficio: ").append(toIndentedString(valorAtualBeneficio)).append("\n");
		sb.append("    dataInicio: ").append(toIndentedString(dataInicio)).append("\n");
		sb.append("    dataInicioPagamento: ").append(toIndentedString(dataInicioPagamento)).append("\n");
		sb.append("    dataInicioPagamentoReativacao: ").append(toIndentedString(dataInicioPagamentoReativacao))
				.append("\n");
		sb.append("    dataInicioPagamentoRevisao: ").append(toIndentedString(dataInicioPagamentoRevisao)).append("\n");
		sb.append("    dataCessacao: ").append(toIndentedString(dataCessacao)).append("\n");
		sb.append("    protocoloCtc: ").append(toIndentedString(protocoloCtc)).append("\n");
		sb.append("    protocoloAtc: ").append(toIndentedString(protocoloAtc)).append("\n");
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
