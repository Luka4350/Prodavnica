package com.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

public class PorudzbinaDTO {
    private Long id;
    private LocalDate datum;
    private Double ukupnaCena;
    private String status;
    private KorisnikDTO korisnik;
    private List<PorudzbinaStavkaDTO> stavke;
    
    public PorudzbinaDTO() {}
    
    public PorudzbinaDTO(Long id, LocalDate datum, Double ukupnaCena, String status, KorisnikDTO korisnik, List<PorudzbinaStavkaDTO> stavke) {
        this.id = id;
        this.datum = datum;
        this.ukupnaCena = ukupnaCena;
        this.status = status;
        this.korisnik = korisnik;
        this.stavke = stavke;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }
    public Double getUkupnaCena() { return ukupnaCena; }
    public void setUkupnaCena(Double ukupnaCena) { this.ukupnaCena = ukupnaCena; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public KorisnikDTO getKorisnik() { return korisnik; }
    public void setKorisnik(KorisnikDTO korisnik) { this.korisnik = korisnik; }
    public List<PorudzbinaStavkaDTO> getStavke() { return stavke; }
    public void setStavke(List<PorudzbinaStavkaDTO> stavke) { this.stavke = stavke; }
}
