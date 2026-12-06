package com.algaworks.algashop.productcatalog.application;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public interface IntegrationEvent {
    @JsonIgnore
    String getAggregateId();
    @JsonIgnore
    default UUID getIdempotencyKey() {
        return null;
    }
}
