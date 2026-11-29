package com.example.production_ready_feature.service;

import com.example.production_ready_feature.dto.LoginDto;
import com.example.production_ready_feature.dto.LoginResponseDto;
import com.example.production_ready_feature.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.security.sasl.AuthenticationException;

@Service
@RequiredArgsConstructor
public class LoginService {


    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final UserServiceImpl userService;

    private final SessionService sessionService;

    public LoginResponseDto login(LoginDto loginDto) {


        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));


        User user = (User) authentication.getPrincipal();
        String accessToken =  jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        sessionService.createSession(user,refreshToken);
        return new LoginResponseDto(user.getId(),accessToken, refreshToken);

    }

    public LoginResponseDto refreshToken(String refreshToken) throws AuthenticationException {
        Integer userId = jwtService.getUserIdFromToken(refreshToken);
        User user = userService.getUserByUserId(userId);
        sessionService.validateSession(refreshToken);
        String accessToken = jwtService.generateAccessToken(user);
        return new LoginResponseDto(user.getId(),accessToken,refreshToken);

    }
}
