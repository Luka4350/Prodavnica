package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.Set;

public class PorudzbinaDTO {
    private Long id;
    private LocalDateTime datumPorudzbine;
    private double ukupnaCena;
    private String status;
    private Long userId;
    private Set<Long> igrackeIds;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDatumPorudzbine() { return datumPorudzbine; }
    public void setDatumPorudzbine(LocalDateTime datumPorudzbine) { this.datumPorudzbine = datumPorudzbine; }
    public double getUkupnaCena() { return ukupnaCena; }
    public void setUkupnaCena(double ukupnaCena) { this.ukupnaCena = ukupnaCena; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Set<Long> getIgrackeIds() { return igrackeIds; }
    public void setIgrackeIds(Set<Long> igrackeIds) { this.igrackeIds = igrackeIds; }
}