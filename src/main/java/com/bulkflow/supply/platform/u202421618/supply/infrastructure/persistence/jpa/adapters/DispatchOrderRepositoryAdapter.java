package com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202421618.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.entities.DispatchOrderEntity;
import com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.repositories.DispatchOrderJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
@Repository @RequiredArgsConstructor
public class DispatchOrderRepositoryAdapter implements DispatchOrderRepository {
    private final DispatchOrderJpaRepository repository;
    @Override public DispatchOrder save(DispatchOrder order) {
        var e=new DispatchOrderEntity(); e.setSiloId(order.getSiloId()); e.setProductionLineCode(order.getProductionLineCode());
        e.setAmount(order.getRequestedQuantity().amount()); e.setUnit(order.getRequestedQuantity().unit());
        e.setDispatchStatus(order.getDispatchStatus()); e.setRequestedAt(order.getRequestedAt());
        var saved=repository.saveAndFlush(e);
        return new DispatchOrder(saved.getId(),order.getSiloId(),order.getProductionLineCode(),order.getRequestedQuantity(),order.getDispatchStatus(),order.getRequestedAt());
    }
}
