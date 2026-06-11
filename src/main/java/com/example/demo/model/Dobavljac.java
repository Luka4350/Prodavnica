package com.example.demo.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Dobavljac {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;
    private String kontakt;
    private String adresa;

    @ManyToMany
    @JoinTable(
        name = "dobavljac_igracka",
        joinColumns = @JoinColumn(name = "dobavljac_id"),
        inverseJoinColumns = @JoinColumn(name = "igracka_id")
    )
    private Set<Igracka> igracke = new HashSet<>();

    public Dobavljac() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public String getKontakt() { return kontakt; }
    public void setKontakt(String kontakt) { this.kontakt = kontakt; }
    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }
    public Set<Igracka> getIgracke() { return igracke; }
    public void setIgracke(Set<Igracka> igracke) { this.igracke = igracke; }
}