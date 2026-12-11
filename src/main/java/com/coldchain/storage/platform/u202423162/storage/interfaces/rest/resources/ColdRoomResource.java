
package com.coldchain.storage.platform.u202423162.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202423162.shared.interfaces.rest.resources.StorageCapacityResource;

public record ColdRoomResource(
        Long id,
        String roomCode,
        String locationCode,
        StorageCapacityResource availableCapacity,
        Long activeBookingId,
        String roomStatus
) {
}
