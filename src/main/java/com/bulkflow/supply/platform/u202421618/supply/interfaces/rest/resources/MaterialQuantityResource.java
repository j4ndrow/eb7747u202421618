package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
public record MaterialQuantityResource(@NotNull BigDecimal amount,@NotNull @Pattern(regexp="KG|TON") String unit) {}
