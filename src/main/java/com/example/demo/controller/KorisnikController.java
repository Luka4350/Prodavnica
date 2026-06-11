package com.example.demo.controller;

import com.example.demo.dto.KorisnikDTO;
import com.example.demo.service.KorisnikService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/korisnici")
@CrossOrigin(origins = "*", maxAge = 3600)
public class KorisnikController {

    private final KorisnikService korisnikService;
    
    public KorisnikController(KorisnikService korisnikService) {
        this.korisnikService = korisnikService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<KorisnikDTO>> getAll() {
        return ResponseEntity.ok(korisnikService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KorisnikDTO> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(korisnikService.getById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<KorisnikDTO> getByUsername(@PathVariable String username) {
        try {
            return ResponseEntity.ok(korisnikService.getByUsername(username));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<KorisnikDTO> update(@PathVariable Long id, @RequestBody KorisnikDTO dto) {
        try {
            return ResponseEntity.ok(korisnikService.update(id, dto));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            korisnikService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
