package com.example.demo.service;

import com.example.demo.dto.IgrackaDTO;
import com.example.demo.model.Igracka;
import com.example.demo.model.Kategorija;
import com.example.demo.repository.IgrackaRepository;
import com.example.demo.repository.KategorijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class IgrackaService {

    @Autowired
    private IgrackaRepository igrackaRepository;

    @Autowired
    private KategorijaRepository kategorijaRepository;

    // CREATE
    public IgrackaDTO create(IgrackaDTO dto) {
        if (igrackaRepository.existsByNaziv(dto.getNaziv())) {
            throw new RuntimeException("Igračka sa tim nazivom već postoji");
        }

        Igracka igracka = new Igracka();
        igracka.setNaziv(dto.getNaziv());
        igracka.setCena(dto.getCena());
        igracka.setKolicinaNaStanju(dto.getKolicinaNaStanju());
        igracka.setOpis(dto.getOpis());

        if (dto.getKategorijaId() != null) {
            Kategorija kategorija = kategorijaRepository.findById(dto.getKategorijaId())
                    .orElseThrow(() -> new RuntimeException("Kategorija nije pronađena"));
            igracka.setKategorija(kategorija);
        }

        return convertToDTO(igrackaRepository.save(igracka));
    }

    // READ - sve igracke
    public List<IgrackaDTO> findAll() {
        return igrackaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // READ - jedna igracka
    public IgrackaDTO findById(Long id) {
        Igracka igracka = igrackaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Igračka nije pronađena"));
        return convertToDTO(igracka);
    }

    // READ - po kategoriji
    public List<IgrackaDTO> findByKategorijaId(Long kategorijaId) {
        return igrackaRepository.findByKategorijaId(kategorijaId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // UPDATE
    public IgrackaDTO update(Long id, IgrackaDTO dto) {
        Igracka igracka = igrackaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Igračka nije pronađena"));

        igracka.setNaziv(dto.getNaziv());
        igracka.setCena(dto.getCena());
        igracka.setKolicinaNaStanju(dto.getKolicinaNaStanju());
        igracka.setOpis(dto.getOpis());

        if (dto.getKategorijaId() != null) {
            Kategorija kategorija = kategorijaRepository.findById(dto.getKategorijaId())
                    .orElseThrow(() -> new RuntimeException("Kategorija nije pronađena"));
            igracka.setKategorija(kategorija);
        }

        return convertToDTO(igrackaRepository.save(igracka));
    }

    // DELETE
    public void delete(Long id) {
        Igracka igracka = igrackaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Igračka nije pronađena"));
        igrackaRepository.delete(igracka);
    }

    // Konverzija u DTO
    private IgrackaDTO convertToDTO(Igracka igracka) {
        IgrackaDTO dto = new IgrackaDTO();
        dto.setId(igracka.getId());
        dto.setNaziv(igracka.getNaziv());
        dto.setCena(igracka.getCena());
        dto.setKolicinaNaStanju(igracka.getKolicinaNaStanju());
        dto.setOpis(igracka.getOpis());
        if (igracka.getKategorija() != null) {
            dto.setKategorijaId(igracka.getKategorija().getId());
        }
        return dto;
    }
}