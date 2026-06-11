package com.example.demo.repository;

import com.example.demo.model.Kategorija;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface KategorijaRepository extends JpaRepository<Kategorija, Long> {
    Optional<Kategorija> findByNaziv(String naziv);
}