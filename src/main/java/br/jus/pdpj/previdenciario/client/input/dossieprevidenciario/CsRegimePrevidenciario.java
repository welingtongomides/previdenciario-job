package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets CsRegimePrevidenciario
 */
public enum CsRegimePrevidenciario {
  
  RPPS("RPPS"),
  
  RGPS("RGPS"),
  
  RPSE("RPSE"),
  
  INDETERMINADO("Indeterminado");

  private String value;

  CsRegimePrevidenciario(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static CsRegimePrevidenciario fromValue(String text) {
    for (CsRegimePrevidenciario b : CsRegimePrevidenciario.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

