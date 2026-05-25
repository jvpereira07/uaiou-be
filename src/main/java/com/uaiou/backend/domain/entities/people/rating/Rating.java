package com.uaiou.backend.domain.entities.people.rating;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Rating {

    private static final BigDecimal MIN = BigDecimal.ZERO;
    private static final BigDecimal MAX = BigDecimal.valueOf(5);

    private final BigDecimal value;

    public Rating(BigDecimal value) {
        Objects.requireNonNull(value, "Rating não pode ser nulo");

        validate(value);

        // garante exatamente uma casa decimal internamente
        this.value = value.setScale(1, RoundingMode.UNNECESSARY);
    }

    public static Rating of(double value) {
        return new Rating(BigDecimal.valueOf(value));
    }

    public BigDecimal value() {
        return value;
    }

    private void validate(BigDecimal value) {
        if (value.compareTo(MIN) < 0 || value.compareTo(MAX) > 0) {
            throw new IllegalArgumentException(
                    "Rating deve estar entre 0 e 5"
            );
        }

        // verifica se tem mais de 1 casa decimal
        if (value.scale() > 1) {
            throw new IllegalArgumentException(
                    "Rating deve ter no máximo uma casa decimal"
            );
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Rating other)) return false;
        return value.compareTo(other.value) == 0;
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
