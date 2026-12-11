
package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        if (entity == null) return null;

        return ColdRoom.reconstitute(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                new StorageCapacity(
                        entity.getAvailableCapacityAmount(),
                        entity.getAvailableCapacityUnit()),
                entity.getActiveBookingId()
        );
    }

    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom coldRoom) {
        if (coldRoom == null) return null;

        var entity = new ColdRoomPersistenceEntity();

        if (coldRoom.getId() != null) {
            entity.setId(coldRoom.getId());
        }

        entity.setRoomCode(coldRoom.getRoomCode());
        entity.setLocationCode(coldRoom.getLocationCode());
        entity.setAvailableCapacityAmount(coldRoom.getAvailableCapacity().amount());
        entity.setAvailableCapacityUnit(coldRoom.getAvailableCapacity().unit());
        entity.setActiveBookingId(coldRoom.getActiveBookingId());

        return entity;
    }
}
