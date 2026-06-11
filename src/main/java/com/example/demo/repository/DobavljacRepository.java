package com.example.demo.repository;

import com.example.demo.model.Dobavljac;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DobavljacRepository extends JpaRepository<Dobavljac, Long> {
}