package com.hermo.hermotracker_backend.auth.dto;

import com.hermo.hermotracker_backend.user.dto.UserResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
public class AuthResponseDTO {
    private String access_token;
    private String token_type;
    private UserResponseDTO user;
}
