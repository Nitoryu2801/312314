
package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202423162.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository persistenceRepository;

    public ColdRoomRepositoryImpl(ColdRoomPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public Optional<ColdRoom> findById(Long id) {
        return persistenceRepository.findById(id)
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ColdRoom> findAll() {
        return persistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public Optional<ColdRoom> findByRoomCode(String roomCode) {
        return persistenceRepository.findByRoomCode(roomCode)
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public ColdRoom save(ColdRoom coldRoom) {
        var entity = ColdRoomPersistenceAssembler.toPersistenceFromDomain(coldRoom);
        var saved = persistenceRepository.save(entity);

        return ColdRoomPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public boolean existsByRoomCode(String roomCode) {
        return persistenceRepository.existsByRoomCode(roomCode);
    }
}
