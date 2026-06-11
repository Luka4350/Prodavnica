package com.example.demo.controller;

import com.example.demo.model.Kategorija;
import com.example.demo.service.KategorijaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/kategorije")
public class KategorijaController {

    @Autowired
    private KategorijaService kategorijaService;

    @GetMapping
    public ResponseEntity<List<Kategorija>> getAll() {
        return ResponseEntity.ok(kategorijaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kategorija> getById(@PathVariable Long id) {
        return ResponseEntity.ok(kategorijaService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Kategorija> create(@Valid @RequestBody Kategorija kategorija) {
        return new ResponseEntity<>(kategorijaService.create(kategorija), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Kategorija> update(@PathVariable Long id, @Valid @RequestBody Kategorija kategorija) {
        return ResponseEntity.ok(kategorijaService.update(id, kategorija));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        kategorijaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}