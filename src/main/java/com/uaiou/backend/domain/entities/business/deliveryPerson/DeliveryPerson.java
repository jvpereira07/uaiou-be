package com.uaiou.backend.domain.entities.business.deliveryPerson;

import com.uaiou.backend.domain.entities.business.address.Address;
import com.uaiou.backend.domain.entities.business.deliveryPerson.driverLicense.DriverLicense;
import com.uaiou.backend.domain.entities.business.fiscalCode.FiscalCode;
import com.uaiou.backend.domain.entities.people.rating.Rating;
import com.uaiou.backend.domain.entities.people.user.User;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.time.Instant;
import java.util.UUID;


public class DeliveryPerson {
    private UUID id;
    private User user;
    private String name;
    private Rating rating;
    private Address address;
    private FiscalCode fiscalCode;
    private DriverLicense driverLicense;
    private Instant birthDate;
    private String licensePlate;


    //Methods:
    public DeliveryPerson create(User user, String name, Rating rating, Address address, FiscalCode fiscalCode, DriverLicense driverLicense, Instant birthDate, String licensePlate){
        return new DeliveryPerson(UUID.randomUUID(), user, rating, address, fiscalCode, driverLicense, birthDate,licensePlate);
    }
    public void validade(){
        if(this.id == null){
            throw new ValidationException("Error creating user: Id Required.");
        }
        if(this.name.isBlank() || this.name.length() < 4 ){
            throw new ValidationException("Error creating user: Username must need have more than four character.");
        }
        if(this.birthDate.isAfter(Instant.now())){
            throw new ValidationException("Error creating user: Invalid birth date.");
        }
    }
    //Constructors:

    public DeliveryPerson(UUID id, User user, String name, Rating rating, Address address, FiscalCode fiscalCode, DriverLicense driverLicense, Instant birthDate, String licensePlate) {
        this.id = id;
        this.user = user;
        this.name = name;
        this.rating = rating;
        this.address = address;
        this.fiscalCode = fiscalCode;
        this.driverLicense = driverLicense;
        this.birthDate = birthDate;
        this.licensePlate = licensePlate;
        validade();
    }

    public DeliveryPerson(UUID uuid, User user, Rating rating, Address address, FiscalCode fiscalCode, DriverLicense driverLicense, Instant birthDate, String licensePlate) {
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

    public Rating getRating() {
        return rating;
    }

    public FiscalCode getFiscalCode() {
        return fiscalCode;
    }

    public Address getAddress() {
        return address;
    }

    public DriverLicense getDriverLicense() {
        return driverLicense;
    }

    public Instant getBirthDate() {
        return birthDate;
    }

    public String getLicensePlate() {
        return licensePlate;
    }
}
