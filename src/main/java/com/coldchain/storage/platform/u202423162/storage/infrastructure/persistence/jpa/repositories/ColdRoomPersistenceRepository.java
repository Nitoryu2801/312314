
package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomPersistenceEntity, Long> {

    Optional<ColdRoomPersistenceEntity> findByRoomCode(String roomCode);

    boolean existsByRoomCode(String roomCode);
}
