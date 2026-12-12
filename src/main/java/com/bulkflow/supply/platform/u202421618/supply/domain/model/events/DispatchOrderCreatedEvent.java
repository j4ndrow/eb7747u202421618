package com.bulkflow.supply.platform.u202421618.supply.domain.model.events;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import java.time.LocalDateTime;

public record DispatchOrderCreatedEvent(Long siloId, Long orderId, MaterialQuantity requestedQuantity, LocalDateTime requestedAt) {}
