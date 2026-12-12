package com.bulkflow.supply.platform.u202421618.supply.application.internal.commandservices;

import com.bulkflow.supply.platform.u202421618.shared.application.result.*;
import com.bulkflow.supply.platform.u202421618.shared.infrastructure.events.DomainEventPublisher;
import com.bulkflow.supply.platform.u202421618.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202421618.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.exceptions.SupplyException;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.services.DispatchEligibility;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.valueobjects.DispatchStatus;
import com.bulkflow.supply.platform.u202421618.supply.domain.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService {
    private final MaterialSiloRepository silos;
    private final DispatchOrderRepository orders;
    private final DomainEventPublisher publisher;

    /** validates and creates an order */


}
