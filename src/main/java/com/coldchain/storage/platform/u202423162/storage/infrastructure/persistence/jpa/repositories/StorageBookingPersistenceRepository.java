
package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StorageBookingPersistenceRepository
        extends JpaRepository<StorageBookingPersistenceEntity, Long> {
}
