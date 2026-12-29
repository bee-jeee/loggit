package com.practice.loggit.user.entity;

import com.practice.loggit.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseTimeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String nickname;

    @Column(nullable = true)
    private String password;

    @Column(nullable = true, unique = true)
    private Long githubId;

    @Builder
    public User(String email, String nickname, String password, Long githubId){
        this.email = email;
        this.nickname = nickname;
        this.password = password;
        this.githubId = githubId;
    }
}
