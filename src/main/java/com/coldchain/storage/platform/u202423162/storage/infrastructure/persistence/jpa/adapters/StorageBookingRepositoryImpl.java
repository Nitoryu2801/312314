
package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202423162.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.assemblers.StorageBookingPersistenceAssembler;
import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class StorageBookingRepositoryImpl implements StorageBookingRepository {

    private final StorageBookingPersistenceRepository persistenceRepository;

    public StorageBookingRepositoryImpl(StorageBookingPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public Optional<StorageBooking> findById(Long id) {
        return persistenceRepository.findById(id)
                .map(StorageBookingPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public StorageBooking save(StorageBooking storageBooking) {
        var entity = StorageBookingPersistenceAssembler.toPersistenceFromDomain(storageBooking);
        var saved = persistenceRepository.save(entity);

        return StorageBookingPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public boolean existsById(Long id) {
        return persistenceRepository.existsById(id);
    }
}
