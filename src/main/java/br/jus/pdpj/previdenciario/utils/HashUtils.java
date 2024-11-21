package br.jus.pdpj.previdenciario.utils;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.OffsetDateTime;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HashUtils {

	private static String regex = "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w)";
	private static String formato = "$1-$2-$3-$4-$5";

    private static String hashFromOffsetDateTime() {

        OffsetDateTime o = OffsetDateTime.now();
        int randomValue = new Random().nextInt(1_000_000);

        String input = o.toString() + "-" + randomValue;  // Concatena o valor aleatório

        MessageDigest md;
        try {
            md = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        BigInteger hash = new BigInteger(1, md.digest(input.getBytes()));
        return hash.toString(16);
    }

    public static String gerarProtocoloPDPJ() {

        String md5 = hashFromOffsetDateTime();

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(md5);

        final String result = matcher.replaceAll(formato);

        return result;

    }

}
