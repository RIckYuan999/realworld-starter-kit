package com.realworld.bff.profile;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.realworld.bff.common.ApiException;
import com.realworld.bff.profile.dto.ProfileDto;
import com.realworld.bff.user.User;
import com.realworld.bff.user.UserRepository;

@Service
public class ProfileService {
    private final UserRepository userRepository;
    private final FollowRepository followRepository;

    public ProfileService(UserRepository userRepository, FollowRepository followRepository) {
        this.userRepository = userRepository;
        this.followRepository = followRepository;
    }

    private User findUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> ApiException.notFound("profile"));
    }

    @Transactional(readOnly = true)
    public ProfileDto getProfile(String username, Long currentUserId) {
        return toDto(findUser(username), currentUserId);
    }

    public ProfileDto toDto(User user, Long currentUserId) {
        boolean following = currentUserId != null && followRepository.existsByFollowerIdAndFolloweeId(currentUserId, user.getId());
        return ProfileDto.from(user, following);
    }
    
    @Transactional
    public ProfileDto follow(String username, Long currentUserId) {
        User target = findUser(username);
        if (currentUserId.equals(target.getId())) {
            throw ApiException.unprocessable("profile", "can't be yourself");
        }
        if (!followRepository.existsByFollowerIdAndFolloweeId(currentUserId, target.getId())) {
            followRepository.save(new Follow(currentUserId, target.getId()));
        }
        return ProfileDto.from(target, true);
    }

    @Transactional
    public ProfileDto unfollow(String username, Long currentUserId) {
        User target = findUser(username);
        followRepository.deleteByFollowerIdAndFolloweeId(currentUserId, target.getId());
        return ProfileDto.from(target, false);
    }


}