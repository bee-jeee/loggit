package com.practice.loggit.user.dto;

import com.practice.loggit.user.entity.User;
import lombok.Getter;

@Getter
public class UserResponse {

    private final Long id;
    private final String email;
    private final String nickname;

    private UserResponse(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.nickname = user.getNickname();
    }

    public static UserResponse from(User user) {
        return new UserResponse(user);
    }
}