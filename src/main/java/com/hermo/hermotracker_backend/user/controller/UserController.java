package com.hermo.hermotracker_backend.user.controller;

import com.hermo.hermotracker_backend.user.dto.UserResponseDTO;
import com.hermo.hermotracker_backend.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserController {
        private final UserService userService;

        @GetMapping("/me")
        public ResponseEntity<UserResponseDTO> getCurrentUser(@AuthenticationPrincipal Jwt jwt){
            String username = jwt.getSubject();
            UserResponseDTO userResponseDTO = userService.getCurrentUser(username);
            return ResponseEntity.ok(userResponseDTO);
        }
}
