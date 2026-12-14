package com.realworld.bff.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.realworld.bff.common.ConflictException;
import com.realworld.bff.common.InvalidCredentialsException;
import com.realworld.bff.common.InvalidTokenException;
import com.realworld.bff.security.JwtService;
import com.realworld.bff.user.dto.LoginRequest;
import com.realworld.bff.user.dto.RegisterRequest;
import com.realworld.bff.user.dto.UpdateUserRequest;
import com.realworld.bff.user.dto.UserDto;

import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional(readOnly = true)
    public UserDto getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(InvalidTokenException::new);

        return toUserDto(user);
    }

    @Transactional
    public UserDto register(RegisterRequest.Register request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ConflictException("username");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new ConflictException("email");
        }

        String passwordHash = passwordEncoder.encode(request.password());
        User user = new User(request.username(), request.email(), passwordHash);
        User saved = userRepository.save(user);

        return toUserDto(saved);
    }

    @Transactional(readOnly = true)
    public UserDto login(LoginRequest.Login request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        return toUserDto(user);
    }

    @Transactional
    public UserDto updateUser(Long userId, UpdateUserRequest.UpdateUser request) {
        User user = userRepository.findById(userId)
                .orElseThrow(InvalidTokenException::new);

        String newUsername = request.username();
        if (newUsername != null && !newUsername.equals(user.getUsername())) {
            if (userRepository.existsByUsername(newUsername)) {
                throw new ConflictException("username");
            }
            user.changeUsername(newUsername);
        }

        String newEmail = request.email();
        if (newEmail != null && !newEmail.equals(user.getEmail())) {
            if (userRepository.existsByEmail(newEmail)) {
                throw new ConflictException("email");
            }
            user.changeEmail(newEmail);
        }

        if (request.password() != null) {
            user.changePassword(passwordEncoder.encode(request.password()));
        }

        if (request.bio() != null) {
            user.changeBio(request.bio());
        }

        if (request.image() != null) {
            user.changeImage(request.image());
        }

        return toUserDto(user);
    }

    private UserDto toUserDto(User user) {
        String token = jwtService.generateToken(user.getId());
        return new UserDto(user.getEmail(), token, user.getUsername(), user.getBio(), user.getImage());
    }
}
