package com.example.production_ready_feature.service;

import com.example.production_ready_feature.entity.Session;
import com.example.production_ready_feature.entity.User;
import com.example.production_ready_feature.repository.SessionRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@AllArgsConstructor
public class SessionService {

    private SessionRepository sessionRepository;

    public void createSession(User user ,String refreshToken) {
        List<Session> sessionList = sessionRepository.findAllByUser(user);
        int SESSION_LIMIT = 2;
        if (sessionList.size() == SESSION_LIMIT) {
            sessionList.sort(Comparator.comparing(Session::getLastUsedAt));
            Session leastUsedSession = sessionList.getFirst();
            sessionRepository.delete(leastUsedSession);
        }
        Session newSession = Session.builder()
                .user(user)
                .refreshToken(refreshToken)
                .build();
        sessionRepository.save(newSession);
    }

    public void validateSession(String refreshToken) {
       Session session =  sessionRepository.findByRefreshToken(refreshToken).orElseThrow(()->
                new SessionAuthenticationException("Session not found for refresh token"));
        session.setLastUsedAt(LocalDateTime.now());
        sessionRepository.save(session);
    }

    public void logout(Integer id) {

            Session session = sessionRepository.findByUserId(id);
        System.out.println( session.getUser());
//            session.setLastUsedAt(LocalDateTime.now());
//            session.setActive(false); // mark inactive
//            session.setExpiredAt(LocalDateTime.now()); // optional expiry timestamp

            sessionRepository.delete(session);

    }

}
