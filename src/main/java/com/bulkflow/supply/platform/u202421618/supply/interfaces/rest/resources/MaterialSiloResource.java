package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonInclude;
public record MaterialSiloResource(Long id,String siloCode,String locationCode,MaterialQuantityResource availableQuantity,@JsonInclude(JsonInclude.Include.ALWAYS) Long activeOrderId,String siloStatus) {}
