package com.parthivprojects.stayaura.dto;

import com.parthivprojects.stayaura.entity.Hotel;
import com.parthivprojects.stayaura.entity.Room;
import com.parthivprojects.stayaura.entity.User;
import com.parthivprojects.stayaura.entity.enums.BookingStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class BookingDto {
    private Long id;
    private Integer roomsCount;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private BookingStatus bookingStatus;
    private Set<GuestDto> guests;
    private BigDecimal amount;
}
