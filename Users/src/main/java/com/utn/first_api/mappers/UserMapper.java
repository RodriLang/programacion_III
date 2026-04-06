package com.utn.first_api.mappers;

import com.utn.first_api.dto.UserDto;
import com.utn.first_api.models.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getEmail());
    }

    public User toEntity(UserDto dto) {
        // Ignoramos el password para que sea manejado de forma segura
        return new User(dto.getId(), dto.getUsername(), dto.getEmail(), null);
    }
}