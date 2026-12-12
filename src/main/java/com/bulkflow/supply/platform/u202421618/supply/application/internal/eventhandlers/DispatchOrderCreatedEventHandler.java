package com.bulkflow.supply.platform.u202421618.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u202421618.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.exceptions.SupplyException;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.services.DispatchEligibility;
import com.bulkflow.supply.platform.u202421618.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.*;


@Component @RequiredArgsConstructor
public class DispatchOrderCreatedEventHandler {
    private final MaterialSiloRepository repository;
    @EventListener @Transactional(propagation=Propagation.MANDATORY)
    public void on(DispatchOrderCreatedEvent event) {
        var snapshot=repository.findById(event.siloId()).orElseThrow(() -> new SupplyException(404,"silo.notFound"));
        var silo=snapshot.silo();
        if (event.orderId().equals(silo.getActiveOrderId())) return;
        DispatchEligibility.validate(silo,event.requestedQuantity());
        silo.reserve(event.orderId(),event.requestedQuantity());
        repository.update(snapshot);
    }
}
