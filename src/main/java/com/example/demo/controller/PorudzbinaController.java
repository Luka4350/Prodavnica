package com.example.demo.controller;

import com.example.demo.dto.PorudzbinaDTO;
import com.example.demo.service.PorudzbinaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/porudzbine")
public class PorudzbinaController {

    @Autowired
    private PorudzbinaService porudzbinaService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<PorudzbinaDTO>> getAll() {
        return ResponseEntity.ok(porudzbinaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PorudzbinaDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(porudzbinaService.findById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PorudzbinaDTO>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(porudzbinaService.findByUserId(userId));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<PorudzbinaDTO>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(porudzbinaService.findByStatus(status));
    }

    @PostMapping
    public ResponseEntity<PorudzbinaDTO> create(@Valid @RequestBody PorudzbinaDTO dto) {
        return new ResponseEntity<>(porudzbinaService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PorudzbinaDTO> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(porudzbinaService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        porudzbinaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}