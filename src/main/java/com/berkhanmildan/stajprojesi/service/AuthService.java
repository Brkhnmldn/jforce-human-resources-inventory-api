package com.berkhanmildan.stajprojesi.service;

import com.berkhanmildan.stajprojesi.dto.AuthRequestDTO;
import com.berkhanmildan.stajprojesi.dto.AuthResponseDTO;
import com.berkhanmildan.stajprojesi.dto.RegisterRequestDTO;
import com.berkhanmildan.stajprojesi.entity.Role;
import com.berkhanmildan.stajprojesi.entity.User;
import com.berkhanmildan.stajprojesi.repository.RoleRepository;
import com.berkhanmildan.stajprojesi.repository.UserRepository;
import com.berkhanmildan.stajprojesi.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

 // AuthService'in çalışması için gereken tüm bağımlılıkları  Spring'in Dependency Injection ile enjekte ettiği kurucu metot.
    public AuthService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    // Kullanıcının giriş isteğini doğrulayan başarılı olursa bu kullanıcı için bir JWT oluşturup geri döndüren metot.
    public AuthResponseDTO login(AuthRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        String token = jwtService.generateToken(user.getUsername());
        return new AuthResponseDTO(token);
    }

    // Yeni bir kullanıcı kaydı oluşturur kullanıcının parolasını güvenli bir şekilde şifreler varsayılan olarak "ROLE_USER" rolünü atar ve veritabanına kaydeder.
    public User register(RegisterRequestDTO request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));

        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);

        return userRepository.save(user);
    }
}