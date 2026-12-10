package com.algaworks.algashop.productcatalog.application.stock.management;

import com.algaworks.algashop.productcatalog.application.order.event.OrderItemSnapshot;
import com.algaworks.algashop.productcatalog.application.order.event.OrderPaidIntegrationEvent;
import org.springframework.stereotype.Component;

@Component
@Deprecated
public class OrderPaidIntegrationEventAssembler {

    public StockReservationInput toStockReservationInput(OrderPaidIntegrationEvent event) {
        return StockReservationInput.builder()
                .orderId(event.getOrderId())
                .items(event.getItems().stream()
                        .map(this::toStockReservationItemInput)
                        .toList())
                .build();
    }

    private StockReservationItemInput toStockReservationItemInput(OrderItemSnapshot item) {
        return StockReservationItemInput.builder()
                .productId(item.productId())
                .quantity(item.quantity())
                .build();
    }
}
