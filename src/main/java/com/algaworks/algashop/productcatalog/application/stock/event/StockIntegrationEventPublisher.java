package com.algaworks.algashop.productcatalog.application.stock.event;

import com.algaworks.algashop.productcatalog.application.OutboundIntegrationEvent;

@Deprecated
public interface StockIntegrationEventPublisher {
    void send(OutboundIntegrationEvent event);
}
