package br.jus.pdpj.previdenciario.utils;

import java.util.Locale;

public class Constants {

	public static final Locale DEFAULT_LOCALE = new Locale("pt", "BR");

	public static final String NIT = "NIT";
	public static final String CPF = "CPF";
	public static final String NOME = "NOME";
	public static final String NOME_MAE = "NOME_MAE";
	public static final String DATA_NASCIMENTO = "DATA_NASCIMENTO";
	public static final String CODIGO_AUTENTICIDADE = "CODIGO_AUTENTICIDADE";
	public static final String REIMPRESSAO_AUTENTICIDADE = "REIMPRESSAO_AUTENTICIDADE";
	public static final String URI_QRCODE_AUTENTICIDADE = "URI_QRCODE_AUTENTICIDADE";
	
	public static final String COMPETENCIA_INICIAL = "COMPETENCIA_INICIAL";
	public static final String COMPETENCIA_FINAL = "COMPETENCIA_FINAL";
	public static final String MAPA_NB_HISCRETO = "MAPA_NB_HISCRETO";

	public static final String LOGO_CNJ = "LOGO_CNJ";
	public static final String LOGO_PREVIDENCIARIO = "LOGO_PREVIDENCIARIO";
	public static final String LOGO_PREVIDENCIARIO_BACKGROUND = "LOGO_PREVIDENCIARIO_BACKGROUND";
		
	public static final String TITULO = "TITULO";
	public static final String LOGO_INSS = "LOGO_INSS";
	public static final String LOGO_INSS_BACKGROUND = "LOGO_INSS_BACKGROUND";
	
	public static final String ASSINATURA_PRESIDENTE = "ASSINATURA_PRESIDENTE";
	public static final String LOCAL_DATA = "LOCAL_DATA";
	public static final String DATE_TIME = "DATE_TIME";

	public static final String IMAGEM_TEMPO = "IMAGEM_TEMPO";
	public static final String IMAGEM_ALERTA = "IMAGEM_ALERTA";
	public static final String IMAGEM_MULHER = "IMAGEM_MULHER";
	public static final String IMAGEM_HOMEM = "IMAGEM_HOMEM";

	public static final String DATE_FORMAT_RELATORIO = "dd/MM/yyyy HH:mm:ss";
	public static final String DATE_FORMAT = "dd/MM/yyyy";
	public static final String DATE_FORMAT_HIFEN = "dd-MM-yyyy";
	public static final String DATE_FORMAT_MES_ANO = "MM/yyyy";
	public static final String DATE_FORMAT_MES_ANO_HIFEN = "MM-yyyy";
	public static final String CACHE_DATA_PATTERN = "yyyy-MM-dd'T'HH:mm:ss.SSS";
	public static final String DATE_FORMAT_HIFEN_Z = "yyyy-MM-dd'T'HH:mm:ssXXX"; // 1990-01-01T00:00:00-02:00

	public static final String SEM_HORARIO = "--:--";

	public static final String BLANK = "";
	public static final String PONTO = ".";
	public static final String HIFEN = "-";
	public static final String BARRA = "/";
	public static final String ABRE_PARENTESIS = "(";
	public static final String FECHA_PARENTESIS = ")";
	public static final String ESPACO = " ";
	public static final String VIRGULA = ",";
	public static final String INTERROGACAO = "?";
	public static final String DOIS_PONTOS = ":";

	public static final String SIM = "Sim";
	public static final String NAO = "Não";

	public static final String APPLICATION_PDF = "application/pdf";
	public static final String HEADER_CONTENT_DISPOSITION = "Content-Disposition";
	public static final String HEADER_CONTENT_DISPOSITION_INLINE = "inline; filename=";
	public static final String HEADER_CONTENT_LENGTH = "Content-Length";
	public static final String HEADER_CONTENT_TYPE = "Content-Type";
	public static final String HEADER_ATTACHMENT_FILENAME = "filename=";
	public static final String HEADER_ATTACHMENT_FILENAME_DOWNLOAD = "attachment; filename=";

	public static final String EXIBIR_REMUNERACOES = "exibir_remuneracoes";

	public static final int HTTP_STATUS_MULTIPLE_CHOICE = 300;

	public static final String TITULO_RELATORIO_DADOS_CADASTRAIS_CNIS = "Dados Cadastrais";
	public static final String TITULO_RELATORIO_ELOS_CNIS = "Elos";
	public static final String TITULO_RELATORIO_VINCULOS_CNIS = "Extrato Previdenciário";
	public static final String TITULO_RELATORIO_REMUNERACOES_CNIS = "Extrato Previdenciário";
	public static final String TITULO_RELATORIO_ATIVIDADES_CNIS = "Atividades";
	public static final String TITULO_RELATORIO_MICROFICHAS_CNIS = "Resumo de Recolhimentos em Microfichas";
	public static final String TITULO_RELATORIO_HISTORICO_CREDITOS = "Histórico de Créditos";
	public static final String TITULO_RELATORIO_EXTRATO_CONSIGNACOES = "Histórico de Consignações";
	public static final String TITULO_RELATORIO_LAUDO_SABI = "Laudo Médico Pericial";
	public static final String TITULO_RELATORIO_REQUERIMENTOS_SIBE = "Requerimentos Vinculados";
	public static final String TITULO_SIMULADOR_TEMPO_CONTRIBUICAO = "Simulação de Tempo de Contribuição";
	public static final String TITULO_RELATORIO_CRER = "Comunicação de Decisão";
	public static final String TITULO_RELATORIO_PESSOA_JURIDICA_CNIS = "Pessoa Jurídica";
	public static final String TITULO_RELATORIO_HISTORICO_CONSIGNACOES = "HISTÓRICO DE CONSIGNAÇÕES";
	public static final String TITULO_RELATORIO_CARTA_CONCESSAO = "Carta de Concessão / Memória de Cálculo do Benefício";
	public static final String TITULO_RELATORIO_CONSULTA_REVISAO_BENEFICIO_ARTIGO29 = "Consulta Revisão de Benefício - Artigo 29";
	public static final String TITULO_RELATORIO_CARTA_DRSCI = "Declaração de Regularidade de Situação do Contribuinte Individual - DRSCI";

