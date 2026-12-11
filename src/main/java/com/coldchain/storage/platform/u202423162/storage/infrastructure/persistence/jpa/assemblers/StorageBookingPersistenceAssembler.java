package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;

public final class StorageBookingPersistenceAssembler {
    private StorageBookingPersistenceAssembler() {

    }
    public static StorageBooking toDomainFromPersistence(StorageBookingPersistenceEntity entity) {
        if (entity == null)
            return null;

        return StorageBooking.reconstitute(
                entity.getId(),
                entity.getRoomId(),
                entity.getCustomerCode(),
                new StorageCapacity(
                        entity.getRequestedCapacityAmount(),
                        entity.getRequestedCapacityUnit()
                ),
                entity.getBookingStatus(),
                entity.getRequestedAt()
        );
    }
    public static StorageBookingPersistenceEntity toPersistenceFromDomain(StorageBooking booking) {
        if (booking == null)
            return null;

        var entity = new StorageBookingPersistenceEntity();

        if (booking.getId() != null) {
            entity.setId(booking.getId());
        }

        entity.setRoomId(booking.getRoomId());
        entity.setCustomerCode(booking.getCustomerCode());
        entity.setRequestedCapacityAmount(booking.getRequestedCapacity().amount());
        entity.setRequestedCapacityUnit(booking.getRequestedCapacity().unit());
        entity.setBookingStatus(booking.getBookingStatus());
        entity.setRequestedAt(booking.getRequestedAt());

        return entity;
    }
}
