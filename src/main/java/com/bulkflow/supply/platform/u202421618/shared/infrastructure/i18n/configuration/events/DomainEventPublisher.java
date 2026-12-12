package com.bulkflow.supply.platform.u202421618.shared.infrastructure.i18n.configuration.events;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
@Component @RequiredArgsConstructor
public class DomainEventPublisher {
    private final ApplicationEventPublisher publisher;
    public void publish(Object event) { publisher.publishEvent(event); }
}
