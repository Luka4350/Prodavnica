package com.example.demo.dto;

public class UlogaDTO {
    private Long id;
    private String naziv;
    
    public UlogaDTO() {}
    
    public UlogaDTO(Long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNaziv() {
        return naziv;
    }
    
    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
}
