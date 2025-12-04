package com.example.task1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())                     // вимикаємо CSRF
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()                 // дозволяємо всі запити
                )
                .httpBasic(Customizer.withDefaults())             // базова конфігурація
                .formLogin(form -> form.disable());               // вимикаємо форму логіну

        return http.build();
    }
}
