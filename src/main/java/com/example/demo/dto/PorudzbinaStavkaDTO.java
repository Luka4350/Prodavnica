package com.example.demo.dto;

public class PorudzbinaStavkaDTO {
    private Long id;
    private IgrackaDTO igracka;
    private Integer kolicina;
    private Double cena;
    private Double ukupna;
    
    public PorudzbinaStavkaDTO() {}
    
    public PorudzbinaStavkaDTO(Long id, IgrackaDTO igracka, Integer kolicina, Double cena, Double ukupna) {
        this.id = id;
        this.igracka = igracka;
        this.kolicina = kolicina;
        this.cena = cena;
        this.ukupna = ukupna;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public IgrackaDTO getIgracka() { return igracka; }
    public void setIgracka(IgrackaDTO igracka) { this.igracka = igracka; }
    public Integer getKolicina() { return kolicina; }
    public void setKolicina(Integer kolicina) { this.kolicina = kolicina; }
    public Double getCena() { return cena; }
    public void setCena(Double cena) { this.cena = cena; }
    public Double getUkupna() { return ukupna; }
    public void setUkupna(Double ukupna) { this.ukupna = ukupna; }
}
