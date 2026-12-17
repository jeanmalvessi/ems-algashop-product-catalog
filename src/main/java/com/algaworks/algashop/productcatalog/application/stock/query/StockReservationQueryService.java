package com.algaworks.algashop.productcatalog.application.stock.query;

import java.util.UUID;

public interface StockReservationQueryService {
    StockReservationOutput findById(UUID reservationId);
}
