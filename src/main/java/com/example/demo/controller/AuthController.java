package com.example.demo.controller;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.model.User;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.KorisnikService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private KorisnikService korisnikService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = korisnikService.findByUsername(request.getUsername());
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        return new LoginResponseDTO(token, refreshToken, user.getUsername(), user.getRole(), user.getId());
    }

    @PostMapping("/register")
    public User register(@Valid @RequestBody RegisterRequestDTO request) {
        return korisnikService.register(request);
    }

    @PostMapping("/refresh")
    public LoginResponseDTO refresh(@RequestHeader("Authorization") String refreshToken) {
        if (refreshToken != null && refreshToken.startsWith("Bearer ")) {
            refreshToken = refreshToken.substring(7);
        } else {
            throw new RuntimeException("Refresh token nije prosleđen");
        }

        if (!jwtUtil.validateToken(refreshToken)) {
            throw new RuntimeException("Invalidan refresh token");
        }

        String username = jwtUtil.extractUsername(refreshToken);
        User user = korisnikService.findByUsername(username);
        
        String newToken = jwtUtil.generateToken(user.getUsername(), user.getRole());
        String newRefreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        return new LoginResponseDTO(newToken, newRefreshToken, user.getUsername(), user.getRole(), user.getId());
    }
}