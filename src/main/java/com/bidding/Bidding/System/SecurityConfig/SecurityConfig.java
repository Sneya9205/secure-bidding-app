package com.bidding.Bidding.System.SecurityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import java.net.http.HttpRequest;
import java.util.List;

import static org.springframework.security.config.Customizer.withDefaults;
@Configuration
public class SecurityConfig  {
    //“This application is an OAuth2 Resource Server.
    // All requests must come with a valid JWT access token.
    // If the token is valid, the request is authenticated; otherwise, it is rejected.”
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.cors(cors -> cors.configurationSource(request -> {
            var config = new org.springframework.web.cors.CorsConfiguration();
            config.setAllowedOrigins(List.of("http://localhost:3000"));
            config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
            config.setAllowedHeaders(List.of("*"));
            config.setAllowCredentials(true);
            return config;
        })).oauth2ResourceServer(
                (oauth2)->oauth2
                        .jwt(withDefaults()))
                .authorizeHttpRequests((authorize)->authorize
                        .anyRequest().authenticated());
        return http.build();
    }
}
