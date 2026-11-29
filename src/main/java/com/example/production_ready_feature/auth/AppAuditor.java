package com.example.production_ready_feature.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AppAuditor implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("Abhishek");
    }
}
