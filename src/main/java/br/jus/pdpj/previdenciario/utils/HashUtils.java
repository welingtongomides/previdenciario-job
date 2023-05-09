package br.jus.pdpj.previdenciario.utils;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.OffsetDateTime;

public class HashUtils {

	private static String regex = "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w)";
	private static String formato = "$1-$2-$3-$4-$5";

	private static String hashFromOffsetDateTime() {

		OffsetDateTime o = OffsetDateTime.now();

		MessageDigest md;
		try {
			md = MessageDigest.getInstance("MD5");
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}
		BigInteger hash = new BigInteger(1, md.digest(o.toString().getBytes()));
		return hash.toString(16);
	}

}
