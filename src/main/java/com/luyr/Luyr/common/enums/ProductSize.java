package com.luyr.Luyr.common.enums;

import java.util.Arrays;

public enum ProductSize {
    PP,
    P,
    M,
    G,
    GG,
    XGG,
    EXGG;

    public static ProductSize from(String value) {
        if (value == null) {
            return null;
        }

        String normalized = value.strip();
        return Arrays.stream(values())
                .filter(c -> c.name().equalsIgnoreCase(normalized))
                .findFirst()
                .orElse(null);
    }
}
