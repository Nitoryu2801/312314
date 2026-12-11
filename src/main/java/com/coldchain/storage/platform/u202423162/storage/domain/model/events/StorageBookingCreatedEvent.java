package com.coldchain.storage.platform.u202423162.storage.domain.model.events;

import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;
import java.util.Objects;

public record StorageBookingCreatedEvent(
        Long roomId,
        Long bookingId,
        StorageCapacity requestedCapacity,
        LocalDateTime requestedAt

) {
    public StorageBookingCreatedEvent {
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("Room ID cannot be null or zero");
        }
        if (bookingId == null || bookingId <= 0) {
            throw new IllegalArgumentException("Booking ID cannot be null or zero");
        }
        Objects.requireNonNull(requestedCapacity, "Requested capacity cannot be null");
        Objects.requireNonNull(requestedAt, "Requested at cannot be null");
    }
}
