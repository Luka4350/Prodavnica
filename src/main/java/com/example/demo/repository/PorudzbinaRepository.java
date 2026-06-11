package com.example.demo.repository;

import com.example.demo.model.Porudzbina;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PorudzbinaRepository extends JpaRepository<Porudzbina, Long> {
    List<Porudzbina> findByUser(User user);
    List<Porudzbina> findByStatus(String status);
}