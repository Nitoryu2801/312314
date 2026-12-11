
package com.coldchain.storage.platform.u202423162.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202423162.shared.application.ApplicationError;
import com.coldchain.storage.platform.u202423162.shared.application.Result;
import com.coldchain.storage.platform.u202423162.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202423162.storage.domain.model.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202423162.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202423162.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202423162.storage.domain.repositories.StorageBookingRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StorageBookingCommandServiceImpl implements StorageBookingCommandService {

    private final ColdRoomRepository coldRoomRepository;
    private final StorageBookingRepository storageBookingRepository;
    private final ApplicationEventPublisher eventPublisher;

    public StorageBookingCommandServiceImpl(
            ColdRoomRepository coldRoomRepository,
            StorageBookingRepository storageBookingRepository,
            ApplicationEventPublisher eventPublisher) {
        this.coldRoomRepository = coldRoomRepository;
        this.storageBookingRepository = storageBookingRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public Result<Long, ApplicationError> handle(CreateStorageBookingCommand command) {

        var coldRoomOptional = coldRoomRepository.findById(command.roomId());

        if (coldRoomOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound("ColdRoom", command.roomId().toString()));
        }

        ColdRoom coldRoom = coldRoomOptional.get();

        if (!coldRoom.isEligibleForBooking()) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Cold room availability",
                            "The cold room is not available for booking"));
        }

        if (!coldRoom.getAvailableCapacity().unit()
                .equals(command.requestedCapacity().unit())) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Storage capacity unit",
                            "Requested capacity unit must match available capacity unit"));
        }

        if (command.requestedCapacity().amount()
                .compareTo(coldRoom.getAvailableCapacity().amount()) > 0) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Storage capacity",
                            "Requested capacity exceeds available capacity"));
        }

        try {
            StorageBooking booking = new StorageBooking(
                    command.roomId(),
                    command.customerCode(),
                    command.requestedCapacity(),
                    command.requestedAt());

            StorageBooking savedBooking = storageBookingRepository.save(booking);

            eventPublisher.publishEvent(new StorageBookingCreatedEvent(
                    command.roomId(),
                    savedBooking.getId(),
                    command.requestedCapacity(),
                    command.requestedAt()));

            return Result.success(savedBooking.getId());

        } catch (Exception exception) {
            return Result.failure(
                    ApplicationError.unexpected(
                            "create-storage-booking",
                            exception.getMessage()));
        }
    }
}
