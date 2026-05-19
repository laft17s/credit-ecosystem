package com.laft.credit.domain;

public class Dni {
    private final String value;

    public Dni(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("DNI cannot be null or empty");
        }
        if (!value.matches("\\d{10}")) {
            throw new IllegalArgumentException("DNI must contain exactly 10 digits");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
