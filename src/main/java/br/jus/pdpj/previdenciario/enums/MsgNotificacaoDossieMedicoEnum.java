package br.jus.pdpj.previdenciario.enums;

public enum MsgNotificacaoDossieMedicoEnum {

	MSG_JA_EXISTE_PEDIDO_REGISTRO_DOSSIE_PARA_CPF_INFORMADO(1, "Já existe um pedido de registro de dossiê médico para o CPF informado."), 
	MSG_DOSSIE_REGISTRADO_COM_SUCESSO(2, "Dossiê médico registrado com sucesso.");

	private final Integer codigo;
	
	private final String desricao;

	private MsgNotificacaoDossieMedicoEnum(Integer codigo, String desricao) {
		this.codigo = codigo;
		this.desricao = desricao;
	}

	public Integer getCodigo() {
		return this.codigo;
	}

	public String getDesricao() {
		return desricao;
	}

	public static MsgNotificacaoDossieMedicoEnum fromCodigo(Integer codigo) {
		switch (codigo) {
        case 1:  return MsgNotificacaoDossieMedicoEnum.MSG_JA_EXISTE_PEDIDO_REGISTRO_DOSSIE_PARA_CPF_INFORMADO;
        case 2:  return MsgNotificacaoDossieMedicoEnum.MSG_DOSSIE_REGISTRADO_COM_SUCESSO;        
        default:
            throw new IllegalArgumentException("Codigo [" + codigo + "] não suportado.");
        }
	}
}
