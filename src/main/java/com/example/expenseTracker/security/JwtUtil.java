package com.example.expenseTracker.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final SecretKey key;
    private final long expirationMilis;

    public JwtUtil(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expirationMilis){

        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMilis = expirationMilis;
//        System.out.println(key.getClass().getName());


    }

    public String generateToken(String email){
        Date now = new Date();
        Date exp = new Date(expirationMilis + now.getTime());

        return Jwts.builder()
                .claim("sub", email)
                .claim("iat", now)
                .claim("exp", exp)
                .signWith(key)
                .compact();
    }
    public Claims parseClaims(String token){
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
//        System.out.println(claims);
        return claims;
    }

    public String extractUserEmail(String token){
        return parseClaims(token).getSubject();
    }

    public boolean validToken(String token){
        try{
            parseClaims(token);
            return true;
        }
        catch (JwtException | IllegalArgumentException ex){
            return false;
        }
    }


}
