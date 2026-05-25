package com.uaiou.backend.domain.entities.business.address;

import com.uaiou.backend.domain.exceptions.ValidationException;

import java.util.Objects;

public final class PostalCode {

    private static final int LENGTH = 8;

    private final String value;

    public PostalCode(String value) {

        Objects.requireNonNull(
                value,
                "Postal code cannot be null."
        );

        String normalized =
                normalize(value);

        validate(normalized);

        this.value = normalized;
    }

    private String normalize(String value) {

        StringBuilder result =
                new StringBuilder();

        for (char c : value.toCharArray()) {

            if (Character.isDigit(c)) {
                result.append(c);
            }
            else if (c != '-') {
                throw new ValidationException(
                        "Postal code have invalid characters."
                );
            }
        }

        return result.toString();
    }

    private void validate(String value) {

        if (value.length() != LENGTH) {
            throw new ValidationException(
                    "Postal code must have 8 digits."
            );
        }
    }

    public String value() {
        return value;
    }

    public String formatted() {
        return value.substring(0,5)
                + "-"
                + value.substring(5);
    }

    @Override
    public boolean equals(Object o) {

        if (this == o)
            return true;

        if (!(o instanceof PostalCode other))
            return false;

        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return formatted();
    }
}
