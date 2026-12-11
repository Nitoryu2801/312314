package com.coldchain.storage.platform.u202423162.storage.domain.repositories;

import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.StorageBooking;

import java.util.Optional;

public interface StorageBookingRepository {
    Optional<StorageBooking> findById(Long id);
    StorageBooking save(StorageBooking storageBooking);
    boolean existsById(Long id);
}
