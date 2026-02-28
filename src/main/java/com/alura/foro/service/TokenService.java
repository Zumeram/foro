package com.alura.foro.service;

import com.alura.foro.domain.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
@Service
public class TokenService {

    @Value("${api.security.secret}")
    private String secret;

    @Value("${api.security.expiration}")
    private Long expiration;

    public String generarToken(Usuario usuario) {

        return JWT.create()
                .withIssuer("forohub")
                .withSubject(usuario.getLogin())
                .withExpiresAt(Instant.now().plusMillis(expiration))
                .sign(Algorithm.HMAC256(secret));
    }

    public String getSubject(String token) {

        try {
            return JWT.require(Algorithm.HMAC256(secret))
                    .withIssuer("forohub")
                    .build()
                    .verify(token)
                    .getSubject();

        } catch (JWTVerificationException e) {
            throw new RuntimeException("Token inválido o expirado");
        }
    }
}