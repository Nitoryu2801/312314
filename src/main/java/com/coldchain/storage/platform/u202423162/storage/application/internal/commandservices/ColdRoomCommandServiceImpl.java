package com.coldchain.storage.platform.u202423162.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423162.storage.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202423162.storage.domain.model.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u202423162.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ColdRoomCommandServiceImpl implements ColdRoomCommandService {
    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomCommandServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @Override
    public void handle(SeedColdRoomsCommand command) {
        if (!coldRoomRepository.findAll().isEmpty()) {
            return;
        }
        List<ColdRoom> coldRooms = List.of(
                new ColdRoom("CC-420001","LIM01", new StorageCapacity(new BigDecimal("12000"),StorageCapacity.Unit.KG)),
                new ColdRoom("CC-420002","LIM02", new StorageCapacity(new BigDecimal("86.5"),StorageCapacity.Unit.TON)),
                new ColdRoom("CC-420003","LIM03", new StorageCapacity(new BigDecimal("0"),StorageCapacity.Unit.KG)),
                new ColdRoom("CC-420004","LIM04", new StorageCapacity(new BigDecimal("6450.75"),StorageCapacity.Unit.KG))

        );
        coldRooms.forEach(coldRoomRepository::save);

    }
}
