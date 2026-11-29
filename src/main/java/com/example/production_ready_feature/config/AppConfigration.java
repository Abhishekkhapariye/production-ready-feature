package com.example.production_ready_feature.config;

import com.example.production_ready_feature.auth.AppAuditor;
import com.example.production_ready_feature.exceptions.CustomAccessDeniedHandler;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestClient;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AppConfigration {


    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    PasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuditorAware<String> auditorProvider() {

        return new AppAuditor();
    }

    @Bean
    @Qualifier("restClientBean")
    RestClient getRestClient() {
        return RestClient.builder()
                .baseUrl("http://localhost:8080/products")
                .build();
    }
}
