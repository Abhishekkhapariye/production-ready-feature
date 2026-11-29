package com.example.production_ready_feature.repository;

import com.example.production_ready_feature.entity.Session;
import com.example.production_ready_feature.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session,Integer> {
   List<Session>findAllByUser(User user);

    Optional<Session> findByRefreshToken(String refreshToken);

    Session findByUserId(Integer id);
}
