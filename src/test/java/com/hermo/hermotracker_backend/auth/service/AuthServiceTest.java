package com.hermo.hermotracker_backend.auth.service;

import com.hermo.hermotracker_backend.auth.dto.AuthResponseDTO;
import com.hermo.hermotracker_backend.auth.dto.LoginRequestDTO;
import com.hermo.hermotracker_backend.auth.dto.RegisterRequestDTO;
import com.hermo.hermotracker_backend.auth.jwt.JwtService;
import com.hermo.hermotracker_backend.common.exceptions.InvalidCredentialsException;
import com.hermo.hermotracker_backend.common.exceptions.UserAlreadyExistException;
import com.hermo.hermotracker_backend.user.dto.UserResponseDTO;
import com.hermo.hermotracker_backend.user.mapper.UserMapper;
import com.hermo.hermotracker_backend.user.model.Role;
import com.hermo.hermotracker_backend.user.model.User;
import com.hermo.hermotracker_backend.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private UserMapper userMapper;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_shouldReturnAuthResponse_whenUserDoesNotExist() {
        // Given
        RegisterRequestDTO request = new RegisterRequestDTO();
        request.setUsername("HermoPruebas");
        request.setEmail("prueba@hermo.com");
        request.setPassword("12345678");

        User savedUser = new User();
        savedUser.setId(UUID.randomUUID());
        savedUser.setUsername("HermoPruebas");
        savedUser.setEmail("prueba@hermo.com");
        savedUser.setPassword("encoded-password");
        savedUser.setRole(Role.USER);

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(savedUser.getId());
        userResponseDTO.setUsername(savedUser.getUsername());
        userResponseDTO.setEmail(savedUser.getEmail());
        userResponseDTO.setRole(savedUser.getRole());

        when(userRepository.findByUsername("HermoPruebas")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("prueba@hermo.com")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("12345678")).thenReturn("encoded-password");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        when(jwtService.generateAccessToken(any(User.class))).thenReturn("fake-jwt-token");
        when(userMapper.toResponseDTO(any(User.class))).thenReturn(userResponseDTO);

        // When
        AuthResponseDTO response = authService.register(request);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getAccess_token()).isEqualTo("fake-jwt-token");
        assertThat(response.getToken_type()).isEqualTo("Bearer");
        assertThat(response.getUser()).isNotNull();
        assertThat(response.getUser().getUsername()).isEqualTo("HermoPruebas");
        assertThat(response.getUser().getEmail()).isEqualTo("prueba@hermo.com");
        assertThat(response.getUser().getRole()).isEqualTo(Role.USER);


        verify(userRepository).save(any(User.class));
        verify(jwtService).generateAccessToken(any(User.class));
        verify(userMapper).toResponseDTO(any(User.class));
    }

    @Test
    void register_shouldThrowUserAlreadyExistsException_whenUserNameExists() {
        //Given
        RegisterRequestDTO request = new RegisterRequestDTO();
        request.setUsername("HermoPruebas");
        request.setEmail("prueba@hermo.com");
        request.setPassword("12345678");

        User existingUser = new User();
        existingUser.setId(UUID.randomUUID());
        existingUser.setUsername("HermoPruebas");
        existingUser.setEmail("prueba@hermo.com");
        existingUser.setPassword("encoded-password");
        existingUser.setRole(Role.USER);

        when(userRepository.findByUsername("HermoPruebas")).thenReturn(Optional.of(existingUser));

        //Then
        assertThatThrownBy(() -> authService.register(request)).isInstanceOf(UserAlreadyExistException.class)
                .hasMessage("Username already exists");
        verify(userRepository).findByUsername("HermoPruebas");
        verify(userRepository, never()).findByEmail(anyString());
        verify(passwordEncoder, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
        verify(jwtService, never()).generateAccessToken(any(User.class));
        verify(userMapper, never()).toResponseDTO(any(User.class));
    }
    @Test
    void register_shouldThrowUserAlreadyExistException_whenEmailAlreadyExists(){
        //Given
        RegisterRequestDTO request = new RegisterRequestDTO();
        request.setUsername("HermoPruebas");
        request.setEmail("prueba@hermo.com");
        request.setPassword("12345678");

        User existingUser = new User();
        existingUser.setId(UUID.randomUUID());
        existingUser.setUsername("HermoPruebas");
        existingUser.setEmail("prueba@hermo.com");
        existingUser.setPassword("encoded-password");
        existingUser.setRole(Role.USER);

        when(userRepository.findByUsername("HermoPruebas")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("prueba@hermo.com")).thenReturn(Optional.of(existingUser));

        //Then
        assertThatThrownBy(() -> authService.register(request)).isInstanceOf(UserAlreadyExistException.class)
                .hasMessage("Email already exists");
        verify(userRepository).findByUsername("HermoPruebas");
        verify(userRepository).findByEmail(anyString());
        verify(passwordEncoder, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
        verify(jwtService, never()).generateAccessToken(any(User.class));
        verify(userMapper, never()).toResponseDTO(any(User.class));
    }

    @Test
    void login_shouldReturnAuthResponse_whenCredentialsAreValid(){

        // Given
        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("HermoPruebas");
        request.setPassword("12345678");

        User savedUser = new User();
        savedUser.setId(UUID.randomUUID());
        savedUser.setUsername("HermoPruebas");
        savedUser.setEmail("prueba@hermo.com");
        savedUser.setPassword("encoded-password");
        savedUser.setRole(Role.USER);

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(savedUser.getId());
        userResponseDTO.setUsername(savedUser.getUsername());
        userResponseDTO.setEmail(savedUser.getEmail());
        userResponseDTO.setRole(savedUser.getRole());

        when(userRepository.findByUsername("HermoPruebas")).thenReturn(Optional.of(savedUser));
        when(passwordEncoder.matches("12345678","encoded-password")).thenReturn(true);when(jwtService.generateAccessToken(any(User.class)))
                .thenReturn("fake-jwt-token");

        when(userMapper.toResponseDTO(any(User.class)))
                .thenReturn(userResponseDTO);
        // When
        AuthResponseDTO response = authService.login(request);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getAccess_token()).isEqualTo("fake-jwt-token");
        assertThat(response.getToken_type()).isEqualTo("Bearer");
        assertThat(response.getUser()).isNotNull();
        assertThat(response.getUser().getUsername()).isEqualTo("HermoPruebas");
        assertThat(response.getUser().getEmail()).isEqualTo("prueba@hermo.com");
        assertThat(response.getUser().getRole()).isEqualTo(Role.USER);

        verify(userRepository).findByUsername("HermoPruebas");
        verify(passwordEncoder).matches("12345678", "encoded-password");
        verify(jwtService).generateAccessToken(any(User.class));
        verify(userMapper).toResponseDTO(any(User.class));

    }

    @Test
    void login_shouldThrowInvalidCredentialsException_whenUsernameDoesNotExist(){

        // Given
        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("HermoPruebas");
        request.setPassword("12345678");

        User savedUser = new User();
        savedUser.setId(UUID.randomUUID());
        savedUser.setUsername("HermoPruebas");
        savedUser.setEmail("prueba@hermo.com");
        savedUser.setPassword("encoded-password");
        savedUser.setRole(Role.USER);

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(savedUser.getId());
        userResponseDTO.setUsername(savedUser.getUsername());
        userResponseDTO.setEmail(savedUser.getEmail());
        userResponseDTO.setRole(savedUser.getRole());

        when(userRepository.findByUsername("HermoPruebas")).thenReturn(Optional.empty());
        // When

        // Then
        assertThatThrownBy(() -> authService.login(request)).isInstanceOf(InvalidCredentialsException.class)
                        .hasMessage("Invalid username or password");
        verify(userRepository).findByUsername("HermoPruebas");
        verify(passwordEncoder, never()).matches("12345678", "encoded-password");
        verify(jwtService, never()).generateAccessToken(any(User.class));
        verify(userMapper, never()).toResponseDTO(any(User.class));

    }

    @Test
    void login_shouldThrowInvalidCredentialsException_whenPasswordIsInvalid(){
        // Given
        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("HermoPruebas");
        request.setPassword("12345678");

        User savedUser = new User();
        savedUser.setId(UUID.randomUUID());
        savedUser.setUsername("HermoPruebas");
        savedUser.setEmail("prueba@hermo.com");
        savedUser.setPassword("encoded-password");
        savedUser.setRole(Role.USER);

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(savedUser.getId());
        userResponseDTO.setUsername(savedUser.getUsername());
        userResponseDTO.setEmail(savedUser.getEmail());
        userResponseDTO.setRole(savedUser.getRole());

        when(userRepository.findByUsername("HermoPruebas")).thenReturn(Optional.of(savedUser));
        when(passwordEncoder.matches("12345678","encoded-password")).thenReturn(false);
        // Then
        assertThatThrownBy(() -> authService.login(request)).isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Invalid username or password");
        verify(userRepository).findByUsername("HermoPruebas");
        verify(passwordEncoder).matches("12345678", "encoded-password");
        verify(jwtService, never()).generateAccessToken(any(User.class));
        verify(userMapper, never()).toResponseDTO(any(User.class));
    }
}