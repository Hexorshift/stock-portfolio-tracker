package com.example.stockportfoliotracker.dto;

public class LogInResponseDTO {
    private String token;

    public LogInResponseDTO(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
