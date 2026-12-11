package com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202423162.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423162.storage.domain.model.valueobjects.RoomStatus;
import lombok.Getter;

import java.util.Objects;

@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {
    private Long id;
    private String roomCode;
    private String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    public ColdRoom(
            String roomCode,
            String locationCode,
            StorageCapacity availableCapacity
    ){
        validateRoomCode(roomCode);
        validateLocationCode(locationCode);
        this.availableCapacity = Objects.requireNonNull(availableCapacity, "Available capacity cannot be null");
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.activeBookingId = null;

    }

    public static ColdRoom reconstitute(
            Long id,
            String roomCode,
            String locationCode,
            StorageCapacity availableCapacity,
            Long activeBookingId
    ){
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id must be a positive number");
        }
        ColdRoom coldRoom = new ColdRoom(
                roomCode,
                locationCode,
                availableCapacity
        );

        coldRoom.id = id;
        coldRoom.activeBookingId = activeBookingId;

        return coldRoom;

    }

    public RoomStatus getRoomStatus() {
        return availableCapacity.amount().signum()>0 &&
                activeBookingId == null ? RoomStatus.AVAILABLE : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking(){
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }

    public void subtractAvailableCapacity(StorageCapacity requestedCapacity) {

        Objects.requireNonNull(requestedCapacity, "Requested capacity cannot be null");
        if (!isEligibleForBooking()){
            throw new IllegalStateException("Cold room is not available for booking");
        }
        if(requestedCapacity.amount().signum() <= 0){
            throw new IllegalArgumentException("Requested capacity must be a positive number");
        }

        this.availableCapacity = this.availableCapacity.subtract(requestedCapacity);

    }

    public void assignActiveBooking(Long bookingId) {
        if (bookingId == null || bookingId <= 0) {
            throw new IllegalArgumentException("Booking ID must be a positive number");
        }

        if (activeBookingId != null) {
            throw new IllegalStateException("Cold room already has an active booking");
        }

        this.activeBookingId = bookingId;
    }

    private void validateRoomCode(String roomCode){
        if(roomCode == null || !roomCode.matches("CC-\\d{6}")){
            throw new IllegalArgumentException("Room code must be in the format 'CC-XXXXXX' where X is a digit");

        }
    }

    private void validateLocationCode(String locationCode) {
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code cannot be null or blank");
        }
    }
}
