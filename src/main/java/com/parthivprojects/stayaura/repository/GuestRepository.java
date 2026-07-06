package com.parthivprojects.stayaura.repository;

import com.parthivprojects.stayaura.entity.Guest;
import com.parthivprojects.stayaura.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByUser(User user);
}