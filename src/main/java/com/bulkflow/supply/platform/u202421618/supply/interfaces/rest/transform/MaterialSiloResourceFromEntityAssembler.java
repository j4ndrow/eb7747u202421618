package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources.*;

public final class MaterialSiloResourceFromEntityAssembler {
    private MaterialSiloResourceFromEntityAssembler() {}
    public static MaterialSiloResource toResourceFromEntity(MaterialSilo silo) {
        var quantity=silo.getAvailableQuantity();
        return new MaterialSiloResource(silo.getId(),silo.getSiloCode(),silo.getLocationCode(),new MaterialQuantityResource(quantity.amount(),quantity.unit()),silo.getActiveOrderId(),silo.getSiloStatus().name());
    }
}
