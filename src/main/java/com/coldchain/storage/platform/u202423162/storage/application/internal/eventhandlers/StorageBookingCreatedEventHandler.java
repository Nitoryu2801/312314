package com.coldchain.storage.platform.u202423162.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202423162.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202423162.storage.domain.repositories.ColdRoomRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class StorageBookingCreatedEventHandler {
    private final ColdRoomRepository coldRoomRepository;

    public StorageBookingCreatedEventHandler(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @EventListener
    public void handle(StorageBookingCreatedEvent event) {
        var roomOptional = coldRoomRepository.findById(event.roomId());
        if(roomOptional.isEmpty()){
            throw new IllegalStateException("Cold room not found for ID: " + event.roomId());
        }
        var room = roomOptional.get();
        if(event.bookingId().equals(room.getActiveBookingId())){
          return;
        }
        if(!room.isEligibleForBooking()){
            throw new IllegalStateException("Cold room is not available for booking");
        }
        room.subtractAvailableCapacity(event.requestedCapacity());
        room.assignActiveBooking(event.bookingId());

        coldRoomRepository.save(room);
    }
}
