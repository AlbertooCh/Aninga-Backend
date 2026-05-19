package com.hermo.hermotracker_backend.user.dto;

import com.hermo.hermotracker_backend.user.model.Role;
import lombok.Data;
import java.util.UUID;


@Data
public class UserResponseDTO {
    private UUID id;
    private String username;
    private String email;
    private Role role;
}
