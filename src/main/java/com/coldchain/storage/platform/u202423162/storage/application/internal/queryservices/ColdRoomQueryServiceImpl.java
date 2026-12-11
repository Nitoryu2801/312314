package com.coldchain.storage.platform.u202423162.storage.application.internal.queryservices;

import com.coldchain.storage.platform.u202423162.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202423162.storage.domain.model.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202423162.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColdRoomQueryServiceImpl implements ColdRoomQueryService {

    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomQueryServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @Override
    public List<ColdRoom> handle(GetAllColdRoomsQuery query) {
        return coldRoomRepository.findAll();
    }
}
