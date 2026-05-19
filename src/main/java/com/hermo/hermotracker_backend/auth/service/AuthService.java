package com.hermo.hermotracker_backend.auth.service;

import com.hermo.hermotracker_backend.auth.dto.LoginRequestDTO;
import com.hermo.hermotracker_backend.auth.dto.RegisterRequestDTO;
import com.hermo.hermotracker_backend.common.exceptions.InvalidCredentialsException;
import com.hermo.hermotracker_backend.common.exceptions.UserAlreadyExistException;
import com.hermo.hermotracker_backend.user.dto.UserResponseDTO;
import com.hermo.hermotracker_backend.user.mapper.UserMapper;
import com.hermo.hermotracker_backend.user.model.User;
import com.hermo.hermotracker_backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserResponseDTO register(RegisterRequestDTO registerRequestDTO) {

        if (userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()) {
            throw new UserAlreadyExistException("Username already exists");
        }

        if (userRepository.findByEmail(registerRequestDTO.getEmail()).isPresent()) {
            throw new UserAlreadyExistException("Email already exists");
        }

        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));

        User savedUser = userRepository.save(user);

        return userMapper.toResponseDTO(savedUser);
    }

    public UserResponseDTO login(LoginRequestDTO loginRequestDTO) {

        User user = userRepository.findByUsername(loginRequestDTO.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        return userMapper.toResponseDTO(user);
    }
}