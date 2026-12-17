package com.algaworks.algashop.productcatalog.domain.model.stock;

import com.algaworks.algashop.productcatalog.domain.model.DomainEntityNotFoundException;

import java.util.UUID;

public class StockReservationNotFoundException extends DomainEntityNotFoundException {
    public StockReservationNotFoundException(UUID reservationId) {
        super(String.format("Stock reservation with id %s was not found", reservationId));
    }
}
