package com.uaiou.backend.domain.entities.people.user;

import com.uaiou.backend.domain.entities.people.email.Email;
import com.uaiou.backend.domain.entities.people.phoneNumber.PhoneNumber;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.time.Instant;
import java.util.UUID;

public class User {
    private UUID id;
    private String username;
    private Email email;
    private PhoneNumber phoneNumber;
    private Boolean active;
    private Instant createdAt;
    private String passwordHash;


    //Methods
    public User create(String username, String email, String phoneNumber, String passwordHash){
        return new User(UUID.randomUUID(), username,email, phoneNumber, true,Instant.now(),passwordHash);
    }
    //Validate
    public void validate(){
        if(this.id == null){
            throw new ValidationException("Error creating user: Id Required.");
        }
        if(this.username.isBlank() || this.username.length() < 4 ){
            throw new ValidationException("Error creating user: Username must need have more than four character.");
        }
        if(this.passwordHash.isBlank() || this.passwordHash.length() < 32 ){
            throw new ValidationException("Error creating user: Password must be a valid hash.");
        }


    }
    //Constructors
    public User(){

    }

    public User(UUID id, String username, String phoneNumber, String email, Boolean active, Instant createdAt, String passwordHash) {
        this.id = id;
        this.username = username;
        this.phoneNumber = new PhoneNumber(phoneNumber);
        this.email = new Email(email);
        this.active = active;
        this.createdAt = createdAt;
        this.passwordHash = passwordHash;
        validate();
    }

    //getters
    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Email getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    public Boolean getActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

}
