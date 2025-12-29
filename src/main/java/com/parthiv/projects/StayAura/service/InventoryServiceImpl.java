package com.parthiv.projects.StayAura.service;

import com.parthiv.projects.StayAura.entity.Inventory;
import com.parthiv.projects.StayAura.entity.Room;
import com.parthiv.projects.StayAura.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@Slf4j
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    @Override
    @Transactional // This is critical for the delete to work
    public void initializeRoomForAYear(Room room) {
        log.info("Initializing inventory for room: {}", room.getId());

        // 1. Wipe any existing data for this room starting from today
        LocalDate today = LocalDate.now();
        inventoryRepository.deleteByRoomAndDateGreaterThanEqual(room, today);

        // 2. FORCE the delete to commit to the DB immediately
        inventoryRepository.flush();

        LocalDate endDate = today.plusYears(1);

        // 3. Now run your loop as normal
        for (; !today.isAfter(endDate); today = today.plusDays(1)) {
            Inventory inventory = Inventory.builder()
                    .hotel(room.getHotel())
                    .room(room)
                    .bookedCount(0)
                    .reservedCount(0)
                    .city(room.getHotel().getCity())
                    .date(today)
                    .price(room.getBasePrice())
                    .surgeFactor(BigDecimal.ONE)
                    .totalCount(room.getTotalCount())
                    .closed(false)
                    .build();

            inventoryRepository.save(inventory);
        }
    }

    @Override
    public void deleteAllFutureInventories(Room room) {
        log.info("Deleting all inventory for room ID: {}", room.getId());
        inventoryRepository.deleteByRoomAndDateGreaterThanEqual(room, LocalDate.now());
        inventoryRepository.flush();
    }
}
