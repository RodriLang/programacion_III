package com.utn.first_api.services;

import com.utn.first_api.exceptions.EntityNotFoundException;
import com.utn.first_api.mappers.UserMapper;
import com.utn.first_api.dto.UserDto;
import com.utn.first_api.models.User;
import com.utn.first_api.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    public UserService(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<UserDto> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public UserDto getById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + id));
        return mapper.toDto(user);
    }

    public UserDto save(UserDto userDto) {
        User user = mapper.toEntity(userDto);

        // En un caso real, aca usaríamos BCrypt para encriptar
        user.setPassword("password123");
        User savedUser = repository.save(user);
        return mapper.toDto(savedUser);
    }

    public UserDto update(Long id, UserDto userDto) {
        User user = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (!Objects.isNull(userDto.getUsername())) {
            user.setUsername(userDto.getUsername());
        }
        if (!Objects.isNull(userDto.getEmail())) {
            user.setEmail(userDto.getEmail());
        }

        // La contraseña no se toca en un update normal de perfil

        return mapper.toDto(repository.save(user));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Cannot delete: User not found");
        }
        repository.deleteById(id);
    }
}