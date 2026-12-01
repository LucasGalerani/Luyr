package com.luyr.Luyr.common.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashUtil {
    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder();

    public static String toHash(String input) {
        return ENCODER.encode(input);
    }
}
