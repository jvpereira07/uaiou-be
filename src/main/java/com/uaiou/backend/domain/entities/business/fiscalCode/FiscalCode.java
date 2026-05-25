package com.uaiou.backend.domain.entities.business.fiscalCode;
import java.util.Objects;

public final class FiscalCode {

    private final String value;
    private final FiscalCodeType type;

    private FiscalCode(String value, FiscalCodeType type) {
        Objects.requireNonNull(value, "Fiscal Code cannot be null");
        Objects.requireNonNull(type, "Type Cannot be null");

        String normalized = normalize(value);

        validate(normalized, type);

        this.value = normalized;
        this.type = type;
    }

    public static FiscalCode cpf(String value) {
        return new FiscalCode(value, FiscalCodeType.CPF);
    }

    public static FiscalCode cnpj(String value) {
        return new FiscalCode(value, FiscalCodeType.CNPJ);
    }

    private String normalize(String value) {
        StringBuilder result = new StringBuilder();

        for (char c : value.toCharArray()) {
            if (Character.isDigit(c)) {
                result.append(c);
            }
        }

        return result.toString();
    }

    private void validate(String value, FiscalCodeType type) {
        switch (type) {
            case CPF -> {
                if (!isValidCPF(value)) {
                    throw new IllegalArgumentException("CPF inválido");
                }
            }

            case CNPJ -> {
                if (!isValidCNPJ(value)) {
                    throw new IllegalArgumentException("CNPJ inválido");
                }
            }
        }
    }

    private boolean isValidCPF(String cpf) {

        if (cpf.length() != 11)
            return false;

        // evita 11111111111, 22222222222...
        if (cpf.chars().distinct().count() == 1)
            return false;

        int sum = 0;

        for (int i = 0; i < 9; i++) {
            sum += (cpf.charAt(i) - '0') * (10 - i);
        }

        int firstDigit = 11 - (sum % 11);

        if (firstDigit >= 10)
            firstDigit = 0;

        if (firstDigit != cpf.charAt(9) - '0')
            return false;

        sum = 0;

        for (int i = 0; i < 10; i++) {
            sum += (cpf.charAt(i) - '0') * (11 - i);
        }

        int secondDigit = 11 - (sum % 11);

        if (secondDigit >= 10)
            secondDigit = 0;

        return secondDigit == cpf.charAt(10) - '0';
    }

    private boolean isValidCNPJ(String cnpj) {

        if (cnpj.length() != 14)
            return false;

        if (cnpj.chars().distinct().count() == 1)
            return false;

        int[] firstWeights = {
                5,4,3,2,9,8,7,6,5,4,3,2
        };

        int[] secondWeights = {
                6,5,4,3,2,9,8,7,6,5,4,3,2
        };

        int sum = 0;

        for (int i = 0; i < 12; i++) {
            sum +=
                    (cnpj.charAt(i) - '0')
                            * firstWeights[i];
        }

        int firstDigit = sum % 11;

        firstDigit =
                firstDigit < 2
                        ? 0
                        : 11 - firstDigit;

        if (firstDigit != cnpj.charAt(12) - '0')
            return false;

        sum = 0;

        for (int i = 0; i < 13; i++) {
            sum +=
                    (cnpj.charAt(i) - '0')
                            * secondWeights[i];
        }

        int secondDigit = sum % 11;

        secondDigit =
                secondDigit < 2
                        ? 0
                        : 11 - secondDigit;

        return secondDigit == cnpj.charAt(13) - '0';
    }

    public String value() {
        return value;
    }

    public FiscalCodeType type() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (!(o instanceof FiscalCode other))
            return false;

        return value.equals(other.value)
                && type == other.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value, type);
    }

    @Override
    public String toString() {
        return value;
    }
}
