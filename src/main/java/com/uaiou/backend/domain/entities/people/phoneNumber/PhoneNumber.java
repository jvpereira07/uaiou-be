package com.uaiou.backend.domain.entities.people.phoneNumber;

import com.uaiou.backend.domain.exceptions.BlankFieldException;
import com.uaiou.backend.domain.exceptions.InvalidPhoneException;
import com.uaiou.backend.domain.exceptions.NullFieldException;

public class PhoneNumber {

    private final String value;

    public PhoneNumber(String value) {

        validate(value);

        this.value = normalize(value);
    }

    private void validate(String value) {

        if (value == null) {
            throw new NullFieldException("Phone number");
        }

        if (value.isBlank()) {
            throw new BlankFieldException("Phone number");
        }

        String normalized =
                value.replaceAll("[^0-9]", "");

        if (normalized.length() < 10 ||
                normalized.length() > 15) {

            throw new InvalidPhoneException(
                    "Invalid phoneNumber"
            );
        }
    }

    private String normalize(String value) {
        return value.replaceAll("[^0-9]", "");
    }

    public String getValue() {
        return value;
    }
}
