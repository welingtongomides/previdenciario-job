package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets CsTipoFiliado
 */
public enum CsTipoFiliado {
  
  N_O_INFORMADO("Não Informado"),
  
  EMPREGADO("Empregado"),
  
  TRABALHADOR_AVULSO("Trabalhador Avulso"),
  
  EMPREGADO_DOM_STICO("Empregado Doméstico"),
  
  EMPRES_RIO_EMPREGADOR("Empresário / Empregador"),
  
  AUT_NOMO("Autônomo"),
  
  EQUIPARADO_A_AUT_NOMO("Equiparado a Autônomo"),
  
  CONTRIBUINTE_INDIVIDUAL("Contribuinte Individual"),
  
  CONTRIBUINTE_EM_DOBRO("Contribuinte em Dobro"),
  
  FACULTATIVO("Facultativo"),
  
  EMPREGADOR_RURAL("Empregador Rural"),
  
  SEGURADO_ESPECIAL("Segurado Especial"),
  
  SERVI_O_MILITAR_OBRIGAT_RIO("Serviço Militar Obrigatório"),
  
  ESTUDANTE("Estudante"),
  
  AUXILIAR_LOCAL("Auxiliar Local"),
  
  POSSUIDOR_DE_EVENTO_PREVIDENCI_RIO("Possuidor de evento previdenciário"),
  
  INFORMA_O_ESOCIAL_DE_DIRIGENTE_SINDICAL_PRESTADA_POR_SINDICATO("Informação eSocial de Dirigente Sindical prestada por Sindicato");

  private String value;

  CsTipoFiliado(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static CsTipoFiliado fromValue(String text) {
    for (CsTipoFiliado b : CsTipoFiliado.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

