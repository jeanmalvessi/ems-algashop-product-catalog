package com.algaworks.algashop.productcatalog.application.product.event;

import com.algaworks.algashop.productcatalog.application.OutboundIntegrationEvent;
import com.algaworks.algashop.productcatalog.domain.model.IdGenerator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDelistedIntegrationEvent implements OutboundIntegrationEvent {
    private UUID idempotencyKey = IdGenerator.generateTimeBasedUUID();
    private UUID productId;
    private OffsetDateTime delistedAt;

    @Override
    public String getAggregateId() {
        return productId != null ? productId.toString() : null;
    }
}
