
package com.coldchain.storage.platform.u202423162.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202423162.storage.interfaces.rest.resources.StorageBookingResource;

public final class StorageBookingResourceFromEntityAssembler {

    private StorageBookingResourceFromEntityAssembler() {
    }

    public static StorageBookingResource toResourceFromEntity(StorageBooking entity) {
        return new StorageBookingResource(
                entity.getId(),
                entity.getRoomId(),
                entity.getCustomerCode(),
                entity.getRequestedCapacity().amount(),
                entity.getRequestedCapacity().unit().name(),
                entity.getBookingStatus().name(),
                entity.getRequestedAt()
        );
    }
}
