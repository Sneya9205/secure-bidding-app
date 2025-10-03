package com.bidding.Bidding.System.SecurityConfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
//import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import java.util.*;

@Configuration
public class JWTDecoder {

    private static final String AUD = "aud";
    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String issuer;
    @Value("${jwt.audience}")
    private String audience;
    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder
                .withJwkSetUri("http://localhost:8080/realms/myrealm/protocol/openid-connect/certs")
                .build();
       /* OAuth2TokenValidator<Jwt> defaults =
                JwtValidators.createDefaultWithIssuer(issuer);

        OAuth2TokenValidator<Jwt> audiences =
                new JwtClaimValidator<List<String>>(AUD,
                        aud -> aud != null && aud.contains(audience));

        OAuth2TokenValidator<Jwt> all =
                new DelegatingOAuth2TokenValidator<>(defaults, audiences);

        NimbusJwtDecoder jwtDecoder =
                NimbusJwtDecoder.withIssuerLocation(issuer).build();

        jwtDecoder.setJwtValidator(all);

        return jwtDecoder;*/
    }
}
