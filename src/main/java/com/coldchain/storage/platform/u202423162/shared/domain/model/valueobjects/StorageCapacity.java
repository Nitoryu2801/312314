package com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record StorageCapacity(
        BigDecimal amount,
        Unit unit
) {
    public enum Unit{
        KG,
        TON
    }

    public StorageCapacity {
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(unit, "Unit cannot be null");
        if (amount.signum() < 0)
            throw new IllegalArgumentException("Amount cannot be negative");

        amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        if (amount.precision()>15)
            throw new IllegalArgumentException("Amount cannot have more than 15 digits");


    }
    public StorageCapacity subtract(StorageCapacity other) {
        Objects.requireNonNull(other);
        if (unit != other.unit)
            throw new IllegalArgumentException("Cannot subtract StorageCapacity with different units");
        BigDecimal result = amount.subtract(other.amount);
        if (result.signum() < 0)
            throw new IllegalArgumentException("Resulting StorageCapacity cannot be negative");
        return new StorageCapacity(result, unit);
    }
    @Override
    public boolean equals(Object object){
        if(this == object) return true;
        if(!(object instanceof StorageCapacity other)) return false;
        return amount.compareTo(other.amount)==0 && unit == other.unit;
    }

    @Override
    public  int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }


}
