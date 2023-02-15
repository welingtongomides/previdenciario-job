package br.gov.dataprev.centralservice.extratocnis.enums;

import java.util.ArrayList;
import java.util.List;

//import br.gov.dataprev.formdin.anotacoes.client.MetaDado;

public enum CsTipoFiliado {

							NAO_INFORMADO((byte) 0, "Não Informado"),
							EMPREGADO((byte) 1, "Empregado"),
							TRABALHADOR_AVULSO((byte) 2, "Trabalhador Avulso"),
							EMPREGADO_DOMESTICO((byte) 3, "Empregado Doméstico"),
							EMPREGADOR((byte) 4, "Empresário / Empregador"),
							AUTONOMO((byte) 5, "Autônomo"),
							EQUIPARADO_AUTONOMO((byte) 6, "Equiparado a Autônomo"),
							CONTRIBUINTE_INDIVIDUAL((byte) 7, "Contribuinte Individual"),
							CONTRIBUINTE_EM_DOBRO((byte) 8, "Contribuinte em Dobro"),
							FACULTATIVO((byte) 9, "Facultativo"),
							EMPREGADOR_RURAL((byte) 10, "Empregador Rural"),
							SEGURADO_ESPECIAL((byte) 11, "Segurado Especial"),
							MILITAR((byte) 12, "Serviço Militar Obrigatório"),
							ESTUDANTE((byte) 13, "Estudante"),
							AUXILIARLOCAL((byte) 14, "Auxiliar Local"),
							POSSUIDOR_EVENTO_PREVIDENCIARIO((byte) 15, "Possuidor de evento previdenciário"),
							INFORMACAO_DIRIGENTE_SINDICAL(
									(byte) 127, "Informação eSocial de Dirigente Sindical prestada por Sindicato");

	private final Byte codigo;
	private final String descricao;

	private CsTipoFiliado(Byte codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	//@MetaDado(descricao = "Código")
	public Byte getCodigo() {
		return codigo;
	}

	//@MetaDado(descricao = "Descrição")
	public String getDescricao() {
		return descricao;
	}

	public String getLabel() {
		return descricao;
	}

	public static CsTipoFiliado valueOf(Byte codigo) {
		for (CsTipoFiliado tipo : values()) {
			if (tipo.getCodigo().equals(codigo)) {
				return tipo;
			}
		}
		return null;
	}

	public static List<CsTipoFiliado> obterTiposFiliadoQuePossuemAtividades() {
		List<CsTipoFiliado> listaTiposFiliados = new ArrayList<CsTipoFiliado>();
		listaTiposFiliados.add(CsTipoFiliado.AUTONOMO);
		listaTiposFiliados.add(CsTipoFiliado.CONTRIBUINTE_EM_DOBRO);
		listaTiposFiliados.add(CsTipoFiliado.CONTRIBUINTE_INDIVIDUAL);
		listaTiposFiliados.add(CsTipoFiliado.EMPREGADO_DOMESTICO);
		listaTiposFiliados.add(CsTipoFiliado.EMPREGADOR);
		listaTiposFiliados.add(CsTipoFiliado.EMPREGADOR_RURAL);
		listaTiposFiliados.add(CsTipoFiliado.EQUIPARADO_AUTONOMO);
		listaTiposFiliados.add(CsTipoFiliado.FACULTATIVO);
		listaTiposFiliados.add(CsTipoFiliado.SEGURADO_ESPECIAL);
		return listaTiposFiliados;
	}

	/**
	 * @see java.lang.Enum#toString()
	 */
	@Override
	public String toString() {
		return descricao;
	}

}
