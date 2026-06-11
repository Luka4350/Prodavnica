package com.example.demo.dto;

public class IgrackaDTO {
    private Long id;
    private String naziv;
    private String opis;
    private Double cena;
    private Integer kolicina;
    private Long kategorijaId;
    private String kategorijaNaziv;
    
    public IgrackaDTO() {}
    
    public IgrackaDTO(Long id, String naziv, String opis, Double cena, Integer kolicina, Long kategorijaId, String kategorijaNaziv) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.cena = cena;
        this.kolicina = kolicina;
        this.kategorijaId = kategorijaId;
        this.kategorijaNaziv = kategorijaNaziv;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }
    public Double getCena() { return cena; }
    public void setCena(Double cena) { this.cena = cena; }
    public Integer getKolicina() { return kolicina; }
    public void setKolicina(Integer kolicina) { this.kolicina = kolicina; }
    public Long getKategorijaId() { return kategorijaId; }
    public void setKategorijaId(Long kategorijaId) { this.kategorijaId = kategorijaId; }
    public String getKategorijaNaziv() { return kategorijaNaziv; }
    public void setKategorijaNaziv(String kategorijaNaziv) { this.kategorijaNaziv = kategorijaNaziv; }
}
