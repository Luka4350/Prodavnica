package com.example.demo.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Kategorija {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;
    private String opis;

    @OneToMany(mappedBy = "kategorija")
    private Set<Igracka> igracke = new HashSet<>();

    public Kategorija() {}

    public Kategorija(String naziv, String opis) {
        this.naziv = naziv;
        this.opis = opis;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }
    public Set<Igracka> getIgracke() { return igracke; }
    public void setIgracke(Set<Igracka> igracke) { this.igracke = igracke; }
}