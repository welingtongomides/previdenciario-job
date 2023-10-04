package br.jus.pdpj.previdenciario.client.input.dossieprevidenciario;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets CsTipoFonteInformacao
 */
public enum CsTipoFonteInformacao {
  
  GFIP("GFIP"),
  
  GFIP_INFORMATIVA("GFIP Informativa"),
  
  RAIS_MOVIMENTO("RAIS Movimento"),
  
  CAGED_MOVIMENTO("CAGED Movimento"),
  
  E_SOCIAL("E-Social"),
  
  INSS("INSS"),
  
  INSS_JUDICIAL("INSS Judicial"),
  
  INSS_RECURSAL("INSS Recursal"),
  
  CI_MOVIMENTO("CI Movimento"),
  
  MIGRA_CNISVR("Migra CNISVR"),
  
  FGTS_MIGRA_O("FGTS Migração"),
  
  FGTS_INFORMATIVO("FGTS Informativo"),
  
  IRREGULAR("Irregular"),
  
  GPS("GPS"),
  
  N_O_INFORMADA("Não Informada");

  private String value;

  CsTipoFonteInformacao(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static CsTipoFonteInformacao fromValue(String text) {
    for (CsTipoFonteInformacao b : CsTipoFonteInformacao.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

