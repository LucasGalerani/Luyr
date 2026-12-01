package com.luyr.Luyr.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@AllArgsConstructor
@Getter
public enum ProductCategory {
    CAMISETA("Camiseta"),
    CAMISA("Camisa"),
    REGATA("Regata"),
    BLUSA("Blusa"),
    MOLETOM("Moletom"),
    JAQUETA("Jaqueta"),
    CASACO("Casaco"),
    COLETE("Colete"),
    CROPPED("Cropped"),
    HOODIE("Hoodie"),
    CALCA("Calça"),
    CALCA_CARGO("Calça Cargo"),
    CALCA_JOGGER("Calça Jogger"),
    BERMUDA("Bermuda"),
    SHORTS("Shorts"),
    VESTIDO("Vestido"),
    MACACAO("Macacão"),
    BONE("Boné"),
    CINTO("Cinto"),
    MOCHILA("Mochila"),
    OCULOS("Óculos"),
    TENIS("Tênis"),
    BOTA("Bota"),
    CHINELO_SLIDE("Chinelo Slide");

    private final String label;

    public static ProductCategory from(String value) {
        if (value == null) {
            return null;
        }

        String normalized = value.strip();
        return Arrays.stream(values())
                .filter(c -> c.name().equalsIgnoreCase(normalized) || c.getLabel().equalsIgnoreCase(normalized))
                .findFirst()
                .orElse(null);
    }
}
