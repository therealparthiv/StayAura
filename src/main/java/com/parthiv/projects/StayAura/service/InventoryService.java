package com.parthiv.projects.StayAura.service;

import com.parthiv.projects.StayAura.entity.Room;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllFutureInventories(Room room);
}
