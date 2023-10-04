package br.jus.pdpj.previdenciario.utils;

import java.text.NumberFormat;
import java.text.ParseException;

public class ValidateCpfCnpj {
	private static final int[] pesoCPF = { 11, 10, 9, 8, 7, 6, 5, 4, 3, 2 };
	private static final int[] pesoCNPJ = { 6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };

	public static boolean isValidCpfCnpj(String cpfCnpj) {
		return (isValidCPF(cpfCnpj) || isValidCNPJ(cpfCnpj));
	}

	public static boolean isValidCpfCnpj(Long cpfCnpj) {
		return (isValidCPF(cpfCnpj) || isValidCNPJ(cpfCnpj));
	}

	public static boolean isValidCPF(Long numCpf) {
		return isValidCPF(String.format("%011d", numCpf));
	}

	public static boolean isValidCPF(String cpf) {
		cpf = cpf.trim().replaceAll("\\D", "");
		if ((cpf == null) || (cpf.length() != 11))
			return false;

		for (int j = 0; j < 10; j++)
			if (padLeft(Integer.toString(j), Character.forDigit(j, 10)).equals(cpf))
				return false;

		Integer digito1 = calcularDigito(cpf.substring(0, 9), pesoCPF);
		Integer digito2 = calcularDigito(cpf.substring(0, 9) + digito1, pesoCPF);
		return cpf.equals(cpf.substring(0, 9) + digito1.toString() + digito2.toString());
	}

	public static boolean isValidCNPJ(Long numCnpj) {
		return isValidCNPJ(String.format("%014d", numCnpj));
	}

	public static boolean isValidCNPJ(String cnpj) {
		cnpj = cnpj.trim().replaceAll("\\D", "");
		if ((cnpj == null) || (cnpj.length() != 14))
			return false;

		Integer digito1 = calcularDigito(cnpj.substring(0, 12), pesoCNPJ);
		Integer digito2 = calcularDigito(cnpj.substring(0, 12) + digito1, pesoCNPJ);
		return cnpj.equals(cnpj.substring(0, 12) + digito1.toString() + digito2.toString());
	}

	public static boolean isNullOrZero(final String cpfNumber) {
		
		 Number number = null;
		 
		try {
			number = NumberFormat.getInstance().parse(cpfNumber);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return number == null || (number instanceof Integer ? number.intValue() == 0
				: number instanceof Long ? number.longValue() == 0
						: number instanceof Double ? number.doubleValue() == 0
								: number instanceof Short ? number.shortValue() == 0 : number.floatValue() == 0);
	}

	private static int calcularDigito(String str, int[] peso) {
		int soma = 0;
		for (int indice = str.length() - 1, digito; indice >= 0; indice--) {
			digito = Integer.parseInt(str.substring(indice, indice + 1));
			soma += digito * peso[peso.length - str.length() + indice];
		}
		soma = 11 - soma % 11;
		return soma > 9 ? 0 : soma;
	}

	private static String padLeft(String text, char character) {
		return String.format("%11s", text).replace(' ', character);
	}

}
