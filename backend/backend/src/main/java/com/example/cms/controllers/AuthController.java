package com.example.cms.controllers;

import com.example.cms.dto.JwtAuthResponse;
import com.example.cms.dto.LoginDto;
import com.example.cms.dto.RegisterDto;
import com.example.cms.models.User;
import com.example.cms.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174", "http://localhost:5175"}, 
             allowedHeaders = "*", 
             allowCredentials = "true")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@RequestBody LoginDto loginDto) {
        // Get token and user details from auth service
        Object[] authResult = authService.login(loginDto);
        String token = (String) authResult[0];
        User user = (User) authResult[1];
        
        // Get user roles
        List<String> roles = user.getRoles().stream()
                .map(role -> role.getName())
                .collect(Collectors.toList());

        // Build response
        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setAccessToken(token);
        jwtAuthResponse.setTokenType("Bearer");
        jwtAuthResponse.setUsername(user.getUsername());
        jwtAuthResponse.setEmail(user.getEmail());
        jwtAuthResponse.setRoles(roles);
        
        return ResponseEntity.ok()
            .body(jwtAuthResponse);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDto registerDto) {
        String response = authService.register(registerDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
