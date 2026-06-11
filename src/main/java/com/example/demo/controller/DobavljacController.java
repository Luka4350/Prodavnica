package com.example.demo.controller;

import com.example.demo.model.Dobavljac;
import com.example.demo.service.DobavljacService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dobavljaci")
public class DobavljacController {

    @Autowired
    private DobavljacService dobavljacService;

    @GetMapping
    public ResponseEntity<List<Dobavljac>> getAll() {
        return ResponseEntity.ok(dobavljacService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dobavljac> getById(@PathVariable Long id) {
        return ResponseEntity.ok(dobavljacService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Dobavljac> create(@Valid @RequestBody Dobavljac dobavljac) {
        return new ResponseEntity<>(dobavljacService.create(dobavljac), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Dobavljac> update(@PathVariable Long id, @Valid @RequestBody Dobavljac dobavljac) {
        return ResponseEntity.ok(dobavljacService.update(id, dobavljac));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dobavljacService.delete(id);
        return ResponseEntity.noContent().build();
    }
}