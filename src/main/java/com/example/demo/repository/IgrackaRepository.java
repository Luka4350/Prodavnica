package com.example.demo.repository;

import com.example.demo.model.Igracka;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IgrackaRepository extends JpaRepository<Igracka, Long> {
    List<Igracka> findByKategorijaId(Long kategorijaId);
    boolean existsByNaziv(String naziv);
}