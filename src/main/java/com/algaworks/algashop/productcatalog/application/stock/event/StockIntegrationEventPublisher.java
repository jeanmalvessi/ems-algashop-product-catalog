package com.algaworks.algashop.productcatalog.application.stock.event;

import com.algaworks.algashop.productcatalog.application.IntegrationEvent;

@Deprecated
public interface StockIntegrationEventPublisher {
    void send(IntegrationEvent event);
}
