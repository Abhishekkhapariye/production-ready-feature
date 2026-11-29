package com.example.production_ready_feature.controller;

import com.example.production_ready_feature.dto.LoginDto;
import com.example.production_ready_feature.dto.LoginResponseDto;
import com.example.production_ready_feature.dto.SignUpDto;
import com.example.production_ready_feature.dto.UserDto;
import com.example.production_ready_feature.entity.User;
import com.example.production_ready_feature.service.LoginService;
import com.example.production_ready_feature.service.SessionService;
import com.example.production_ready_feature.service.UserServiceImpl;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.security.sasl.AuthenticationException;
import java.util.Arrays;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserServiceImpl userService;
    private final LoginService loginService;
    private final SessionService sessionService;

    @PostMapping("/signup")
    public UserDto SignUp(@RequestBody SignUpDto signUpDto) {
        return userService.signUp(signUpDto);
    }

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginDto loginDto, HttpServletResponse response) {
        LoginResponseDto loginResponseDto = loginService.login(loginDto);

        Cookie cookie = new Cookie("myRefreshToken", loginResponseDto.getRefreshToken());
        cookie.setHttpOnly(true);//no attacker can get cookie only access by http methods
//        cookie.setSecure(true);only use with https ,with this line user is only accessed from trusted site or licensed domain
        response.addCookie(cookie);

        return loginResponseDto;
    }

    @PostMapping("/refresh")
    public LoginResponseDto refreshToken(HttpServletRequest request) throws AuthenticationException {
        String refreshToken = Arrays.stream(request.getCookies())
                .filter(cookie -> "myRefreshToken".equals(cookie.getName()))
                .findFirst()
                .map(Cookie::getValue)
                .orElse(null);

        return loginService.refreshToken(refreshToken);

    }
    @PostMapping("/logout/{id}")
    public String logout(@PathVariable Integer id) {
       sessionService.logout(id);
       return "Logout Successfully";
    }


}
