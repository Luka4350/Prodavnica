package com.example.demo.service;

import com.example.demo.model.Kategorija;
import com.example.demo.repository.KategorijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KategorijaService {

    @Autowired
    private KategorijaRepository kategorijaRepository;

    // CREATE
    public Kategorija create(Kategorija kategorija) {
        if (kategorijaRepository.existsByNaziv(kategorija.getNaziv())) {
            throw new RuntimeException("Kategorija sa tim nazivom već postoji");
        }
        return kategorijaRepository.save(kategorija);
    }

    // READ - sve kategorije
    public List<Kategorija> findAll() {
        return kategorijaRepository.findAll();
    }

    // READ - jedna kategorija
    public Kategorija findById(Long id) {
        return kategorijaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kategorija nije pronađena"));
    }

    // UPDATE
    public Kategorija update(Long id, Kategorija kategorijaDetails) {
        Kategorija kategorija = findById(id);
        kategorija.setNaziv(kategorijaDetails.getNaziv());
        kategorija.setOpis(kategorijaDetails.getOpis());
        return kategorijaRepository.save(kategorija);
    }

    // DELETE
    public void delete(Long id) {
        Kategorija kategorija = findById(id);
        kategorijaRepository.delete(kategorija);
    }
}