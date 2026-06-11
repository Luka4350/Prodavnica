package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class IgrackaDTO {
    private Long id;

    @NotBlank(message = "Naziv je obavezan")
    private String naziv;

    @Positive(message = "Cena mora biti pozitivna")
    private double cena;

    @Min(value = 0, message = "Količina ne može biti negativna")
    private int kolicinaNaStanju;

    private String opis;
    private Long kategorijaId;

    // Getteri i setteri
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
    public Long getKategorijaId() { return kategorijaId; }
    public void setKategorijaId(Long kategorijaId) { this.kategorijaId = kategorijaId; }
}