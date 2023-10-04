package br.jus.pdpj.previdenciario.utils;

public class ClientUtil {

	public static String geraBasicAuthorizationHeader(String token) {
		return "Basic " + token;
	}

	public static String geraBearerAuthorization(String token) {
		return "Bearer " + token;
	}
}
