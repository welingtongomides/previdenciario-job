package br.gov.dataprev.centralservice.cnis.pf.to;

import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
// import org.joda.time.DateTime;

import br.gov.dataprev.centralservice.to.ws.DadosConsultaTO;
import br.gov.dataprev.centralservice.util.DateUtils;
import br.gov.dataprev.centralservice.util.FormatUtils;

@XmlRootElement(name = "filiadoTO")
public class FiliadoTO extends DadosConsultaTO {

	private static final long serialVersionUID = 1L;

	private Long nit;
	private String fonteOrigem;
	private String administrador;
	private String fonteCadastramento;
	private Date dataInicAdministrador;
	private Date dataCadastroFonte;
	private String nome;
	private String nomeMae;
	private String nomePai;
	private String sexo;
	private Short codigoSexo;
	private String estadoCivil;
	private Short codigoEstadoCivil;
	private String grauInstrucao;
	private Short codigoGrauInstrucao;
	private String etnia;
	private Short codigoEtnia;
	private Date dataNascimento;
	private Date dataObito;
	private Date dataUltimaAtualizacao;
	private String nacionalidade;
	private Short codigoNacionalidade;
	private Date dataChegada;
	private String paisOrigem;
	private Short codigoPaisOrigem;
	private String ufOrigem;
	private Byte codigoUfOrigem;
	private String municipioOrigem;
	private Integer codigoMunicipioOrigem;
	private Integer nuMunicipioIBGE;
	private Long cpf;
	private List<IdentidadeTO> listaIdentidadeTO;
	private String identidades;
	private Boolean inconsistente;
	private Boolean mortePresumida;
	private List<CtpsTO> listaCtpsTO;
	private String ctpss;
	private TituloEleitorTO tituloEleitorTO;
	private String numeroTitulo;
	private String ufTitulo;
	private Date dataEmissaoTitulo;
	private CnhTO cnhTO;
	private String numeroCnh;
	private String ufCnh;
	private Date dataEmissaoCnh;
	private DocumentoEstrangeiroTO documentoEstrangeiroTO;
	private String numeroDocEstrangeiro;
	private Date dataEmissaoDocEstrangeiro;
	private List<MaritimoTO> listaMaritimoTO;
	private String maritimos;
	private PassaporteTO passaporteTO;
	private String numeroPassaporte;
	private String seriePassaporte;
	private Date dataEmissaoPassaporte;
	private List<CertidaoCivilTO> listaCertidaoCivilTO;
	private String certidoesCivis;
	private EnderecoTO enderecoPrincipalTO;
	private String enderecoPrincipal;
	private EnderecoTO enderecoSecundarioTO;
	private String enderecoSecundario;
	private ContatoTO telComercialTO;
	private ContatoTO telResidencialTO;
	private ContatoTO celularTO;
	private String telResidencial;
	private String telComercial;
	private String celular;
	private String email;

	public FiliadoTO() {
		// Intencionalmente deixado em branco
	}

	public Long getNit() {
		return nit;
	}

