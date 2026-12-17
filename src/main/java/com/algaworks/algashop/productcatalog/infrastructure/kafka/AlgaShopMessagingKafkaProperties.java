package com.algaworks.algashop.productcatalog.infrastructure.kafka;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@Validated
@Data
@ConfigurationProperties("algashop.messaging.kafka")
public class AlgaShopMessagingKafkaProperties {
    @NotBlank
    private String productEventTopicName;

    @Deprecated
    private String orderEventTopicName;

    @Deprecated
    private String stockEventTopicName;

    @Deprecated
    private String orderEventsConsumerGroup;

    @NotBlank
    private String stockCommandsTopicName;

    @NotBlank
    private String stockCommandsConsumerGroup;
}
