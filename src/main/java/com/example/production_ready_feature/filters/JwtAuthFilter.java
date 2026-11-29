package com.example.production_ready_feature.filters;

import com.example.production_ready_feature.entity.User;
import com.example.production_ready_feature.service.JwtService;
import com.example.production_ready_feature.service.UserServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final UserServiceImpl userService;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
//            Cookie cookie = new Cookie("myToken", token);
//            cookie.setHttpOnly(true);
//            response.addCookie(cookie);
            filterChain.doFilter(request, response);
            return;
        }
        String token = authorizationHeader.substring(7);

        Integer userId = jwtService.getUserIdFromToken(token);
        System.out.println("userId = " + userId);//user extracted from token
        if (userId != null) {
            User user = userService.getUserByUserId(userId);
            UsernamePasswordAuthenticationToken upauthentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
            upauthentication.setDetails(new WebAuthenticationDetailsSource()
                    .buildDetails(request));//use to add details in security context of authenticated obj ex. here storing ip address & all
            SecurityContextHolder.getContext().setAuthentication(upauthentication);
            filterChain.doFilter(request, response);
        }




    }
}
