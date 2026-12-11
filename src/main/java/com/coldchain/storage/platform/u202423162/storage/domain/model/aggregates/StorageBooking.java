package com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates;


import com.coldchain.storage.platform.u202423162.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423162.storage.domain.model.valueobjects.BookingStatus;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {
    private Long id;
    private Long roomId;
    private String customerCode;
    private StorageCapacity requestedCapacity;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;

    public StorageBooking(
            Long roomId,
            String customerCode,
            StorageCapacity requestedCapacity,
            LocalDateTime requestedAt
    ){
        validateCustomerCode(customerCode);
        validateRequestedAt(requestedAt);
        validateRoomId(roomId);
        validateRequestCapacity(requestedCapacity);

        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.bookingStatus = BookingStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    public static StorageBooking reconstitute(
            Long id,
            Long roomId,
            String customerCode,
            StorageCapacity requestedCapacity,
            BookingStatus bookingStatus,
            LocalDateTime requestedAt
    ){
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id must be a positive number");
        }
        StorageBooking storageBooking = new StorageBooking(
                roomId,
                customerCode,
                requestedCapacity,
                requestedAt
        );
        storageBooking.id = id;
        storageBooking.bookingStatus = Objects.requireNonNull(bookingStatus, "Booking status cannot be null");
        return storageBooking;
    }

    private void validateRoomId(Long roomId) {
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("Room ID must be a positive number");
        }
    }

    private void validateRequestCapacity(StorageCapacity requestedCapacity){
        Objects.requireNonNull(requestedCapacity, "Requested capacity cannot be null");
        if(requestedCapacity.amount().signum() <= 0){
            throw new IllegalArgumentException("Requested capacity must be a positive number");
        }
    }
    private void validateCustomerCode(String customerCode) {
        if( customerCode == null || !customerCode.matches("[A-Z]{3}\\d{3}")) {
            throw new IllegalArgumentException("Customer code must be in the format 'ABC123'");


        }
    }

    private void validateRequestedAt(LocalDateTime requestedAt){
        Objects.requireNonNull(requestedAt, "Requested at cannot be null");

        if(requestedAt.isAfter(LocalDateTime.now())){
            throw new IllegalArgumentException("Requested at cannot be in the future");
        }
    }
}
