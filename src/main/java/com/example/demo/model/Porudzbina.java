package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Porudzbina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime datumPorudzbine;
    private double ukupnaCena;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
        name = "porudzbina_igracka",
        joinColumns = @JoinColumn(name = "porudzbina_id"),
        inverseJoinColumns = @JoinColumn(name = "igracka_id")
    )
    private Set<Igracka> igracke = new HashSet<>();

    public Porudzbina() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDatumPorudzbine() { return datumPorudzbine; }
    public void setDatumPorudzbine(LocalDateTime datumPorudzbine) { this.datumPorudzbine = datumPorudzbine; }
    public double getUkupnaCena() { return ukupnaCena; }
    public void setUkupnaCena(double ukupnaCena) { this.ukupnaCena = ukupnaCena; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Set<Igracka> getIgracke() { return igracke; }
    public void setIgracke(Set<Igracka> igracke) { this.igracke = igracke; }
}