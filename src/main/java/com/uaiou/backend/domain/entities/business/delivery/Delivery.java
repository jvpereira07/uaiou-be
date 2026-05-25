package com.uaiou.backend.domain.entities.business.delivery;

import com.uaiou.backend.domain.entities.business.address.Address;
import com.uaiou.backend.domain.entities.business.deliveryPerson.DeliveryPerson;
import com.uaiou.backend.domain.entities.business.order.Order;
import com.uaiou.backend.domain.exceptions.NullFieldException;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public class Delivery {
    private UUID id;
    private Integer number;
    private DeliveryPerson deliveryPerson;
    private Set<Order> orders;
    private Address address;
    private Instant createdAt;
    private Instant deliveredAt;
    private Boolean isFinished;
    private DeliveryStatus status;
    private BigDecimal value;
    private Boolean paid;

    // Methods
    public Delivery create(Integer number, DeliveryPerson deliveryPerson, Set<Order> orders, Address address, BigDecimal value, Boolean paid){
        return new Delivery(UUID.randomUUID(), number, deliveryPerson, orders, address, Instant.now(), null, false, DeliveryStatus.PENDING, value, paid);
    }

    public void validate(){
        if(this.id == null){
            throw new ValidationException("Error: Id required.");
        }
        if(this.number == null){
            throw new NullFieldException("number");
        }
        if(this.orders == null || this.orders.isEmpty()){
            throw new ValidationException("Error: Orders required.");
        }
        if(this.address == null){
            throw new ValidationException("Error: Address required.");
        }
        if(this.status == null){
            throw new ValidationException("Error: Status required.");
        }
        if(this.value == null){
            throw new NullFieldException("value");
        }
        if(this.paid == null){
            throw new NullFieldException("paid");
        }
    }

    public void markAsDelivered(){
        if(Boolean.TRUE.equals(this.isFinished)){
            return;
        }
        for(Order order : this.orders){
            order.setAsDelivered();
        }
        this.isFinished = true;
        this.deliveredAt = Instant.now();
        this.status = DeliveryStatus.FINISHED;
    }



    // Constructors
    public Delivery(UUID id, Integer number, DeliveryPerson deliveryPerson, Set<Order> orders, Address address, Instant createdAt, Instant deliveredAt, Boolean isFinished, DeliveryStatus status, BigDecimal value, Boolean paid) {
        this.id = id;
        this.number = number;
        this.deliveryPerson = deliveryPerson;
        this.orders = orders;
        this.address = address;
        this.createdAt = createdAt;
        this.deliveredAt = deliveredAt;
        this.isFinished = isFinished;
        this.status = status;
        this.value = value;
        this.paid = paid;
        validate();
    }

    public Delivery(){

    }

    // Getters
    public UUID getId() {
        return id;
    }

    public Integer getNumber() {
        return number;
    }

    public DeliveryPerson getDeliveryPerson() {
        return deliveryPerson;
    }

    public Set<Order> getOrders() {
        return orders;
    }

    public Address getAddress() {
        return address;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getDeliveredAt() {
        return deliveredAt;
    }

    public Boolean getIsFinished() {
        return isFinished;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public BigDecimal getValue() {
        return value;
    }

    public Boolean getPaid() {
        return paid;
    }
}
