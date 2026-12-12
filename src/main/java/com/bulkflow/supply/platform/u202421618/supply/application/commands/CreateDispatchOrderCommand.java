package com.bulkflow.supply.platform.u202421618.supply.application.commands;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import java.time.LocalDateTime;
public record CreateDispatchOrderCommand(Long siloId,String productionLineCode,MaterialQuantity requestedQuantity,LocalDateTime requestedAt) {}
