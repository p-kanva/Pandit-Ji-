package com.example.panditji.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {
    @Value("${app.jwt.secret}")
    private String secretBase64;
    @Value("${app.jwt.expiration-minutes:60}")
    private long expirationMinutes;

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretBase64);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String username, String role) {
        Instant now = Instant.now();
        return Jwts.builder().setSubject(username).addClaims(Map.of("role", role)).setIssuedAt(Date.from(now)).setExpiration(Date.from(now.plus(expirationMinutes, ChronoUnit.MINUTES))).signWith(getSignInKey()).compact();
    }


    private Claims parseClaims(String token) {
        Jws<Claims> jws = Jwts.parser()
                .setSigningKey(getSignInKey())   // getSignInKey() must return a java.security.Key
                .build()
                .parseClaimsJws(token);
        return jws.getBody();
    }

    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        return resolver.apply(parseClaims(token));
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public boolean isTokenValid(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Instant getExpiry(String token) {
        return parseClaims(token).getExpiration().toInstant();
    }
}