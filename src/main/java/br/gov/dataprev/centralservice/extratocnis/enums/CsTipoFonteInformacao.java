package br.gov.dataprev.centralservice.extratocnis.enums;

import java.util.ArrayList;
import java.util.List;

//import br.gov.dataprev.formdin.anotacoes.client.MetaDado;

public enum CsTipoFonteInformacao {

									GFIP((byte) 1, "GFIP"),
									GFIP_INFORMATIVA((byte) 2, "GFIP Informativa"),
									RAIS_MOVIMENTO((byte) 3, "RAIS Movimento"),
									CAGED_MOVIMENTO((byte) 4, "CAGED Movimento"),
									eSOCIAL((byte) 5, "E-Social"),
									INSS((byte) 6, "INSS"),
									INSS_JUDICIAL((byte) 7, "INSS Judicial"),
									INSS_RECURSAL((byte) 8, "INSS Recursal"),
									CI_MOVIMENTO((byte) 20, "CI Movimento"),
									MIGRA_CNISVR((byte) 30, "Migra CNISVR"),
									FGTS_MIGRACAO((byte) 50, "FGTS Migração"),
									FGTS_Informativo((byte) 51, "FGTS Informativo"),
									IRREGULAR((byte) 10, "Irregular"),
									GPS((byte) 100, "GPS"),
									NAO_INFORMADA((byte) 255, "Não Informada");

	private static final List<CsTipoFonteInformacao> prevalenciaFontesInformacao = new ArrayList<CsTipoFonteInformacao>();

	static {
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.CAGED_MOVIMENTO);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.FGTS_Informativo);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.GFIP_INFORMATIVA);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.RAIS_MOVIMENTO);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.FGTS_MIGRACAO);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.GFIP);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.eSOCIAL);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.MIGRA_CNISVR);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.INSS);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.INSS_RECURSAL);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.INSS_JUDICIAL);
		prevalenciaFontesInformacao.add(CsTipoFonteInformacao.IRREGULAR);
	}

	private final Byte codigo;

	private final String descricao;

	private CsTipoFonteInformacao(Byte codigo, String descricao) {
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

	public static CsTipoFonteInformacao valueOf(Byte codigo) {
		for (CsTipoFonteInformacao tipo : values()) {
			if (tipo.getCodigo().equals(codigo)) {
				return tipo;
			}
		}
		return null;
	}

	/**
	 * Método utilizado para obter a prevalência das fontes de informação.
	 * 
	 * @param tipoFonteInformacao Objeto CsTipoFonteInformacao.
	 * @return Número que identifica a prevalência das fontes de informação. Se a fonte de informação não existir na
	 *         lista de prevalência será retornado -1.
	 */
	public static int obterPrevalencia(CsTipoFonteInformacao tipoFonteInformacao) {
		return prevalenciaFontesInformacao.indexOf(tipoFonteInformacao);
	}

	public boolean ehFonteINSS() {
		return equals(INSS) || equals(INSS_JUDICIAL) || equals(INSS_RECURSAL);
	}

	public boolean ehFonteINSSouMigraVR() {
		return equals(INSS) || equals(INSS_JUDICIAL) || equals(INSS_RECURSAL) || equals(MIGRA_CNISVR);
	}

	/**
	 * @see java.lang.Enum#toString()
	 */
	@Override
	public String toString() {
		return descricao;
	}
}
