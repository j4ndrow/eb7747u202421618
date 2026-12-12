package com.bulkflow.supply.platform.u202421618.supply.domain.model.services;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.exceptions.SupplyException;

public final class DispatchEligibility {
    private DispatchEligibility() {}
    public static void validate(MaterialSilo silo,MaterialQuantity quantity) {
        if (!silo.isEligibleForDispatch()) throw new SupplyException(409,"silo.unavailable");
        if (!silo.getAvailableQuantity().unit().equals(quantity.unit())) throw new SupplyException(422,"unit.mismatch");
        if (silo.getAvailableQuantity().amount().compareTo(quantity.amount()) < 0) throw new SupplyException(422,"quantity.insufficient");
    }
}
