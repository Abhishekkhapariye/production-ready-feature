package com.example.production_ready_feature.service;


import com.example.production_ready_feature.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secretKey}")
    private String jwtKey;

    public SecretKey getSignInKey() {
        return Keys.hmacShaKeyFor(jwtKey.getBytes(StandardCharsets.UTF_8));
    }



    public String generateAccessToken(User user) {

       return Jwts.builder()
               .setSubject(user.getId().toString())
               .claim("email", user.getEmail())
               .claim("roles", "ROLES_"+user.getRoles())
               .setIssuedAt(new Date())
               .setExpiration(new Date(System.currentTimeMillis()+1000*60*10))
               .signWith(getSignInKey())
               .compact();
    }
    public String generateRefreshToken(User user) {

        return Jwts.builder()
                .setSubject(user.getId().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60*60))
                .signWith(getSignInKey())
                .compact();
    }

    public Integer getUserIdFromToken(String token){

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignInKey()) // your secret key here
                .build()
                .parseClaimsJws(token)
                .getBody();

        return Integer.valueOf(claims.getSubject());
    }


}
