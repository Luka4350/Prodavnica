package com.example.demo.dto;

import java.util.List;

public class KategorijaDTO {
    private Long id;
    private String naziv;
    private List<IgrackaDTO> igracke;
    
    public KategorijaDTO() {}
    
    public KategorijaDTO(Long id, String naziv, List<IgrackaDTO> igracke) {
        this.id = id;
        this.naziv = naziv;
        this.igracke = igracke;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public List<IgrackaDTO> getIgracke() { return igracke; }
    public void setIgracke(List<IgrackaDTO> igracke) { this.igracke = igracke; }
}
