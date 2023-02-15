package br.jus.pdpj.previdenciario.models.dtos;

public class PdpjInfoDTO {

	private String nomeServico;
	private String descricao;
	private String iconePequenoUrl;
	private String iconeGrandeUrl;
	private String frontendUrl;
	private String swaggerUrl;
	private String documentacaoUsuarioUrl;
	private String documentacaoTecnicaUrl;
	private ServicosDataPrevAtivos servicosDataPrevAtivos;

	public PdpjInfoDTO() {
	}

	public String getNomeServico() {
		return nomeServico;
	}

	public void setNomeServico(String nomeServico) {
		this.nomeServico = nomeServico;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getIconePequenoUrl() {
		return iconePequenoUrl;
	}

	public void setIconePequenoUrl(String iconePequenoUrl) {
		this.iconePequenoUrl = iconePequenoUrl;
	}

	public String getIconeGrandeUrl() {
		return iconeGrandeUrl;
	}

	public void setIconeGrandeUrl(String iconeGrandeUrl) {
		this.iconeGrandeUrl = iconeGrandeUrl;
	}

	public String getFrontendUrl() {
		return frontendUrl;
	}

	public void setFrontendUrl(String frontendUrl) {
		this.frontendUrl = frontendUrl;
	}

	public String getSwaggerUrl() {
		return swaggerUrl;
	}

	public void setSwaggerUrl(String swaggerUrl) {
		this.swaggerUrl = swaggerUrl;
	}

	public String getDocumentacaoUsuarioUrl() {
		return documentacaoUsuarioUrl;
	}

	public void setDocumentacaoUsuarioUrl(String documentacaoUsuarioUrl) {
		this.documentacaoUsuarioUrl = documentacaoUsuarioUrl;
	}

	public String getDocumentacaoTecnicaUrl() {
		return documentacaoTecnicaUrl;
	}

	public void setDocumentacaoTecnicaUrl(String documentacaoTecnicaUrl) {
		this.documentacaoTecnicaUrl = documentacaoTecnicaUrl;
	}

	public ServicosDataPrevAtivos getServicosDataPrevAtivos() {
		return servicosDataPrevAtivos;
	}

	public void setServicosDataPrevAtivos(ServicosDataPrevAtivos servicosDataPrevAtivos) {
		this.servicosDataPrevAtivos = servicosDataPrevAtivos;
	}

	public static class ServicosDataPrevAtivos {
		private Integer bancoDadosAtivo;
		private Integer accessTokeAtivo;
		private Integer dossieMedicoAtivo;
		private Integer dossiePrevidenciarioAtivo;

		public Integer getBancoDadosAtivo() {
			return bancoDadosAtivo;
		}

		public void setBancoDadosAtivo(Integer bancoDadosAtivo) {
			this.bancoDadosAtivo = bancoDadosAtivo;
		}

		public Integer getAccessTokeAtivo() {
			return accessTokeAtivo;
		}

		public void setAccessTokeAtivo(Integer accessTokeAtivo) {
			this.accessTokeAtivo = accessTokeAtivo;
		}

		public Integer getDossieMedicoAtivo() {
			return dossieMedicoAtivo;
		}

		public void setDossieMedicoAtivo(Integer dossieMedicoAtivo) {
			this.dossieMedicoAtivo = dossieMedicoAtivo;
		}

		public Integer getDossiePrevidenciarioAtivo() {
			return dossiePrevidenciarioAtivo;
		}

		public void setDossiePrevidenciarioAtivo(Integer dossiePrevidenciarioAtivo) {
			this.dossiePrevidenciarioAtivo = dossiePrevidenciarioAtivo;
		}
	}
}
