package com.malkollm.backend.controller;

import com.malkollm.backend.config.JwtTokenProvider;
import com.malkollm.backend.dto.LoginRequest;
import com.malkollm.backend.dto.RegisterRequest;
import com.malkollm.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        String result = authService.register(registerRequest);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        String result = authService.login(loginRequest);
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String token = tokenProvider.generateToken(auth);
        return ResponseEntity.ok(new JwtAuthenticationResponse(token));
    }

    static class JwtAuthenticationResponse {
        private String token;

        public JwtAuthenticationResponse(String token) {
            this.token = token;
        }

        public String getToken() { return token; }
        public void setToken(String token) { this.token = token; }
    }
}
