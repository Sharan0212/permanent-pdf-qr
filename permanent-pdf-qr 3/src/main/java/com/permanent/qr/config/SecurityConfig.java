package com.permanent.qr.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
            @Value("${app.oauth.enabled:false}") boolean oauthEnabled) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                    .requestMatchers("/", "/welcome", "/menu.pdf", "/menu/**", "/api/qr/menu.png", "/error", "/css/**", "/js/**", "/images/**").permitAll()
                    .anyRequest().authenticated());
        if (oauthEnabled) {
            http.oauth2Login(oauth -> oauth.defaultSuccessUrl("/", true))
                .logout(logout -> logout.logoutSuccessUrl("/"));
        } else {
            http.logout(logout -> logout.logoutSuccessUrl("/"));
        }
        return http.build();
    }
}
