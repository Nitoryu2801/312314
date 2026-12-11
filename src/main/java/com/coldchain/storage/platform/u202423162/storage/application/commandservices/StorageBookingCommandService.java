package com.coldchain.storage.platform.u202423162.storage.application.commandservices;

import com.coldchain.storage.platform.u202423162.shared.application.ApplicationError;
import com.coldchain.storage.platform.u202423162.shared.application.Result;
import com.coldchain.storage.platform.u202423162.storage.domain.model.commands.CreateStorageBookingCommand;

public interface StorageBookingCommandService {
    Result<Long, ApplicationError> handle(CreateStorageBookingCommand command);
}
