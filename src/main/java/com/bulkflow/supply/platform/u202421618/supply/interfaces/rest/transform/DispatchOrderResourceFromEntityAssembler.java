package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources.*;

public final class DispatchOrderResourceFromEntityAssembler {
    private DispatchOrderResourceFromEntityAssembler() {}
    public static DispatchOrderResource toResourceFromEntity(DispatchOrder order) {
        var quantity=order.getRequestedQuantity();
        return new DispatchOrderResource(order.getId(),order.getSiloId(),order.getProductionLineCode(),new MaterialQuantityResource(quantity.amount(),quantity.unit()),order.getDispatchStatus().name(),order.getRequestedAt().format(CreateDispatchOrderCommandFromResourceAssembler.DATE_FORMAT));
    }
}
