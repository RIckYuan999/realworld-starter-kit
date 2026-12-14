package com.realworld.bff.user;

import com.realworld.bff.user.dto.LoginRequest;
import com.realworld.bff.user.dto.RegisterRequest;
import com.realworld.bff.user.dto.UpdateUserRequest;
import com.realworld.bff.user.dto.UserResponse;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user")
    public UserResponse getUser(@AuthenticationPrincipal Jwt jwt) {
        return new UserResponse(userService.getUserById(Long.parseLong(jwt.getSubject())));
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        return new UserResponse(userService.register(request.user()));
    }

    @PostMapping("/users/login")
    public UserResponse login(@Valid @RequestBody LoginRequest request) {
        return new UserResponse(userService.login(request.user()));
    }
    
    @PutMapping("/user")
    public UserResponse updateUser(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateUserRequest request) {
        return new UserResponse(userService.updateUser(Long.parseLong(jwt.getSubject()), request.user()));
    }
}
