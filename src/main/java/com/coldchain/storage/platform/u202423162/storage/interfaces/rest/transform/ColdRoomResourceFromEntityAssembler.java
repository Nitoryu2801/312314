
package com.coldchain.storage.platform.u202423162.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202423162.shared.interfaces.rest.resources.StorageCapacityResource;
import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202423162.storage.interfaces.rest.resources.ColdRoomResource;

public final class ColdRoomResourceFromEntityAssembler {

    private ColdRoomResourceFromEntityAssembler() {
    }

    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {
        return new ColdRoomResource(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                new StorageCapacityResource(
                        entity.getAvailableCapacity().amount(),
                        entity.getAvailableCapacity().unit().name()
                ),
                entity.getActiveBookingId(),
                entity.getRoomStatus().name()
        );
    }
}
