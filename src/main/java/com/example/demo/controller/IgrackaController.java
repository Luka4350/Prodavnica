package com.example.demo.controller;

import com.example.demo.dto.IgrackaDTO;
import com.example.demo.service.IgrackaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/igracke")
public class IgrackaController {

    @Autowired
    private IgrackaService igrackaService;

    @GetMapping
    public ResponseEntity<List<IgrackaDTO>> getAll() {
        return ResponseEntity.ok(igrackaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IgrackaDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(igrackaService.findById(id));
    }

    @GetMapping("/kategorija/{kategorijaId}")
    public ResponseEntity<List<IgrackaDTO>> getByKategorija(@PathVariable Long kategorijaId) {
        return ResponseEntity.ok(igrackaService.findByKategorijaId(kategorijaId));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IgrackaDTO> create(@Valid @RequestBody IgrackaDTO dto) {
        return new ResponseEntity<>(igrackaService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IgrackaDTO> update(@PathVariable Long id, @Valid @RequestBody IgrackaDTO dto) {
        return ResponseEntity.ok(igrackaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        igrackaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}