package com.example.demo.service;

import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.model.User;
import com.example.demo.repository.KorisnikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class KorisnikService {

    @Autowired
    private KorisnikRepository korisnikRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // CREATE - Registracija novog korisnika
    public User register(RegisterRequestDTO request) {
        if (korisnikRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username već postoji!");
        }
        if (korisnikRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email već postoji!");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER"); // Default rola

        return korisnikRepository.save(user);
    }

    // READ - Pronadji korisnika po username
    public User findByUsername(String username) {
        return korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen"));
    }

    // READ - Svi korisnici (samo za admina)
    public java.util.List<User> findAll() {
        return korisnikRepository.findAll();
    }

    // READ - Korisnik po ID
    public User findById(Long id) {
        return korisnikRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen"));
    }

    // UPDATE - Promena role (samo admin)
    public User updateRole(Long id, String newRole) {
        User user = findById(id);
        user.setRole(newRole);
        return korisnikRepository.save(user);
    }

    // DELETE - Brisanje korisnika
    public void delete(Long id) {
        User user = findById(id);
        korisnikRepository.delete(user);
    }
}