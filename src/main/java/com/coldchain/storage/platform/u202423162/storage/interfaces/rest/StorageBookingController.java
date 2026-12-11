
package com.coldchain.storage.platform.u202423162.storage.interfaces.rest;

import com.coldchain.storage.platform.u202423162.shared.interfaces.rest.Transform.ResponseEntityAssembler;
import com.coldchain.storage.platform.u202423162.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u202423162.storage.interfaces.rest.resources.CreateStorageBookingResource;
import com.coldchain.storage.platform.u202423162.storage.interfaces.rest.transform.CreateStorageBookingCommandFromResourceAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(
        value = "/api/v1/storage-bookings",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@Tag(name = "Storage Bookings", description = "Storage booking management endpoints")
public class StorageBookingController {

    private final StorageBookingCommandService storageBookingCommandService;

    public StorageBookingController(StorageBookingCommandService storageBookingCommandService) {
        this.storageBookingCommandService = storageBookingCommandService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Create storage booking",
            description = "Registers a storage booking for an available cold room."
    )
    public ResponseEntity<?> createStorageBooking(
            @RequestBody CreateStorageBookingResource resource) {

        var command = CreateStorageBookingCommandFromResourceAssembler
                .toCommandFromResource(resource);

        var result = storageBookingCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                id -> id,
                HttpStatus.CREATED
        );
    }
}
