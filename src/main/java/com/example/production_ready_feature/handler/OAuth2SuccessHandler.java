package com.example.production_ready_feature.handler;

import com.example.production_ready_feature.entity.User;
import com.example.production_ready_feature.repository.UserRepository;
import com.example.production_ready_feature.service.JwtService;
import com.example.production_ready_feature.service.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserServiceImpl userService;
    private final UserRepository userRepository;
    private final JwtService jwtService;


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        OAuth2AuthenticationToken accessToken = (OAuth2AuthenticationToken) authentication;
        DefaultOAuth2User user = (DefaultOAuth2User) accessToken.getPrincipal();
        logger.info(user.getAttribute("email"));
        String email = user.getAttribute("email");

      User userFromOauth =   userService.loadUserByUsername(email);
        logger.info(userFromOauth.getEmail());


          User newUserInDB = User.builder()
                  .username(user.getAttribute("username"))
                  .email(email)
                  .roles(userFromOauth.getRoles())
                  .build();
          userFromOauth = userRepository.save(newUserInDB);

        logger.info(userFromOauth.getEmail());

        String oauth2AccessToken = jwtService.generateAccessToken(userFromOauth);
        jwtService.generateRefreshToken(userFromOauth);

        response.sendRedirect("http://localhost:9000/home.html?token="+oauth2AccessToken);

    }
}
