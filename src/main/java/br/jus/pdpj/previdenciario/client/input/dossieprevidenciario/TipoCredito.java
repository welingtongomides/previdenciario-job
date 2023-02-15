package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets TipoCredito
 */
public enum TipoCredito {
  
  CREDITO("CREDITO"),
  
  PAB_HISCRE("PAB_HISCRE"),
  
  PAB_SUB("PAB_SUB");

  private String value;

  TipoCredito(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static TipoCredito fromValue(String text) {
    for (TipoCredito b : TipoCredito.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

