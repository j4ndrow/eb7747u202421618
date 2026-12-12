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

    @Override @Transactional
    public Result<DispatchOrder,ApplicationError> handle(CreateDispatchOrderCommand command) {
        DispatchOrder order;
        try {
            order=new DispatchOrder(null,command.siloId(),command.productionLineCode(),command.requestedQuantity(),DispatchStatus.PENDING,command.requestedAt());
            var snapshot=silos.findById(order.getSiloId()).orElseThrow(() -> new SupplyException(404,"silo.notFound"));
            DispatchEligibility.validate(snapshot.silo(),order.getRequestedQuantity());
        } catch (IllegalArgumentException ex) {
            return Result.failure(new ApplicationError(400,"request.invalid"));
        } catch (SupplyException ex) {
            return Result.failure(ex.getError());
        }
        var saved=orders.save(order);
        publisher.publish(new DispatchOrderCreatedEvent(saved.getSiloId(),saved.getId(),saved.getRequestedQuantity(),saved.getRequestedAt()));
        return Result.success(saved);
    }
}
