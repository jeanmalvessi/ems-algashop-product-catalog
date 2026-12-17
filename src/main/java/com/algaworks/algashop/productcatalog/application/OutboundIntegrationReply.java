package com.algaworks.algashop.productcatalog.application;

import com.fasterxml.jackson.annotation.JsonIgnore;

public interface OutboundIntegrationReply {
    @JsonIgnore
    String getAggregateId();
}
