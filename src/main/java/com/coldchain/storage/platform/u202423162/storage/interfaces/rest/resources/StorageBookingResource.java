
package com.coldchain.storage.platform.u202423162.storage.interfaces.rest.resources;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record StorageBookingResource(
        Long id,
        Long roomId,
        String customerCode,
        BigDecimal requestedCapacityAmount,
        String requestedCapacityUnit,
        String bookingStatus,
        LocalDateTime requestedAt
) {
}
