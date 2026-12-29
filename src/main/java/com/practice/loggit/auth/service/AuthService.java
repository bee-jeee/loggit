package com.practice.loggit.auth.service;

import com.practice.loggit.auth.dto.LoginRequest;
import com.practice.loggit.auth.dto.LoginResponse;
import com.practice.loggit.global.config.JwtTokenProvider;
import com.practice.loggit.global.exception.BusinessException;
import com.practice.loggit.global.exception.ErrorCode;
import com.practice.loggit.user.entity.User;
import com.practice.loggit.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException(ErrorCode.INVALID_CREDENTIALS));

        if(user.getPassword() == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new BusinessException(ErrorCode.INVALID_CREDENTIALS);
        }

        return LoginResponse.of(jwtTokenProvider.createAccessToken(user.getId()));
    }

}
