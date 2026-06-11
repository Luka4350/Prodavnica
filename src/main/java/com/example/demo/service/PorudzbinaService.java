package com.example.demo.service;

import com.example.demo.dto.PorudzbinaDTO;
import com.example.demo.model.Igracka;
import com.example.demo.model.Porudzbina;
import com.example.demo.model.User;
import com.example.demo.repository.IgrackaRepository;
import com.example.demo.repository.PorudzbinaRepository;
import com.example.demo.repository.KorisnikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PorudzbinaService {

    @Autowired
    private PorudzbinaRepository porudzbinaRepository;

    @Autowired
    private KorisnikRepository korisnikRepository;

    @Autowired
    private IgrackaRepository igrackaRepository;

    // CREATE - nova porudzbina
    public PorudzbinaDTO create(PorudzbinaDTO dto) {
        User user = korisnikRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen"));

        Porudzbina porudzbina = new Porudzbina();
        porudzbina.setDatumPorudzbine(LocalDateTime.now());
        porudzbina.setStatus("KREIRANA");
        porudzbina.setUser(user);

        Set<Igracka> igracke = new HashSet<>();
        double ukupnaCena = 0;

        for (Long igrackaId : dto.getIgrackeIds()) {
            Igracka igracka = igrackaRepository.findById(igrackaId)
                    .orElseThrow(() -> new RuntimeException("Igračka nije pronađena: " + igrackaId));
            
            if (igracka.getKolicinaNaStanju() <= 0) {
                throw new RuntimeException("Igračka " + igracka.getNaziv() + " nije na stanju");
            }
            
            igracke.add(igracka);
            ukupnaCena += igracka.getCena();
        }

        porudzbina.setIgracke(igracke);
        porudzbina.setUkupnaCena(ukupnaCena);

        return convertToDTO(porudzbinaRepository.save(porudzbina));
    }

    // READ - sve porudzbine
    public List<PorudzbinaDTO> findAll() {
        return porudzbinaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // READ - jedna porudzbina
    public PorudzbinaDTO findById(Long id) {
        Porudzbina porudzbina = porudzbinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Porudžbina nije pronađena"));
        return convertToDTO(porudzbina);
    }

    // READ - porudzbine po korisniku
    public List<PorudzbinaDTO> findByUserId(Long userId) {
        User user = korisnikRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen"));
        return porudzbinaRepository.findByUser(user).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // READ - po statusu
    public List<PorudzbinaDTO> findByStatus(String status) {
        return porudzbinaRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // UPDATE - promena statusa porudzbine
    public PorudzbinaDTO updateStatus(Long id, String newStatus) {
        Porudzbina porudzbina = porudzbinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Porudžbina nije pronađena"));
        
        // Dozvoljeni statusi: KREIRANA, POSLATA, ISPORUCENA, OTKAZANA
        porudzbina.setStatus(newStatus);
        return convertToDTO(porudzbinaRepository.save(porudzbina));
    }

    // DELETE - otkazivanje porudzbine (samo ako je KREIRANA)
    public void delete(Long id) {
        Porudzbina porudzbina = porudzbinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Porudžbina nije pronađena"));
        
        if (!"KREIRANA".equals(porudzbina.getStatus())) {
            throw new RuntimeException("Možete otkazati samo porudžbine u statusu KREIRANA");
        }
        
        porudzbinaRepository.delete(porudzbina);
    }

    // Konverzija u DTO
    private PorudzbinaDTO convertToDTO(Porudzbina porudzbina) {
        PorudzbinaDTO dto = new PorudzbinaDTO();
        dto.setId(porudzbina.getId());
        dto.setDatumPorudzbine(porudzbina.getDatumPorudzbine());
        dto.setUkupnaCena(porudzbina.getUkupnaCena());
        dto.setStatus(porudzbina.getStatus());
        dto.setUserId(porudzbina.getUser().getId());
        dto.setIgrackeIds(porudzbina.getIgracke().stream()
                .map(Igracka::getId)
                .collect(Collectors.toSet()));
        return dto;
    }
}