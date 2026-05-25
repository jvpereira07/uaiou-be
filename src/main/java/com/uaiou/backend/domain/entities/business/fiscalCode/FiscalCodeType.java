package com.uaiou.backend.domain.entities.business.fiscalCode;

public enum FiscalCodeType {
    CPF(PersonType.NATURAL_PERSON),
    CNPJ(PersonType.LEGAL_PERSON);

    private final PersonType personType;

    FiscalCodeType(PersonType personType) {
        this.personType = personType;
    }
    public PersonType getPersonType(){
        return personType;
    }
}
