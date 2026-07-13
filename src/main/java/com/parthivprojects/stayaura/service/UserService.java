package com.parthivprojects.stayaura.service;

import com.parthivprojects.stayaura.dto.ProfileUpdateRequestDto;
import com.parthivprojects.stayaura.dto.UserDto;
import com.parthivprojects.stayaura.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
