package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
public record CreateDispatchOrderResource(@NotNull @Positive Long siloId,@NotNull @Pattern(regexp="[A-Z]{3}[0-9]{3}") String productionLineCode,@NotNull @Valid MaterialQuantityResource requestedQuantity,@NotBlank String requestedAt) {}
