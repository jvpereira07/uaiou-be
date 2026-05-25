package com.uaiou.backend.domain.entities.business.order;

import java.util.UUID;

public class OrderType {
    private UUID id;
    private String name;
    private String description;

    public OrderType(UUID id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public OrderType() {

    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }
}
