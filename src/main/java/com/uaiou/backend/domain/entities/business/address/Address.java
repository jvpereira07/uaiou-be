package com.uaiou.backend.domain.entities.business.address;

import com.uaiou.backend.domain.exceptions.BlankFieldException;
import com.uaiou.backend.domain.exceptions.NullFieldException;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.util.UUID;

public class Address {
    private UUID id;
    private String line1;
    private String line2;
    private String city;
    private String state;
    private PostalCode postalCode;
    private String neighborhood;
    private Coordinates coordinates;

    public Address create(String line1, String line2, String city, String state, String postalCode, String neighborhood, double latitude, double longitude){
        return new Address(UUID.randomUUID(), line1, line2, city, state, postalCode, neighborhood, latitude, longitude);
    }

    private void validate(){
        if(this.id == null){
            throw new ValidationException("Error: Id required.");
        }
        if(this.line1 == null){
            throw new NullFieldException("Line1");
        }
        if(this.line1.isBlank()){
            throw new BlankFieldException("Line1");
        }
        if(this.city == null){
            throw new NullFieldException("City");
        }
        if(this.city.isBlank()){
            throw new BlankFieldException("City");
        }
        if(this.state == null){
            throw new NullFieldException("State");
        }
        if(this.state.isBlank()){
            throw new BlankFieldException("State");
        }
        if(this.postalCode == null){
            throw new ValidationException("Error: Postal code required.");
        }
        if(this.neighborhood == null){
            throw new NullFieldException("Neighborhood");
        }
        if(this.neighborhood.isBlank()){
            throw new BlankFieldException("Neighborhood");
        }
        if(this.coordinates == null){
            throw new ValidationException("Error: Coordinates required.");
        }
    }

    public Address(UUID id, String line1, String line2, String city, String state, String postalCode, String neighborhood, double latitude, double longitude) {
        this.id = id;
        this.line1 = line1;
        this.line2 = line2;
        this.city = city;
        this.state = state;
        this.postalCode = new PostalCode(postalCode);
        this.neighborhood = neighborhood;
        this.coordinates = new Coordinates(latitude,longitude);
        validate();

    }

    public UUID getId() {
        return id;
    }

    public String getLine1() {
        return line1;
    }

    public String getLine2() {
        return line2;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public PostalCode getPostalCode() {
        return postalCode;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public String getNeighborhood() {
        return neighborhood;
    }
}
