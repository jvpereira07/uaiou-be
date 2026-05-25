package com.uaiou.backend.domain.entities.people.establishment;

import com.uaiou.backend.domain.entities.business.address.Address;
import com.uaiou.backend.domain.entities.people.email.Email;
import com.uaiou.backend.domain.entities.business.fiscalCode.FiscalCode;
import com.uaiou.backend.domain.entities.business.fiscalCode.PersonType;
import com.uaiou.backend.domain.entities.people.phoneNumber.PhoneNumber;
import com.uaiou.backend.domain.entities.people.rating.Rating;
import com.uaiou.backend.domain.entities.people.user.User;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.util.UUID;

public class Establishment {
    private UUID id;
    private User user;
    private String name;
    private FiscalCode fiscalCode;
    private Email email;
    private PhoneNumber phoneNumber;
    private Rating rating;
    private Address address;

    //Methods:
    public Establishment create(User user, String name, PersonType personType, String fiscalCode, Email email, PhoneNumber phoneNumber, Rating rating, Address address){
        return new Establishment(user, UUID.randomUUID(), name, personType, fiscalCode, email, phoneNumber, rating,address);
    }
    public void validate(){
        if(this.name.isBlank() || this.name.length() < 4){
            throw new ValidationException("Error: Name must have more than 4 not blank characters.");
        }
    }

    //Constructors
    public Establishment(){

    }

    public Establishment(User user, UUID id, String name, PersonType personType, String fiscalCode, Email email, PhoneNumber phoneNumber, Rating rating,Address address) {
        this.user = user;
        this.id = id;
        this.name = name;
        this.fiscalCode = personType == PersonType.NATURAL_PERSON ? FiscalCode.cpf(fiscalCode) : FiscalCode.cnpj(fiscalCode);
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.rating = rating;
        this.address = address;
        validate();
    }

    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getName() {
        return name;
    }

    public String getFiscalCode() {
        return fiscalCode.toString();
    }

    public Email getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    public Rating getRating() {
        return rating;
    }
}
