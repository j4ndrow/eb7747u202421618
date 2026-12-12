package com.bulkflow.supply.platform.u202421618.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202421618.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Component @RequiredArgsConstructor
public class ApplicationReadyEventHandler {
    private final MaterialSiloRepository repository;
    @EventListener @Transactional

}
