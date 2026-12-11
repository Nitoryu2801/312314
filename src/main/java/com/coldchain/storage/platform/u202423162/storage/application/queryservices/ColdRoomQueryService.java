package com.coldchain.storage.platform.u202423162.storage.application.queryservices;

import com.coldchain.storage.platform.u202423162.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202423162.storage.domain.model.queries.GetAllColdRoomsQuery;

import java.util.List;

public interface ColdRoomQueryService {
    List<ColdRoom> handle (GetAllColdRoomsQuery query);
}
