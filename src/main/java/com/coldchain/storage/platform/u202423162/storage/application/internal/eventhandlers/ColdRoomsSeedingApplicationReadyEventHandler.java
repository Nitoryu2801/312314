package com.coldchain.storage.platform.u202423162.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202423162.storage.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u202423162.storage.domain.model.commands.SeedColdRoomsCommand;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ColdRoomsSeedingApplicationReadyEventHandler {
    private final ColdRoomCommandService coldRoomCommandService;

    public ColdRoomsSeedingApplicationReadyEventHandler(ColdRoomCommandService coldRoomCommandService) {
        this.coldRoomCommandService = coldRoomCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event) {
        coldRoomCommandService.handle(new SeedColdRoomsCommand());
    }
}