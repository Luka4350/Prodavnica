package com.example.demo.service;

import com.example.demo.model.Dobavljac;
import com.example.demo.repository.DobavljacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DobavljacService {

    @Autowired
    private DobavljacRepository dobavljacRepository;

    // CREATE
    public Dobavljac create(Dobavljac dobavljac) {
        return dobavljacRepository.save(dobavljac);
    }

    // READ - svi dobavljaci
    public List<Dobavljac> findAll() {
        return dobavljacRepository.findAll();
    }

    // READ - jedan dobavljac
    public Dobavljac findById(Long id) {
        return dobavljacRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dobavljač nije pronađen"));
    }

    // UPDATE
    public Dobavljac update(Long id, Dobavljac dobavljacDetails) {
        Dobavljac dobavljac = findById(id);
        dobavljac.setNaziv(dobavljacDetails.getNaziv());
        dobavljac.setKontakt(dobavljacDetails.getKontakt());
        dobavljac.setAdresa(dobavljacDetails.getAdresa());
        return dobavljacRepository.save(dobavljac);
    }

    // DELETE
    public void delete(Long id) {
        Dobavljac dobavljac = findById(id);
        dobavljacRepository.delete(dobavljac);
    }
}