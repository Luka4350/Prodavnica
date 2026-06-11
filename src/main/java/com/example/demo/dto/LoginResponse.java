package com.example.demo.dto;

public class LoginResponse {
    private String token;
    private String refreshToken;
    private String username;
    private String ime;
    private String prezime;
    
    public LoginResponse() {}
    
    public LoginResponse(String token, String refreshToken, String username, String ime, String prezime) {
        this.token = token;
        this.refreshToken = refreshToken;
        this.username = username;
        this.ime = ime;
        this.prezime = prezime;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getRefreshToken() {
        return refreshToken;
    }
    
    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getIme() {
        return ime;
    }
    
    public void setIme(String ime) {
        this.ime = ime;
    }
    
    public String getPrezime() {
        return prezime;
    }
    
    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }
}
