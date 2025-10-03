package com.bidding.Bidding.System.Controller;

import com.bidding.Bidding.System.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.persistence.*;
import java.util.Map;


@RestController
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "sub", jwt.getSubject(),
                "username", jwt.getClaim("preferred_username"),
                "roles", jwt.getClaim("roles")
        );


    }
    @GetMapping("/protected")
    //@PreAuthorize("hasRole('user')") // optional, if you want role-based access
    public Map<String, String> getProtectedData() {
        return Map.of("message", "This is protected data!");
    }
    @GetMapping("/debug")
    public Map<String,Object> debug(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "subject", jwt.getSubject(),
                "claims", jwt.getClaims()
        );
    }

}
