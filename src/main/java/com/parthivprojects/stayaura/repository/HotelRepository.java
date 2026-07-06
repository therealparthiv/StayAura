package com.parthivprojects.stayaura.repository;

import com.parthivprojects.stayaura.entity.Hotel;
import com.parthivprojects.stayaura.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByOwner(User user);
}
