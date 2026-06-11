package com.example.demo.dto;

import java.util.Set;

public class KorisnikDTO {
    private Long id;
    private String username;
    private String ime;
    private String prezime;
    private String email;
    private Boolean aktivan;
    private Set<UlogaDTO> uloge;
    
    public KorisnikDTO() {}
    
    public KorisnikDTO(Long id, String username, String ime, String prezime, String email, Boolean aktivan, Set<UlogaDTO> uloge) {
        this.id = id;
        this.username = username;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.aktivan = aktivan;
        this.uloge = uloge;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }
    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Boolean getAktivan() { return aktivan; }
    public void setAktivan(Boolean aktivan) { this.aktivan = aktivan; }
    public Set<UlogaDTO> getUloge() { return uloge; }
    public void setUloge(Set<UlogaDTO> uloge) { this.uloge = uloge; }
}
