package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets CsNaturezaOcupacao
 */
public enum CsNaturezaOcupacao {
  
  URBANA("Urbana"),
  
  RURAL("Rural"),
  
  N_O_IDENTIFICADO("Não Identificado");

  private String value;

  CsNaturezaOcupacao(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static CsNaturezaOcupacao fromValue(String text) {
    for (CsNaturezaOcupacao b : CsNaturezaOcupacao.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

