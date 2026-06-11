package com.example.demo.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Igracka {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;
    private double cena;
    private int kolicinaNaStanju;
    private String opis;

    @ManyToOne
    @JoinColumn(name = "kategorija_id")
    private Kategorija kategorija;

    @ManyToMany(mappedBy = "igracke")
    private Set<Porudzbina> porudzbine = new HashSet<>();

    public Igracka() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public double getCena() { return cena; }
    public void setCena(double cena) { this.cena = cena; }
    public int getKolicinaNaStanju() { return kolicinaNaStanju; }
    public void setKolicinaNaStanju(int kolicinaNaStanju) { this.kolicinaNaStanju = kolicinaNaStanju; }
    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }
    public Kategorija getKategorija() { return kategorija; }
    public void setKategorija(Kategorija kategorija) { this.kategorija = kategorija; }
    public Set<Porudzbina> getPorudzbine() { return porudzbine; }
    public void setPorudzbine(Set<Porudzbina> porudzbine) { this.porudzbine = porudzbine; }
}