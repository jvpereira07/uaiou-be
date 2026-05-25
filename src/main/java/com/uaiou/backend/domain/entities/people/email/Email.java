package com.uaiou.backend.domain.entities.people.email;

import com.uaiou.backend.domain.exceptions.BlankFieldException;
import com.uaiou.backend.domain.exceptions.InvalidEmailException;
import com.uaiou.backend.domain.exceptions.NullFieldException;

public class Email {

    private final String value;

    public Email(String value) {
        validate(value);
        this.value = value.toLowerCase();
    }

    private void validate(String value) {

        if (value == null) {
            throw new NullFieldException("Email");
        }

        if (value.isBlank()) {
            throw new BlankFieldException("Email");
        }

        String regex =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (!value.matches(regex)) {
            throw new InvalidEmailException(
                    "Formato de e-mail inválido"
            );
        }
    }

    public String getValue() {
        return value;
    }
}
