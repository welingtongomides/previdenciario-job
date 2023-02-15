package br.gov.dataprev.centralservice.cnis.pf.to;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.FormatUtils;

@XmlRootElement(name = "eloTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class EloTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long nitPrincipal;
	private Long nitSecundario;
	private String dataFormacao;
	private Integer idTipoElo;
	private String descricaoFonteOrigem;

	public EloTO() {
		// Intencionalmente deixado em branco
	}

	public EloTO(Long nitPrincipal, Long nitSecundario, String dataFormacao, Integer idTipoElo,
			String descricaoFonteOrigem) {
		this.nitPrincipal = nitPrincipal;
		this.nitSecundario = nitSecundario;
		this.dataFormacao = dataFormacao;
		this.idTipoElo = idTipoElo;
		this.descricaoFonteOrigem = descricaoFonteOrigem;
	}

	public Long getNitPrincipal() {
		return nitPrincipal;
	}

	public String getNitPrincipalFormatado() {
		return FormatUtils.getNitFormatado(getNitPrincipal());
	}

	public void setNitPrincipal(Long nitPrincipal) {
		this.nitPrincipal = nitPrincipal;
	}

	public Long getNitSecundario() {
		return nitSecundario;
	}

	public String getNitSecundarioFormatado() {
		return FormatUtils.getNitFormatado(getNitSecundario());
	}

	public void setNitSecundario(Long nitSecundario) {
		this.nitSecundario = nitSecundario;
	}

	public String getDataFormacao() {
		return dataFormacao;
	}

	public void setDataFormacao(String dataFormacao) {
		this.dataFormacao = dataFormacao;
	}

	public Integer getIdTipoElo() {
		return idTipoElo;
	}

	public void setIdTipoElo(Integer idTipoElo) {
		this.idTipoElo = idTipoElo;
	}

	public String getDescricaoFonteOrigem() {
		return descricaoFonteOrigem;
	}

	public void setDescricaoFonteOrigem(String descricaoFonteOrigem) {
		this.descricaoFonteOrigem = descricaoFonteOrigem;
	}

}
