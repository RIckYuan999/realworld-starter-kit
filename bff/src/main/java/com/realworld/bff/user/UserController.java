package com.realworld.bff.user;

import com.realworld.bff.security.CurrentUserId;
import com.realworld.bff.user.dto.LoginUser;
import com.realworld.bff.user.dto.NewUser;
import com.realworld.bff.user.dto.UpdateUser;
import com.realworld.bff.user.dto.UserDto;
import com.realworld.bff.user.dto.UserEnvelope;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user")
    @ResponseStatus(HttpStatus.OK)
    public UserEnvelope<UserDto> getUser(@CurrentUserId Long userId) {
        return new UserEnvelope<>(userService.getUserById(userId));
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserEnvelope<UserDto> register(@Valid @RequestBody UserEnvelope<NewUser> request) {
        return new UserEnvelope<>(userService.register(request.user()));
    }

    @PostMapping("/users/login")
    @ResponseStatus(HttpStatus.OK)
    public UserEnvelope<UserDto> login(@Valid @RequestBody UserEnvelope<LoginUser> request) {
        return new UserEnvelope<>(userService.login(request.user()));
    }

    @PutMapping("/user")
    @ResponseStatus(HttpStatus.OK)
    public UserEnvelope<UserDto> updateUser(@CurrentUserId Long userId, @Valid @RequestBody UserEnvelope<UpdateUser> request) {
        return new UserEnvelope<>(userService.updateUser(userId, request.user()));
    }
}
