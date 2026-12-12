package com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.valueobjects.DispatchStatus;
import lombok.Getter;
import java.time.LocalDateTime;
import java.time.ZoneId;


@Getter
public class DispatchOrder {
    private final Long id;
    private final Long siloId;
    private final String productionLineCode;
    private final MaterialQuantity requestedQuantity;
    private final DispatchStatus dispatchStatus;
    private final LocalDateTime requestedAt;
    public DispatchOrder(Long id, Long siloId, String productionLineCode, MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus, LocalDateTime requestedAt) {
        if (siloId == null || siloId <= 0 || productionLineCode == null || !productionLineCode.matches("[A-Z]{3}[0-9]{3}") || requestedQuantity == null || requestedQuantity.amount().signum() <= 0 || requestedAt == null || requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima"))) || dispatchStatus == null)
            throw new IllegalArgumentException("request.invalid");
        this.id=id; this.siloId=siloId; this.productionLineCode=productionLineCode; this.requestedQuantity=requestedQuantity; this.dispatchStatus=dispatchStatus; this.requestedAt=requestedAt;
    }
}
