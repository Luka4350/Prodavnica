package com.example.demo.repository;

import com.example.demo.model.Uloga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UlogaRepository extends JpaRepository<Uloga, Long> {
    Optional<Uloga> findByNaziv(String naziv);
}
