package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.jus.pdpj.previdenciario.models.DadosConsultaTO;
import io.swagger.annotations.ApiModelProperty;

/**
 * FiliadoTO
 */
@Validated

public class FiliadoTO extends DadosConsultaTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonProperty("nit")
	private Long nit = null;

	@JsonProperty("fonteOrigem")
	private String fonteOrigem = null;

	@JsonProperty("administrador")
	private String administrador = null;

	@JsonProperty("fonteCadastramento")
	private String fonteCadastramento = null;

	//@JsonFormat(shape=JsonFormat.Shape.STRING)yyyy-MM-dd'T'HH:mm:ssZ
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataInicAdministrador")
	private Date dataInicAdministrador = null;

	//@JsonFormat(shape=JsonFormat.Shape.STRING)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataCadastroFonte")
	private Date dataCadastroFonte = null;

	@JsonProperty("nome")
	private String nome = null;

	@JsonProperty("nomeMae")
	private String nomeMae = null;

	@JsonProperty("nomePai")
	private String nomePai = null;

	@JsonProperty("sexo")
	private String sexo = null;

	@JsonProperty("codigoSexo")
	private Integer codigoSexo = null;

	@JsonProperty("estadoCivil")
	private String estadoCivil = null;

	@JsonProperty("codigoEstadoCivil")
	private Integer codigoEstadoCivil = null;

	@JsonProperty("grauInstrucao")
	private String grauInstrucao = null;

	@JsonProperty("codigoGrauInstrucao")
	private Integer codigoGrauInstrucao = null;

	@JsonProperty("etnia")
	private String etnia = null;

	@JsonProperty("codigoEtnia")
	private Integer codigoEtnia = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataNascimento")
	private Date dataNascimento = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataObito")
	private Date dataObito = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataUltimaAtualizacao")
	private Date dataUltimaAtualizacao = null;

	@JsonProperty("nacionalidade")
	private String nacionalidade = null;

	@JsonProperty("codigoNacionalidade")
	private Integer codigoNacionalidade = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataChegada")
	private Date dataChegada = null;

	@JsonProperty("paisOrigem")
	private String paisOrigem = null;

	@JsonProperty("codigoPaisOrigem")
	private Integer codigoPaisOrigem = null;

	@JsonProperty("ufOrigem")
	private String ufOrigem = null;

	@JsonProperty("codigoUfOrigem")
	private String codigoUfOrigem = null;

	@JsonProperty("municipioOrigem")
	private String municipioOrigem = null;

	@JsonProperty("codigoMunicipioOrigem")
	private Integer codigoMunicipioOrigem = null;

	@JsonProperty("nuMunicipioIBGE")
	private Integer nuMunicipioIBGE = null;

	@JsonProperty("cpf")
	private Long cpf = null;

	@JsonProperty("listaIdentidadeTO")
	@Valid
	private List<IdentidadeTO> listaIdentidadeTO = null;

	@JsonProperty("identidades")
	private String identidades = null;

	@JsonProperty("inconsistente")
	private Boolean inconsistente = null;

	@JsonProperty("mortePresumida")
	private Boolean mortePresumida = null;

	@JsonProperty("listaCtpsTO")
	@Valid
	private List<CtpsTO> listaCtpsTO = null;

	@JsonProperty("ctpss")
	private String ctpss = null;

	@JsonProperty("tituloEleitorTO")
	private TituloEleitorTO tituloEleitorTO = null;

	@JsonProperty("numeroTitulo")
	private String numeroTitulo = null;

	@JsonProperty("ufTitulo")
	private String ufTitulo = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", 
			locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissaoTitulo")
	private Date dataEmissaoTitulo = null;

	@JsonProperty("cnhTO")
	private CnhTO cnhTO = null;

	@JsonProperty("numeroCnh")
	private String numeroCnh = null;

	@JsonProperty("ufCnh")
	private String ufCnh = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissaoCnh")
	private Date dataEmissaoCnh = null;

	@JsonProperty("documentoEstrangeiroTO")
	private DocumentoEstrangeiroTO documentoEstrangeiroTO = null;

	@JsonProperty("numeroDocEstrangeiro")
	private String numeroDocEstrangeiro = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissaoDocEstrangeiro")
	private Date  dataEmissaoDocEstrangeiro = null;

	@JsonProperty("listaMaritimoTO")
	@Valid
	private List<MaritimoTO> listaMaritimoTO = null;

	@JsonProperty("maritimos")
	private String maritimos = null;

	@JsonProperty("passaporteTO")
	private PassaporteTO passaporteTO = null;

	@JsonProperty("numeroPassaporte")
	private String numeroPassaporte = null;

	@JsonProperty("seriePassaporte")
	private String seriePassaporte = null;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale = "pt-BR", timezone = "Brazil/East")
	@JsonProperty("dataEmissaoPassaporte")
	private Date dataEmissaoPassaporte = null;

	@JsonProperty("listaCertidaoCivilTO")
	@Valid
	private List<CertidaoCivilTO> listaCertidaoCivilTO = null;

	@JsonProperty("certidoesCivis")
	private String certidoesCivis = null;

	@JsonProperty("enderecoPrincipalTO")
	private EnderecoTO enderecoPrincipalTO = null;

	@JsonProperty("enderecoPrincipal")
	private String enderecoPrincipal = null;

	@JsonProperty("enderecoSecundarioTO")
	private EnderecoTO enderecoSecundarioTO = null;

	@JsonProperty("enderecoSecundario")
	private String enderecoSecundario = null;

	@JsonProperty("telComercialTO")
	private ContatoTO telComercialTO = null;

	@JsonProperty("telResidencialTO")
	private ContatoTO telResidencialTO = null;

	@JsonProperty("celularTO")
	private ContatoTO celularTO = null;

	@JsonProperty("telResidencial")
	private String telResidencial = null;

	@JsonProperty("telComercial")
	private String telComercial = null;

	@JsonProperty("celular")
	private String celular = null;

	@JsonProperty("email")
	private String email = null;

	@JsonProperty("anoAdministracao")
	private Integer anoAdministracao = null;

	@JsonProperty("anoAdministracaoAsString")
	private String anoAdministracaoAsString = null;

	@JsonProperty("dataCadastroFonteAsString")
	private String dataCadastroFonteAsString = null;

	@JsonProperty("dataNascimentoAsString")
	private String dataNascimentoAsString = null;

	@JsonProperty("dataObitoAsString")
	private String dataObitoAsString = null;

	@JsonProperty("dataUltimaAtualizacaoAsString")
	private String dataUltimaAtualizacaoAsString = null;

	@JsonProperty("dataChegadaAsString")
	private String dataChegadaAsString = null;

	@JsonProperty("titulo")
	private String titulo = null;

	@JsonProperty("tituloEleitorAsString")
	private String tituloEleitorAsString = null;

	@JsonProperty("cnh")
	private String cnh = null;

	@JsonProperty("cnhAsString")
	private String cnhAsString = null;

	@JsonProperty("docEstrangeiro")
	private String docEstrangeiro = null;

	@JsonProperty("docEstrangeiroAsString")
	private String docEstrangeiroAsString = null;

	@JsonProperty("listaMaritimosAsString")
	private String listaMaritimosAsString = null;

	@JsonProperty("passaporte")
	private String passaporte = null;

	@JsonProperty("passaporteAsString")
	private String passaporteAsString = null;

	@JsonProperty("listaCertidoesAsString")
	private String listaCertidoesAsString = null;

	@JsonProperty("enderecoPrincipalAsString")
	private String enderecoPrincipalAsString = null;

	@JsonProperty("enderecoSecundarioAsString")
	private String enderecoSecundarioAsString = null;

	@JsonProperty("nitFormatado")
	private String nitFormatado = null;

	@JsonProperty("listaIdentidadesAsString")
	private String listaIdentidadesAsString = null;

	@JsonProperty("listaCtpsAsString")
	private String listaCtpsAsString = null;

	@JsonProperty("cpfFormatado")
	private String cpfFormatado = null;

	public FiliadoTO nit(Long nit) {
		this.nit = nit;
		return this;
	}

	/**
	 * Get nit
	 * 
	 * @return nit
	 **/
	@ApiModelProperty(value = "")

	public Long getNit() {
		return nit;
	}

	public void setNit(Long nit) {
		this.nit = nit;
	}

	public FiliadoTO fonteOrigem(String fonteOrigem) {
		this.fonteOrigem = fonteOrigem;
		return this;
	}

	/**
	 * Get fonteOrigem
	 * 
	 * @return fonteOrigem
	 **/
	@ApiModelProperty(value = "")

	public String getFonteOrigem() {
		return fonteOrigem;
	}

	public void setFonteOrigem(String fonteOrigem) {
		this.fonteOrigem = fonteOrigem;
	}

	public FiliadoTO administrador(String administrador) {
		this.administrador = administrador;
		return this;
	}

	/**
	 * Get administrador
	 * 
	 * @return administrador
	 **/
	@ApiModelProperty(value = "")

	public String getAdministrador() {
		return administrador;
	}

	public void setAdministrador(String administrador) {
		this.administrador = administrador;
	}

	public FiliadoTO fonteCadastramento(String fonteCadastramento) {
		this.fonteCadastramento = fonteCadastramento;
		return this;
	}

	/**
	 * Get fonteCadastramento
	 * 
	 * @return fonteCadastramento
	 **/
	@ApiModelProperty(value = "")

	public String getFonteCadastramento() {
		return fonteCadastramento;
	}

	public void setFonteCadastramento(String fonteCadastramento) {
		this.fonteCadastramento = fonteCadastramento;
	}

	public FiliadoTO dataInicAdministrador(Date dataInicAdministrador) {
		this.dataInicAdministrador = dataInicAdministrador;
		return this;
	}

	/**
	 * Get dataInicAdministrador
	 * 
	 * @return dataInicAdministrador
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataInicAdministrador() {
		return dataInicAdministrador;
	}

	public void setDataInicAdministrador(Date dataInicAdministrador) {
		this.dataInicAdministrador = dataInicAdministrador;
	}

	public FiliadoTO dataCadastroFonte(Date dataCadastroFonte) {
		this.dataCadastroFonte = dataCadastroFonte;
		return this;
	}

	/**
	 * Get dataCadastroFonte
	 * 
	 * @return dataCadastroFonte
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataCadastroFonte() {
		return dataCadastroFonte;
	}

	public void setDataCadastroFonte(Date dataCadastroFonte) {
		this.dataCadastroFonte = dataCadastroFonte;
	}

	public FiliadoTO nome(String nome) {
		this.nome = nome;
		return this;
	}

	/**
	 * Get nome
	 * 
	 * @return nome
	 **/
	@ApiModelProperty(value = "")

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public FiliadoTO nomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
		return this;
	}

	/**
	 * Get nomeMae
	 * 
	 * @return nomeMae
	 **/
	@ApiModelProperty(value = "")

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}

	public FiliadoTO nomePai(String nomePai) {
		this.nomePai = nomePai;
		return this;
	}

	/**
	 * Get nomePai
	 * 
	 * @return nomePai
	 **/
	@ApiModelProperty(value = "")

	public String getNomePai() {
		return nomePai;
	}

	public void setNomePai(String nomePai) {
		this.nomePai = nomePai;
	}

	public FiliadoTO sexo(String sexo) {
		this.sexo = sexo;
		return this;
	}

	/**
	 * Get sexo
	 * 
	 * @return sexo
	 **/
	@ApiModelProperty(value = "")

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public FiliadoTO codigoSexo(Integer codigoSexo) {
		this.codigoSexo = codigoSexo;
		return this;
	}

	/**
	 * Get codigoSexo
	 * 
	 * @return codigoSexo
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoSexo() {
		return codigoSexo;
	}

	public void setCodigoSexo(Integer codigoSexo) {
		this.codigoSexo = codigoSexo;
	}

	public FiliadoTO estadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
		return this;
	}

	/**
	 * Get estadoCivil
	 * 
	 * @return estadoCivil
	 **/
	@ApiModelProperty(value = "")

	public String getEstadoCivil() {
		return estadoCivil;
	}

	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	public FiliadoTO codigoEstadoCivil(Integer codigoEstadoCivil) {
		this.codigoEstadoCivil = codigoEstadoCivil;
		return this;
	}

	/**
	 * Get codigoEstadoCivil
	 * 
	 * @return codigoEstadoCivil
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoEstadoCivil() {
		return codigoEstadoCivil;
	}

	public void setCodigoEstadoCivil(Integer codigoEstadoCivil) {
		this.codigoEstadoCivil = codigoEstadoCivil;
	}

	public FiliadoTO grauInstrucao(String grauInstrucao) {
		this.grauInstrucao = grauInstrucao;
		return this;
	}

	/**
	 * Get grauInstrucao
	 * 
	 * @return grauInstrucao
	 **/
	@ApiModelProperty(value = "")

	public String getGrauInstrucao() {
		return grauInstrucao;
	}

	public void setGrauInstrucao(String grauInstrucao) {
		this.grauInstrucao = grauInstrucao;
	}

	public FiliadoTO codigoGrauInstrucao(Integer codigoGrauInstrucao) {
		this.codigoGrauInstrucao = codigoGrauInstrucao;
		return this;
	}

	/**
	 * Get codigoGrauInstrucao
	 * 
	 * @return codigoGrauInstrucao
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoGrauInstrucao() {
		return codigoGrauInstrucao;
	}

	public void setCodigoGrauInstrucao(Integer codigoGrauInstrucao) {
		this.codigoGrauInstrucao = codigoGrauInstrucao;
	}

	public FiliadoTO etnia(String etnia) {
		this.etnia = etnia;
		return this;
	}

	/**
	 * Get etnia
	 * 
	 * @return etnia
	 **/
	@ApiModelProperty(value = "")

	public String getEtnia() {
		return etnia;
	}

	public void setEtnia(String etnia) {
		this.etnia = etnia;
	}

	public FiliadoTO codigoEtnia(Integer codigoEtnia) {
		this.codigoEtnia = codigoEtnia;
		return this;
	}

	/**
	 * Get codigoEtnia
	 * 
	 * @return codigoEtnia
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoEtnia() {
		return codigoEtnia;
	}

	public void setCodigoEtnia(Integer codigoEtnia) {
		this.codigoEtnia = codigoEtnia;
	}

	public FiliadoTO dataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
		return this;
	}

	/**
	 * Get dataNascimento
	 * 
	 * @return dataNascimento
	 **/
	@ApiModelProperty(value = "")
	@Valid
	public Date getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public FiliadoTO dataObito(Date dataObito) {
		this.dataObito = dataObito;
		return this;
	}

	/**
	 * Get dataObito
	 * 
	 * @return dataObito
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataObito() {
		return dataObito;
	}

	public void setDataObito(Date dataObito) {
		this.dataObito = dataObito;
	}

	public FiliadoTO dataUltimaAtualizacao(Date dataUltimaAtualizacao) {
		this.dataUltimaAtualizacao = dataUltimaAtualizacao;
		return this;
	}

	/**
	 * Get dataUltimaAtualizacao
	 * 
	 * @return dataUltimaAtualizacao
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataUltimaAtualizacao() {
		return dataUltimaAtualizacao;
	}

	public void setDataUltimaAtualizacao(Date dataUltimaAtualizacao) {
		this.dataUltimaAtualizacao = dataUltimaAtualizacao;
	}

	public FiliadoTO nacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
		return this;
	}

	/**
	 * Get nacionalidade
	 * 
	 * @return nacionalidade
	 **/
	@ApiModelProperty(value = "")

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public FiliadoTO codigoNacionalidade(Integer codigoNacionalidade) {
		this.codigoNacionalidade = codigoNacionalidade;
		return this;
	}

	/**
	 * Get codigoNacionalidade
	 * 
	 * @return codigoNacionalidade
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoNacionalidade() {
		return codigoNacionalidade;
	}

	public void setCodigoNacionalidade(Integer codigoNacionalidade) {
		this.codigoNacionalidade = codigoNacionalidade;
	}

	public FiliadoTO dataChegada(Date dataChegada) {
		this.dataChegada = dataChegada;
		return this;
	}

	/**
	 * Get dataChegada
	 * 
	 * @return dataChegada
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataChegada() {
		return dataChegada;
	}

	public void setDataChegada(Date dataChegada) {
		this.dataChegada = dataChegada;
	}

	public FiliadoTO paisOrigem(String paisOrigem) {
		this.paisOrigem = paisOrigem;
		return this;
	}

	/**
	 * Get paisOrigem
	 * 
	 * @return paisOrigem
	 **/
	@ApiModelProperty(value = "")

	public String getPaisOrigem() {
		return paisOrigem;
	}

	public void setPaisOrigem(String paisOrigem) {
		this.paisOrigem = paisOrigem;
	}

	public FiliadoTO codigoPaisOrigem(Integer codigoPaisOrigem) {
		this.codigoPaisOrigem = codigoPaisOrigem;
		return this;
	}

	/**
	 * Get codigoPaisOrigem
	 * 
	 * @return codigoPaisOrigem
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoPaisOrigem() {
		return codigoPaisOrigem;
	}

	public void setCodigoPaisOrigem(Integer codigoPaisOrigem) {
		this.codigoPaisOrigem = codigoPaisOrigem;
	}

	public FiliadoTO ufOrigem(String ufOrigem) {
		this.ufOrigem = ufOrigem;
		return this;
	}

	/**
	 * Get ufOrigem
	 * 
	 * @return ufOrigem
	 **/
	@ApiModelProperty(value = "")

	public String getUfOrigem() {
		return ufOrigem;
	}

	public void setUfOrigem(String ufOrigem) {
		this.ufOrigem = ufOrigem;
	}

	public FiliadoTO codigoUfOrigem(String codigoUfOrigem) {
		this.codigoUfOrigem = codigoUfOrigem;
		return this;
	}

	/**
	 * Get codigoUfOrigem
	 * 
	 * @return codigoUfOrigem
	 **/
	@ApiModelProperty(value = "")

	public String getCodigoUfOrigem() {
		return codigoUfOrigem;
	}

	public void setCodigoUfOrigem(String codigoUfOrigem) {
		this.codigoUfOrigem = codigoUfOrigem;
	}

	public FiliadoTO municipioOrigem(String municipioOrigem) {
		this.municipioOrigem = municipioOrigem;
		return this;
	}

	/**
	 * Get municipioOrigem
	 * 
	 * @return municipioOrigem
	 **/
	@ApiModelProperty(value = "")

	public String getMunicipioOrigem() {
		return municipioOrigem;
	}

	public void setMunicipioOrigem(String municipioOrigem) {
		this.municipioOrigem = municipioOrigem;
	}

	public FiliadoTO codigoMunicipioOrigem(Integer codigoMunicipioOrigem) {
		this.codigoMunicipioOrigem = codigoMunicipioOrigem;
		return this;
	}

	/**
	 * Get codigoMunicipioOrigem
	 * 
	 * @return codigoMunicipioOrigem
	 **/
	@ApiModelProperty(value = "")

	public Integer getCodigoMunicipioOrigem() {
		return codigoMunicipioOrigem;
	}

	public void setCodigoMunicipioOrigem(Integer codigoMunicipioOrigem) {
		this.codigoMunicipioOrigem = codigoMunicipioOrigem;
	}

	public FiliadoTO nuMunicipioIBGE(Integer nuMunicipioIBGE) {
		this.nuMunicipioIBGE = nuMunicipioIBGE;
		return this;
	}

	/**
	 * Get nuMunicipioIBGE
	 * 
	 * @return nuMunicipioIBGE
	 **/
	@ApiModelProperty(value = "")

	public Integer getNuMunicipioIBGE() {
		return nuMunicipioIBGE;
	}

	public void setNuMunicipioIBGE(Integer nuMunicipioIBGE) {
		this.nuMunicipioIBGE = nuMunicipioIBGE;
	}

	public FiliadoTO cpf(Long cpf) {
		this.cpf = cpf;
		return this;
	}

	/**
	 * Get cpf
	 * 
	 * @return cpf
	 **/
	@ApiModelProperty(value = "")

	public Long getCpf() {
		return cpf;
	}

	public void setCpf(Long cpf) {
		this.cpf = cpf;
	}

	public FiliadoTO listaIdentidadeTO(List<IdentidadeTO> listaIdentidadeTO) {
		this.listaIdentidadeTO = listaIdentidadeTO;
		return this;
	}

	public FiliadoTO addListaIdentidadeTOItem(IdentidadeTO listaIdentidadeTOItem) {
		if (this.listaIdentidadeTO == null) {
			this.listaIdentidadeTO = new ArrayList<IdentidadeTO>();
		}
		this.listaIdentidadeTO.add(listaIdentidadeTOItem);
		return this;
	}

	/**
	 * Get listaIdentidadeTO
	 * 
	 * @return listaIdentidadeTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<IdentidadeTO> getListaIdentidadeTO() {
		return listaIdentidadeTO;
	}

	public void setListaIdentidadeTO(List<IdentidadeTO> listaIdentidadeTO) {
		this.listaIdentidadeTO = listaIdentidadeTO;
	}

	public FiliadoTO identidades(String identidades) {
		this.identidades = identidades;
		return this;
	}

	/**
	 * Get identidades
	 * 
	 * @return identidades
	 **/
	@ApiModelProperty(value = "")

	public String getIdentidades() {
		return identidades;
	}

	public void setIdentidades(String identidades) {
		this.identidades = identidades;
	}

	public FiliadoTO inconsistente(Boolean inconsistente) {
		this.inconsistente = inconsistente;
		return this;
	}

	/**
	 * Get inconsistente
	 * 
	 * @return inconsistente
	 **/
	@ApiModelProperty(value = "")

	public Boolean isInconsistente() {
		return inconsistente;
	}

	public void setInconsistente(Boolean inconsistente) {
		this.inconsistente = inconsistente;
	}

	public FiliadoTO mortePresumida(Boolean mortePresumida) {
		this.mortePresumida = mortePresumida;
		return this;
	}

	/**
	 * Get mortePresumida
	 * 
	 * @return mortePresumida
	 **/
	@ApiModelProperty(value = "")

	public Boolean isMortePresumida() {
		return mortePresumida;
	}

	public void setMortePresumida(Boolean mortePresumida) {
		this.mortePresumida = mortePresumida;
	}

	public FiliadoTO listaCtpsTO(List<CtpsTO> listaCtpsTO) {
		this.listaCtpsTO = listaCtpsTO;
		return this;
	}

	public FiliadoTO addListaCtpsTOItem(CtpsTO listaCtpsTOItem) {
		if (this.listaCtpsTO == null) {
			this.listaCtpsTO = new ArrayList<CtpsTO>();
		}
		this.listaCtpsTO.add(listaCtpsTOItem);
		return this;
	}

	/**
	 * Get listaCtpsTO
	 * 
	 * @return listaCtpsTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<CtpsTO> getListaCtpsTO() {
		return listaCtpsTO;
	}

	public void setListaCtpsTO(List<CtpsTO> listaCtpsTO) {
		this.listaCtpsTO = listaCtpsTO;
	}

	public FiliadoTO ctpss(String ctpss) {
		this.ctpss = ctpss;
		return this;
	}

	/**
	 * Get ctpss
	 * 
	 * @return ctpss
	 **/
	@ApiModelProperty(value = "")

	public String getCtpss() {
		return ctpss;
	}

	public void setCtpss(String ctpss) {
		this.ctpss = ctpss;
	}

	public FiliadoTO tituloEleitorTO(TituloEleitorTO tituloEleitorTO) {
		this.tituloEleitorTO = tituloEleitorTO;
		return this;
	}

	/**
	 * Get tituloEleitorTO
	 * 
	 * @return tituloEleitorTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public TituloEleitorTO getTituloEleitorTO() {
		return tituloEleitorTO;
	}

	public void setTituloEleitorTO(TituloEleitorTO tituloEleitorTO) {
		this.tituloEleitorTO = tituloEleitorTO;
	}

	public FiliadoTO numeroTitulo(String numeroTitulo) {
		this.numeroTitulo = numeroTitulo;
		return this;
	}

	/**
	 * Get numeroTitulo
	 * 
	 * @return numeroTitulo
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroTitulo() {
		return numeroTitulo;
	}

	public void setNumeroTitulo(String numeroTitulo) {
		this.numeroTitulo = numeroTitulo;
	}

	public FiliadoTO ufTitulo(String ufTitulo) {
		this.ufTitulo = ufTitulo;
		return this;
	}

	/**
	 * Get ufTitulo
	 * 
	 * @return ufTitulo
	 **/
	@ApiModelProperty(value = "")

	public String getUfTitulo() {
		return ufTitulo;
	}

	public void setUfTitulo(String ufTitulo) {
		this.ufTitulo = ufTitulo;
	}

	public FiliadoTO dataEmissaoTitulo(Date dataEmissaoTitulo) {
		this.dataEmissaoTitulo = dataEmissaoTitulo;
		return this;
	}

	/**
	 * Get dataEmissaoTitulo
	 * 
	 * @return dataEmissaoTitulo
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataEmissaoTitulo() {
		return dataEmissaoTitulo;
	}

	public void setDataEmissaoTitulo(Date dataEmissaoTitulo) {
		this.dataEmissaoTitulo = dataEmissaoTitulo;
	}

	public FiliadoTO cnhTO(CnhTO cnhTO) {
		this.cnhTO = cnhTO;
		return this;
	}

	/**
	 * Get cnhTO
	 * 
	 * @return cnhTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public CnhTO getCnhTO() {
		return cnhTO;
	}

	public void setCnhTO(CnhTO cnhTO) {
		this.cnhTO = cnhTO;
	}

	public FiliadoTO numeroCnh(String numeroCnh) {
		this.numeroCnh = numeroCnh;
		return this;
	}

	/**
	 * Get numeroCnh
	 * 
	 * @return numeroCnh
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroCnh() {
		return numeroCnh;
	}

	public void setNumeroCnh(String numeroCnh) {
		this.numeroCnh = numeroCnh;
	}

	public FiliadoTO ufCnh(String ufCnh) {
		this.ufCnh = ufCnh;
		return this;
	}

	/**
	 * Get ufCnh
	 * 
	 * @return ufCnh
	 **/
	@ApiModelProperty(value = "")

	public String getUfCnh() {
		return ufCnh;
	}

	public void setUfCnh(String ufCnh) {
		this.ufCnh = ufCnh;
	}

	public FiliadoTO dataEmissaoCnh(Date dataEmissaoCnh) {
		this.dataEmissaoCnh = dataEmissaoCnh;
		return this;
	}

	/**
	 * Get dataEmissaoCnh
	 * 
	 * @return dataEmissaoCnh
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataEmissaoCnh() {
		return dataEmissaoCnh;
	}

	public void setDataEmissaoCnh(Date dataEmissaoCnh) {
		this.dataEmissaoCnh = dataEmissaoCnh;
	}

	public FiliadoTO documentoEstrangeiroTO(DocumentoEstrangeiroTO documentoEstrangeiroTO) {
		this.documentoEstrangeiroTO = documentoEstrangeiroTO;
		return this;
	}

	/**
	 * Get documentoEstrangeiroTO
	 * 
	 * @return documentoEstrangeiroTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public DocumentoEstrangeiroTO getDocumentoEstrangeiroTO() {
		return documentoEstrangeiroTO;
	}

	public void setDocumentoEstrangeiroTO(DocumentoEstrangeiroTO documentoEstrangeiroTO) {
		this.documentoEstrangeiroTO = documentoEstrangeiroTO;
	}

	public FiliadoTO numeroDocEstrangeiro(String numeroDocEstrangeiro) {
		this.numeroDocEstrangeiro = numeroDocEstrangeiro;
		return this;
	}

	/**
	 * Get numeroDocEstrangeiro
	 * 
	 * @return numeroDocEstrangeiro
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroDocEstrangeiro() {
		return numeroDocEstrangeiro;
	}

	public void setNumeroDocEstrangeiro(String numeroDocEstrangeiro) {
		this.numeroDocEstrangeiro = numeroDocEstrangeiro;
	}

	public FiliadoTO dataEmissaoDocEstrangeiro(Date dataEmissaoDocEstrangeiro) {
		this.dataEmissaoDocEstrangeiro = dataEmissaoDocEstrangeiro;
		return this;
	}

	/**
	 * Get dataEmissaoDocEstrangeiro
	 * 
	 * @return dataEmissaoDocEstrangeiro
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataEmissaoDocEstrangeiro() {
		return dataEmissaoDocEstrangeiro;
	}

	public void setDataEmissaoDocEstrangeiro(Date dataEmissaoDocEstrangeiro) {
		this.dataEmissaoDocEstrangeiro = dataEmissaoDocEstrangeiro;
	}

	public FiliadoTO listaMaritimoTO(List<MaritimoTO> listaMaritimoTO) {
		this.listaMaritimoTO = listaMaritimoTO;
		return this;
	}

	public FiliadoTO addListaMaritimoTOItem(MaritimoTO listaMaritimoTOItem) {
		if (this.listaMaritimoTO == null) {
			this.listaMaritimoTO = new ArrayList<MaritimoTO>();
		}
		this.listaMaritimoTO.add(listaMaritimoTOItem);
		return this;
	}

	/**
	 * Get listaMaritimoTO
	 * 
	 * @return listaMaritimoTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<MaritimoTO> getListaMaritimoTO() {
		return listaMaritimoTO;
	}

	public void setListaMaritimoTO(List<MaritimoTO> listaMaritimoTO) {
		this.listaMaritimoTO = listaMaritimoTO;
	}

	public FiliadoTO maritimos(String maritimos) {
		this.maritimos = maritimos;
		return this;
	}

	/**
	 * Get maritimos
	 * 
	 * @return maritimos
	 **/
	@ApiModelProperty(value = "")

	public String getMaritimos() {
		return maritimos;
	}

	public void setMaritimos(String maritimos) {
		this.maritimos = maritimos;
	}

	public FiliadoTO passaporteTO(PassaporteTO passaporteTO) {
		this.passaporteTO = passaporteTO;
		return this;
	}

	/**
	 * Get passaporteTO
	 * 
	 * @return passaporteTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public PassaporteTO getPassaporteTO() {
		return passaporteTO;
	}

	public void setPassaporteTO(PassaporteTO passaporteTO) {
		this.passaporteTO = passaporteTO;
	}

	public FiliadoTO numeroPassaporte(String numeroPassaporte) {
		this.numeroPassaporte = numeroPassaporte;
		return this;
	}

	/**
	 * Get numeroPassaporte
	 * 
	 * @return numeroPassaporte
	 **/
	@ApiModelProperty(value = "")

	public String getNumeroPassaporte() {
		return numeroPassaporte;
	}

	public void setNumeroPassaporte(String numeroPassaporte) {
		this.numeroPassaporte = numeroPassaporte;
	}

	public FiliadoTO seriePassaporte(String seriePassaporte) {
		this.seriePassaporte = seriePassaporte;
		return this;
	}

	/**
	 * Get seriePassaporte
	 * 
	 * @return seriePassaporte
	 **/
	@ApiModelProperty(value = "")

	public String getSeriePassaporte() {
		return seriePassaporte;
	}

	public void setSeriePassaporte(String seriePassaporte) {
		this.seriePassaporte = seriePassaporte;
	}

	public FiliadoTO dataEmissaoPassaporte(Date dataEmissaoPassaporte) {
		this.dataEmissaoPassaporte = dataEmissaoPassaporte;
		return this;
	}

	/**
	 * Get dataEmissaoPassaporte
	 * 
	 * @return dataEmissaoPassaporte
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public Date getDataEmissaoPassaporte() {
		return dataEmissaoPassaporte;
	}

	public void setDataEmissaoPassaporte(Date dataEmissaoPassaporte) {
		this.dataEmissaoPassaporte = dataEmissaoPassaporte;
	}

	public FiliadoTO listaCertidaoCivilTO(List<CertidaoCivilTO> listaCertidaoCivilTO) {
		this.listaCertidaoCivilTO = listaCertidaoCivilTO;
		return this;
	}

	public FiliadoTO addListaCertidaoCivilTOItem(CertidaoCivilTO listaCertidaoCivilTOItem) {
		if (this.listaCertidaoCivilTO == null) {
			this.listaCertidaoCivilTO = new ArrayList<CertidaoCivilTO>();
		}
		this.listaCertidaoCivilTO.add(listaCertidaoCivilTOItem);
		return this;
	}

	/**
	 * Get listaCertidaoCivilTO
	 * 
	 * @return listaCertidaoCivilTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public List<CertidaoCivilTO> getListaCertidaoCivilTO() {
		return listaCertidaoCivilTO;
	}

	public void setListaCertidaoCivilTO(List<CertidaoCivilTO> listaCertidaoCivilTO) {
		this.listaCertidaoCivilTO = listaCertidaoCivilTO;
	}

	public FiliadoTO certidoesCivis(String certidoesCivis) {
		this.certidoesCivis = certidoesCivis;
		return this;
	}

	/**
	 * Get certidoesCivis
	 * 
	 * @return certidoesCivis
	 **/
	@ApiModelProperty(value = "")

	public String getCertidoesCivis() {
		return certidoesCivis;
	}

	public void setCertidoesCivis(String certidoesCivis) {
		this.certidoesCivis = certidoesCivis;
	}

	public FiliadoTO enderecoPrincipalTO(EnderecoTO enderecoPrincipalTO) {
		this.enderecoPrincipalTO = enderecoPrincipalTO;
		return this;
	}

	/**
	 * Get enderecoPrincipalTO
	 * 
	 * @return enderecoPrincipalTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public EnderecoTO getEnderecoPrincipalTO() {
		return enderecoPrincipalTO;
	}

	public void setEnderecoPrincipalTO(EnderecoTO enderecoPrincipalTO) {
		this.enderecoPrincipalTO = enderecoPrincipalTO;
	}

	public FiliadoTO enderecoPrincipal(String enderecoPrincipal) {
		this.enderecoPrincipal = enderecoPrincipal;
		return this;
	}

	/**
	 * Get enderecoPrincipal
	 * 
	 * @return enderecoPrincipal
	 **/
	@ApiModelProperty(value = "")

	public String getEnderecoPrincipal() {
		return enderecoPrincipal;
	}

	public void setEnderecoPrincipal(String enderecoPrincipal) {
		this.enderecoPrincipal = enderecoPrincipal;
	}

	public FiliadoTO enderecoSecundarioTO(EnderecoTO enderecoSecundarioTO) {
		this.enderecoSecundarioTO = enderecoSecundarioTO;
		return this;
	}

	/**
	 * Get enderecoSecundarioTO
	 * 
	 * @return enderecoSecundarioTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public EnderecoTO getEnderecoSecundarioTO() {
		return enderecoSecundarioTO;
	}

	public void setEnderecoSecundarioTO(EnderecoTO enderecoSecundarioTO) {
		this.enderecoSecundarioTO = enderecoSecundarioTO;
	}

	public FiliadoTO enderecoSecundario(String enderecoSecundario) {
		this.enderecoSecundario = enderecoSecundario;
		return this;
	}

	/**
	 * Get enderecoSecundario
	 * 
	 * @return enderecoSecundario
	 **/
	@ApiModelProperty(value = "")

	public String getEnderecoSecundario() {
		return enderecoSecundario;
	}

	public void setEnderecoSecundario(String enderecoSecundario) {
		this.enderecoSecundario = enderecoSecundario;
	}

	public FiliadoTO telComercialTO(ContatoTO telComercialTO) {
		this.telComercialTO = telComercialTO;
		return this;
	}

	/**
	 * Get telComercialTO
	 * 
	 * @return telComercialTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ContatoTO getTelComercialTO() {
		return telComercialTO;
	}

	public void setTelComercialTO(ContatoTO telComercialTO) {
		this.telComercialTO = telComercialTO;
	}

	public FiliadoTO telResidencialTO(ContatoTO telResidencialTO) {
		this.telResidencialTO = telResidencialTO;
		return this;
	}

	/**
	 * Get telResidencialTO
	 * 
	 * @return telResidencialTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ContatoTO getTelResidencialTO() {
		return telResidencialTO;
	}

	public void setTelResidencialTO(ContatoTO telResidencialTO) {
		this.telResidencialTO = telResidencialTO;
	}

	public FiliadoTO celularTO(ContatoTO celularTO) {
		this.celularTO = celularTO;
		return this;
	}

	/**
	 * Get celularTO
	 * 
	 * @return celularTO
	 **/
	@ApiModelProperty(value = "")

	@Valid

	public ContatoTO getCelularTO() {
		return celularTO;
	}

	public void setCelularTO(ContatoTO celularTO) {
		this.celularTO = celularTO;
	}

	public FiliadoTO telResidencial(String telResidencial) {
		this.telResidencial = telResidencial;
		return this;
	}

	/**
	 * Get telResidencial
	 * 
	 * @return telResidencial
	 **/
	@ApiModelProperty(value = "")

	public String getTelResidencial() {
		return telResidencial;
	}

	public void setTelResidencial(String telResidencial) {
		this.telResidencial = telResidencial;
	}

	public FiliadoTO telComercial(String telComercial) {
		this.telComercial = telComercial;
		return this;
	}

	/**
	 * Get telComercial
	 * 
	 * @return telComercial
	 **/
	@ApiModelProperty(value = "")

	public String getTelComercial() {
		return telComercial;
	}

	public void setTelComercial(String telComercial) {
		this.telComercial = telComercial;
	}

	public FiliadoTO celular(String celular) {
		this.celular = celular;
		return this;
	}

	/**
	 * Get celular
	 * 
	 * @return celular
	 **/
	@ApiModelProperty(value = "")

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public FiliadoTO email(String email) {
		this.email = email;
		return this;
	}

	/**
	 * Get email
	 * 
	 * @return email
	 **/
	@ApiModelProperty(value = "")

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public FiliadoTO anoAdministracao(Integer anoAdministracao) {
		this.anoAdministracao = anoAdministracao;
		return this;
	}

	/**
	 * Get anoAdministracao
	 * 
	 * @return anoAdministracao
	 **/
	@ApiModelProperty(value = "")

	public Integer getAnoAdministracao() {
		return anoAdministracao;
	}

	public void setAnoAdministracao(Integer anoAdministracao) {
		this.anoAdministracao = anoAdministracao;
	}

	public FiliadoTO anoAdministracaoAsString(String anoAdministracaoAsString) {
		this.anoAdministracaoAsString = anoAdministracaoAsString;
		return this;
	}

	/**
	 * Get anoAdministracaoAsString
	 * 
	 * @return anoAdministracaoAsString
	 **/
	@ApiModelProperty(value = "")

	public String getAnoAdministracaoAsString() {
		return anoAdministracaoAsString;
	}

	public void setAnoAdministracaoAsString(String anoAdministracaoAsString) {
		this.anoAdministracaoAsString = anoAdministracaoAsString;
	}

	public FiliadoTO dataCadastroFonteAsString(String dataCadastroFonteAsString) {
		this.dataCadastroFonteAsString = dataCadastroFonteAsString;
		return this;
	}

	/**
	 * Get dataCadastroFonteAsString
	 * 
	 * @return dataCadastroFonteAsString
	 **/
	@ApiModelProperty(value = "")

	public String getDataCadastroFonteAsString() {
		return dataCadastroFonteAsString;
	}

	public void setDataCadastroFonteAsString(String dataCadastroFonteAsString) {
		this.dataCadastroFonteAsString = dataCadastroFonteAsString;
	}

	public FiliadoTO dataNascimentoAsString(String dataNascimentoAsString) {
		this.dataNascimentoAsString = dataNascimentoAsString;
		return this;
	}

	/**
	 * Get dataNascimentoAsString
	 * 
	 * @return dataNascimentoAsString
	 **/
	@ApiModelProperty(value = "")

	public String getDataNascimentoAsString() {
		return dataNascimentoAsString;
	}

	public void setDataNascimentoAsString(String dataNascimentoAsString) {
		this.dataNascimentoAsString = dataNascimentoAsString;
	}

	public FiliadoTO dataObitoAsString(String dataObitoAsString) {
		this.dataObitoAsString = dataObitoAsString;
		return this;
	}

	/**
	 * Get dataObitoAsString
	 * 
	 * @return dataObitoAsString
	 **/
	@ApiModelProperty(value = "")

	public String getDataObitoAsString() {
		return dataObitoAsString;
	}

	public void setDataObitoAsString(String dataObitoAsString) {
		this.dataObitoAsString = dataObitoAsString;
	}

	public FiliadoTO dataUltimaAtualizacaoAsString(String dataUltimaAtualizacaoAsString) {
		this.dataUltimaAtualizacaoAsString = dataUltimaAtualizacaoAsString;
		return this;
	}

	/**
	 * Get dataUltimaAtualizacaoAsString
	 * 
	 * @return dataUltimaAtualizacaoAsString
	 **/
	@ApiModelProperty(value = "")

	public String getDataUltimaAtualizacaoAsString() {
		return dataUltimaAtualizacaoAsString;
	}

	public void setDataUltimaAtualizacaoAsString(String dataUltimaAtualizacaoAsString) {
		this.dataUltimaAtualizacaoAsString = dataUltimaAtualizacaoAsString;
	}

	public FiliadoTO dataChegadaAsString(String dataChegadaAsString) {
		this.dataChegadaAsString = dataChegadaAsString;
		return this;
	}

	/**
	 * Get dataChegadaAsString
	 * 
	 * @return dataChegadaAsString
	 **/
	@ApiModelProperty(value = "")

	public String getDataChegadaAsString() {
		return dataChegadaAsString;
	}

	public void setDataChegadaAsString(String dataChegadaAsString) {
		this.dataChegadaAsString = dataChegadaAsString;
	}

	public FiliadoTO titulo(String titulo) {
		this.titulo = titulo;
		return this;
	}

	/**
	 * Get titulo
	 * 
	 * @return titulo
	 **/
	@ApiModelProperty(value = "")

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public FiliadoTO tituloEleitorAsString(String tituloEleitorAsString) {
		this.tituloEleitorAsString = tituloEleitorAsString;
		return this;
	}

	/**
	 * Get tituloEleitorAsString
	 * 
	 * @return tituloEleitorAsString
	 **/
	@ApiModelProperty(value = "")

	public String getTituloEleitorAsString() {
		return tituloEleitorAsString;
	}

	public void setTituloEleitorAsString(String tituloEleitorAsString) {
		this.tituloEleitorAsString = tituloEleitorAsString;
	}

	public FiliadoTO cnh(String cnh) {
		this.cnh = cnh;
		return this;
	}

	/**
	 * Get cnh
	 * 
	 * @return cnh
	 **/
	@ApiModelProperty(value = "")

	public String getCnh() {
		return cnh;
	}

	public void setCnh(String cnh) {
		this.cnh = cnh;
	}

	public FiliadoTO cnhAsString(String cnhAsString) {
		this.cnhAsString = cnhAsString;
		return this;
	}

	/**
	 * Get cnhAsString
	 * 
	 * @return cnhAsString
	 **/
	@ApiModelProperty(value = "")

	public String getCnhAsString() {
		return cnhAsString;
	}

	public void setCnhAsString(String cnhAsString) {
		this.cnhAsString = cnhAsString;
	}

	public FiliadoTO docEstrangeiro(String docEstrangeiro) {
		this.docEstrangeiro = docEstrangeiro;
		return this;
	}

	/**
	 * Get docEstrangeiro
	 * 
	 * @return docEstrangeiro
	 **/
	@ApiModelProperty(value = "")

	public String getDocEstrangeiro() {
		return docEstrangeiro;
	}

	public void setDocEstrangeiro(String docEstrangeiro) {
		this.docEstrangeiro = docEstrangeiro;
	}

	public FiliadoTO docEstrangeiroAsString(String docEstrangeiroAsString) {
		this.docEstrangeiroAsString = docEstrangeiroAsString;
		return this;
	}

	/**
	 * Get docEstrangeiroAsString
	 * 
	 * @return docEstrangeiroAsString
	 **/
	@ApiModelProperty(value = "")

	public String getDocEstrangeiroAsString() {
		return docEstrangeiroAsString;
	}

	public void setDocEstrangeiroAsString(String docEstrangeiroAsString) {
		this.docEstrangeiroAsString = docEstrangeiroAsString;
	}

	public FiliadoTO listaMaritimosAsString(String listaMaritimosAsString) {
		this.listaMaritimosAsString = listaMaritimosAsString;
		return this;
	}

	/**
	 * Get listaMaritimosAsString
	 * 
	 * @return listaMaritimosAsString
	 **/
	@ApiModelProperty(value = "")

	public String getListaMaritimosAsString() {
		return listaMaritimosAsString;
	}

	public void setListaMaritimosAsString(String listaMaritimosAsString) {
		this.listaMaritimosAsString = listaMaritimosAsString;
	}

	public FiliadoTO passaporte(String passaporte) {
		this.passaporte = passaporte;
		return this;
	}

	/**
	 * Get passaporte
	 * 
	 * @return passaporte
	 **/
	@ApiModelProperty(value = "")

	public String getPassaporte() {
		return passaporte;
	}

	public void setPassaporte(String passaporte) {
		this.passaporte = passaporte;
	}

	public FiliadoTO passaporteAsString(String passaporteAsString) {
		this.passaporteAsString = passaporteAsString;
		return this;
	}

	/**
	 * Get passaporteAsString
	 * 
	 * @return passaporteAsString
	 **/
	@ApiModelProperty(value = "")

	public String getPassaporteAsString() {
		return passaporteAsString;
	}

	public void setPassaporteAsString(String passaporteAsString) {
		this.passaporteAsString = passaporteAsString;
	}

	public FiliadoTO listaCertidoesAsString(String listaCertidoesAsString) {
		this.listaCertidoesAsString = listaCertidoesAsString;
		return this;
	}

	/**
	 * Get listaCertidoesAsString
	 * 
	 * @return listaCertidoesAsString
	 **/
	@ApiModelProperty(value = "")

	public String getListaCertidoesAsString() {
		return listaCertidoesAsString;
	}

	public void setListaCertidoesAsString(String listaCertidoesAsString) {
		this.listaCertidoesAsString = listaCertidoesAsString;
	}

	public FiliadoTO enderecoPrincipalAsString(String enderecoPrincipalAsString) {
		this.enderecoPrincipalAsString = enderecoPrincipalAsString;
		return this;
	}

	/**
	 * Get enderecoPrincipalAsString
	 * 
	 * @return enderecoPrincipalAsString
	 **/
	@ApiModelProperty(value = "")

	public String getEnderecoPrincipalAsString() {
		return enderecoPrincipalAsString;
	}

	public void setEnderecoPrincipalAsString(String enderecoPrincipalAsString) {
		this.enderecoPrincipalAsString = enderecoPrincipalAsString;
	}

	public FiliadoTO enderecoSecundarioAsString(String enderecoSecundarioAsString) {
		this.enderecoSecundarioAsString = enderecoSecundarioAsString;
		return this;
	}

	/**
	 * Get enderecoSecundarioAsString
	 * 
	 * @return enderecoSecundarioAsString
	 **/
	@ApiModelProperty(value = "")

	public String getEnderecoSecundarioAsString() {
		return enderecoSecundarioAsString;
	}

	public void setEnderecoSecundarioAsString(String enderecoSecundarioAsString) {
		this.enderecoSecundarioAsString = enderecoSecundarioAsString;
	}

	public FiliadoTO nitFormatado(String nitFormatado) {
		this.nitFormatado = nitFormatado;
		return this;
	}

	/**
	 * Get nitFormatado
	 * 
	 * @return nitFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getNitFormatado() {
		return nitFormatado;
	}

	public void setNitFormatado(String nitFormatado) {
		this.nitFormatado = nitFormatado;
	}

	public FiliadoTO listaIdentidadesAsString(String listaIdentidadesAsString) {
		this.listaIdentidadesAsString = listaIdentidadesAsString;
		return this;
	}

	/**
	 * Get listaIdentidadesAsString
	 * 
	 * @return listaIdentidadesAsString
	 **/
	@ApiModelProperty(value = "")

	public String getListaIdentidadesAsString() {
		return listaIdentidadesAsString;
	}

	public void setListaIdentidadesAsString(String listaIdentidadesAsString) {
		this.listaIdentidadesAsString = listaIdentidadesAsString;
	}

	public FiliadoTO listaCtpsAsString(String listaCtpsAsString) {
		this.listaCtpsAsString = listaCtpsAsString;
		return this;
	}

	/**
	 * Get listaCtpsAsString
	 * 
	 * @return listaCtpsAsString
	 **/
	@ApiModelProperty(value = "")

	public String getListaCtpsAsString() {
		return listaCtpsAsString;
	}

	public void setListaCtpsAsString(String listaCtpsAsString) {
		this.listaCtpsAsString = listaCtpsAsString;
	}

	public FiliadoTO cpfFormatado(String cpfFormatado) {
		this.cpfFormatado = cpfFormatado;
		return this;
	}

	/**
	 * Get cpfFormatado
	 * 
	 * @return cpfFormatado
	 **/
	@ApiModelProperty(value = "")

	public String getCpfFormatado() {
		return cpfFormatado;
	}

	public void setCpfFormatado(String cpfFormatado) {
		this.cpfFormatado = cpfFormatado;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		FiliadoTO filiadoTO = (FiliadoTO) o;
		return Objects.equals(this.nit, filiadoTO.nit) && Objects.equals(this.fonteOrigem, filiadoTO.fonteOrigem)
				&& Objects.equals(this.administrador, filiadoTO.administrador)
				&& Objects.equals(this.fonteCadastramento, filiadoTO.fonteCadastramento)
				&& Objects.equals(this.dataInicAdministrador, filiadoTO.dataInicAdministrador)
				&& Objects.equals(this.dataCadastroFonte, filiadoTO.dataCadastroFonte)
				&& Objects.equals(this.nome, filiadoTO.nome) && Objects.equals(this.nomeMae, filiadoTO.nomeMae)
				&& Objects.equals(this.nomePai, filiadoTO.nomePai) && Objects.equals(this.sexo, filiadoTO.sexo)
				&& Objects.equals(this.codigoSexo, filiadoTO.codigoSexo)
				&& Objects.equals(this.estadoCivil, filiadoTO.estadoCivil)
				&& Objects.equals(this.codigoEstadoCivil, filiadoTO.codigoEstadoCivil)
				&& Objects.equals(this.grauInstrucao, filiadoTO.grauInstrucao)
				&& Objects.equals(this.codigoGrauInstrucao, filiadoTO.codigoGrauInstrucao)
				&& Objects.equals(this.etnia, filiadoTO.etnia)
				&& Objects.equals(this.codigoEtnia, filiadoTO.codigoEtnia)
				&& Objects.equals(this.dataNascimento, filiadoTO.dataNascimento)
				&& Objects.equals(this.dataObito, filiadoTO.dataObito)
				&& Objects.equals(this.dataUltimaAtualizacao, filiadoTO.dataUltimaAtualizacao)
				&& Objects.equals(this.nacionalidade, filiadoTO.nacionalidade)
				&& Objects.equals(this.codigoNacionalidade, filiadoTO.codigoNacionalidade)
				&& Objects.equals(this.dataChegada, filiadoTO.dataChegada)
				&& Objects.equals(this.paisOrigem, filiadoTO.paisOrigem)
				&& Objects.equals(this.codigoPaisOrigem, filiadoTO.codigoPaisOrigem)
				&& Objects.equals(this.ufOrigem, filiadoTO.ufOrigem)
				&& Objects.equals(this.codigoUfOrigem, filiadoTO.codigoUfOrigem)
				&& Objects.equals(this.municipioOrigem, filiadoTO.municipioOrigem)
				&& Objects.equals(this.codigoMunicipioOrigem, filiadoTO.codigoMunicipioOrigem)
				&& Objects.equals(this.nuMunicipioIBGE, filiadoTO.nuMunicipioIBGE)
				&& Objects.equals(this.cpf, filiadoTO.cpf)
				&& Objects.equals(this.listaIdentidadeTO, filiadoTO.listaIdentidadeTO)
				&& Objects.equals(this.identidades, filiadoTO.identidades)
				&& Objects.equals(this.inconsistente, filiadoTO.inconsistente)
				&& Objects.equals(this.mortePresumida, filiadoTO.mortePresumida)
				&& Objects.equals(this.listaCtpsTO, filiadoTO.listaCtpsTO)
				&& Objects.equals(this.ctpss, filiadoTO.ctpss)
				&& Objects.equals(this.tituloEleitorTO, filiadoTO.tituloEleitorTO)
				&& Objects.equals(this.numeroTitulo, filiadoTO.numeroTitulo)
				&& Objects.equals(this.ufTitulo, filiadoTO.ufTitulo)
				&& Objects.equals(this.dataEmissaoTitulo, filiadoTO.dataEmissaoTitulo)
				&& Objects.equals(this.cnhTO, filiadoTO.cnhTO) && Objects.equals(this.numeroCnh, filiadoTO.numeroCnh)
				&& Objects.equals(this.ufCnh, filiadoTO.ufCnh)
				&& Objects.equals(this.dataEmissaoCnh, filiadoTO.dataEmissaoCnh)
				&& Objects.equals(this.documentoEstrangeiroTO, filiadoTO.documentoEstrangeiroTO)
				&& Objects.equals(this.numeroDocEstrangeiro, filiadoTO.numeroDocEstrangeiro)
				&& Objects.equals(this.dataEmissaoDocEstrangeiro, filiadoTO.dataEmissaoDocEstrangeiro)
				&& Objects.equals(this.listaMaritimoTO, filiadoTO.listaMaritimoTO)
				&& Objects.equals(this.maritimos, filiadoTO.maritimos)
				&& Objects.equals(this.passaporteTO, filiadoTO.passaporteTO)
				&& Objects.equals(this.numeroPassaporte, filiadoTO.numeroPassaporte)
				&& Objects.equals(this.seriePassaporte, filiadoTO.seriePassaporte)
				&& Objects.equals(this.dataEmissaoPassaporte, filiadoTO.dataEmissaoPassaporte)
				&& Objects.equals(this.listaCertidaoCivilTO, filiadoTO.listaCertidaoCivilTO)
				&& Objects.equals(this.certidoesCivis, filiadoTO.certidoesCivis)
				&& Objects.equals(this.enderecoPrincipalTO, filiadoTO.enderecoPrincipalTO)
				&& Objects.equals(this.enderecoPrincipal, filiadoTO.enderecoPrincipal)
				&& Objects.equals(this.enderecoSecundarioTO, filiadoTO.enderecoSecundarioTO)
				&& Objects.equals(this.enderecoSecundario, filiadoTO.enderecoSecundario)
				&& Objects.equals(this.telComercialTO, filiadoTO.telComercialTO)
				&& Objects.equals(this.telResidencialTO, filiadoTO.telResidencialTO)
				&& Objects.equals(this.celularTO, filiadoTO.celularTO)
				&& Objects.equals(this.telResidencial, filiadoTO.telResidencial)
				&& Objects.equals(this.telComercial, filiadoTO.telComercial)
				&& Objects.equals(this.celular, filiadoTO.celular) && Objects.equals(this.email, filiadoTO.email)
				&& Objects.equals(this.anoAdministracao, filiadoTO.anoAdministracao)
				&& Objects.equals(this.anoAdministracaoAsString, filiadoTO.anoAdministracaoAsString)
				&& Objects.equals(this.dataCadastroFonteAsString, filiadoTO.dataCadastroFonteAsString)
				&& Objects.equals(this.dataNascimentoAsString, filiadoTO.dataNascimentoAsString)
				&& Objects.equals(this.dataObitoAsString, filiadoTO.dataObitoAsString)
				&& Objects.equals(this.dataUltimaAtualizacaoAsString, filiadoTO.dataUltimaAtualizacaoAsString)
				&& Objects.equals(this.dataChegadaAsString, filiadoTO.dataChegadaAsString)
				&& Objects.equals(this.titulo, filiadoTO.titulo)
				&& Objects.equals(this.tituloEleitorAsString, filiadoTO.tituloEleitorAsString)
				&& Objects.equals(this.cnh, filiadoTO.cnh) && Objects.equals(this.cnhAsString, filiadoTO.cnhAsString)
				&& Objects.equals(this.docEstrangeiro, filiadoTO.docEstrangeiro)
				&& Objects.equals(this.docEstrangeiroAsString, filiadoTO.docEstrangeiroAsString)
				&& Objects.equals(this.listaMaritimosAsString, filiadoTO.listaMaritimosAsString)
				&& Objects.equals(this.passaporte, filiadoTO.passaporte)
				&& Objects.equals(this.passaporteAsString, filiadoTO.passaporteAsString)
				&& Objects.equals(this.listaCertidoesAsString, filiadoTO.listaCertidoesAsString)
				&& Objects.equals(this.enderecoPrincipalAsString, filiadoTO.enderecoPrincipalAsString)
				&& Objects.equals(this.enderecoSecundarioAsString, filiadoTO.enderecoSecundarioAsString)
				&& Objects.equals(this.nitFormatado, filiadoTO.nitFormatado)
				&& Objects.equals(this.listaIdentidadesAsString, filiadoTO.listaIdentidadesAsString)
				&& Objects.equals(this.listaCtpsAsString, filiadoTO.listaCtpsAsString)
				&& Objects.equals(this.cpfFormatado, filiadoTO.cpfFormatado);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nit, fonteOrigem, administrador, fonteCadastramento, dataInicAdministrador,
				dataCadastroFonte, nome, nomeMae, nomePai, sexo, codigoSexo, estadoCivil, codigoEstadoCivil,
				grauInstrucao, codigoGrauInstrucao, etnia, codigoEtnia, dataNascimento, dataObito,
				dataUltimaAtualizacao, nacionalidade, codigoNacionalidade, dataChegada, paisOrigem, codigoPaisOrigem,
				ufOrigem, codigoUfOrigem, municipioOrigem, codigoMunicipioOrigem, nuMunicipioIBGE, cpf,
				listaIdentidadeTO, identidades, inconsistente, mortePresumida, listaCtpsTO, ctpss, tituloEleitorTO,
				numeroTitulo, ufTitulo, dataEmissaoTitulo, cnhTO, numeroCnh, ufCnh, dataEmissaoCnh,
				documentoEstrangeiroTO, numeroDocEstrangeiro, dataEmissaoDocEstrangeiro, listaMaritimoTO, maritimos,
				passaporteTO, numeroPassaporte, seriePassaporte, dataEmissaoPassaporte, listaCertidaoCivilTO,
				certidoesCivis, enderecoPrincipalTO, enderecoPrincipal, enderecoSecundarioTO, enderecoSecundario,
				telComercialTO, telResidencialTO, celularTO, telResidencial, telComercial, celular, email,
				anoAdministracao, anoAdministracaoAsString, dataCadastroFonteAsString, dataNascimentoAsString,
				dataObitoAsString, dataUltimaAtualizacaoAsString, dataChegadaAsString, titulo, tituloEleitorAsString,
				cnh, cnhAsString, docEstrangeiro, docEstrangeiroAsString, listaMaritimosAsString, passaporte,
				passaporteAsString, listaCertidoesAsString, enderecoPrincipalAsString, enderecoSecundarioAsString,
				nitFormatado, listaIdentidadesAsString, listaCtpsAsString, cpfFormatado);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class FiliadoTO {\n");

		sb.append("    nit: ").append(toIndentedString(nit)).append("\n");
		sb.append("    fonteOrigem: ").append(toIndentedString(fonteOrigem)).append("\n");
		sb.append("    administrador: ").append(toIndentedString(administrador)).append("\n");
		sb.append("    fonteCadastramento: ").append(toIndentedString(fonteCadastramento)).append("\n");
		sb.append("    dataInicAdministrador: ").append(toIndentedString(dataInicAdministrador)).append("\n");
		sb.append("    dataCadastroFonte: ").append(toIndentedString(dataCadastroFonte)).append("\n");
		sb.append("    nome: ").append(toIndentedString(nome)).append("\n");
		sb.append("    nomeMae: ").append(toIndentedString(nomeMae)).append("\n");
		sb.append("    nomePai: ").append(toIndentedString(nomePai)).append("\n");
		sb.append("    sexo: ").append(toIndentedString(sexo)).append("\n");
		sb.append("    codigoSexo: ").append(toIndentedString(codigoSexo)).append("\n");
		sb.append("    estadoCivil: ").append(toIndentedString(estadoCivil)).append("\n");
		sb.append("    codigoEstadoCivil: ").append(toIndentedString(codigoEstadoCivil)).append("\n");
		sb.append("    grauInstrucao: ").append(toIndentedString(grauInstrucao)).append("\n");
		sb.append("    codigoGrauInstrucao: ").append(toIndentedString(codigoGrauInstrucao)).append("\n");
		sb.append("    etnia: ").append(toIndentedString(etnia)).append("\n");
		sb.append("    codigoEtnia: ").append(toIndentedString(codigoEtnia)).append("\n");
		sb.append("    dataNascimento: ").append(toIndentedString(dataNascimento)).append("\n");
		sb.append("    dataObito: ").append(toIndentedString(dataObito)).append("\n");
		sb.append("    dataUltimaAtualizacao: ").append(toIndentedString(dataUltimaAtualizacao)).append("\n");
		sb.append("    nacionalidade: ").append(toIndentedString(nacionalidade)).append("\n");
		sb.append("    codigoNacionalidade: ").append(toIndentedString(codigoNacionalidade)).append("\n");
		sb.append("    dataChegada: ").append(toIndentedString(dataChegada)).append("\n");
		sb.append("    paisOrigem: ").append(toIndentedString(paisOrigem)).append("\n");
		sb.append("    codigoPaisOrigem: ").append(toIndentedString(codigoPaisOrigem)).append("\n");
		sb.append("    ufOrigem: ").append(toIndentedString(ufOrigem)).append("\n");
		sb.append("    codigoUfOrigem: ").append(toIndentedString(codigoUfOrigem)).append("\n");
		sb.append("    municipioOrigem: ").append(toIndentedString(municipioOrigem)).append("\n");
		sb.append("    codigoMunicipioOrigem: ").append(toIndentedString(codigoMunicipioOrigem)).append("\n");
		sb.append("    nuMunicipioIBGE: ").append(toIndentedString(nuMunicipioIBGE)).append("\n");
		sb.append("    cpf: ").append(toIndentedString(cpf)).append("\n");
		sb.append("    listaIdentidadeTO: ").append(toIndentedString(listaIdentidadeTO)).append("\n");
		sb.append("    identidades: ").append(toIndentedString(identidades)).append("\n");
		sb.append("    inconsistente: ").append(toIndentedString(inconsistente)).append("\n");
		sb.append("    mortePresumida: ").append(toIndentedString(mortePresumida)).append("\n");
		sb.append("    listaCtpsTO: ").append(toIndentedString(listaCtpsTO)).append("\n");
		sb.append("    ctpss: ").append(toIndentedString(ctpss)).append("\n");
		sb.append("    tituloEleitorTO: ").append(toIndentedString(tituloEleitorTO)).append("\n");
		sb.append("    numeroTitulo: ").append(toIndentedString(numeroTitulo)).append("\n");
		sb.append("    ufTitulo: ").append(toIndentedString(ufTitulo)).append("\n");
		sb.append("    dataEmissaoTitulo: ").append(toIndentedString(dataEmissaoTitulo)).append("\n");
		sb.append("    cnhTO: ").append(toIndentedString(cnhTO)).append("\n");
		sb.append("    numeroCnh: ").append(toIndentedString(numeroCnh)).append("\n");
		sb.append("    ufCnh: ").append(toIndentedString(ufCnh)).append("\n");
		sb.append("    dataEmissaoCnh: ").append(toIndentedString(dataEmissaoCnh)).append("\n");
		sb.append("    documentoEstrangeiroTO: ").append(toIndentedString(documentoEstrangeiroTO)).append("\n");
		sb.append("    numeroDocEstrangeiro: ").append(toIndentedString(numeroDocEstrangeiro)).append("\n");
		sb.append("    dataEmissaoDocEstrangeiro: ").append(toIndentedString(dataEmissaoDocEstrangeiro)).append("\n");
		sb.append("    listaMaritimoTO: ").append(toIndentedString(listaMaritimoTO)).append("\n");
		sb.append("    maritimos: ").append(toIndentedString(maritimos)).append("\n");
		sb.append("    passaporteTO: ").append(toIndentedString(passaporteTO)).append("\n");
		sb.append("    numeroPassaporte: ").append(toIndentedString(numeroPassaporte)).append("\n");
		sb.append("    seriePassaporte: ").append(toIndentedString(seriePassaporte)).append("\n");
		sb.append("    dataEmissaoPassaporte: ").append(toIndentedString(dataEmissaoPassaporte)).append("\n");
		sb.append("    listaCertidaoCivilTO: ").append(toIndentedString(listaCertidaoCivilTO)).append("\n");
		sb.append("    certidoesCivis: ").append(toIndentedString(certidoesCivis)).append("\n");
		sb.append("    enderecoPrincipalTO: ").append(toIndentedString(enderecoPrincipalTO)).append("\n");
		sb.append("    enderecoPrincipal: ").append(toIndentedString(enderecoPrincipal)).append("\n");
		sb.append("    enderecoSecundarioTO: ").append(toIndentedString(enderecoSecundarioTO)).append("\n");
		sb.append("    enderecoSecundario: ").append(toIndentedString(enderecoSecundario)).append("\n");
		sb.append("    telComercialTO: ").append(toIndentedString(telComercialTO)).append("\n");
		sb.append("    telResidencialTO: ").append(toIndentedString(telResidencialTO)).append("\n");
		sb.append("    celularTO: ").append(toIndentedString(celularTO)).append("\n");
		sb.append("    telResidencial: ").append(toIndentedString(telResidencial)).append("\n");
		sb.append("    telComercial: ").append(toIndentedString(telComercial)).append("\n");
		sb.append("    celular: ").append(toIndentedString(celular)).append("\n");
		sb.append("    email: ").append(toIndentedString(email)).append("\n");
		sb.append("    anoAdministracao: ").append(toIndentedString(anoAdministracao)).append("\n");
		sb.append("    anoAdministracaoAsString: ").append(toIndentedString(anoAdministracaoAsString)).append("\n");
		sb.append("    dataCadastroFonteAsString: ").append(toIndentedString(dataCadastroFonteAsString)).append("\n");
		sb.append("    dataNascimentoAsString: ").append(toIndentedString(dataNascimentoAsString)).append("\n");
		sb.append("    dataObitoAsString: ").append(toIndentedString(dataObitoAsString)).append("\n");
		sb.append("    dataUltimaAtualizacaoAsString: ").append(toIndentedString(dataUltimaAtualizacaoAsString))
				.append("\n");
		sb.append("    dataChegadaAsString: ").append(toIndentedString(dataChegadaAsString)).append("\n");
		sb.append("    titulo: ").append(toIndentedString(titulo)).append("\n");
		sb.append("    tituloEleitorAsString: ").append(toIndentedString(tituloEleitorAsString)).append("\n");
		sb.append("    cnh: ").append(toIndentedString(cnh)).append("\n");
		sb.append("    cnhAsString: ").append(toIndentedString(cnhAsString)).append("\n");
		sb.append("    docEstrangeiro: ").append(toIndentedString(docEstrangeiro)).append("\n");
		sb.append("    docEstrangeiroAsString: ").append(toIndentedString(docEstrangeiroAsString)).append("\n");
		sb.append("    listaMaritimosAsString: ").append(toIndentedString(listaMaritimosAsString)).append("\n");
		sb.append("    passaporte: ").append(toIndentedString(passaporte)).append("\n");
		sb.append("    passaporteAsString: ").append(toIndentedString(passaporteAsString)).append("\n");
		sb.append("    listaCertidoesAsString: ").append(toIndentedString(listaCertidoesAsString)).append("\n");
		sb.append("    enderecoPrincipalAsString: ").append(toIndentedString(enderecoPrincipalAsString)).append("\n");
		sb.append("    enderecoSecundarioAsString: ").append(toIndentedString(enderecoSecundarioAsString)).append("\n");
		sb.append("    nitFormatado: ").append(toIndentedString(nitFormatado)).append("\n");
		sb.append("    listaIdentidadesAsString: ").append(toIndentedString(listaIdentidadesAsString)).append("\n");
		sb.append("    listaCtpsAsString: ").append(toIndentedString(listaCtpsAsString)).append("\n");
		sb.append("    cpfFormatado: ").append(toIndentedString(cpfFormatado)).append("\n");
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
