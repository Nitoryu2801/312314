
package com.coldchain.storage.platform.u202423162.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423162.storage.domain.model.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202423162.storage.interfaces.rest.resources.CreateStorageBookingResource;

public final class CreateStorageBookingCommandFromResourceAssembler {

    private CreateStorageBookingCommandFromResourceAssembler() {
    }

    public static CreateStorageBookingCommand toCommandFromResource(
            CreateStorageBookingResource resource) {

        return new CreateStorageBookingCommand(
                resource.roomId(),
                resource.customerCode(),
                new StorageCapacity(
                        resource.requestedCapacityAmount(),
                        StorageCapacity.Unit.valueOf(
                                resource.requestedCapacityUnit().toUpperCase()
                        )
                ),
                resource.requestedAt()
        );
    }
}
