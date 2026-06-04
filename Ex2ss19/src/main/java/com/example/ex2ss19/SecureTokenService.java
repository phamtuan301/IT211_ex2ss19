package com.example.ex2ss19;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class SecureTokenService {

    private static final String SECRET_KEY =
            System.getenv("JWT_SECRET_KEY");

    private static final long ACCESS_TOKEN_EXPIRATION_MINUTES = 15;

    private Key getSigningKey() {

        if (SECRET_KEY == null || SECRET_KEY.length() < 32) {
            throw new RuntimeException(
                    "JWT_SECRET_KEY phải có ít nhất 32 ký tự");
        }

        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(String username) {

        Instant now = Instant.now();

        Instant expiry =
                now.plus(ACCESS_TOKEN_EXPIRATION_MINUTES,
                        ChronoUnit.MINUTES);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expiry))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token) {

        try {

            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);

            return true;

        } catch (Exception e) {

            System.out.println(
                    "[WARNING] Token validation failed: "
                            + e.getMessage());

            return false;
        }
    }
}
