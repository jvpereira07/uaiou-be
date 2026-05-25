package com.uaiou.backend.domain.entities.business.order;

import com.uaiou.backend.domain.entities.business.address.Address;
import com.uaiou.backend.domain.entities.people.establishment.Establishment;
import com.uaiou.backend.domain.exceptions.BlankFieldException;
import com.uaiou.backend.domain.exceptions.NullFieldException;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.time.Instant;
import java.util.UUID;

public class Order {
    private UUID id;
    private Integer number;
    private String name;
    private OrderSpecifics specifics;
    private Address address;
    private Establishment establishment;
    private Instant createdAt;
    private Instant deliveredAt;
    private Boolean delivered;
    private OrderType type;

    //Methods:
    public Order create(String name,Integer number, OrderSpecifics specifics, Address address, Establishment establishment, OrderType type){
        return new Order(name, UUID.randomUUID(),number, specifics, address,establishment, Instant.now(), null, type,false);
    }
    public void setAsDelivered(){
        if(this.delivered){
            return;
        }
        this.delivered = true;
        this.deliveredAt = Instant.now();
    }

    public void validate(){
        if(this.name.isBlank()){
            throw new BlankFieldException("name");
        }
        if(this.number == null){
            throw new NullFieldException("order");
        }
        if(this.address == null){
            throw new ValidationException("Error: Address cannot be empty.");
        }
        if(this.establishment == null){
            throw new ValidationException("Error: Order must have an Establishment.");
        }

    }
    public Order(String name, UUID id, Integer number, OrderSpecifics specifics, Address address, Establishment establishment, Instant createdAt, Instant delivedAt, OrderType type, Boolean delivered) {
        this.name = name;
        this.id = id;
        this.number = number;
        this.specifics = specifics;
        this.address = address;
        this.establishment = establishment;
        this.createdAt = createdAt;
        this.deliveredAt = delivedAt;
        this.type = type;
        this.delivered = delivered;
        validate();
    }
    public Order(){

    }

    public Integer getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }

    public Address getAddress() {
        return address;
    }

    public OrderSpecifics getSpecifics() {
        return specifics;
    }

    public Establishment getEstablishment() {
        return establishment;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getDeliveredAt() {
        return deliveredAt;
    }

    public Boolean getDelivered() {
        return delivered;
    }

    public OrderType getType() {
        return type;
    }
}
