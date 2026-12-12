package com.algaworks.algashop.productcatalog.application.product.event;

import com.algaworks.algashop.productcatalog.application.OutboundIntegrationEvent;

public interface ProductIntegrationEventPublisher {
    void send(OutboundIntegrationEvent event);
}
