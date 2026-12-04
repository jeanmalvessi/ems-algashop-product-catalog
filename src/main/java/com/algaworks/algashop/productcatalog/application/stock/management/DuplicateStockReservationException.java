package com.algaworks.algashop.productcatalog.application.stock.management;

import com.algaworks.algashop.productcatalog.domain.model.DomainException;

public class DuplicateStockReservationException extends DomainException {

    public DuplicateStockReservationException(String orderId) {
        super("Reservation already exists for order " + orderId);
    }

    public DuplicateStockReservationException(String orderId, Throwable cause) {
        super("Reservation already exists for order " + orderId, cause);
    }
}
