package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.KorisnikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private KorisnikService korisnikService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return korisnikService.findAll();
    }

    @PutMapping("/users/{id}/role")
    public User updateUserRole(@PathVariable Long id, @RequestParam String role) {
        return korisnikService.updateRole(id, role);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        korisnikService.delete(id);
    }
}
