package com.cognizant.controller;

import com.cognizant.model.AuthRequest;
import com.cognizant.model.AuthResponse;
import com.cognizant.security.JwtUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtils jwtUtils;

    public AuthController(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody AuthRequest loginRequest) {
        // Hardcoded check for demonstration (In production, use AuthenticationManager)
        if ("admin".equals(loginRequest.getUsername()) && "password".equals(loginRequest.getPassword())) {
            String jwt = jwtUtils.generateToken(loginRequest.getUsername());
            return ResponseEntity.ok(new AuthResponse(jwt));
        }
        return ResponseEntity.status(401).body("Error: Unauthorized");
    }
}