	public String getNitFormatado() {
		return FormatUtils.getNitFormatado(getNit());
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	public String getFonteOrigem() {
		return fonteOrigem;
	}

	public void setFonteOrigem(String fonteOrigem) {
		this.fonteOrigem = fonteOrigem;
	}

	public String getAdministrador() {
		return administrador;
	}

	public void setAdministrador(String administrador) {
		this.administrador = administrador;
	}

	public String getFonteCadastramento() {
		return fonteCadastramento;
	}

	public void setFonteCadastramento(String fonteCadastramento) {
		this.fonteCadastramento = fonteCadastramento;
	}

	public Date getDataInicAdministrador() {
		return dataInicAdministrador;
	}

	public Integer getAnoAdministracao() {
		if (getDataInicAdministrador() == null) {
			return null;
		}
		return getDataInicAdministrador().getYear();
	}

	public String getAnoAdministracaoAsString() {
		if (getDataInicAdministrador() == null) {
			return null;
		}
		return String.valueOf(getDataInicAdministrador().getYear());
	}

	public void setDataInicAdministrador(Date dataInicAdministrador) {
		this.dataInicAdministrador = dataInicAdministrador;
	}

	public Date getDataCadastroFonte() {
		return dataCadastroFonte;
	}

	public String getDataCadastroFonteAsString() {
		if (getDataCadastroFonte() == null) {
			return null;
		}
		return DateUtils.formataData(getDataCadastroFonte(), "dd/MM/yyyy");
	}

	public void setDataCadastroFonte(Date dataCadastroFonte) {
		this.dataCadastroFonte = dataCadastroFonte;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}

	public String getNomePai() {
		return nomePai;
	}

	public void setNomePai(String nomePai) {
		this.nomePai = nomePai;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public Short getCodigoSexo() {
		return codigoSexo;
	}

	public void setCodigoSexo(Short codigoSexo) {
		this.codigoSexo = codigoSexo;
	}

	public Date getDataNascimento() {
		return dataNascimento;
	}

	public String getDataNascimentoAsString() {
		if (getDataNascimento() == null) {
			return null;
		}
		return DateUtils.formataData(getDataNascimento(), "dd/MM/yyyy");
	}

	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public Short getCodigoNacionalidade() {
		return codigoNacionalidade;
	}

	public void setCodigoNacionalidade(Short codigoNacionalidade) {
		this.codigoNacionalidade = codigoNacionalidade;
	}

	public String getMunicipioOrigem() {
		return municipioOrigem;
	}

	public void setMunicipioOrigem(String municipioOrigem) {
		this.municipioOrigem = municipioOrigem;
	}

	public String getUfOrigem() {
		return ufOrigem;
	}

	public void setUfOrigem(String ufOrigem) {
		this.ufOrigem = ufOrigem;
	}

	public String getPaisOrigem() {
		return paisOrigem;
	}

	public void setPaisOrigem(String paisOrigem) {
		this.paisOrigem = paisOrigem;
	}

	public String getEstadoCivil() {
		return estadoCivil;
	}

	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	public Short getCodigoEstadoCivil() {
		return codigoEstadoCivil;
	}

	public void setCodigoEstadoCivil(Short codigoEstadoCivil) {
		this.codigoEstadoCivil = codigoEstadoCivil;
	}

	public String getGrauInstrucao() {
		return grauInstrucao;
	}

	public void setGrauInstrucao(String grauInstrucao) {
		this.grauInstrucao = grauInstrucao;
	}

	public Short getCodigoGrauInstrucao() {
		return codigoGrauInstrucao;
	}

	public void setCodigoGrauInstrucao(Short codigoGrauInstrucao) {
		this.codigoGrauInstrucao = codigoGrauInstrucao;
	}

	public String getEtnia() {
		return etnia;
	}

	public void setEtnia(String etnia) {
		this.etnia = etnia;
	}

	public Short getCodigoEtnia() {
		return codigoEtnia;
	}

	public void setCodigoEtnia(Short codigoEtnia) {
		this.codigoEtnia = codigoEtnia;
	}

	public Date getDataObito() {
		return dataObito;
	}

	public String getDataObitoAsString() {
		if (getDataObito() == null) {
			return null;
		}
		return DateUtils.formataData(getDataObito(), "dd/MM/yyyy");
	}

	public void setDataObito(Date dataObito) {
		this.dataObito = dataObito;
	}

	public Date getDataUltimaAtualizacao() {
		return dataUltimaAtualizacao;
	}

	public String getDataUltimaAtualizacaoAsString() {
		if (getDataUltimaAtualizacao() == null) {
			return null;
		}
		return DateUtils.formataData(getDataUltimaAtualizacao(), "dd/MM/yyyy");
	}

	public void setDataUltimaAtualizacao(Date dataUltimaAtualizacao) {
		this.dataUltimaAtualizacao = dataUltimaAtualizacao;
	}

	public Date getDataChegada() {
		return dataChegada;
	}

	public String getDataChegadaAsString() {
		if (getDataChegada() == null) {
			return null;
		}
		return DateUtils.formataData(getDataChegada(), "dd/MM/yyyy");
	}

	public void setDataChegada(Date dataChegada) {
		this.dataChegada = dataChegada;
	}

	public Long getCpf() {
		return cpf;
	}

	public String getCpfFormatado() {
		return FormatUtils.getCpfFormatado(getCpf());
	}

	public void setCpf(Long cpf) {
		this.cpf = cpf;
	}

	public TituloEleitorTO getTituloEleitorTO() {
		return tituloEleitorTO;
	}

	public void setTituloEleitorTO(TituloEleitorTO tituloEleitorTO) {
		this.tituloEleitorTO = tituloEleitorTO;
	}

	@Deprecated
	public String getNumeroTitulo() {
		return numeroTitulo;
	}

	@Deprecated
	public void setNumeroTitulo(String numeroTitulo) {
		this.numeroTitulo = numeroTitulo;
	}

	@Deprecated
	public String getUfTitulo() {
		return ufTitulo;
	}

	@Deprecated
	public void setUfTitulo(String ufTitulo) {
		this.ufTitulo = ufTitulo;
	}

	@Deprecated
	public Date getDataEmissaoTitulo() {
		return dataEmissaoTitulo;
	}

	@Deprecated
	public void setDataEmissaoTitulo(Date dataEmissaoTitulo) {
		this.dataEmissaoTitulo = dataEmissaoTitulo;
	}

	@Deprecated
	public String getTitulo() {
		if (StringUtils.isBlank(getNumeroTitulo())) {
			return null;
		}
		String titulo = "Número: " + getNumeroTitulo();
		if (StringUtils.isNotBlank(getUfTitulo())) {
			titulo = titulo + ", Órgão Emissor: " + getUfTitulo();
		}
		if (getDataEmissaoTitulo() != null) {
			titulo = titulo + ", Data de Emissão: " + DateUtils.formataData(getDataEmissaoTitulo(), "dd/MM/yyyy");
		}
		return titulo;

	}

	public String getTituloEleitorAsString() {
		return tituloEleitorTO != null ? tituloEleitorTO.getTituloAsString() : null;
	}

	public CnhTO getCnhTO() {
		return cnhTO;
	}

	public void setCnhTO(CnhTO cnhTO) {
		this.cnhTO = cnhTO;
	}

	@Deprecated
	public String getNumeroCnh() {
		return numeroCnh;
	}

	@Deprecated
	public void setNumeroCnh(String numeroCnh) {
		this.numeroCnh = numeroCnh;
	}

	@Deprecated
	public String getUfCnh() {
		return ufCnh;
	}

	@Deprecated
	public void setUfCnh(String ufCnh) {
		this.ufCnh = ufCnh;
	}

	@Deprecated
	public Date getDataEmissaoCnh() {
		return dataEmissaoCnh;
	}

	@Deprecated
	public void setDataEmissaoCnh(Date dataEmissaoCnh) {
		this.dataEmissaoCnh = dataEmissaoCnh;
	}

	@Deprecated
	public String getCnh() {
		if (StringUtils.isBlank(getNumeroCnh())) {
			return null;
		}
		String cnh = "Número: " + getNumeroCnh();
		if (StringUtils.isNotBlank(getUfCnh())) {
			cnh = cnh + ", Órgão Emissor: " + getUfCnh();
		}
		if (getDataEmissaoCnh() != null) {
			cnh = cnh + ", Data de Emissão: " + DateUtils.formataData(getDataEmissaoCnh(), "dd/MM/yyyy");
		}
		return cnh;
	}

	public String getCnhAsString() {
		return cnhTO != null ? cnhTO.getCnhAsString() : null;
	}

	public DocumentoEstrangeiroTO getDocumentoEstrangeiroTO() {
		return documentoEstrangeiroTO;
	}

	public void setDocumentoEstrangeiroTO(DocumentoEstrangeiroTO documentoEstrangeiroTO) {
		this.documentoEstrangeiroTO = documentoEstrangeiroTO;
	}

	@Deprecated
	public String getNumeroDocEstrangeiro() {
		return numeroDocEstrangeiro;
	}

	@Deprecated
	public void setNumeroDocEstrangeiro(String numeroDocEstrangeiro) {
		this.numeroDocEstrangeiro = numeroDocEstrangeiro;
	}

	@Deprecated
	public Date getDataEmissaoDocEstrangeiro() {
		return dataEmissaoDocEstrangeiro;
	}

	@Deprecated
	public void setDataEmissaoDocEstrangeiro(Date dataEmissaoDocEstrangeiro) {
		this.dataEmissaoDocEstrangeiro = dataEmissaoDocEstrangeiro;
	}

	@Deprecated
	public String getDocEstrangeiro() {
		if (StringUtils.isBlank(getNumeroDocEstrangeiro())) {
			return null;
		}
		String docEstrangeiro = "Número: " + getNumeroDocEstrangeiro();
		if (getDataEmissaoDocEstrangeiro() != null) {
			docEstrangeiro = docEstrangeiro + ", Data de Emissão: "
					+ DateUtils.formataData(getDataEmissaoDocEstrangeiro(), "dd/MM/yyyy");
		}
		return docEstrangeiro;
	}

	public String getDocEstrangeiroAsString() {
		return documentoEstrangeiroTO != null ? documentoEstrangeiroTO.getDocEstrangeiroAsString() : null;
	}

	public List<MaritimoTO> getListaMaritimoTO() {
		return listaMaritimoTO;
	}

	public void setListaMaritimoTO(List<MaritimoTO> listaMaritimoTO) {
		this.listaMaritimoTO = listaMaritimoTO;
	}

	public String getListaMaritimosAsString() {
		if (CollectionUtils.isEmpty(listaMaritimoTO)) {
			return null;
		}

		StringBuilder maritimos = new StringBuilder("");
		for (MaritimoTO maritimoTO : listaMaritimoTO) {
			if (StringUtils.isBlank(maritimoTO.getNumero())) {
				continue;
			}
			if (StringUtils.isNotBlank(maritimos)) {
				maritimos.append("\n");
			}
			maritimos.append("Número: " + maritimoTO.getNumero());
			if (maritimoTO.getUf() != null) {
				maritimos.append(", UF: " + maritimoTO.getUf());
			}
			if (maritimoTO.getDataEmissao() != null) {
				maritimoTO.setDataEmissao(maritimoTO.getDataEmissao());
				maritimos.append(
						", Data de Emissão: " + DateUtils.formataData(maritimoTO.getDataEmissao(), "dd/MM/yyyy"));
			}
		}
		return maritimos.toString();
	}

	@Deprecated
	public String getMaritimos() {
		return maritimos;
	}

	@Deprecated
	public void setMaritimos(String maritimos) {
		this.maritimos = maritimos;
	}

	public PassaporteTO getPassaporteTO() {
		return passaporteTO;
	}

	public void setPassaporteTO(PassaporteTO passaporteTO) {
		this.passaporteTO = passaporteTO;
	}

	@Deprecated
	public String getNumeroPassaporte() {
		return numeroPassaporte;
	}

	@Deprecated
	public void setNumeroPassaporte(String numeroPassaporte) {
		this.numeroPassaporte = numeroPassaporte;
	}

	@Deprecated
	public String getSeriePassaporte() {
		return seriePassaporte;
	}

	@Deprecated
	public void setSeriePassaporte(String seriePassaporte) {
		this.seriePassaporte = seriePassaporte;
	}

	@Deprecated
	public Date getDataEmissaoPassaporte() {
		return dataEmissaoPassaporte;
	}

	@Deprecated
	public void setDataEmissaoPassaporte(Date dataEmissaoPassaporte) {
		this.dataEmissaoPassaporte = dataEmissaoPassaporte;
	}

	@Deprecated
	public String getPassaporte() {
		if (StringUtils.isBlank(getNumeroPassaporte())) {
			return null;
		}
		String passaporte = "Número: " + getNumeroPassaporte();
		if (getDataEmissaoPassaporte() != null) {
			passaporte = passaporte + ", Data de Emissão: "
					+ DateUtils.formataData(getDataEmissaoPassaporte(), "dd/MM/yyyy");
		}
		return passaporte;
	}

	public String getPassaporteAsString() {
		return passaporteTO != null ? passaporteTO.getPassaporteAsString() : null;
	}

	public List<CertidaoCivilTO> getListaCertidaoCivilTO() {
		return listaCertidaoCivilTO;
	}

	public void setListaCertidaoCivilTO(List<CertidaoCivilTO> listaCertidaoCivilTO) {
		this.listaCertidaoCivilTO = listaCertidaoCivilTO;
	}

	public String getListaCertidoesAsString() {
		if (CollectionUtils.isEmpty(listaCertidaoCivilTO)) {
			return null;
		}
		StringBuilder certidoes = new StringBuilder();
		for (CertidaoCivilTO certidaoCivilTO : listaCertidaoCivilTO) {
			if (StringUtils.isNotBlank(certidoes)) {
				certidoes.append("\n");
			}
			StringBuilder strCertidao = new StringBuilder();
			if (certidaoCivilTO.getTipo() != null) {
				strCertidao.append(", Tipo: " + certidaoCivilTO.getTipo());
			}
			if (certidaoCivilTO.getCartorioTO() != null) {
				if (certidaoCivilTO.getCartorioTO().getMunicipio() != null) {
					if (certidaoCivilTO.getCartorioTO().getMunicipio() != null) {
						strCertidao.append(", Município: " + certidaoCivilTO.getCartorioTO().getMunicipio());
					}
					if (certidaoCivilTO.getCartorioTO().getUf() != null) {
						strCertidao.append(", UF: " + certidaoCivilTO.getCartorioTO().getUf());
					}
				}
				if (StringUtils.isNotBlank(certidaoCivilTO.getCartorioTO().getNome())) {
					strCertidao.append(", Cartório: " + certidaoCivilTO.getCartorioTO().getNome());
				}
			}
			if (StringUtils.isNotBlank(certidaoCivilTO.getFolha())) {
				strCertidao.append(", Folha: " + certidaoCivilTO.getFolha());
			}
			if (StringUtils.isNotBlank(certidaoCivilTO.getLivro())) {
				strCertidao.append(", Livro: " + certidaoCivilTO.getLivro());
			}
			if (StringUtils.isNotBlank(certidaoCivilTO.getTermo())) {
				strCertidao.append(", Termo: " + certidaoCivilTO.getTermo());
			}
			if (certidaoCivilTO.getDataEvento() != null) {
				strCertidao.append(
						", Data do Evento: " + DateUtils.formataData(certidaoCivilTO.getDataEvento(), "dd/MM/yyyy"));
			}
			if (certidaoCivilTO.getDataRegistro() != null) {
				strCertidao.append(", Data do Registro: "
						+ DateUtils.formataData(certidaoCivilTO.getDataRegistro(), "dd/MM/yyyy"));
			}
			if (certidaoCivilTO.getDataEmissao2via() != null) {
				strCertidao.append(", Data de Emissão da 2ª via: "
						+ DateUtils.formataData(certidaoCivilTO.getDataEmissao2via(), "dd/MM/yyyy"));
			}
			if (StringUtils.isNotBlank(strCertidao)) {
				final byte beginIndex = 2;
				certidoes.append(strCertidao.substring(beginIndex));
			}
		}
		return certidoes.toString();
	}

	@Deprecated
	public String getCertidoesCivis() {
		return certidoesCivis;
	}

	@Deprecated
	public void setCertidoesCivis(String certidoesCivis) {
		this.certidoesCivis = certidoesCivis;
	}

	public EnderecoTO getEnderecoPrincipalTO() {
		return enderecoPrincipalTO;
	}

	public void setEnderecoPrincipalTO(EnderecoTO enderecoPrincipalTO) {
		this.enderecoPrincipalTO = enderecoPrincipalTO;
	}

	@Deprecated
	public String getEnderecoPrincipal() {
		return enderecoPrincipal;
	}

	@Deprecated
	public void setEnderecoPrincipal(String enderecoPrincipal) {
		this.enderecoPrincipal = enderecoPrincipal;
	}

	public String getEnderecoPrincipalAsString() {
		return enderecoPrincipalTO != null ? enderecoPrincipalTO.getEnderecoAsString() : null;
	}

	public EnderecoTO getEnderecoSecundarioTO() {
		return enderecoSecundarioTO;
	}

	public void setEnderecoSecundarioTO(EnderecoTO enderecoSecundarioTO) {
		this.enderecoSecundarioTO = enderecoSecundarioTO;
	}

	@Deprecated
	public String getEnderecoSecundario() {
		return enderecoSecundario;
	}

	@Deprecated
	public void setEnderecoSecundario(String enderecoSecundario) {
		this.enderecoSecundario = enderecoSecundario;
	}

	public ContatoTO getCelularTO() {
		return celularTO;
	}

	public void setCelularTO(ContatoTO celularTO) {
		this.celularTO = celularTO;
	}

	public ContatoTO getTelResidencialTO() {
		return telResidencialTO;
	}

	public void setTelResidencialTO(ContatoTO telResidencialTO) {
		this.telResidencialTO = telResidencialTO;
	}

	public ContatoTO getTelComercialTO() {
		return telComercialTO;
	}

	public void setTelComercialTO(ContatoTO telComercialTO) {
		this.telComercialTO = telComercialTO;
	}

	public String getEnderecoSecundarioAsString() {
		return enderecoSecundarioTO != null ? enderecoSecundarioTO.getEnderecoAsString() : null;
	}

	public String getTelResidencial() {
		return telResidencial;
	}

	public void setTelResidencial(String telResidencial) {
		this.telResidencial = telResidencial;
	}

	public String getTelComercial() {
		return telComercial;
	}

	public void setTelComercial(String telComercial) {
		this.telComercial = telComercial;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<IdentidadeTO> getListaIdentidadeTO() {
		return listaIdentidadeTO;
	}

	public void setListaIdentidadeTO(List<IdentidadeTO> listaIdentidadeTO) {
		this.listaIdentidadeTO = listaIdentidadeTO;
	}

	public String getListaIdentidadesAsString() {
		if (CollectionUtils.isEmpty(listaIdentidadeTO)) {
			return null;
		}
		StringBuilder identidades = new StringBuilder("");
		for (IdentidadeTO identidadeTO : listaIdentidadeTO) {
			if (StringUtils.isBlank(identidadeTO.getNumero())) {
				continue;
			}
			if (StringUtils.isNotBlank(identidades)) {
				identidades.append("\n");
			}
			identidades.append(identidadeTO.toString());
		}
		return identidades.toString();
	}

	@Deprecated
	public String getIdentidades() {
		return identidades;
	}

	@Deprecated
	public void setIdentidades(String identidades) {
		this.identidades = identidades;
	}

	public Boolean getInconsistente() {
		return inconsistente;
	}

	public void setInconsistente(Boolean inconsistente) {
		this.inconsistente = inconsistente;
	}

	public Boolean getMortePresumida() {
		return mortePresumida;
	}

	public void setMortePresumida(Boolean mortePresumida) {
		this.mortePresumida = mortePresumida;
	}

	public List<CtpsTO> getListaCtpsTO() {
		return listaCtpsTO;
	}

	public void setListaCtpsTO(List<CtpsTO> listaCtpsTO) {
		this.listaCtpsTO = listaCtpsTO;
	}

	public String getListaCtpsAsString() {
		if (CollectionUtils.isEmpty(listaCtpsTO)) {
			return null;
		}

		StringBuilder ctpss = new StringBuilder("");
		for (CtpsTO ctpsTO : listaCtpsTO) {
			if (StringUtils.isBlank(ctpsTO.getNumero())) {
				continue;
			}
			if (StringUtils.isNotBlank(ctpss)) {
				ctpss.append("\n");
			}
			ctpss.append("Número: " + ctpsTO.getNumero());
			if (StringUtils.isNotBlank(ctpsTO.getSerie())) {
				ctpss.append(", Série: " + ctpsTO.getSerie());
			}
			if (ctpsTO.getUf() != null) {
				ctpss.append(", UF: " + ctpsTO.getUf());
			}
			if (ctpsTO.getDataEmissao() != null) {
				ctpss.append(", Data de Emissão: " + DateUtils.formataData(ctpsTO.getDataEmissao(), "dd/MM/yyyy"));
			}
		}
		return ctpss.toString();
	}

	@Deprecated
	public String getCtpss() {
		return ctpss;
	}

	@Deprecated
	public void setCtpss(String ctpss) {
		this.ctpss = ctpss;
	}

	public Short getCodigoPaisOrigem() {
		return codigoPaisOrigem;
	}

	public void setCodigoPaisOrigem(Short codigoPaisOrigem) {
		this.codigoPaisOrigem = codigoPaisOrigem;
	}

	public Byte getCodigoUfOrigem() {
		return codigoUfOrigem;
	}

	public void setCodigoUfOrigem(Byte codigoUfOrigem) {
		this.codigoUfOrigem = codigoUfOrigem;
	}

	public Integer getCodigoMunicipioOrigem() {
		return codigoMunicipioOrigem;
	}

	public void setCodigoMunicipioOrigem(Integer codigoMunicipioOrigem) {
		this.codigoMunicipioOrigem = codigoMunicipioOrigem;
	}

	public Integer getNuMunicipioIBGE() {
		return nuMunicipioIBGE;
	}

	public void setNuMunicipioIBGE(Integer nuMunicipioIBGE) {
		this.nuMunicipioIBGE = nuMunicipioIBGE;
	}

}
