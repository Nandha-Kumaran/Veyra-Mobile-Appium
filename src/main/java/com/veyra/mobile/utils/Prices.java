package com.veyra.mobile.utils;

import java.math.BigDecimal;

public final class Prices {

    private Prices() {
    }

    /** Parses labels such as "$ 29.99" or "$29.99" into a number. */
    public static BigDecimal parse(String label) {
        String digits = label.replaceAll("[^0-9.]", "");
        if (digits.isEmpty()) {
            throw new IllegalArgumentException("No price in label: " + label);
        }
        return new BigDecimal(digits);
    }
}
