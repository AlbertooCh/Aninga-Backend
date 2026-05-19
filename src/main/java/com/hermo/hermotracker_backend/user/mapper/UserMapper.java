package com.hermo.hermotracker_backend.user.mapper;
import com.hermo.hermotracker_backend.user.dto.UserResponseDTO;
import com.hermo.hermotracker_backend.user.model.User;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {

    public UserResponseDTO toResponseDTO(User user){
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }
}
