package com.algaworks.algashop.productcatalog.application.stock.event;

import com.algaworks.algashop.productcatalog.application.IntegrationEvent;

public interface StockIntegrationEventPublisher {
    void send(IntegrationEvent event);
}
