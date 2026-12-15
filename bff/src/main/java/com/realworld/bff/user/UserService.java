package com.realworld.bff.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.realworld.bff.common.ApiException;
import com.realworld.bff.security.JwtService;
import com.realworld.bff.user.dto.LoginUser;
import com.realworld.bff.user.dto.NewUser;
import com.realworld.bff.user.dto.UpdateUser;
import com.realworld.bff.user.dto.UserDto;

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
        User user = findUser(userId);

        return UserDto.from(user, jwtService.generateToken(user.getId()));
    }

    @Transactional
    public UserDto register(NewUser newUser) {
        ensureUsernameAvailable(newUser.username());
        ensureEmailAvailable(newUser.email());

        String passwordHash = passwordEncoder.encode(newUser.password());
        User user = userRepository.save(new User(newUser.username(), newUser.email(), passwordHash));

        return UserDto.from(user, jwtService.generateToken(user.getId()));
    }

    @Transactional(readOnly = true)
    public UserDto login(LoginUser credentials) {
        User user = userRepository.findByEmail(credentials.email())
                .orElseThrow(ApiException::invalidCredentials);

        if (!passwordEncoder.matches(credentials.password(), user.getPasswordHash())) {
            throw ApiException.invalidCredentials();
        }

        return UserDto.from(user, jwtService.generateToken(user.getId()));
    }

    @Transactional
    public UserDto updateUser(Long userId, UpdateUser changes) {
        User user = findUser(userId);

        if (changes.username() != null && !changes.username().equals(user.getUsername())) {
            ensureUsernameAvailable(changes.username());
        }
        if (changes.email() != null && !changes.email().equals(user.getEmail())) {
            ensureEmailAvailable(changes.email());
        }

        String passwordHash = changes.password() == null ? null : passwordEncoder.encode(changes.password());
        user.update(changes.username(), changes.email(), passwordHash, changes.bio(), changes.image());

        return UserDto.from(user, jwtService.generateToken(user.getId()));
    }

    /** token 驗過了但使用者已不存在，視同 token 無效。 */
    private User findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(ApiException::invalidToken);
    }

    private void ensureUsernameAvailable(String username) {
        if (userRepository.existsByUsername(username)) {
            throw ApiException.conflict("username");
        }
    }

    private void ensureEmailAvailable(String email) {
        if (userRepository.existsByEmail(email)) {
            throw ApiException.conflict("email");
        }
    }
}
