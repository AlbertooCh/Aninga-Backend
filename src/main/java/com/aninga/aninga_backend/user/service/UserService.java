package com.aninga.aninga_backend.user.service;

import com.aninga.aninga_backend.user.dto.UserResponseDTO;
import com.aninga.aninga_backend.user.mapper.UserMapper;
import com.aninga.aninga_backend.user.model.User;
import com.aninga.aninga_backend.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    public UserResponseDTO getCurrentUser(String username){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return  userMapper.toResponseDTO(user);
    }

    public User findUserByUsernameOrThrow(String username){
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }
}