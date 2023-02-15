package br.jus.pdpj.previdenciario.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ServicoEnum {

	//Genericos
	TCDJTRF5("TCDJTRF5", "Cumprimento de Demanda Judicial"),
	JUDATCBLE("JUDATCBLE", "JUD - Implantar Benefício - Aposentadoria por Tempo de Contribuição Urbana"),
	JUDAVERS("JUDAVERS", "JUD - Emitir Averbação (PRISMA ou CNIS)"),
	JUDINSTAJ("JUDINSTAJ", "JUD - Fornecer Informações/Despacho"),
	JUDSTC("JUDSTC", "JUD - Simular Tempo de Contribuição"),	
	JUDCEB("JUDCEB", "JUD - Cessar Benefício"),

	//BPC e BI
	JUDBAI("JUDBAI", "JUD - Implantar Benefício Assistencial ao Idoso"),
	JUDBAPD("JUDBAPD", "JUD - Implantar Benefício Assistencial à Pessoa Com Deficiência"),
	JUDAD("JUDAD", "JUD - Implantar Benefício - Auxílio-Doença"),
	JUDADAC("JUDADAC", "JUD - Implantar Benefício - Auxílio-Doença Acidentário"),	
	JUDAPINV("JUDAPINV", "JUD - Implantar Benefício - Aposentadoria por Invalidez"),
	JUDAPINVAC("JUDAPINVAC", "JUD - Implantar Benefício - Aposentadoria por Invalidez Acidentária"),

	//Não mapeados
	JUDCANADMB("JUDCANADMB","JUD - Concluir Análise Administrativa de Benefício"),
	JUDDESDESA("JUDDESDESA","JUD - Desfazer Desaposentação"),
	JUDEXCTC("JUDEXCTC","JUD - Emitir CTC"),
	JUDEMCRED("JUDEMCRED","JUD - Emitir Crédito"),
	JUDEMGPS("JUDEMGPS","JUD - Emitir GPS"),
	JUDEXCSG("JUDEXCSG","JUD - Excluir Consignação"),
	JUDCPPROC("JUDCPPROC","JUD - Fornecer Processo Administrativo Previdenciário"),
	JUDRPPFE("JUDRPPFE","JUD - Fornecer Prontuário de Reabilitação Profissional à Procuradoria"),
	JUDSTSP("JUDSTSP","JUD - Fornecer Telas dos Sistemas Previdenciários"),
	JUDAPESP("JUDAPESP","JUD - Implantar Benefício - Aposentadoria Especial"),
	JUDIMBIAP("JUDIMBIAP","JUD - Implantar Benefício - Aposentadoria por Idade Urbana"),
	JUDAPDI("JUDAPDI","JUD - Implantar Benefício - Aposentadoria por Idade da Pessoa com Deficiência"),
	JUDAPTCDI("JUDAPTCDI","JUD - Implantar Benefício - Aposentadoria por Tempo de Contribuição da Pessoa com Deficiência"),
	JUDAPTCPR("JUDAPTCPR","JUD - Implantar Benefício - Aposentadoria por Tempo de Contribuição do Professor"),
	JUDAUXAC("JUDAUXAC","JUD - Implantar Benefício - Auxílio-Acidente"),
	JUDAUXACQN("JUDAUXACQN","JUD - Implantar Benefício - Auxílio-Acidente Decorrente de Acidente de Qualquer Natureza"),
	JUDPMAREC("JUDPMAREC","JUD - Implantar Benefício - Auxílio-Reclusão"),
	JUDPEH("JUDPEH","JUD - Implantar Benefício - Pensão Especial Hanseníase"),
	JUDPMVSB("JUDPMVSB","JUD - Implantar Benefício - Pensão Mensal Vitalícia do Seringueiro (Soldado da Borracha)"),
	JUDPMVSTAL("JUDPMVSTAL","JUD - Implantar Benefício - Pensão Mensal Vitalícia por Síndrome de Talidomida"),
	JUDPM("JUDPM","JUD - Implantar Benefício - Pensão por Morte"),
	JUDPMAC("JUDPMAC","JUD - Implantar Benefício - Pensão por Morte Acidentária"),
	JUDPMEXCOM("JUDPMEXCOM","JUD - Implantar Benefício - Pensão por Morte de Ex-Combatente"),
	JUDPRSM("JUDPRSM","JUD - Implantar Benefício - Prorrogação de Salário-Maternidade"),
	JUDRBPCDM("JUDRBPCDM","JUD - Implantar Benefício - Salário-Maternidade"),
	JUDSD("JUDSD","JUD - Implantar Benefício - Seguro-Defeso"),
	JUDIMAJOR("JUDIMAJOR","JUD - Inserir Majoração de 25% em Benefício"),
	JUDIIR("JUDIIR","JUD - Inserir/Retirar Isenção de Imposto de Renda"),
	JUDREJA("JUDREJA","JUD - Realizar Justificação Administrativa"),
	JUDRESBN("JUDRESBN","JUD - Restabelecer Benefício"),
	JUDRESBIAS("JUDRESBIAS","JUD - Restabelecer Benefício por Incapacidade ou Assistencial"),
	JUDRREVIA("JUDRREVIA","JUD - Revisar Benefício Por Incapacidade ou Benefício Assistencial"),
	JUDRBPPMR("JUDRBPPMR","JUD - Revisar Benefício Programado"),
	JUDSUSBE("JUDSUSBE","JUD - Suspender Benefício"),
	JUDPMVDEPS("JUDPMVDEPS","JUD Implantar Benefício - Pensão Mensal Vitalícia do Dependente do Seringueiro (Soldado da Borracha)");

	private String value;
	private String nome;

	ServicoEnum(String value) {
		this.value = value;
	}

	ServicoEnum(String value, String name) {
		this.value = value;
		this.nome = name;
	}

	public String getValue() {
		return value;
	}

	public String getNome() {
		return nome;
	}

	@Override
	@JsonValue
	public String toString() {
		return String.valueOf(value);
	}

	@JsonCreator
	public static ServicoEnum fromValue(String text) {
		for (ServicoEnum b : ServicoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b;
			}
		}
		return null;
	}

	@JsonCreator
	public static String nomeFrom(String text) {
		for (ServicoEnum b : ServicoEnum.values()) {
			if (String.valueOf(b.value).equals(text)) {
				return b.getNome();
			}
		}
		return null;
	}

}