	public static final String MSG_FORMULARIO_NAO_CADASTRADO = "Não há formulários cadastrados para a consulta";
	public static final String MSG_DOSSIE_NAO_ENCONTRATO = "Não foi encontrado nenhum dossiê com esse protocolo.";

	public static final String MSG_ERRO_DOCUMENTO_INVALIDO = "O documento informado é inválido";
	public static final String MSG_ERRO_CIDADAO_DUPLICADO = "Cidadão com CPF duplicado no CNIS";
	public static final String MSG_ERRO_CIDADAO_NAO_ENCONTRADO = "Nao foi encontrado nenhum cidadao para o numero de documento informado";
	public static final String MSG_ERRO_CPF_MAIS_DE_UM_NIT = "CPF com mais de um nit associado a ele.";
	public static final String MSG_ERRO_SERVIDOR = "Erro desconhecido no servidor";
	public static final String MSG_ERRO_RELATORIO = "Erro ao gerar o relatório";
	public static final String MSG_ERRO_SAT_CENTRAL = "Erro ao acessar o serviço rest do Sat Central";
	public static final String MSG_ERRO_SAT_CENTRAL_COD_AUTENTICIDADE = "Erro ao obter código de autenticidade";
	public static final String MSG_ERRO_SAT_CENTRAL_CONSULTA_POR_COD_AUTENTICIDADE = "Erro ao obter dados de consulta por código de autenticidade";
	public static final String MSG_ERRO_SAT_CENTRAL_INCREMENTAR_CONT_CONSULT_REALIZADAS = "Erro ao incrementar contagem de consultas realizadas";
	public static final String MSG_ERRO_SAT_CENTRAL_OBTER_PARAMETRO = "Erro ao obter parâmetro do SAT Central";

	public static final String MSG_INFORMACAO_NAO_ENCONTRADA = "Nenhuma informação encontrada para o documento informado ";
	public static final String NB_NAO_ENCONTRADO = "Numero de Beneficio nao encontrado.";

	public static final String MSG_NUMERO_INVALIDO = "O número informado é inválido";
	public static final String MSG_NIT_INVALIDO = "NIT inválido";
	public static final String MSG_CPF_INVALIDO = "CPF inválido";
	public static final String MSG_NB_INVALIDO = "NB informado inválido.";
	public static final String MSG_CNPJ_INVALIDO = "CNPJ inválido";
	public static final String MSG_CEI_INVALIDO = "CEI inválido";

	public static final String MSG_CPF_NAO_ENCONTRADO = "Cpf não encontrado";
	public static final String MSG_NIT_NAO_ENCONTRADO = "Nit não encontrado";
	public static final String MSG_CPF_COM_MAIS_DE_UM_CIDADAO = "Mais de um cidadão para o mesmo cpf";
	public static final String MSG_NIT_COM_MAIS_DE_UM_CIDADAO = "Mais de um cidadão para o mesmo nit";

	public static final String MSG_CIDADAO_NAO_ENCONTRADO = "Consulta a Revisão artigo 29 não retornou dados para o cidadão.";

	// SERVICOS REST - HISTORICO
	public static final String NOME_RELATORIO_HISTORICO_CONSIGNACOES = "historico_consignacoes";
	public static final String PARAM_TITULO = "TITULO";
	public static final String PARAM_LOGO_INSS = "LOGO_INSS";
	public static final String PARAM_DATE_TIME = "DATE_TIME";

	public static final int MULTIPLE_CHOICE_EXCEPTION = 300;

	public static final int TIPO_DOCUMENTO_NIT = 0;
	public static final int TIPO_DOCUMENTO_CPF = 1;
	public static final int TIPO_DOCUMENTO_NB = 2;

	public static final int ZERO = 0;
	public static final int UM = 1;
	public static final int DOIS = 2;
	public static final int TRES = 3;
	public static final int SETE = 7;
	public static final int DEZ = 10;
	public static final int ONZE = 11;
	public static final int CEM = 100;
	public static final int SESSENTA = 60;

	public static final int VINTE_E_TRES_HORAS = 23;
	public static final int CINQUENTA_E_NOVE_MINUTOS = 59;
	public static final int CINQUENTA_E_NOVE_SEGUNDOS = 59;

}
