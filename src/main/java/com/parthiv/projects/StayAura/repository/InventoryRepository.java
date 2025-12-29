package com.parthiv.projects.StayAura.repository;

import com.parthiv.projects.StayAura.entity.Inventory;
import com.parthiv.projects.StayAura.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    @Modifying
    @Transactional
    void deleteByRoomAndDateGreaterThanEqual(Room room, LocalDate localDate);

}
