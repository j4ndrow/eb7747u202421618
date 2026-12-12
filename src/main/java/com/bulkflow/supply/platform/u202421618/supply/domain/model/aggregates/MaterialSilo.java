package com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.valueobjects.SiloStatus;
import lombok.Getter;

@Getter
public class MaterialSilo {
    private final Long id;
    private final String siloCode;
    private final String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    public MaterialSilo(Long id, String siloCode, String locationCode, MaterialQuantity availableQuantity, Long activeOrderId) {
        if (siloCode == null || !siloCode.matches("BF-[0-9]{6}") || locationCode == null || locationCode.isBlank() || availableQuantity == null)
            throw new IllegalArgumentException("request.invalid");
        this.id = id; this.siloCode = siloCode; this.locationCode = locationCode;
        this.availableQuantity = availableQuantity; this.activeOrderId = activeOrderId;
    }
    public SiloStatus getSiloStatus() {
        return availableQuantity.amount().signum() > 0 && activeOrderId == null ? SiloStatus.AVAILABLE : SiloStatus.UNAVAILABLE;
    }
    public boolean isEligibleForDispatch() { return getSiloStatus() == SiloStatus.AVAILABLE; }

    public void reserve(Long orderId, MaterialQuantity quantity) {
        if (orderId != null && orderId.equals(activeOrderId)) return;
        if (orderId == null || orderId <= 0 || quantity == null || quantity.amount().signum() <= 0) throw new IllegalArgumentException("request.invalid");
        if (!isEligibleForDispatch()) throw new IllegalStateException("silo.unavailable");
        availableQuantity = availableQuantity.subtract(quantity);
        activeOrderId = orderId;
    }
}
