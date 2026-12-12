package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources;

public record DispatchOrderResource(Long id,Long siloId,String productionLineCode,MaterialQuantityResource requestedQuantity,String dispatchStatus,String requestedAt) {}
