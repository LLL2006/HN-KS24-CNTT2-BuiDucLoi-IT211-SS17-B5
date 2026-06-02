package com.re.ss17b5.config;


import com.re.ss17b5.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        // API công khai
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/games/public/**").permitAll()
                        .requestMatchers("/api/leaderboard/**").permitAll()

                        // API cho PLAYER trở lên
                        .requestMatchers("/api/player/**")
                        .hasAnyRole("PLAYER", "GAME_MODERATOR", "ADMIN")

                        // API moderator
                        .requestMatchers("/api/moderator/**")
                        .hasAnyRole("GAME_MODERATOR", "ADMIN")

                        // API admin
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        // Còn lại phải đăng nhập
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}