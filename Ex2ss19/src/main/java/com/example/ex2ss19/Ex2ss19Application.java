package com.example.ex2ss19;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@SpringBootApplication
public class Ex2ss19Application {

    public static void main(String[] args) {
        SpringApplication.run(Ex2ss19Application.class, args);
        SecureTokenService service =
                new SecureTokenService();

        String validToken =
                service.generateAccessToken("user1");

        System.out.println("Valid Token:");
        System.out.println(validToken);

        System.out.println(
                "Valid token status: "
                        + service.validateToken(validToken));

        System.out.println("\n=== ATTACKER TEST ===");

        String fakeSecret =
                "12345678901234567890123456789012";

        Key attackerKey =
                Keys.hmacShaKeyFor(
                        fakeSecret.getBytes(StandardCharsets.UTF_8));

        String forgedToken =
                Jwts.builder()
                        .setSubject("admin")
                        .setIssuedAt(new Date())
                        .setExpiration(
                                Date.from(
                                        Instant.now()
                                                .plus(15,
                                                        ChronoUnit.MINUTES)))
                        .signWith(attackerKey,
                                SignatureAlgorithm.HS256)
                        .compact();

        System.out.println(
                "Forged token status: "
                        + service.validateToken(forgedToken));
    }
}


