package com.berkhanmildan.stajprojesi.controller;

import com.berkhanmildan.stajprojesi.dto.AuthRequestDTO;
import com.berkhanmildan.stajprojesi.dto.AuthResponseDTO;
import com.berkhanmildan.stajprojesi.dto.RegisterRequestDTO;
import com.berkhanmildan.stajprojesi.entity.User;
import com.berkhanmildan.stajprojesi.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

 // Kullanıcının sisteme giriş yapmasını sağlayan endpoint.
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }

    // Yeni bir kullanıcı kaydı oluşturan endpoint.
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterRequestDTO request) {
        return ResponseEntity.ok(authService.register(request));
    }
}