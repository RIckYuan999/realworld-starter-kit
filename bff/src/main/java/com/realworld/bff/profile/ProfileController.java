package com.realworld.bff.profile;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.realworld.bff.profile.dto.ProfileEnvelope;
import com.realworld.bff.security.CurrentUserId;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/profiles/{username}")
    @ResponseStatus(HttpStatus.OK)
    public ProfileEnvelope getProfile(@CurrentUserId Long userId, @PathVariable String username) {
        return new ProfileEnvelope(profileService.getProfile(username, userId));
    }

    @PostMapping("/profiles/{username}/follow")
    @ResponseStatus(HttpStatus.OK)
    public ProfileEnvelope follow(@CurrentUserId Long userId, @PathVariable String username) {        
        return new ProfileEnvelope(profileService.follow(username, userId));
    }

    @DeleteMapping("/profiles/{username}/follow")
    @ResponseStatus(HttpStatus.OK)
    public ProfileEnvelope unfollow(@CurrentUserId Long userId, @PathVariable String username) {
        return new ProfileEnvelope(profileService.unfollow(username, userId));
    }
}
