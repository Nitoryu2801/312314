package com.coldchain.storage.platform.u202423162.storage.domain.repositories;

import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

public interface ColdRoomRepository {
    Optional<ColdRoom> findById(Long id);
    List<ColdRoom> findAll();
    Optional<ColdRoom> findByRoomCode(String roomCode);
    ColdRoom save(ColdRoom coldRoom);
    boolean existsByRoomCode(String roomCode);
}
