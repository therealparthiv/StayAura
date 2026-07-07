package com.parthivprojects.stayaura.dto;

import com.parthivprojects.stayaura.entity.User;
import com.parthivprojects.stayaura.entity.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class GuestDto {
    private Long id;
    private String name;
    private Gender gender;
    private LocalDate dateOfBirth;
}
