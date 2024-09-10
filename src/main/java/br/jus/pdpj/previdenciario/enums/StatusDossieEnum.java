package br.jus.pdpj.previdenciario.enums;

public enum StatusDossieEnum {

	PEDIDO_RECEPCIONADO(0, "Pedido Recepcionado"),
	AGUARDANDO_PROCESSAMENTO(1, "Aguardando Processamento"), 
	PROCESSADO_COM_SUCESSO(2, "Processado com Sucesso"),
	PROCESSADO_COM_ERROR(3, "Processado com Error"), 
	PROCESSADO_ENTREGUE(4, "Processado e Entregue com Sucesso"),
	FINALIZADO(5, "Finalizado"), 
	ENVIADO(6, "Enviado"), 
	CANCELADO_POR_REQUISICAO(7, "Cancelado Por Requisição"),

	PROCESSANDO(8, "Processando"), 
	FINALIZADO_CIDADAO_NAO_ENCONTRADO(9, "Finalizado cidadão não encontrado"),

	// SUMPRIMIR ESSES - COLOCAR NA FILA DE RETENTATIVA
	PROCESSANDO_COM_FALHA(10, "Processando com falha"), 
	FINALIZADO_COM_FALHA(11, "Processado com falha"),
	FINALIZADO_POR_FALHA(12, "Finalizado por falha"),

	FINALIZADO_BENEFICIO_NAO_ENCONTRADO(13, "Finalizado benefício não encontrado"),
	
	PROCESSADO_COM_ERROR_PDPJ(14, "Processado com erro na PDPJ"),

	PROCESSADO_BENEFICIO_NAO_ENCONTRADO(15, "Processado benefício não encontrado"),
	PROCESSADO_CREDITO_NAO_ENCONTRADO(16, "Processado crédito não encontrado"),
	ERROR_AO_RECEBER_PEDIDO_PDPJ(17, "Erro ao receber pedido pelo PDPJ"),
	
	PROCESSAMENTO_COM_FALHA_NA_DATAPREV_ENVIE_UMA_NOVA_REQUISICAO(18, "Processamento com falha na DataPrev, envie uma nova Requisição."),
	PROCESSADO_LAUDOS_SABI_NAO_ENCONTRADO(19, "Processado Laudos SABI não encontrado"),

	// SUMPRIMIR ESSES - COLOCAR NA FILA DE RETENTATIVA
	ERROR(99, "Error");

	private final Integer codigo;

	private final String desricao;

	private StatusDossieEnum(Integer codigo, String desricao) {
		this.codigo = codigo;
		this.desricao = desricao;
	}

	public Integer getCodigo() {
		return this.codigo;
	}

	public String getDesricao() {
		return desricao;
	}

	public static StatusDossieEnum fromCodigo(Integer codigo) {
		switch (codigo) {
		case 1:
			return StatusDossieEnum.AGUARDANDO_PROCESSAMENTO;
		case 2:
			return StatusDossieEnum.PROCESSADO_COM_SUCESSO;
		case 3:
			return StatusDossieEnum.PROCESSADO_COM_ERROR;
		case 4:
			return StatusDossieEnum.ERROR;
		default:
			throw new IllegalArgumentException("Codigo [" + codigo + "] não suportado.");
		}
	}

	// TODO manter
	public static boolean isFinishedOrder(String status) {
		switch (status) {
		case "PROCESSADO_COM_SUCESSO":
			return true;
		case "PROCESSADO_ENTREGUE":
			return true;
		case "FINALIZADO":
			return true;
		case "ENVIADO":
			return true;
		case "FINALIZADO_BENEFICIO_NAO_ENCONTRADO":
			return true;
		case "FINALIZADO_CIDADAO_NAO_ENCONTRADO":
			return true;
		case "CANCELADO_POR_REQUISICAO":
			return true;
		case "FINALIZADO_COM_FALHA":
			return true;
		case "FINALIZADO_POR_FALHA":
			return true;
		default:
			return false;
		}
	}

	public static boolean isDossieProcessando(String status) {
		switch (status) {
		case "AGUARDANDO_PROCESSAMENTO":
			return true;
		case "PROCESSANDO":
			return true;
		default:
			return false;
		}
	}

	public static boolean isNotDossieProcessando(String status) {
		switch (status) {
		case "AGUARDANDO_PROCESSAMENTO":
			return false;
		case "PROCESSANDO":
			return false;
		default:
			return true;
		}
	}

	public static boolean isDossieErroOrFalha(String status) {
		switch (status) {
		case "PROCESSADO_COM_ERROR":
			return true;
		case "PROCESSANDO_COM_FALHA":
			return true;
		case "FINALIZADO_COM_FALHA":
			return true;
		case "FINALIZADO_POR_FALHA":
			return true;
		case "PROCESSADO_COM_ERROR_PDPJ":
			return true;
		default:
			return false;
		}
	}

	// TODO manter
	public static boolean isDossieFinalizado(String status) {
		switch (status) {
		case "PROCESSADO_COM_SUCESSO":
			return true;
		case "PROCESSADO_ENTREGUE":
			return true;
		case "FINALIZADO":
			return true;
		case "ENVIADO":
			return true;
		case "FINALIZADO_BENEFICIO_NAO_ENCONTRADO":
			return true;
		case "FINALIZADO_CIDADAO_NAO_ENCONTRADO":
			return true;
		default:
			return false;
		}
	}

}
