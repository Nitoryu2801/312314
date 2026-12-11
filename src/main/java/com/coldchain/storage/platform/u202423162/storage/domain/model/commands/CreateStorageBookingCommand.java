package com.coldchain.storage.platform.u202423162.storage.domain.model.commands;

import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;
import java.util.Objects;

public record CreateStorageBookingCommand(
        Long roomId,
        String customerCode,
        StorageCapacity requestedCapacity,
        LocalDateTime requestedAt
) {
    public CreateStorageBookingCommand {
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("Room ID cannot be null");
        }

        if( customerCode == null || !customerCode.matches("[A-Z]{3}\\d{3}")) {
            throw new IllegalArgumentException("Customer code must be in the format 'ABC123'");
        }

        Objects.requireNonNull(requestedCapacity, "Requested capacity cannot be null");
        if(requestedCapacity.amount().signum() <= 0){
            throw new IllegalArgumentException("Requested capacity must be a positive number");
        }

        Objects.requireNonNull(requestedAt, "Requested at cannot be null");
        if(requestedAt.isAfter(LocalDateTime.now())){
            throw new IllegalArgumentException("Requested at cannot be in the future");
        }
    }
}
