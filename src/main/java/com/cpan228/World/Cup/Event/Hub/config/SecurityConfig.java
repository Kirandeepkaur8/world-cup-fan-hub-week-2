package com.cpan228.World.Cup.Event.Hub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .authorizeHttpRequests(authorize -> authorize

                        // Public routes
                        .requestMatchers(
                                "/login",
                                "/register",
                                "/css/**",
                                "/js/**"
                        ).permitAll()

                        // ADMIN-only match and event management
                        .requestMatchers(
                                "/create-match",
                                "/matches/create",
                                "/create-event"
                        ).hasRole("ADMIN")

                        // ADMIN-only database console
                        .requestMatchers(
                                "/h2-console/**"
                        ).hasRole("ADMIN")

                        // USER and ADMIN may access everything else
                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .failureUrl("/login?error")
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )

                // CSRF remains active except for the H2 console
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/h2-console/**")
                )

                // Required so the H2 console can display its frames
                .headers(headers -> headers
                        .frameOptions(frameOptions ->
                                frameOptions.disable()
                        )
                );

        return http.build();
    }
}