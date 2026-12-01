package com.luyr.Luyr.common.util;

import java.util.regex.Pattern;

public class CPFUtil {
    private static final String CPF_REGEX = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}";

    public static boolean isValidCPF(String cpf) {
        if (cpf == null || !isValidCPFFormat(cpf)) {
            return false;
        }

        cpf = cpf.replaceAll("[^0-9]", "");

        if (cpf.length() != 11 || !cpf.matches("\\d+") || cpf.chars().distinct().count() == 1) {
            return false;
        }

        int[] cpfDigits = new int[11];
        for (int i = 0; i < 11; i++) {
            cpfDigits[i] = Character.getNumericValue(cpf.charAt(i));
        }

        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += cpfDigits[i] * (10 - i);
        }
        int firstDigit = (sum * 10) % 11;
        if (firstDigit == 10 || firstDigit == 11) {
            firstDigit = 0;
        }

        sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += cpfDigits[i] * (11 - i);
        }
        int secondDigit = (sum * 10) % 11;
        if (secondDigit == 10 || secondDigit == 11) {
            secondDigit = 0;
        }

        return cpfDigits[9] == firstDigit && cpfDigits[10] == secondDigit;
    }

    private static boolean isValidCPFFormat(String cpf) {
        return Pattern.matches(CPF_REGEX, cpf);
    }
}
