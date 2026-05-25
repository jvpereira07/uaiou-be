package com.uaiou.backend.domain.entities.business.evaluation;

import com.uaiou.backend.domain.entities.business.deliveryPerson.DeliveryPerson;
import com.uaiou.backend.domain.entities.people.establishment.Establishment;
import com.uaiou.backend.domain.entities.people.rating.Rating;
import com.uaiou.backend.domain.exceptions.BlankFieldException;
import com.uaiou.backend.domain.exceptions.NullFieldException;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.time.Instant;
import java.util.UUID;

public class Evaluation {
    private UUID id;
    private Rating rating;
    private String note;
    private Instant createdAt;
    private Establishment establishment;
    private DeliveryPerson deliveryPerson;
    private EvaluationType type;

    // Factory
    public Evaluation create(Rating rating, String note, Establishment establishment, DeliveryPerson deliveryPerson, EvaluationType type){
        return new Evaluation(UUID.randomUUID(), rating, note, Instant.now(), establishment, deliveryPerson, type);
    }

    // Validation
    public void validate(){
        if(this.id == null){
            throw new ValidationException("Error: Id required.");
        }
        if(this.rating == null){
            throw new NullFieldException("rating");
        }
        if(this.type == null){
            throw new NullFieldException("type");
        }
        if(this.note == null){
            throw new NullFieldException("note");
        }
        if(this.note.isBlank()){
            throw new BlankFieldException("note");
        }

        if(this.type == EvaluationType.ESTABLISHMENT_EVALUATION && this.establishment == null){
            throw new ValidationException("Error: Establishment required for this evaluation type.");
        }
        if(this.type == EvaluationType.DELIVERY_EVALUATION && this.deliveryPerson == null){
            throw new ValidationException("Error: DeliveryPerson required for this evaluation type.");
        }
    }

    // Update methods
    public void updateRating(Rating rating){
        if(rating == null){
            throw new NullFieldException("rating");
        }
        this.rating = rating;
    }

    public void updateNote(String note){
        if(note == null){
            throw new NullFieldException("note");
        }
        if(note.isBlank()){
            throw new BlankFieldException("note");
        }
        this.note = note;
    }

    public void updateType(EvaluationType type){
        if(type == null){
            throw new NullFieldException("type");
        }
        this.type = type;
    }

    public void updateEstablishment(Establishment establishment){
        if(establishment == null){
            throw new NullFieldException("establishment");
        }
        this.establishment = establishment;
    }

    public void updateDeliveryPerson(DeliveryPerson deliveryPerson){
        if(deliveryPerson == null){
            throw new NullFieldException("deliveryPerson");
        }
        this.deliveryPerson = deliveryPerson;
    }

    // Constructors
    public Evaluation(UUID id, Rating rating, String note, Instant createdAt, Establishment establishment, DeliveryPerson deliveryPerson, EvaluationType type) {
        this.id = id;
        this.rating = rating;
        this.note = note;
        this.createdAt = createdAt;
        this.establishment = establishment;
        this.deliveryPerson = deliveryPerson;
        this.type = type;
        validate();
    }

    public Evaluation(){

    }

    // Getters
    public UUID getId() {
        return id;
    }

    public Rating getRating() {
        return rating;
    }

    public String getNote() {
        return note;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Establishment getEstablishment() {
        return establishment;
    }

    public DeliveryPerson getDeliveryPerson() {
        return deliveryPerson;
    }

    public EvaluationType getType() {
        return type;
    }
}
