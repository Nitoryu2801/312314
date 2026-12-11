package com.coldchain.storage.platform.u202423162.storage.application.commandservices;

import com.coldchain.storage.platform.u202423162.storage.domain.model.commands.SeedColdRoomsCommand;

public interface ColdRoomCommandService {
    void handle(SeedColdRoomsCommand command);
}
