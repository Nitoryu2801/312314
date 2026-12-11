package com.coldchain.storage.platform.u202423162.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(
        name = "StorageCapacity",
        description = "Storage capacity information"
)
public record StorageCapacityResource(

        @Schema(description = "Capacity amount", example = "1200.00")
        BigDecimal amount,

        @Schema(description = "Capacity unit", example = "KG",
                allowableValues = {"KG", "TON"})
        String unit
) {
}
