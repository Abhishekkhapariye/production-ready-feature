package com.example.production_ready_feature.config;


import com.example.production_ready_feature.exceptions.CustomAccessDeniedHandler;
import com.example.production_ready_feature.filters.JwtAuthFilter;
import com.example.production_ready_feature.handler.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final CustomAccessDeniedHandler accessDeniedHandler;
    private final OAuth2SuccessHandler successHandler;


    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers( "/home.html","/auth/**").permitAll()
//                        .requestMatchers( HttpMethod.POST,"/post/**")
//                        .hasAnyRole(ADMIN.name(), CREATOR.name())
//                        .requestMatchers( HttpMethod.POST,"/post/**")
//                        .hasAuthority(POST_CREATE.name())
//                        .requestMatchers( HttpMethod.GET,"/post/**")
//                        .hasAuthority(POST_VIEW.name())
//                        .requestMatchers( HttpMethod.PATCH,"/post/**")
//                        .hasAuthority(POST_EDIT.name())
//                        .requestMatchers( HttpMethod.DELETE,"/post/**")
//                       .hasAuthority(POST_DELETE.name())                                  //above implemented @EnableMethodSecurity
//   //                     .requestMatchers("/dopost").hasRole(ADMIN.name())
//  //                      .requestMatchers("/put/**").hasAnyRole(CREATOR.name(), ADMIN.name())
                        .anyRequest()
                        .authenticated())
                .csrf(c -> c.disable())

                .sessionManagement(
                        sessionConfig -> sessionConfig
                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .exceptionHandling(exception -> exception.accessDeniedHandler(accessDeniedHandler))// Added accessDeniedHandler in filter handle accessDeniedHandler from security context and catch it in Globalexception

                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .oauth2Login(oauth2login -> oauth2login
                        .failureUrl("/login?error=true")
                        .successHandler(successHandler)); //http://localhost:9000/login/oauth2/code/google?state=nHnc6bNhNjsozpzm62yzgU4IEssYtqgwoITTInh_EYI%3D&iss=https%3A%2F%2Faccounts.google.com&code=4%2F0AXlqoi6tACXZnoVEWsJCj64r_WRGJ-KWgE6Z9GwE6co2g3CF4DTK0P_iep4yVUztJFRtaA&scope=email+profile+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.profile+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=none



//                         .formLogin(Customizer.withDefaults());
        return http.build();


    }

//    @Bean
//    UserDetailsService myUserDetailsService() {
//        UserDetails normalUSer = User
//                .withUsername("abhi")
//                .password(bCryptPasswordEncoder().encode("abhi123"))
//                .roles("USER")
//                .build();
//
//        UserDetails adminUser = User
//                .withUsername("ravi")
//                .password(bCryptPasswordEncoder().encode("ravi123"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(normalUSer , adminUser);
//    }



    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }


}
