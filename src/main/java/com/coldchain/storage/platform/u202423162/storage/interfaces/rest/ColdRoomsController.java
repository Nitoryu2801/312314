
package com.coldchain.storage.platform.u202423162.storage.interfaces.rest;

import com.coldchain.storage.platform.u202423162.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202423162.storage.domain.model.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202423162.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u202423162.storage.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(
        value = "/api/v1/cold-rooms",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@Tag(name = "Cold Rooms", description = "Cold room management endpoints")
public class ColdRoomsController {

    private final ColdRoomQueryService coldRoomQueryService;

    public ColdRoomsController(ColdRoomQueryService coldRoomQueryService) {
        this.coldRoomQueryService = coldRoomQueryService;
    }

    @GetMapping
    @Operation(
            summary = "Get all cold rooms",
            description = "Returns all cold rooms with their available capacity and status."
    )
    public ResponseEntity<List<ColdRoomResource>> getAllColdRooms() {

        var query = new GetAllColdRoomsQuery();

        var coldRooms = coldRoomQueryService.handle(query);

        var resources = coldRooms.stream()
                .map(ColdRoomResourceFromEntityAssembler::toResourceFromEntity)
                .toList();

        return ResponseEntity.ok(resources);
    }
}
