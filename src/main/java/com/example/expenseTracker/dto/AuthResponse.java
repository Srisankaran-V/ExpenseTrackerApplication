package com.example.expenseTracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;


@AllArgsConstructor
public class AuthResponse {
    private String token;

    public String getToken(){ return token;}
}
