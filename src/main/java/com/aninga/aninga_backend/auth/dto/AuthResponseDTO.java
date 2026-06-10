package com.aninga.aninga_backend.auth.dto;

import com.aninga.aninga_backend.user.dto.UserResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDTO {
    private String access_token;
    private String token_type;
    private UserResponseDTO user;
}
