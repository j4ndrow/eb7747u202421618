package com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;
/**
 * @author Jose Alejandro Tello Lima
 */
public record MaterialQuantity(BigDecimal amount, String unit) {
    public MaterialQuantity {
        if (amount == null || amount.signum() < 0 || !("KG".equals(unit) || "TON".equals(unit)))
            throw new IllegalArgumentException("quantity.invalid");
        try { amount = amount.setScale(2, RoundingMode.UNNECESSARY); }
        catch (ArithmeticException ex) { throw new IllegalArgumentException("quantity.invalid", ex); }
        if (amount.precision() > 15) throw new IllegalArgumentException("quantity.invalid");
    }

    public MaterialQuantity subtract(MaterialQuantity other) {
        if (other == null || !unit.equals(other.unit)) throw new IllegalArgumentException("unit.mismatch");
        if (amount.compareTo(other.amount) < 0) throw new IllegalArgumentException("quantity.insufficient");
        return new MaterialQuantity(amount.subtract(other.amount), unit);
    }
}
