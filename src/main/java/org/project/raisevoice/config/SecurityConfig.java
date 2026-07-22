package org.project.raisevoice.config;

import org.project.raisevoice.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                // Disable CSRF for REST APIs
                .csrf(csrf -> csrf.disable())

                // JWT-based authentication is stateless
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // Registration
                        .requestMatchers(
                                HttpMethod.POST,
                                "/users"
                        ).permitAll()

                        // Login
                        .requestMatchers(
                                HttpMethod.POST,
                                "/users/login"
                        ).permitAll()

                        // View complaint proof images
                        .requestMatchers(
                                HttpMethod.GET,
                                "/files/complaints/**"
                        ).permitAll()

                        // Create complaint
                        .requestMatchers(
                                HttpMethod.POST,
                                "/complaints"
                        ).hasAnyRole(
                                "USER",
                                "OFFICER",
                                "ADMIN"
                        )

                        // View own complaints
                        .requestMatchers(
                                HttpMethod.GET,
                                "/complaints/my"
                        ).hasAnyRole(
                                "USER",
                                "OFFICER",
                                "ADMIN"
                        )

                        // Admin endpoints
                        .requestMatchers(
                                "/admin/**"
                        ).hasRole("ADMIN")

                        // Officer endpoints
                        .requestMatchers(
                                "/officer/**"
                        ).hasAnyRole(
                                "OFFICER",
                                "ADMIN"
                        )

                        // All other requests require authentication
                        .anyRequest().authenticated()
                )

                // JWT filter
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}