package com.parthiv.projects.StayAura.repository;

import com.parthiv.projects.StayAura.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    Optional<Room> findByIdAndHotelId(Long roomId, Long hotelId);
}
